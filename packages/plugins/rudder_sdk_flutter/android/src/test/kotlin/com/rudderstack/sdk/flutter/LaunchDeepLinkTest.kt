package com.rudderstack.sdk.flutter

import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import org.junit.jupiter.api.Nested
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

    @Nested
    inner class NewActivityWhileAnInstanceRuns {
        private inner class Instance(val tracksDeepLinks: Boolean)

        // Stands in for the SDK registry, and for the native code that stops an instance.
        private val runningInstances = mutableMapOf<String, Instance>()
        private val list = InstanceList<Instance>(findRunning = { runningInstances[it] }) { runningInstances.values.remove(it) }
        private val sent = SentDeepLinks()
        private val intent = Any()
        private val sends = mutableListOf<String>()

        private fun dartStarts(tracksDeepLinks: Boolean) =
            list.create(KEY, Attachment(Any(), "a")) { Instance(tracksDeepLinks).also { runningInstances[KEY] = it } }

        private fun activityOpens() = sent.recordTrackedByKotlin(intent, list.running().mapValues { it.value.tracksDeepLinks })

        private fun newInstanceSends() = sent.record(intent, KEY) { sends += "new instance" }

        @Test
        fun `a deep link that the running instance tracked is not sent again by a new instance`() {
            dartStarts(tracksDeepLinks = true)
            activityOpens()
            newInstanceSends()

            assertEquals(emptyList(), sends)
        }

        @Test
        fun `after native code stops the instance, a new instance sends the deep link`() {
            dartStarts(tracksDeepLinks = true)
            runningInstances.remove(KEY)
            activityOpens()
            newInstanceSends()

            assertEquals(listOf("new instance"), sends)
        }

        @Test
        fun `when the running instance does not track deep links, a new instance that tracks them sends it`() {
            dartStarts(tracksDeepLinks = false)
            activityOpens()
            newInstanceSends()

            assertEquals(listOf("new instance"), sends)
        }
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
