## 5.0.0-beta.0

> Note: This release has breaking changes.

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: move to the latest kotlin and swift sdk and integration versions ([#406](https://github.com/rudderlabs/rudder-sdk-flutter/issues/406)). ([456019d5](https://github.com/rudderlabs/rudder-sdk-flutter/commit/456019d5bdeaf5c0e6deef68bec1f79be3bbbf46))
 - **FIX**: raise ios deployment target to 15.0 for xcode 26 compatibility ([#369](https://github.com/rudderlabs/rudder-sdk-flutter/issues/369)). ([a80a8375](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a80a837515000beea7de80936db0eafaf8965134))
 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))
 - **FIX**: made Appcenter, Appsflyer, Firebase iOS Modules as static_frameworks. ([ee0fb3e3](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee0fb3e367528c732ffc01f339984ec15ae92a5e))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FEAT**: add swift package manager support to the firebase plugin ([#384](https://github.com/rudderlabs/rudder-sdk-flutter/issues/384)). ([dcad30cd](https://github.com/rudderlabs/rudder-sdk-flutter/commit/dcad30cde39c07ad1f803a16bb7d9faf43f513d9))
 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))
 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))
 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))
 - **FEAT**: update firebase SDKs to the latest version ([#191](https://github.com/rudderlabs/rudder-sdk-flutter/issues/191)). ([6b21414d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/6b21414d6cc48035784fbade21a68efea9a7b2ca))
 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))
 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **DOCS**: sdk-3674 improve firebase package score ([#351](https://github.com/rudderlabs/rudder-sdk-flutter/issues/351)). ([e0f6bffb](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e0f6bffbcbb4ef144096fd5ed5091dbf32fe19c6))
 - **BREAKING** **FEAT**: rebuild Adjust, AppsFlyer, Braze and Firebase on the native integrations ([#398](https://github.com/rudderlabs/rudder-sdk-flutter/issues/398)). ([8bc1c5b6](https://github.com/rudderlabs/rudder-sdk-flutter/commit/8bc1c5b65d68c3c63fdb638a9e05e8b16e2fcc3b))
 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))
 - **BREAKING** **CHANGE**: upgraded to Rudder-Firebase SDK 3.0.0 ([#68](https://github.com/rudderlabs/rudder-sdk-flutter/issues/68)). ([70a3c607](https://github.com/rudderlabs/rudder-sdk-flutter/commit/70a3c6074f40b8dd442353f4b27d7f07a21acd19))

## 4.5.0

 - **FEAT**: add swift package manager support to the firebase plugin ([#384](https://github.com/rudderlabs/rudder-sdk-flutter/issues/384)). ([dcad30cd](https://github.com/rudderlabs/rudder-sdk-flutter/commit/dcad30cde39c07ad1f803a16bb7d9faf43f513d9))

## 4.4.7

 - **FIX**: raise ios deployment target to 15.0 for xcode 26 compatibility ([#369](https://github.com/rudderlabs/rudder-sdk-flutter/issues/369)). ([a80a8375](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a80a837515000beea7de80936db0eafaf8965134))

## 4.4.6

 - **DOCS**: sdk-3674 improve firebase package score ([#351](https://github.com/rudderlabs/rudder-sdk-flutter/issues/351)). ([e0f6bffb](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e0f6bffbcbb4ef144096fd5ed5091dbf32fe19c6))

## 4.4.5

 - Update a dependency to the latest release.

## 4.4.4

 - Update a dependency to the latest release.

## 4.4.3

 - Update a dependency to the latest release.

## 4.4.2

 - Update a dependency to the latest release.

## 4.4.1

 - Update a dependency to the latest release.

## 4.4.0

 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))

## 4.3.0

 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))

## 4.2.0

 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))

## 4.1.0

 - **FEAT**: update firebase SDKs to the latest version ([#191](https://github.com/rudderlabs/rudder-sdk-flutter/issues/191)). ([6b21414d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/6b21414d6cc48035784fbade21a68efea9a7b2ca))

## 4.0.0

> Note: This release has breaking changes.

 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))

## 3.0.0

> Note: This release has breaking changes.

 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

## 2.3.0

 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))

## 2.2.2

 - Update a dependency to the latest release.

## 2.2.1

 - Update a dependency to the latest release.

## 2.2.0

 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))

## 2.1.4

 - Update a dependency to the latest release.

## 2.1.3

 - Update a dependency to the latest release.

## 2.1.2

 - **FIX**: made Appcenter, Appsflyer, Firebase iOS Modules as static_frameworks. ([ee0fb3e3](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee0fb3e367528c732ffc01f339984ec15ae92a5e))

## 2.1.1

 - Update a dependency to the latest release.

## 2.1.0

 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))

## 2.0.6

 - Update a dependency to the latest release.

## 2.0.5

 - Update a dependency to the latest release.

## 2.0.4

 - Update a dependency to the latest release.

## 2.0.3

 - Update a dependency to the latest release.

## 2.0.2

 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))

## 2.0.1

 - Update a dependency to the latest release.

## 0.0.1-dev.1

* TODO: Describe initial release.

### 0.0.1-dev.2

* Updated Android SDK dependency

### 1.0.0

* Stable release of Flutter Firebase Device Mode

### 1.0.1

* Fixed the issues in the podspec file of the iOS Module