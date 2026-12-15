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

    /** Runs the plugin's decision functions against a model of the Kotlin SDK, which tracks each activity created while a tracking instance runs. */
    @Nested
    inner class Sequences {
        private inner class Instance(val tracksDeepLinks: Boolean)

        // Stands in for the Kotlin SDK registry. Native code starts and stops instances here directly.
        private val registry = mutableMapOf<String, Instance>()
        private var nativeRunsCoreInstance = false
        private val list = InstanceList<Instance>(findRunning = ::findRunning) { registry.values.remove(it) }
        private val sent = SentDeepLinks()
        private val events = mutableListOf<String>()
        private val activity = Any()
        private var attachmentId = 0

        // Native code that claims the key but has not finished its start is not visible yet.
        private var lookupsBeforeNativeStartEnds = 0

        // As in the plugin, the lookup throws when native code runs a core instance, which is not an Android instance.
        private fun findRunning(writeKey: String): Instance? {
            if (writeKey == OTHER_KEY && nativeRunsCoreInstance) error("A core instance runs for this write key")
            if (writeKey == KEY && lookupsBeforeNativeStartEnds > 0) return null.also { lookupsBeforeNativeStartEnds-- }
            return registry[writeKey]
        }

        private fun nativeStarts(tracksDeepLinks: Boolean = true) { registry[KEY] = Instance(tracksDeepLinks) }

        private fun nativeStops() { registry.remove(KEY) }

        // A core instance has no deep link tracking.
        private fun nativeReplacesOtherKeyWithCoreInstance() {
            registry[OTHER_KEY] = Instance(tracksDeepLinks = false)
            nativeRunsCoreInstance = true
        }

        /** The Kotlin SDK sends for each running instance that tracks deep links, and the plugin observer records the same keys. */
        private fun activityOpens() {
            registry.filterValues { it.tracksDeepLinks }.keys.forEach { events += "$it by Kotlin" }
            sent.recordForRunningInstances(activity, list) { it.tracksDeepLinks }
        }

        /** The plugin's create for [writeKey], from an engine that is attached to the deep link activity or to none. */
        private fun dartCreates(writeKey: String = KEY, tracksDeepLinks: Boolean = true, inActivity: Boolean = true): Attachment {
            val attachment = Attachment(Any(), "${attachmentId++}")
            // The Kotlin SDK refuses a new instance while another one holds the key.
            list.create(writeKey, attachment) { Instance(tracksDeepLinks).also { registry.putIfAbsent(writeKey, it) } }
            if (inActivity) sent.afterDartCreate(activity, writeKey, list, { it.tracksDeepLinks }) { events += "$writeKey by plugin" }
            return attachment
        }

        private fun dartShutsDown(attachment: Attachment, writeKey: String = KEY) = list.detach(writeKey, attachment)

        @Test
        fun `a Dart start in the deep link activity sends once, and a shutdown and a new instance do not send again`() {
            activityOpens()
            dartShutsDown(dartCreates())
            dartCreates()

            assertEquals(listOf("$KEY by plugin"), events)
        }

        @Test
        fun `with a cached engine, the deep link of a new activity goes out once from Kotlin`() {
            val cachedEngine = dartCreates(inActivity = false)
            activityOpens()
            dartShutsDown(cachedEngine)
            dartCreates()

            assertEquals(listOf("$KEY by Kotlin"), events)
        }

        @Test
        fun `when a headless engine starts the instance after the activity, the activity engine sends the deep link`() {
            activityOpens()
            dartCreates(inActivity = false)
            dartCreates()

            assertEquals(listOf("$KEY by plugin"), events)
        }

        @Test
        fun `a native start goes out once from Kotlin, also after native code stops it and Dart starts the key`() {
            nativeStarts()
            activityOpens()
            dartCreates()
            nativeStops()
            dartCreates()

            assertEquals(listOf("$KEY by Kotlin"), events)
        }

        @Test
        fun `after native code stops a Dart instance, a new Dart instance sends the deep link`() {
            dartCreates(inActivity = false)
            nativeStops()
            activityOpens()
            dartCreates()

            assertEquals(listOf("$KEY by plugin"), events)
        }

        @Test
        fun `an instance with tracking off records nothing, so a later instance with tracking on sends it`() {
            val off = dartCreates(tracksDeepLinks = false, inActivity = false)
            activityOpens()
            dartShutsDown(off)
            dartCreates(tracksDeepLinks = true)

            assertEquals(listOf("$KEY by plugin"), events)
        }

        @Test
        fun `a Dart start with tracking off sends nothing`() {
            activityOpens()
            dartCreates(tracksDeepLinks = false)

            assertEquals(emptyList(), events)
        }

        @Test
        fun `when native code finishes its start during a Dart create, only Kotlin sends the deep link`() {
            nativeStarts()
            activityOpens()
            lookupsBeforeNativeStartEnds = 2
            dartCreates()

            assertEquals(listOf("$KEY by Kotlin"), events)
        }

        @Test
        fun `a key whose lookup throws does not stop the record for the other keys`() {
            val first = dartCreates(inActivity = false)
            dartCreates(writeKey = OTHER_KEY, inActivity = false)
            nativeReplacesOtherKeyWithCoreInstance()
            activityOpens()
            dartShutsDown(first)
            dartCreates()

            assertEquals(listOf("$KEY by Kotlin"), events)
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
