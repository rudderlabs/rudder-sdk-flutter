import 'package:flutter/foundation.dart';
import 'package:flutter/services.dart';
import 'package:flutter_test/flutter_test.dart';
import 'package:rudder_sdk_flutter/rudder_sdk_flutter.dart';

void main() {
  TestWidgetsFlutterBinding.ensureInitialized();
  final messenger =
      TestDefaultBinaryMessengerBinding.instance.defaultBinaryMessenger;
  const channel = 'com.rudderstack.sdk.flutter/analytics';
  const codec = StandardMethodCodec();
  final calls = <List<Object?>>[];
  final replies = <String, Object?>{};
  final logs = <String>[];

  setUp(() {
    calls.clear();
    replies.clear();
    logs.clear();
    final originalDebugPrint = debugPrint;
    debugPrint = (message, {wrapWidth}) => logs.add(message!);
    addTearDown(() => debugPrint = originalDebugPrint);

    // Keep the default platform and decode exactly what a native plugin receives.
    messenger.setMockMessageHandler(channel, (message) async {
      final call = codec.decodeMethodCall(message!);
      calls.add([call.method, call.arguments]);
      final reply = replies[call.method];
      if (reply is PlatformException) {
        return codec.encodeErrorEnvelope(
          code: reply.code,
          message: reply.message,
          details: reply.details,
        );
      }
      return codec.encodeSuccessEnvelope(reply);
    });
    addTearDown(() => messenger.setMockMessageHandler(channel, null));
  });

  Analytics start() {
    final analytics = Analytics(
      Configuration(
        writeKey: 'key-1',
        dataPlaneUrl: 'https://dp.eu.example',
        controlPlaneUrl: 'https://cp.eu.example',
        trackApplicationLifecycleEvents: false,
        collectDeviceId: false,
        gzipEnabled: false,
        logLevel: LogLevel.error,
        flushPolicies: const [
          CountFlushPolicy(flushAt: 5),
          StartupFlushPolicy(),
        ],
        sessionConfiguration: const SessionConfiguration(
          automaticSessionTracking: false,
          sessionTimeoutInMillis: 60000,
        ),
        consentManagement: const ConsentManagementConfiguration(
          enabled: true,
          allowedConsentIds: ['analytics'],
          deniedConsentIds: ['ads'],
        ),
        web: const WebConfiguration(
          loadOptions: {'setCookieDomain': 'example.com'},
        ),
      ),
    );
    addTearDown(analytics.shutdown);
    return analytics;
  }

  test(
    'the native channel receives the complete lifecycle in call order',
    () async {
      final analytics = start();
      analytics.identify(userId: 'u-1', traits: {'plan': 'pro'});
      final item = {'sku': 's-1', 'count': 2};
      analytics.track(
        'Order Completed',
        properties: {
          'items': [item],
          'total': 19.95,
        },
        options: const RudderOption(
          integrations: {'Amplitude': false},
          customContext: {
            'campaign': {'name': 'spring'},
          },
          externalIds: [ExternalId(type: 'crm', id: 'c-1')],
        ),
      );
      item['count'] = 3;
      analytics.screen(
        'Receipt',
        category: 'Checkout',
        properties: {'order': 42},
      );
      analytics.group('g-1', traits: {'size': 5});
      analytics.alias('u-2', previousId: 'u-1');
      analytics.flush();
      analytics.reset(
        const ResetOptions(
          entries: ResetEntries(anonymousId: false, session: false),
        ),
      );
      await analytics.shutdown();

      final attachmentId = (calls.first[1] as Map)['attachmentId'];
      expect(attachmentId, allOf(isA<String>(), isNotEmpty));
      expect(calls, [
        [
          'create',
          {
            'writeKey': 'key-1',
            'attachmentId': attachmentId,
            'dataPlaneUrl': 'https://dp.eu.example',
            'controlPlaneUrl': 'https://cp.eu.example',
            'trackApplicationLifecycleEvents': false,
            'trackDeepLinks': true,
            'collectDeviceId': false,
            'gzipEnabled': false,
            'logLevel': 'error',
            'flushPolicies': [
              {'type': 'count', 'flushAt': 5},
              {'type': 'startup'},
            ],
            'sessionConfiguration': {
              'automaticSessionTracking': false,
              'sessionTimeoutInMillis': 60000,
              'includeBackgroundEventsInSession': false,
            },
            'consentManagement': {
              'enabled': true,
              'allowedConsentIds': ['analytics'],
              'deniedConsentIds': ['ads'],
            },
            'integrations': [],
          },
        ],
        _send('identify', {
          'userId': 'u-1',
          'traits': {'plan': 'pro'},
        }),
        _send('track', {
          'name': 'Order Completed',
          'properties': {
            'items': [
              {'sku': 's-1', 'count': 2},
            ],
            'total': 19.95,
          },
          'options': {
            'integrations': {'Amplitude': false},
            'customContext': {
              'campaign': {'name': 'spring'},
            },
            'externalIds': [
              {'type': 'crm', 'id': 'c-1'},
            ],
          },
        }),
        _send('screen', {
          'name': 'Receipt',
          'category': 'Checkout',
          'properties': {'order': 42},
        }),
        _send('group', {
          'groupId': 'g-1',
          'traits': {'size': 5},
        }),
        _send('alias', {'userId': 'u-2', 'previousId': 'u-1'}),
        [
          'flush',
          {'writeKey': 'key-1'},
        ],
        [
          'reset',
          {
            'writeKey': 'key-1',
            'entries': {
              'anonymousId': false,
              'userId': true,
              'traits': true,
              'session': false,
            },
          },
        ],
        [
          'shutdown',
          {'writeKey': 'key-1', 'attachmentId': attachmentId},
        ],
      ]);
      expect(logs, isEmpty);
    },
  );

  test('session, consent and identity calls use the same write key', () async {
    const sessionId = 1735689600123;
    const traits = {
      'addresses': [
        {'city': 'Pune'},
      ],
    };
    replies.addAll({
      'sessionId': sessionId,
      'anonymousId': 'anon-1',
      'userId': 'u-1',
      'traits': traits,
    });
    final analytics = start();
    analytics.startSession(sessionId: sessionId);
    expect(await analytics.sessionId, sessionId);
    analytics.setConsent(
      const ConsentManagementOptions(deniedConsentIds: ['ads', 'analytics']),
    );
    expect(await analytics.anonymousId, 'anon-1');
    expect(await analytics.userId, 'u-1');
    final result = await analytics.traits;
    expect(result, traits);
    expect((result!['addresses'] as List).single, isA<Map<String, Object?>>());
    await analytics.endSession();
    replies['sessionId'] = null;
    expect(await analytics.sessionId, isNull);

    const key = {'writeKey': 'key-1'};
    expect(calls.skip(1), [
      [
        'startSession',
        {...key, 'sessionId': sessionId},
      ],
      ['sessionId', key],
      [
        'setConsent',
        {
          ...key,
          'allowedConsentIds': [],
          'deniedConsentIds': ['ads', 'analytics'],
        },
      ],
      ['anonymousId', key],
      ['userId', key],
      ['traits', key],
      ['endSession', key],
      ['sessionId', key],
    ]);
    expect(logs, isEmpty);
  });

  test(
    'native errors are logged and a malformed getter returns null without stopping the queue',
    () async {
      replies['send'] = PlatformException(
        code: 'send_failed',
        message: 'Queue full',
      );
      replies['sessionId'] = 'invalid';
      replies['userId'] = 'u-1';
      final analytics = start();

      await analytics.track('Order Completed');
      expect(await analytics.sessionId, isNull);
      expect(await analytics.userId, 'u-1');

      expect(logs, [
        contains(
          'Failed to send track: PlatformException(send_failed, Queue full',
        ),
        contains('Failed to read sessionId'),
      ]);
      expect(calls.map((call) => call.first), [
        'create',
        'send',
        'sessionId',
        'userId',
      ]);
    },
  );

  test(
    'failed creation skips queued events and releases the write key',
    () async {
      replies['create'] = PlatformException(code: 'start_failed');
      final analytics = start();
      await analytics.track('Skipped');
      expect(analytics.isShutdown, isTrue);
      expect(
        logs.single,
        contains('The SDK could not start: PlatformException(start_failed'),
      );

      replies['create'] = false;
      await start().flush();
      expect(calls.map((call) => call.first), ['create', 'create', 'flush']);
    },
  );
}

List<Object?> _send(String type, Map<String, Object?> fields) => [
  'send',
  {
    'writeKey': 'key-1',
    'event': {
      'type': type,
      'name': null,
      'category': null,
      'userId': null,
      'groupId': null,
      'previousId': null,
      'properties': {},
      'traits': {},
      'options': {'integrations': {}, 'customContext': {}, 'externalIds': []},
      ...fields,
    },
  },
];
