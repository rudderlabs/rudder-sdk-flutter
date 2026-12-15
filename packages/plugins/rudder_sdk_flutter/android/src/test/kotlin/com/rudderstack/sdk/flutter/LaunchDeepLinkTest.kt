package com.rudderstack.sdk.flutter

import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LaunchDeepLinkTest {
    @Test
    fun `each write key sends the deep link of one intent once`() {
        val sent = SentDeepLinks()
        val intent = Any()

        assertTrue(sent.claim(intent, KEY))
        assertFalse(sent.claim(intent, KEY), "a new instance for the same key must not send it again")
        assertTrue(sent.claim(intent, OTHER_KEY), "each instance sends its own event, as in a native app")
        assertTrue(sent.claim(Any(), KEY), "a new delivery of the same URL is a new deep link")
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
