# RudderStack Flutter SDK

The RudderStack Flutter SDK sends events from your Flutter app to RudderStack.
Version 4 wraps the RudderStack Kotlin SDK on Android, the RudderStack Swift SDK on iOS, and the RudderStack JavaScript SDK v3 on web.

## Requirements

- Flutter 3.44 or later, Dart 3.12 or later
- Android API 24 or later, Java 17
- iOS 15 or later, with Swift Package Manager turned on

## Install

Version 4 is a beta. Ask for the beta version, because `flutter pub add` without a version picks the latest 3.x version:

```bash
flutter pub add rudder_sdk_flutter:^4.0.0-beta.0
```

## Use

Create one `Analytics` instance for each write key:

```dart
import 'package:rudder_sdk_flutter/rudder_sdk_flutter.dart';

final analytics = Analytics(Configuration(
  writeKey: '<write key>',
  dataPlaneUrl: '<data plane URL>',
));

analytics.track('Order Completed', properties: {'revenue': 30.5});
analytics.identify(userId: 'user-1', traits: {'plan': 'gold'});
final anonymousId = await analytics.anonymousId;
```

In `main()`, call `WidgetsFlutterBinding.ensureInitialized()` before you create `Analytics`.
Without it, the instance cannot reach the native SDK, and it shuts down.

Each call goes into one queue for its instance, and reaches the native SDK in call order.
A getter answers after the calls made before it.

## Start the SDK in native code

Start the SDK in native code when you need one of these:

- Events from an Android process that starts without a screen, for example for a push message or a scheduled job. Android runs no Flutter engine then, so Dart cannot create the instance.
- A custom plugin, or an integration that uses your own vendor instance (lite mode). Only native code can add them.

Create the instance with the Kotlin or Swift SDK before the Flutter engine starts.
Then create a Dart `Analytics` with the same write key. It finds the running instance and sends its events through it.

Android, in `Application.onCreate()`:

```kotlin
class MyApplication : Application() {
    lateinit var analytics: Analytics

    override fun onCreate() {
        super.onCreate()
        analytics = Analytics(Configuration(application = this, writeKey = "<write key>", dataPlaneUrl = "<data plane URL>"))
        analytics.add(MyPlugin())
    }
}
```

Register the class in `android/app/src/main/AndroidManifest.xml`: set `android:name=".MyApplication"` on the `<application>` element.
The Flutter template sets `${applicationName}` there, so Android does not call your `onCreate()` until you change it.
When the app already has an `Application` class, add the code to its `onCreate()` instead.

iOS, in the app delegate:

```swift
var analytics: Analytics?

override func application(_ application: UIApplication, didFinishLaunchingWithOptions launchOptions: [UIApplication.LaunchOptionsKey: Any]?) -> Bool {
    analytics = Analytics(configuration: Configuration(writeKey: "<write key>", dataPlaneUrl: "<data plane URL>"))
    analytics?.add(plugin: MyPlugin())
    return super.application(application, didFinishLaunchingWithOptions: launchOptions)
}
```

Dart:

```dart
final analytics = Analytics(Configuration(writeKey: '<write key>', dataPlaneUrl: '<data plane URL>'));
```

These rules apply:

- The Dart `Analytics` ignores its own `Configuration`, except `logLevel`. Native code sets every other setting, also the integrations. Add an integration package in native code, as its README shows.
- The Dart `logLevel` controls only the log lines of the Dart layer. With `LogLevel.warn` or lower, Dart logs a warning when it uses the running instance. The default `LogLevel.none` hides this warning. The native log level does not change it.
- The Dart events go through the plugins and integrations that native code adds.
- `shutdown()` in Dart does not stop the native instance. Only native code stops it.
- On Android, create an `Analytics` of the Android SDK (`com.rudderstack.sdk.kotlin.android`). With an `Analytics` of the core SDK, the Dart `Analytics` cannot start.
- On iOS, keep the instance in a property, as in the example. The SDK finds a running instance only while the app keeps it.
- Create the native instance before Dart creates one. When Dart already runs an instance for the write key, the SDK refuses the native one and logs an error.

## Web

On web, the SDK calls the RudderStack JavaScript SDK v3 that the page loads.

