package com.rudderstack.sdk.flutter

import android.app.Activity
import com.rudderstack.sdk.kotlin.android.Analytics
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import java.util.WeakHashMap

private const val DEEP_LINK_OPENED = "Deep Link Opened"

/** The intents whose deep link an instance already sent, by write key. An intent leaves when its activity is gone. */
internal class SentDeepLinks {
    private val writeKeysByIntent = WeakHashMap<Any, MutableSet<String>>()

    /** Returns `true` only the first time for [intent] and [writeKey]. */
    fun claim(intent: Any, writeKey: String): Boolean = synchronized(this) {
        writeKeysByIntent.getOrPut(intent) { mutableSetOf() }.add(writeKey)
    }
}

/** The same properties that the Kotlin SDK sends with its own deep link event. */
internal fun deepLinkProperties(url: String, queryParameters: Map<String, String?>, referrer: String?): JsonObject = buildJsonObject {
    referrer?.let { put("referring_application", it) }
    queryParameters.forEach { (name, value) ->
        if (value != null && value.trim().isNotEmpty()) put(name, value)
    }
    put("url", url)
}

/** Sends the deep link of an [activity] that Android created before Dart started this instance, which the Kotlin SDK misses. */
internal fun Analytics.trackLaunchDeepLink(activity: Activity?, writeKey: String, sent: SentDeepLinks) {
    val intent = activity?.intent ?: return
    val uri = intent.data ?: return
    val queryParameters = if (uri.isHierarchical) uri.queryParameterNames.associateWith { uri.getQueryParameter(it) } else emptyMap()
    val properties = deepLinkProperties(uri.toString(), queryParameters, activity.referrer?.toString())
    if (sent.claim(intent, writeKey)) track(DEEP_LINK_OPENED, properties)
}
