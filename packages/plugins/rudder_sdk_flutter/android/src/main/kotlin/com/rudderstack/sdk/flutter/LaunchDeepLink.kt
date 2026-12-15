package com.rudderstack.sdk.flutter

import android.app.Activity
import android.net.Uri
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import java.util.WeakHashMap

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

/** The same properties that the Kotlin SDK sends with its own deep link event. */
internal fun deepLinkProperties(url: String, queryParameters: Map<String, String?>, referrer: String?): JsonObject = buildJsonObject {
    referrer?.let { put("referring_application", it) }
    queryParameters.forEach { (name, value) ->
        if (value != null && value.trim().isNotEmpty()) put(name, value)
    }
    put("url", url)
}

internal fun Activity.deepLinkProperties(uri: Uri): JsonObject {
    val queryParameters = if (uri.isHierarchical) uri.queryParameterNames.associateWith { uri.getQueryParameter(it) } else emptyMap()
    return deepLinkProperties(uri.toString(), queryParameters, referrer?.toString())
}