1. Add the [JavaScript SDK loading snippet](https://www.rudderstack.com/docs/sources/event-streams/sdks/rudderstack-javascript-sdk/load-js-sdk/) to `web/index.html`.
2. Remove the `rudderanalytics.load(...)` line from the snippet. The SDK calls `load()` with your `Configuration`.
   When the snippet still loads the same write key, the SDK ignores your `Configuration`. Another write key makes the `Analytics` constructor throw a `StateError`.

The app code is the same on every platform. These rules apply on web:

- The JavaScript SDK runs one write key per page. A second write key makes the `Analytics` constructor throw a `StateError`, also after `shutdown()`.
- `screen()` sends a `page` event.
- `alias()` does not change the user ID. The `userId` getter and the later events keep the old ID, but on Android and iOS they use the new one. To use the new ID on web, call `identify()` with it.
- `flush()` and `shutdown()` do nothing. They log one line at the info level.
- A getter waits until the JavaScript SDK has loaded, so it answers after the earlier calls. When the SDK has not loaded after 10 seconds, the getter logs a warning and answers without the wait. Later getters do not wait.
- The shared session settings apply on web. The default session timeout is 5 minutes, and the JavaScript SDK default is 30 minutes.
- The default `logLevel` is `LogLevel.none`, which also turns off the JavaScript SDK logs, its errors included.
- The JavaScript SDK loads the device-mode destinations of the source by itself. The integration packages are for Android and iOS.
- The SDK ignores the mobile-only settings: lifecycle events, deep links, device ID, gzip, flush policies, and background events in sessions.
- `Configuration(web: WebConfiguration(loadOptions: {...}))` adds JavaScript SDK load options, for example `setCookieDomain` or `storage` ([load options](https://www.rudderstack.com/docs/sources/event-streams/sdks/rudderstack-javascript-sdk/load-js-sdk/#loading-options)). A key here replaces the value from the shared settings.

## Upgrade from 3.x

4.0 is a new major version. The package name stays `rudder_sdk_flutter`, but the setup and the API change. 4.0 uses the RudderStack Kotlin SDK on Android, the Swift SDK on iOS, and the JavaScript SDK v3 on web.

### Requirements

| | 3.x | 4.0 |
|---|---|---|
| Flutter | 3.0 or later | 3.44 or later |
| Dart | 3.0 or later | 3.12 or later |
| Android | API 16 or later, Java 8 | API 24 or later, Java 17 |
| iOS | 15 or later, CocoaPods or Swift Package Manager | 15 or later, Swift Package Manager only |

### Dependencies

1. In `pubspec.yaml`, ask for the beta:

   ```yaml
   dependencies:
     rudder_sdk_flutter: ^4.0.0-beta.0
   ```

2. Remove `rudder_sdk_flutter_platform_interface`, `rudder_plugin_android`, `rudder_plugin_ios`, `rudder_plugin_web` and `rudder_plugin_db_encryption`. 4.0 does not use them.
3. Move each device-mode integration to its 4.0 version:

   | Package | 4.0 version | Class |
   |---|---|---|
   | `rudder_integration_adjust_flutter` | `^4.0.0-beta.0` | `AdjustIntegration` |
   | `rudder_integration_appsflyer_flutter` | `^3.0.0-beta.0` | `AppsFlyerIntegration` |
   | `rudder_integration_braze_flutter` | `^3.0.0-beta.0` | `BrazeIntegration` |
   | `rudder_integration_firebase_flutter` | `^5.0.0-beta.0` | `FirebaseIntegration` |
   | `rudder_integration_clevertap_flutter` (new) | `^1.0.0-beta.0` | `CleverTapIntegration` |
   | `rudder_integration_facebook_flutter` (new) | `^1.0.0-beta.0` | `FacebookIntegration` |
   | `rudder_integration_sprig_flutter` (new) | `^1.0.0-beta.0` | `SprigIntegration` |

   4.0 has no Amplitude, AppCenter, Kochava or Leanplum package. Apps that need them stay on 3.x.

4. Replace the 3.x imports of the SDK with `import 'package:rudder_sdk_flutter/rudder_sdk_flutter.dart';`. Each integration has its own import, for example `import 'package:rudder_integration_firebase_flutter/rudder_integration_firebase_flutter.dart';`.

### Setup

3.x had one shared `RudderController`. In 4.0, the app creates one `Analytics` instance for each write key:

```dart
import 'package:flutter/widgets.dart';
import 'package:rudder_integration_firebase_flutter/rudder_integration_firebase_flutter.dart';
import 'package:rudder_sdk_flutter/rudder_sdk_flutter.dart';

late final Analytics analytics;

void main() {
  WidgetsFlutterBinding.ensureInitialized();
  analytics = Analytics(Configuration(
    writeKey: '<write key>',
    dataPlaneUrl: '<data plane URL>',
    integrations: const [FirebaseIntegration()],
  ));
  runApp(const MyApp());
}
```

- Call `WidgetsFlutterBinding.ensureInitialized()` before you create `Analytics`.
- `dataPlaneUrl` is required.
- On Android and iOS, the app can create more than one instance, one for each write key. A second instance for a write key that is in use throws a `StateError`. On web, a page can use one write key only.

### Calls

Each call returns a `Future`. Properties and traits are plain maps, not builder objects:

```dart
await analytics.track('Order Completed', properties: {'revenue': 30.5});
await analytics.identify(userId: 'user-1', traits: {'plan': 'gold'});
```

`reset()` changes: in 3.x, it keeps the anonymous ID. In 4.0, it also clears the anonymous ID. To keep the 3.x behavior:

```dart
await analytics.reset(const ResetOptions(entries: ResetEntries(anonymousId: false)));
```

### Your users' data

When a user updates the app, 4.0 moves the anonymous ID, the user ID and the traits from 3.x on the first start. A user who opted out in 3.x starts 4.0 as a new install, because the opt-out does not carry over.

The 3.x user moves to one write key:

- the write key that 3.x saved, if 3.x saved one;
- else, the first write key that Dart starts.

If 3.x did not save a write key, and the update adds a second write key, start the 3.x write key first. If the new write key starts first, it gets the 3.x user ID and traits.

After the user moves, the SDK deletes the 3.x event database on Android and iOS. Events that 3.x did not send yet, for example on a device that was offline, are lost.

4.0 does not have stored-event encryption, automatic screen events, `optOut`, `putDeviceToken`, `putAdvertisingId` or `putAnonymousId`.

## Contact us

To report a problem, open an issue in [this repository](https://github.com/rudderlabs/rudder-sdk-flutter/issues),
or ask in the [RudderStack Slack community](https://resources.rudderstack.com/join-rudderstack-slack).
