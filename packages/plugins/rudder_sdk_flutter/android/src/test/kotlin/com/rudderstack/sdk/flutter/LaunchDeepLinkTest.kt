package com.rudderstack.sdk.flutter

import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlin.test.Test
import kotlin.test.assertEquals

class LaunchDeepLinkTest {
    @Test
    fun `each write key sends the deep link of one intent once`() {
        val sent = SentDeepLinks()
        val intent = Any()
        val sends = mutableListOf<String>()

        sent.record(intent, KEY) { sends += "first" }
        sent.record(intent, KEY) { sends += "same key again" }
        sent.record(intent, OTHER_KEY) { sends += "other key" }
        sent.record(Any(), KEY) { sends += "new intent" }

        assertEquals(listOf("first", "other key", "new intent"), sends)
    }

    @Test
    fun `after an attach records the deep link, a new instance for the key does not send it`() {
        val sent = SentDeepLinks()
        val intent = Any()
        val sends = mutableListOf<String>()

        sent.record(intent, KEY)
        sent.record(intent, KEY) { sends += "after shutdown and a new start" }
        sent.record(intent, OTHER_KEY) { sends += "other key" }

        assertEquals(listOf("other key"), sends)
    }

    @Test
    fun `a deep link that Kotlin tracked while the key ran is not sent again after a shutdown and a new instance`() {
        val sent = SentDeepLinks()
        val newActivityIntent = Any()
        val sends = mutableListOf<String>()

        // A cached engine keeps its Dart objects, so Dart does not call create when this activity opens.
        sent.recordAll(newActivityIntent, setOf(KEY))
        sent.record(newActivityIntent, KEY) { sends += "same key after shutdown" }
        sent.record(newActivityIntent, OTHER_KEY) { sends += "key that did not run when the activity opened" }

        assertEquals(listOf("key that did not run when the activity opened"), sends)
    }

    @Test
    fun `the properties match the Kotlin SDK deep link event`() {
        val url = "myapp://open/product?utm_source=mail&empty=&blank=%20&url=other"
        val properties = deepLinkProperties(
            url,
            linkedMapOf("utm_source" to "mail", "empty" to "", "blank" to " ", "missing" to null, "url" to "other"),
            referrer = "android-app://com.google.android.gm",
        )

        assertEquals(
            buildJsonObject {
                put("referring_application", "android-app://com.google.android.gm")
                put("utm_source", "mail")
                put("url", url)
            },
            properties,
        )
    }

    @Test
    fun `the event has no referrer key when Android gives no referrer`() {
        val properties = deepLinkProperties("myapp://open", emptyMap(), referrer = null)

        assertEquals(mapOf("url" to JsonPrimitive("myapp://open")), properties.toMap())
    }

    private companion object {
        const val KEY = "writeKeyA"
        const val OTHER_KEY = "writeKeyB"
    }
}
