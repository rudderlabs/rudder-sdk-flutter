package com.rudderstack.sdk.flutter

import android.app.Activity
import android.app.Application
import android.util.Log
import java.util.concurrent.atomic.AtomicBoolean
import com.rudderstack.sdk.kotlin.android.Analytics
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.embedding.engine.plugins.FlutterPlugin
import io.flutter.embedding.engine.plugins.activity.ActivityAware
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding
import io.flutter.plugin.common.MethodCall
import io.flutter.plugin.common.MethodChannel
import io.flutter.plugin.common.MethodChannel.MethodCallHandler
import io.flutter.plugin.common.MethodChannel.Result

class RudderSdkFlutterPlugin : FlutterPlugin, ActivityAware, MethodCallHandler {
    private lateinit var channel: MethodChannel
    private lateinit var application: Application
    private var engine: FlutterEngine? = null
    private var activity: Activity? = null

    // A hot restart drops every Dart object of the engine, but keeps the engine and this plugin.
    private val restartListener = object : FlutterEngine.EngineLifecycleListener {
        override fun onPreEngineRestart() = instances.detachEngine(this@RudderSdkFlutterPlugin)
        override fun onEngineWillDestroy() = Unit
    }

    override fun onAttachedToEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        application = binding.applicationContext as Application
        if (deepLinkObserverAdded.compareAndSet(false, true)) application.registerActivityLifecycleCallbacks(DeepLinksTrackedByKotlin)
        channel = MethodChannel(binding.binaryMessenger, CHANNEL).also { it.setMethodCallHandler(this) }
        @Suppress("DEPRECATION")
        engine = binding.flutterEngine.also { it.addEngineLifecycleListener(restartListener) }
    }

    override fun onDetachedFromEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        channel.setMethodCallHandler(null)
        engine?.removeEngineLifecycleListener(restartListener)
        engine = null
        instances.detachEngine(this)
    }

    override fun onAttachedToActivity(binding: ActivityPluginBinding) {
        activity = binding.activity
    }

    override fun onDetachedFromActivityForConfigChanges() {
        activity = null
    }

    override fun onReattachedToActivityForConfigChanges(binding: ActivityPluginBinding) {
        activity = binding.activity
    }

    override fun onDetachedFromActivity() {
        activity = null
    }

    override fun onMethodCall(call: MethodCall, result: Result) {
        try {
            result.success(handle(call.method, call.arguments<Map<String, Any?>>().orEmpty()))
        } catch (@Suppress("TooGenericExceptionCaught") failure: Exception) {
            // A bad call must not crash the app. The Dart side logs the error.
            result.error(ERROR_CODE, failure.message ?: failure.toString(), null)
        }
    }

    private fun handle(method: String, arguments: Map<String, Any?>): Any? {
        val writeKey = arguments.string("writeKey")
        if (method == "create") {
            val migration = v3Migration(application)
            // A bad configuration must fail before the migration moves the user to its write key.
            val configuration = arguments.toConfiguration(application)
            val attached = instances.create(writeKey, attachment(arguments)) {
                migration.runBeforeFirstDartStart(writeKey)
                Analytics(configuration).addIntegrations(arguments.strings("integrations"))
            }.also { migration.closeFallback() }
            if (attached || configuration.trackDeepLinks) recordLaunchDeepLink(writeKey, send = !attached)
            return attached
        }
        if (method == "shutdown") {
            instances.detach(writeKey, attachment(arguments))
            return null
        }
        val analytics = instances.find(writeKey) ?: throw IllegalStateException("No SDK instance runs for this write key")
        when (method) {
            "send" -> analytics.send(arguments.map("event"))
            "flush" -> analytics.flush()
            "reset" -> analytics.reset(arguments.map("entries").toResetOptions())
            "startSession" -> analytics.startSession(arguments.optionalLong("sessionId"))
            "endSession" -> analytics.endSession()
            "setConsent" -> analytics.setConsent(arguments.toConsentOptions())
            "anonymousId" -> return analytics.anonymousId
            "userId" -> return analytics.userId
            "traits" -> return analytics.traits?.toFlutterValue()
            "sessionId" -> return analytics.sessionId
            else -> throw IllegalArgumentException("Unknown method $method")
        }
        return null
    }

    /** Sends the deep link of the current activity, which the Kotlin SDK misses when the activity is older than the instance. */
    private fun recordLaunchDeepLink(writeKey: String, send: Boolean) {
        // A failed deep link event must not fail the start of the instance.
        runCatching {
            val activity = activity ?: return
            val intent = activity.intent?.takeIf { it.data != null } ?: return
            val analytics = instances.find(writeKey) ?: return
            // An instance that Dart attaches to tracked this deep link itself, if it tracks deep links, so a later start must not send it.
            if (!send) return sentDeepLinks.recordTrackedByKotlin(intent, mapOf(writeKey to analytics.tracksDeepLinks))
            val properties = activity.deepLinkProperties(intent.data ?: return)
            sentDeepLinks.record(intent, writeKey) { analytics.track(DEEP_LINK_OPENED, properties) }
        }.onFailure { Log.w(TAG, "Could not track the deep link that opened the app: $it") }
    }

    private fun attachment(arguments: Map<String, Any?>) = Attachment(this, arguments.string("attachmentId"))

    private companion object {
        const val CHANNEL = "com.rudderstack.sdk.flutter/analytics"
        const val ERROR_CODE = "rudder_error"
        const val TAG = "Rudder-Flutter"

        val deepLinkObserverAdded = AtomicBoolean(false)
    }
}

private fun Analytics.send(event: Map<String, Any?>) {
    val options = event.map("options").toRudderOption()
    when (val type = event.string("type")) {
        "track" -> track(event.string("name"), event.json("properties"), options)
        "screen" -> screen(event.string("name"), event.optionalString("category").orEmpty(), event.json("properties"), options)
        "group" -> group(event.string("groupId"), event.json("traits"), options)
        // Without a user ID, keep the current user. An empty ID would reset the identity.
        "identify" -> identify(event.optionalString("userId") ?: userId.orEmpty(), event.json("traits"), options)
        "alias" -> alias(event.string("userId"), event.optionalString("previousId").orEmpty(), options)
        else -> throw IllegalArgumentException("Unknown event type $type")
    }
}
