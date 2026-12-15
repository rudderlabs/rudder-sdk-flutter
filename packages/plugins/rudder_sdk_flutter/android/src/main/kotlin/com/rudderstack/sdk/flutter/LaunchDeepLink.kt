package com.rudderstack.sdk.flutter

import android.app.Activity
import android.app.Application
import android.net.Uri
import android.os.Bundle
import com.rudderstack.sdk.kotlin.android.Analytics
import com.rudderstack.sdk.kotlin.android.Configuration
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import java.util.WeakHashMap
import java.util.concurrent.atomic.AtomicBoolean

internal const val DEEP_LINK_OPENED = "Deep Link Opened"

/** The intents whose deep link an instance already sent, by write key. An intent leaves when its activity is gone. */
internal class SentDeepLinks {
    private val writeKeysByIntent = WeakHashMap<Any, MutableSet<String>>()

    /** Records [intent] for [writeKey], and runs [send] only when the key had not recorded the intent before. */
    fun record(intent: Any, writeKey: String, send: () -> Unit = {}) {
        val first = synchronized(this) { writeKeysByIntent.getOrPut(intent) { mutableSetOf() }.add(writeKey) }
        if (first) send()
    }
}

/** After a Dart create, sends the deep link of [intent] for an instance that Dart started, unless the record has it. A native instance tracked it itself. */
internal fun <T : Any> SentDeepLinks.afterDartCreate(
    intent: Any,
    writeKey: String,
    instances: InstanceList<T>,
    tracksDeepLinks: (T) -> Boolean,
    send: (T) -> Unit,
) {
    val instance = instances.find(writeKey) ?: return
    if (!tracksDeepLinks(instance)) return
    // Decided from the entry that runs now, because native code can replace the instance while Dart creates one.
    if (instances.startedByDart(writeKey)) record(intent, writeKey) { send(instance) } else record(intent, writeKey)
}

/** Records [intent] for each write key whose running instance tracks deep links, as the Kotlin SDK does when an activity opens. */
internal fun <T : Any> SentDeepLinks.recordForRunningInstances(intent: Any, instances: InstanceList<T>, tracksDeepLinks: (T) -> Boolean) =
    instances.running().filterValues(tracksDeepLinks).keys.forEach { record(intent, it) }

/** One list for all engines, so no engine sends a deep link again that an instance already sent for its write key. */
internal val sentDeepLinks = SentDeepLinks()

private val observerAdded = AtomicBoolean(false)

internal fun Application.observeDeepLinksTrackedByKotlin() {
    if (observerAdded.compareAndSet(false, true)) registerActivityLifecycleCallbacks(DeepLinksTrackedByKotlin)
}

/** The Kotlin SDK tracks the deep link of each activity that Android creates while an instance runs, so record it for those keys. */
internal object DeepLinksTrackedByKotlin : Application.ActivityLifecycleCallbacks {
    override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {
        val intent = activity.intent?.takeIf { it.data != null } ?: return
        // This runs inside Activity.onCreate, so an error must not reach the app.
        runCatching { sentDeepLinks.recordForRunningInstances(intent, instances) { it.tracksDeepLinks } }
    }

    override fun onActivityStarted(activity: Activity) = Unit
    override fun onActivityResumed(activity: Activity) = Unit
    override fun onActivityPaused(activity: Activity) = Unit
    override fun onActivityStopped(activity: Activity) = Unit
    override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) = Unit
    override fun onActivityDestroyed(activity: Activity) = Unit
}

/** The same properties that the Kotlin SDK sends with its own deep link event. */
internal fun deepLinkProperties(url: String, queryParameters: Map<String, String?>, referrer: String?): JsonObject = buildJsonObject {
    referrer?.let { put("referring_application", it) }
    queryParameters.forEach { (name, value) ->
        if (value != null && value.trim().isNotEmpty()) put(name, value)
    }
    put("url", url)
}

internal val Analytics.tracksDeepLinks: Boolean
    get() = (configuration as? Configuration)?.trackDeepLinks == true

internal fun Activity.deepLinkProperties(uri: Uri): JsonObject {
    val queryParameters = if (uri.isHierarchical) uri.queryParameterNames.associateWith { uri.getQueryParameter(it) } else emptyMap()
    return deepLinkProperties(uri.toString(), queryParameters, referrer?.toString())
}
