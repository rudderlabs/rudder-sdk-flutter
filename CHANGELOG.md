# Change Log

All notable changes to this project will be documented in this file.
See [Conventional Commits](https://conventionalcommits.org) for commit guidelines.

## 2026-12-09

### Changes

---

Packages with breaking changes:

 - [`rudder_integration_adjust_flutter` - `v4.0.0-beta.0`](#rudder_integration_adjust_flutter---v400-beta0)
 - [`rudder_integration_appsflyer_flutter` - `v3.0.0-beta.0`](#rudder_integration_appsflyer_flutter---v300-beta0)
 - [`rudder_integration_braze_flutter` - `v3.0.0-beta.0`](#rudder_integration_braze_flutter---v300-beta0)
 - [`rudder_integration_clevertap_flutter` - `v1.0.0-beta.0`](#rudder_integration_clevertap_flutter---v100-beta0)
 - [`rudder_integration_facebook_flutter` - `v1.0.0-beta.0`](#rudder_integration_facebook_flutter---v100-beta0)
 - [`rudder_integration_firebase_flutter` - `v5.0.0-beta.0`](#rudder_integration_firebase_flutter---v500-beta0)
 - [`rudder_integration_sprig_flutter` - `v1.0.0-beta.0`](#rudder_integration_sprig_flutter---v100-beta0)
 - [`rudder_sdk_flutter` - `v4.0.0-beta.0`](#rudder_sdk_flutter---v400-beta0)
 - [`rudder_sdk_flutter_example` - `v2.0.0-beta.0`](#rudder_sdk_flutter_example---v200-beta0)
 - [`rudder_sdk_flutter_monorepo` - `v7.0.0-beta.0`](#rudder_sdk_flutter_monorepo---v700-beta0)

Packages with other changes:

 - There are no other changes in this release.

---

#### `rudder_integration_adjust_flutter` - `v4.0.0-beta.0`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: move to the latest kotlin and swift sdk and integration versions ([#406](https://github.com/rudderlabs/rudder-sdk-flutter/issues/406)). ([456019d5](https://github.com/rudderlabs/rudder-sdk-flutter/commit/456019d5bdeaf5c0e6deef68bec1f79be3bbbf46))
 - **FIX**: raise ios deployment target to 15.0 for xcode 26 compatibility ([#369](https://github.com/rudderlabs/rudder-sdk-flutter/issues/369)). ([a80a8375](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a80a837515000beea7de80936db0eafaf8965134))
 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))
 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))
 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))
 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))
 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **DOCS**: sdk-3672 improve adjust package score ([#350](https://github.com/rudderlabs/rudder-sdk-flutter/issues/350)). ([e7dcf8f7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e7dcf8f7a90535d28ded6d271494604109406d39))
 - **BREAKING** **FEAT**: rebuild Adjust, AppsFlyer, Braze and Firebase on the native integrations ([#398](https://github.com/rudderlabs/rudder-sdk-flutter/issues/398)). ([8bc1c5b6](https://github.com/rudderlabs/rudder-sdk-flutter/commit/8bc1c5b65d68c3c63fdb638a9e05e8b16e2fcc3b))
 - **BREAKING** **FEAT**: add swift package manager support to the adjust plugin ([#386](https://github.com/rudderlabs/rudder-sdk-flutter/issues/386)). ([1a4a3c1f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/1a4a3c1f4731ab307d4a011b47219028e3072b87))
 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_integration_appsflyer_flutter` - `v3.0.0-beta.0`

 - **FIX**: move to the latest kotlin and swift sdk and integration versions ([#406](https://github.com/rudderlabs/rudder-sdk-flutter/issues/406)). ([456019d5](https://github.com/rudderlabs/rudder-sdk-flutter/commit/456019d5bdeaf5c0e6deef68bec1f79be3bbbf46))
 - **FIX**: raise ios deployment target to 15.0 for xcode 26 compatibility ([#369](https://github.com/rudderlabs/rudder-sdk-flutter/issues/369)). ([a80a8375](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a80a837515000beea7de80936db0eafaf8965134))
 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))
 - **FIX**: made Appcenter, Appsflyer, Firebase iOS Modules as static_frameworks. ([ee0fb3e3](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee0fb3e367528c732ffc01f339984ec15ae92a5e))
 - **FEAT**: add swift package manager support to the appsflyer plugin ([#383](https://github.com/rudderlabs/rudder-sdk-flutter/issues/383)). ([15964cf8](https://github.com/rudderlabs/rudder-sdk-flutter/commit/15964cf866f4f8bc232aef44661888895ce917e5))
 - **FEAT**(appsflyer): bump the minimum appslfyer integration version to 2.4.0 ([#291](https://github.com/rudderlabs/rudder-sdk-flutter/issues/291)). ([2171785f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/2171785fd29b56bc94c690f2f088d46d26706124))
 - **FEAT**: update AppsFlyer integration version for iOS to 2.8 and minimum platform to 13.0 ([#271](https://github.com/rudderlabs/rudder-sdk-flutter/issues/271)). ([15bcd31a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/15bcd31a17bb54b1c5974f4014b6b025ca58e3fe))
 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))
 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))
 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))
 - **FEAT**(rudder_integration_appsflyer_flutter): added initial changes for the development of appsflyer device mod. ([559fbdad](https://github.com/rudderlabs/rudder-sdk-flutter/commit/559fbdadd07386113b0125dcb488b86512013ac0))
 - **DOCS**: sdk-3669 improve appsflyer package score. ([a2c9ef7d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a2c9ef7d72612cf31b19ddca193c559f1dede4a9))
 - **DOCS**(rudder_integration_appsflyer_flutter): fixed minor issues in readme. ([db02d351](https://github.com/rudderlabs/rudder-sdk-flutter/commit/db02d3519a9e434cabfc7cf62e2efde18038c923))
 - **DOCS**(rudder_integration_appsflyer_flutter): updated readme file to include platform specific steps to be taken. ([df06325c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/df06325ceff03226e915c8761ca8c694165ae535))
 - **BREAKING** **FEAT**: rebuild Adjust, AppsFlyer, Braze and Firebase on the native integrations ([#398](https://github.com/rudderlabs/rudder-sdk-flutter/issues/398)). ([8bc1c5b6](https://github.com/rudderlabs/rudder-sdk-flutter/commit/8bc1c5b65d68c3c63fdb638a9e05e8b16e2fcc3b))
 - **BREAKING** **FEAT**(appsflyer): bump the minimum ios version to the latest version ([#276](https://github.com/rudderlabs/rudder-sdk-flutter/issues/276)). ([fb766065](https://github.com/rudderlabs/rudder-sdk-flutter/commit/fb766065c59b56a9cfaa904817a6616d5f3c2412))

#### `rudder_integration_braze_flutter` - `v3.0.0-beta.0`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: move to the latest kotlin and swift sdk and integration versions ([#406](https://github.com/rudderlabs/rudder-sdk-flutter/issues/406)). ([456019d5](https://github.com/rudderlabs/rudder-sdk-flutter/commit/456019d5bdeaf5c0e6deef68bec1f79be3bbbf46))
 - **FIX**: raise ios deployment target to 15.0 for xcode 26 compatibility ([#369](https://github.com/rudderlabs/rudder-sdk-flutter/issues/369)). ([a80a8375](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a80a837515000beea7de80936db0eafaf8965134))
 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))
 - **FIX**: made Braze Device Mode iOS module as a static_framework. ([011d0cb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/011d0cb78cf6492d277b2676dd38f9a3404ba11c))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FEAT**: add swift package manager support to the braze plugin ([#382](https://github.com/rudderlabs/rudder-sdk-flutter/issues/382)). ([fb9fbcd7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/fb9fbcd708bd15d1864536e5b472d839af81ef27))
 - **FEAT**(braze): bump braze android and ios integration minimum version to the latest ([#312](https://github.com/rudderlabs/rudder-sdk-flutter/issues/312)). ([0b0dff34](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0b0dff34af561648fef814d7ac4a7c51294e4a18))
 - **FEAT**(braze): upgrade Rudder-Braze minimum version to 13.3.0 ([#284](https://github.com/rudderlabs/rudder-sdk-flutter/issues/284)). ([15010bfa](https://github.com/rudderlabs/rudder-sdk-flutter/commit/15010bfa6fe3862379c8b8d2e6567b67c7c9f5da))
 - **FEAT**(braze): bump braze android and ios sdk minimum version to the latest ([#281](https://github.com/rudderlabs/rudder-sdk-flutter/issues/281)). ([ce4868f4](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ce4868f4ab0107993c2c79a36605cb00dde2640b))
 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))
 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))
 - **FEAT**: update braze integration to the latest version ([#206](https://github.com/rudderlabs/rudder-sdk-flutter/issues/206)). ([a5619dde](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a5619dde1f70511d7f521c1c14e740440fb0e06b))
 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))
 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))
 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **BREAKING** **FEAT**: rebuild Adjust, AppsFlyer, Braze and Firebase on the native integrations ([#398](https://github.com/rudderlabs/rudder-sdk-flutter/issues/398)). ([8bc1c5b6](https://github.com/rudderlabs/rudder-sdk-flutter/commit/8bc1c5b65d68c3c63fdb638a9e05e8b16e2fcc3b))
 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_integration_clevertap_flutter` - `v1.0.0-beta.0`

 - **FIX**: move to the latest kotlin and swift sdk and integration versions ([#406](https://github.com/rudderlabs/rudder-sdk-flutter/issues/406)). ([456019d5](https://github.com/rudderlabs/rudder-sdk-flutter/commit/456019d5bdeaf5c0e6deef68bec1f79be3bbbf46))
 - **BREAKING** **FEAT**: add the CleverTap, Facebook and Sprig integration packages ([#399](https://github.com/rudderlabs/rudder-sdk-flutter/issues/399)). ([47acf468](https://github.com/rudderlabs/rudder-sdk-flutter/commit/47acf46831bbb0c52fe433b7c370d5e5750887ec))

#### `rudder_integration_facebook_flutter` - `v1.0.0-beta.0`

 - **FIX**: move to the latest kotlin and swift sdk and integration versions ([#406](https://github.com/rudderlabs/rudder-sdk-flutter/issues/406)). ([456019d5](https://github.com/rudderlabs/rudder-sdk-flutter/commit/456019d5bdeaf5c0e6deef68bec1f79be3bbbf46))
 - **BREAKING** **FEAT**: add the CleverTap, Facebook and Sprig integration packages ([#399](https://github.com/rudderlabs/rudder-sdk-flutter/issues/399)). ([47acf468](https://github.com/rudderlabs/rudder-sdk-flutter/commit/47acf46831bbb0c52fe433b7c370d5e5750887ec))

#### `rudder_integration_firebase_flutter` - `v5.0.0-beta.0`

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

#### `rudder_integration_sprig_flutter` - `v1.0.0-beta.0`

 - **FIX**: move to the latest kotlin and swift sdk and integration versions ([#406](https://github.com/rudderlabs/rudder-sdk-flutter/issues/406)). ([456019d5](https://github.com/rudderlabs/rudder-sdk-flutter/commit/456019d5bdeaf5c0e6deef68bec1f79be3bbbf46))
 - **BREAKING** **FEAT**: add the CleverTap, Facebook and Sprig integration packages ([#399](https://github.com/rudderlabs/rudder-sdk-flutter/issues/399)). ([47acf468](https://github.com/rudderlabs/rudder-sdk-flutter/commit/47acf46831bbb0c52fe433b7c370d5e5750887ec))

#### `rudder_sdk_flutter` - `v4.0.0-beta.0`

 - **FIX**: move to the latest kotlin and swift sdk and integration versions ([#406](https://github.com/rudderlabs/rudder-sdk-flutter/issues/406)). ([456019d5](https://github.com/rudderlabs/rudder-sdk-flutter/commit/456019d5bdeaf5c0e6deef68bec1f79be3bbbf46))
 - **DOCS**: add the 3.x upgrade steps and the beta install to the readme ([#417](https://github.com/rudderlabs/rudder-sdk-flutter/issues/417)). ([dd2c15ae](https://github.com/rudderlabs/rudder-sdk-flutter/commit/dd2c15ae72698d1e1f5c0ad3d69f9e5369942e5a))
 - **DOCS**: explain how to start the sdk in native code ([#403](https://github.com/rudderlabs/rudder-sdk-flutter/issues/403)). ([0067f0e1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0067f0e14808dcd9ac6add7375c44f8ab30a9c8d))
 - **BREAKING** **FEAT**: add device-mode integrations by name from Configuration ([#397](https://github.com/rudderlabs/rudder-sdk-flutter/issues/397)). ([838cf16e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/838cf16eebca0247e87d7a4f8d6ae4ab649eaffa))
 - **BREAKING** **FEAT**: move the 3.x user to the swift sdk store on ios ([#396](https://github.com/rudderlabs/rudder-sdk-flutter/issues/396)). ([f966eeb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f966eeb7a8ac95fb9bb1403e65f9d22165162bc4))
 - **BREAKING** **FEAT**: move the 3.x user to the kotlin sdk store on android ([#395](https://github.com/rudderlabs/rudder-sdk-flutter/issues/395)). ([0f557005](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0f55700534f4fccd39c83f536cce7e3c134fe57c))
 - **BREAKING** **FEAT**: mark every event with the flutter wrapper library at startup ([#388](https://github.com/rudderlabs/rudder-sdk-flutter/issues/388)). ([7752bf57](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7752bf57a4c48d53908b361e55c291cb355ef1e7))
 - **BREAKING** **FEAT**: share a running native instance by its write key ([#380](https://github.com/rudderlabs/rudder-sdk-flutter/issues/380)). ([1f223433](https://github.com/rudderlabs/rudder-sdk-flutter/commit/1f2234332b9e7c4f5df558927f4ab27418f08bd0))
 - **BREAKING** **FEAT**: add the web engine on the JavaScript SDK v3 ([#381](https://github.com/rudderlabs/rudder-sdk-flutter/issues/381)). ([288ecfef](https://github.com/rudderlabs/rudder-sdk-flutter/commit/288ecfef857ce0bf5d1f898ceb7792330449895e))
 - **BREAKING** **FEAT**: add the android and ios bridges with a shared instance list ([#378](https://github.com/rudderlabs/rudder-sdk-flutter/issues/378)). ([9381fe66](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9381fe66210e25ce25b960041f45adccfb63dee4))
 - **BREAKING** **FEAT**: ship the flutter sdk 4.0 as one plugin package ([#377](https://github.com/rudderlabs/rudder-sdk-flutter/issues/377)). ([a1cf5248](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a1cf5248872beaddc0e3252981bffe20d54a414a))

#### `rudder_sdk_flutter_example` - `v2.0.0-beta.0`

 - **BREAKING** **FEAT**: add device-mode integrations by name from Configuration ([#397](https://github.com/rudderlabs/rudder-sdk-flutter/issues/397)). ([838cf16e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/838cf16eebca0247e87d7a4f8d6ae4ab649eaffa))
 - **BREAKING** **FEAT**: move the 3.x user to the swift sdk store on ios ([#396](https://github.com/rudderlabs/rudder-sdk-flutter/issues/396)). ([f966eeb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f966eeb7a8ac95fb9bb1403e65f9d22165162bc4))
 - **BREAKING** **FEAT**: mark every event with the flutter wrapper library at startup ([#388](https://github.com/rudderlabs/rudder-sdk-flutter/issues/388)). ([7752bf57](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7752bf57a4c48d53908b361e55c291cb355ef1e7))
 - **BREAKING** **FEAT**: share a running native instance by its write key ([#380](https://github.com/rudderlabs/rudder-sdk-flutter/issues/380)). ([1f223433](https://github.com/rudderlabs/rudder-sdk-flutter/commit/1f2234332b9e7c4f5df558927f4ab27418f08bd0))
 - **BREAKING** **FEAT**: add the android and ios bridges with a shared instance list ([#378](https://github.com/rudderlabs/rudder-sdk-flutter/issues/378)). ([9381fe66](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9381fe66210e25ce25b960041f45adccfb63dee4))
 - **BREAKING** **FEAT**: ship the flutter sdk 4.0 as one plugin package ([#377](https://github.com/rudderlabs/rudder-sdk-flutter/issues/377)). ([a1cf5248](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a1cf5248872beaddc0e3252981bffe20d54a414a))

#### `rudder_sdk_flutter_monorepo` - `v7.0.0-beta.0`

 - **FIX**: move to the latest kotlin and swift sdk and integration versions ([#406](https://github.com/rudderlabs/rudder-sdk-flutter/issues/406)). ([456019d5](https://github.com/rudderlabs/rudder-sdk-flutter/commit/456019d5bdeaf5c0e6deef68bec1f79be3bbbf46))
 - **FIX**: upgrade vulnerable android dependencies in the flutter plugins ([#405](https://github.com/rudderlabs/rudder-sdk-flutter/issues/405)). ([0fd8e776](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0fd8e7766d70cc9d58a9a024beef0328faec4c67))
 - **DOCS**: add the 3.x upgrade steps and the beta install to the readme ([#417](https://github.com/rudderlabs/rudder-sdk-flutter/issues/417)). ([dd2c15ae](https://github.com/rudderlabs/rudder-sdk-flutter/commit/dd2c15ae72698d1e1f5c0ad3d69f9e5369942e5a))
 - **DOCS**: explain how to start the sdk in native code ([#403](https://github.com/rudderlabs/rudder-sdk-flutter/issues/403)). ([0067f0e1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0067f0e14808dcd9ac6add7375c44f8ab30a9c8d))
 - **DOCS**: start appsflyer on ios each time the app becomes active ([#402](https://github.com/rudderlabs/rudder-sdk-flutter/issues/402)). ([776ae6e3](https://github.com/rudderlabs/rudder-sdk-flutter/commit/776ae6e3c8e3d000d7f65d4693539c3457b889a6))
 - **BREAKING** **FEAT**: add the CleverTap, Facebook and Sprig integration packages ([#399](https://github.com/rudderlabs/rudder-sdk-flutter/issues/399)). ([47acf468](https://github.com/rudderlabs/rudder-sdk-flutter/commit/47acf46831bbb0c52fe433b7c370d5e5750887ec))
 - **BREAKING** **FEAT**: rebuild Adjust, AppsFlyer, Braze and Firebase on the native integrations ([#398](https://github.com/rudderlabs/rudder-sdk-flutter/issues/398)). ([8bc1c5b6](https://github.com/rudderlabs/rudder-sdk-flutter/commit/8bc1c5b65d68c3c63fdb638a9e05e8b16e2fcc3b))
 - **BREAKING** **FEAT**: add device-mode integrations by name from Configuration ([#397](https://github.com/rudderlabs/rudder-sdk-flutter/issues/397)). ([838cf16e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/838cf16eebca0247e87d7a4f8d6ae4ab649eaffa))
 - **BREAKING** **FEAT**: move the 3.x user to the swift sdk store on ios ([#396](https://github.com/rudderlabs/rudder-sdk-flutter/issues/396)). ([f966eeb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f966eeb7a8ac95fb9bb1403e65f9d22165162bc4))
 - **BREAKING** **FEAT**: move the 3.x user to the kotlin sdk store on android ([#395](https://github.com/rudderlabs/rudder-sdk-flutter/issues/395)). ([0f557005](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0f55700534f4fccd39c83f536cce7e3c134fe57c))
 - **BREAKING** **FEAT**: mark every event with the flutter wrapper library at startup ([#388](https://github.com/rudderlabs/rudder-sdk-flutter/issues/388)). ([7752bf57](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7752bf57a4c48d53908b361e55c291cb355ef1e7))
 - **BREAKING** **FEAT**: share a running native instance by its write key ([#380](https://github.com/rudderlabs/rudder-sdk-flutter/issues/380)). ([1f223433](https://github.com/rudderlabs/rudder-sdk-flutter/commit/1f2234332b9e7c4f5df558927f4ab27418f08bd0))
 - **BREAKING** **FEAT**: add the web engine on the JavaScript SDK v3 ([#381](https://github.com/rudderlabs/rudder-sdk-flutter/issues/381)). ([288ecfef](https://github.com/rudderlabs/rudder-sdk-flutter/commit/288ecfef857ce0bf5d1f898ceb7792330449895e))
 - **BREAKING** **FEAT**: add the android and ios bridges with a shared instance list ([#378](https://github.com/rudderlabs/rudder-sdk-flutter/issues/378)). ([9381fe66](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9381fe66210e25ce25b960041f45adccfb63dee4))
 - **BREAKING** **FEAT**: ship the flutter sdk 4.0 as one plugin package ([#377](https://github.com/rudderlabs/rudder-sdk-flutter/issues/377)). ([a1cf5248](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a1cf5248872beaddc0e3252981bffe20d54a414a))
 - **BREAKING** **CI**: run the build, test and app checks on pull requests to feat/flutter-v4 ([#400](https://github.com/rudderlabs/rudder-sdk-flutter/issues/400)). ([fdd02a9c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/fdd02a9cef80ead4d893182c7deab500bb5f9dfd))

## 7.0.0-beta.0

> Note: This release has breaking changes.

 - **FIX**: move to the latest kotlin and swift sdk and integration versions ([#406](https://github.com/rudderlabs/rudder-sdk-flutter/issues/406)). ([456019d5](https://github.com/rudderlabs/rudder-sdk-flutter/commit/456019d5bdeaf5c0e6deef68bec1f79be3bbbf46))
 - **FIX**: upgrade vulnerable android dependencies in the flutter plugins ([#405](https://github.com/rudderlabs/rudder-sdk-flutter/issues/405)). ([0fd8e776](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0fd8e7766d70cc9d58a9a024beef0328faec4c67))
 - **DOCS**: add the 3.x upgrade steps and the beta install to the readme ([#417](https://github.com/rudderlabs/rudder-sdk-flutter/issues/417)). ([dd2c15ae](https://github.com/rudderlabs/rudder-sdk-flutter/commit/dd2c15ae72698d1e1f5c0ad3d69f9e5369942e5a))
 - **DOCS**: explain how to start the sdk in native code ([#403](https://github.com/rudderlabs/rudder-sdk-flutter/issues/403)). ([0067f0e1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0067f0e14808dcd9ac6add7375c44f8ab30a9c8d))
 - **DOCS**: start appsflyer on ios each time the app becomes active ([#402](https://github.com/rudderlabs/rudder-sdk-flutter/issues/402)). ([776ae6e3](https://github.com/rudderlabs/rudder-sdk-flutter/commit/776ae6e3c8e3d000d7f65d4693539c3457b889a6))
 - **BREAKING** **FEAT**: add the CleverTap, Facebook and Sprig integration packages ([#399](https://github.com/rudderlabs/rudder-sdk-flutter/issues/399)). ([47acf468](https://github.com/rudderlabs/rudder-sdk-flutter/commit/47acf46831bbb0c52fe433b7c370d5e5750887ec))
 - **BREAKING** **FEAT**: rebuild Adjust, AppsFlyer, Braze and Firebase on the native integrations ([#398](https://github.com/rudderlabs/rudder-sdk-flutter/issues/398)). ([8bc1c5b6](https://github.com/rudderlabs/rudder-sdk-flutter/commit/8bc1c5b65d68c3c63fdb638a9e05e8b16e2fcc3b))
 - **BREAKING** **FEAT**: add device-mode integrations by name from Configuration ([#397](https://github.com/rudderlabs/rudder-sdk-flutter/issues/397)). ([838cf16e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/838cf16eebca0247e87d7a4f8d6ae4ab649eaffa))
 - **BREAKING** **FEAT**: move the 3.x user to the swift sdk store on ios ([#396](https://github.com/rudderlabs/rudder-sdk-flutter/issues/396)). ([f966eeb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f966eeb7a8ac95fb9bb1403e65f9d22165162bc4))
 - **BREAKING** **FEAT**: move the 3.x user to the kotlin sdk store on android ([#395](https://github.com/rudderlabs/rudder-sdk-flutter/issues/395)). ([0f557005](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0f55700534f4fccd39c83f536cce7e3c134fe57c))
 - **BREAKING** **FEAT**: mark every event with the flutter wrapper library at startup ([#388](https://github.com/rudderlabs/rudder-sdk-flutter/issues/388)). ([7752bf57](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7752bf57a4c48d53908b361e55c291cb355ef1e7))
 - **BREAKING** **FEAT**: share a running native instance by its write key ([#380](https://github.com/rudderlabs/rudder-sdk-flutter/issues/380)). ([1f223433](https://github.com/rudderlabs/rudder-sdk-flutter/commit/1f2234332b9e7c4f5df558927f4ab27418f08bd0))
 - **BREAKING** **FEAT**: add the web engine on the JavaScript SDK v3 ([#381](https://github.com/rudderlabs/rudder-sdk-flutter/issues/381)). ([288ecfef](https://github.com/rudderlabs/rudder-sdk-flutter/commit/288ecfef857ce0bf5d1f898ceb7792330449895e))
 - **BREAKING** **FEAT**: add the android and ios bridges with a shared instance list ([#378](https://github.com/rudderlabs/rudder-sdk-flutter/issues/378)). ([9381fe66](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9381fe66210e25ce25b960041f45adccfb63dee4))
 - **BREAKING** **FEAT**: ship the flutter sdk 4.0 as one plugin package ([#377](https://github.com/rudderlabs/rudder-sdk-flutter/issues/377)). ([a1cf5248](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a1cf5248872beaddc0e3252981bffe20d54a414a))
 - **BREAKING** **CI**: run the build, test and app checks on pull requests to feat/flutter-v4 ([#400](https://github.com/rudderlabs/rudder-sdk-flutter/issues/400)). ([fdd02a9c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/fdd02a9cef80ead4d893182c7deab500bb5f9dfd))


## 2026-11-23

### Changes

---

Packages with breaking changes:

 - [`rudder_integration_adjust_flutter` - `v3.0.0`](#rudder_integration_adjust_flutter---v300)
 - [`rudder_integration_amplitude_flutter` - `v3.0.0`](#rudder_integration_amplitude_flutter---v300)
 - [`rudder_sdk_flutter_monorepo` - `v6.0.0`](#rudder_sdk_flutter_monorepo---v600)

Packages with other changes:

 - [`rudder_integration_appsflyer_flutter` - `v2.2.0`](#rudder_integration_appsflyer_flutter---v220)
 - [`rudder_integration_braze_flutter` - `v2.8.0`](#rudder_integration_braze_flutter---v280)
 - [`rudder_integration_firebase_flutter` - `v4.5.0`](#rudder_integration_firebase_flutter---v450)
 - [`rudder_plugin_db_encryption` - `v1.5.8`](#rudder_plugin_db_encryption---v158)
 - [`rudder_sdk_flutter` - `v3.4.2`](#rudder_sdk_flutter---v342)
 - [`rudder_integration_kochava_flutter` - `v2.3.8`](#rudder_integration_kochava_flutter---v238)
 - [`rudder_integration_leanplum_flutter` - `v2.3.8`](#rudder_integration_leanplum_flutter---v238)
 - [`rudder_integration_appcenter_flutter` - `v2.3.8`](#rudder_integration_appcenter_flutter---v238)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_integration_kochava_flutter` - `v2.3.8`
 - `rudder_integration_leanplum_flutter` - `v2.3.8`
 - `rudder_integration_appcenter_flutter` - `v2.3.8`

---

#### `rudder_integration_adjust_flutter` - `v3.0.0`

 - **BREAKING** **FEAT**: add swift package manager support to the adjust plugin ([#386](https://github.com/rudderlabs/rudder-sdk-flutter/issues/386)). ([1a4a3c1f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/1a4a3c1f4731ab307d4a011b47219028e3072b87))

#### `rudder_integration_amplitude_flutter` - `v3.0.0`

 - **BREAKING** **FEAT**: add swift package manager support to the amplitude plugin ([#385](https://github.com/rudderlabs/rudder-sdk-flutter/issues/385)). ([ee473d87](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee473d8730ccddeb6efb00c52a5fa772129df9c7))

#### `rudder_sdk_flutter_monorepo` - `v6.0.0`

 - **FEAT**: add swift package manager support to the firebase plugin ([#384](https://github.com/rudderlabs/rudder-sdk-flutter/issues/384)). ([dcad30cd](https://github.com/rudderlabs/rudder-sdk-flutter/commit/dcad30cde39c07ad1f803a16bb7d9faf43f513d9))
 - **FEAT**: add swift package manager support to the appsflyer plugin ([#383](https://github.com/rudderlabs/rudder-sdk-flutter/issues/383)). ([15964cf8](https://github.com/rudderlabs/rudder-sdk-flutter/commit/15964cf866f4f8bc232aef44661888895ce917e5))
 - **FEAT**: add swift package manager support to the braze plugin ([#382](https://github.com/rudderlabs/rudder-sdk-flutter/issues/382)). ([fb9fbcd7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/fb9fbcd708bd15d1864536e5b472d839af81ef27))
 - **DOCS**: document swift package manager on ios ([#389](https://github.com/rudderlabs/rudder-sdk-flutter/issues/389)). ([621d34d1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/621d34d1298a19c365a70af4d3fa4349dcc3452a))
 - **BREAKING** **FEAT**: add swift package manager support to the adjust plugin ([#386](https://github.com/rudderlabs/rudder-sdk-flutter/issues/386)). ([1a4a3c1f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/1a4a3c1f4731ab307d4a011b47219028e3072b87))
 - **BREAKING** **FEAT**: add swift package manager support to the amplitude plugin ([#385](https://github.com/rudderlabs/rudder-sdk-flutter/issues/385)). ([ee473d87](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee473d8730ccddeb6efb00c52a5fa772129df9c7))

#### `rudder_integration_appsflyer_flutter` - `v2.2.0`

 - **FEAT**: add swift package manager support to the appsflyer plugin ([#383](https://github.com/rudderlabs/rudder-sdk-flutter/issues/383)). ([15964cf8](https://github.com/rudderlabs/rudder-sdk-flutter/commit/15964cf866f4f8bc232aef44661888895ce917e5))

#### `rudder_integration_braze_flutter` - `v2.8.0`

 - **FEAT**: add swift package manager support to the braze plugin ([#382](https://github.com/rudderlabs/rudder-sdk-flutter/issues/382)). ([fb9fbcd7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/fb9fbcd708bd15d1864536e5b472d839af81ef27))

#### `rudder_integration_firebase_flutter` - `v4.5.0`

 - **FEAT**: add swift package manager support to the firebase plugin ([#384](https://github.com/rudderlabs/rudder-sdk-flutter/issues/384)). ([dcad30cd](https://github.com/rudderlabs/rudder-sdk-flutter/commit/dcad30cde39c07ad1f803a16bb7d9faf43f513d9))

#### `rudder_plugin_db_encryption` - `v1.5.8`

 - **DOCS**: document swift package manager on ios ([#389](https://github.com/rudderlabs/rudder-sdk-flutter/issues/389)). ([621d34d1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/621d34d1298a19c365a70af4d3fa4349dcc3452a))

#### `rudder_sdk_flutter` - `v3.4.2`

 - **DOCS**: document swift package manager on ios ([#389](https://github.com/rudderlabs/rudder-sdk-flutter/issues/389)). ([621d34d1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/621d34d1298a19c365a70af4d3fa4349dcc3452a))

## 6.0.0

> Note: This release has breaking changes.

 - **FEAT**: add swift package manager support to the firebase plugin ([#384](https://github.com/rudderlabs/rudder-sdk-flutter/issues/384)). ([dcad30cd](https://github.com/rudderlabs/rudder-sdk-flutter/commit/dcad30cde39c07ad1f803a16bb7d9faf43f513d9))
 - **FEAT**: add swift package manager support to the appsflyer plugin ([#383](https://github.com/rudderlabs/rudder-sdk-flutter/issues/383)). ([15964cf8](https://github.com/rudderlabs/rudder-sdk-flutter/commit/15964cf866f4f8bc232aef44661888895ce917e5))
 - **FEAT**: add swift package manager support to the braze plugin ([#382](https://github.com/rudderlabs/rudder-sdk-flutter/issues/382)). ([fb9fbcd7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/fb9fbcd708bd15d1864536e5b472d839af81ef27))
 - **DOCS**: document swift package manager on ios ([#389](https://github.com/rudderlabs/rudder-sdk-flutter/issues/389)). ([621d34d1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/621d34d1298a19c365a70af4d3fa4349dcc3452a))
 - **BREAKING** **FEAT**: add swift package manager support to the adjust plugin ([#386](https://github.com/rudderlabs/rudder-sdk-flutter/issues/386)). ([1a4a3c1f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/1a4a3c1f4731ab307d4a011b47219028e3072b87))
 - **BREAKING** **FEAT**: add swift package manager support to the amplitude plugin ([#385](https://github.com/rudderlabs/rudder-sdk-flutter/issues/385)). ([ee473d87](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee473d8730ccddeb6efb00c52a5fa772129df9c7))


## 2026-11-16

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_integration_adjust_flutter` - `v2.3.7`](#rudder_integration_adjust_flutter---v237)
 - [`rudder_integration_amplitude_flutter` - `v2.3.7`](#rudder_integration_amplitude_flutter---v237)
 - [`rudder_integration_appcenter_flutter` - `v2.3.7`](#rudder_integration_appcenter_flutter---v237)
 - [`rudder_integration_appsflyer_flutter` - `v2.1.8`](#rudder_integration_appsflyer_flutter---v218)
 - [`rudder_integration_braze_flutter` - `v2.7.4`](#rudder_integration_braze_flutter---v274)
 - [`rudder_integration_firebase_flutter` - `v4.4.7`](#rudder_integration_firebase_flutter---v447)
 - [`rudder_integration_kochava_flutter` - `v2.3.7`](#rudder_integration_kochava_flutter---v237)
 - [`rudder_integration_leanplum_flutter` - `v2.3.7`](#rudder_integration_leanplum_flutter---v237)
 - [`rudder_plugin_android` - `v3.3.1`](#rudder_plugin_android---v331)
 - [`rudder_plugin_db_encryption` - `v1.5.7`](#rudder_plugin_db_encryption---v157)
 - [`rudder_plugin_ios` - `v3.3.1`](#rudder_plugin_ios---v331)
 - [`rudder_sdk_flutter_monorepo` - `v5.5.1`](#rudder_sdk_flutter_monorepo---v551)
 - [`rudder_sdk_flutter` - `v3.4.1`](#rudder_sdk_flutter---v341)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_sdk_flutter` - `v3.4.1`

---

#### `rudder_integration_adjust_flutter` - `v2.3.7`

 - **FIX**: raise ios deployment target to 15.0 for xcode 26 compatibility ([#369](https://github.com/rudderlabs/rudder-sdk-flutter/issues/369)). ([a80a8375](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a80a837515000beea7de80936db0eafaf8965134))

#### `rudder_integration_amplitude_flutter` - `v2.3.7`

 - **FIX**: raise ios deployment target to 15.0 for xcode 26 compatibility ([#369](https://github.com/rudderlabs/rudder-sdk-flutter/issues/369)). ([a80a8375](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a80a837515000beea7de80936db0eafaf8965134))

#### `rudder_integration_appcenter_flutter` - `v2.3.7`

 - **FIX**: raise ios deployment target to 15.0 for xcode 26 compatibility ([#369](https://github.com/rudderlabs/rudder-sdk-flutter/issues/369)). ([a80a8375](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a80a837515000beea7de80936db0eafaf8965134))

#### `rudder_integration_appsflyer_flutter` - `v2.1.8`

 - **FIX**: raise ios deployment target to 15.0 for xcode 26 compatibility ([#369](https://github.com/rudderlabs/rudder-sdk-flutter/issues/369)). ([a80a8375](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a80a837515000beea7de80936db0eafaf8965134))

#### `rudder_integration_braze_flutter` - `v2.7.4`

 - **FIX**: raise ios deployment target to 15.0 for xcode 26 compatibility ([#369](https://github.com/rudderlabs/rudder-sdk-flutter/issues/369)). ([a80a8375](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a80a837515000beea7de80936db0eafaf8965134))

#### `rudder_integration_firebase_flutter` - `v4.4.7`

 - **FIX**: raise ios deployment target to 15.0 for xcode 26 compatibility ([#369](https://github.com/rudderlabs/rudder-sdk-flutter/issues/369)). ([a80a8375](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a80a837515000beea7de80936db0eafaf8965134))

#### `rudder_integration_kochava_flutter` - `v2.3.7`

 - **FIX**: raise ios deployment target to 15.0 for xcode 26 compatibility ([#369](https://github.com/rudderlabs/rudder-sdk-flutter/issues/369)). ([a80a8375](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a80a837515000beea7de80936db0eafaf8965134))
 - **FIX**: correct the kochava core dependency range separator. ([fa90f7d2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/fa90f7d22bd53818fba8a6d9b2d8b42720a430de))

#### `rudder_integration_leanplum_flutter` - `v2.3.7`

 - **FIX**: raise ios deployment target to 15.0 for xcode 26 compatibility ([#369](https://github.com/rudderlabs/rudder-sdk-flutter/issues/369)). ([a80a8375](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a80a837515000beea7de80936db0eafaf8965134))

#### `rudder_plugin_android` - `v3.3.1`

 - **FIX**: guard kotlin plugin apply for agp 9 built-in kotlin ([#368](https://github.com/rudderlabs/rudder-sdk-flutter/issues/368)). ([4c25cc28](https://github.com/rudderlabs/rudder-sdk-flutter/commit/4c25cc2866543a226c9f6335757a9f33174da106))

#### `rudder_plugin_db_encryption` - `v1.5.7`

 - **FIX**: raise ios deployment target to 15.0 for xcode 26 compatibility ([#369](https://github.com/rudderlabs/rudder-sdk-flutter/issues/369)). ([a80a8375](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a80a837515000beea7de80936db0eafaf8965134))

#### `rudder_plugin_ios` - `v3.3.1`

 - **FIX**: raise ios deployment target to 15.0 for xcode 26 compatibility ([#369](https://github.com/rudderlabs/rudder-sdk-flutter/issues/369)). ([a80a8375](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a80a837515000beea7de80936db0eafaf8965134))

#### `rudder_sdk_flutter_monorepo` - `v5.5.1`

 - **FIX**: raise ios deployment target to 15.0 for xcode 26 compatibility ([#369](https://github.com/rudderlabs/rudder-sdk-flutter/issues/369)). ([a80a8375](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a80a837515000beea7de80936db0eafaf8965134))
 - **FIX**: sdk-5570 reject incomplete flutter dependency inventories. ([8424df5a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/8424df5a15087f9d2428687965fbaf1e2f74bfcd))
 - **FIX**: correct the kochava core dependency range separator. ([fa90f7d2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/fa90f7d22bd53818fba8a6d9b2d8b42720a430de))
 - **FIX**: guard kotlin plugin apply for agp 9 built-in kotlin ([#368](https://github.com/rudderlabs/rudder-sdk-flutter/issues/368)). ([4c25cc28](https://github.com/rudderlabs/rudder-sdk-flutter/commit/4c25cc2866543a226c9f6335757a9f33174da106))
 - **DOCS**: sdk-5570 record action approval and merge requirements. ([117ac00f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/117ac00f0f281596344e2dc6a9e89f58569d477a))

## 5.5.1

 - **FIX**: raise ios deployment target to 15.0 for xcode 26 compatibility ([#369](https://github.com/rudderlabs/rudder-sdk-flutter/issues/369)). ([a80a8375](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a80a837515000beea7de80936db0eafaf8965134))
 - **FIX**: sdk-5570 reject incomplete flutter dependency inventories. ([8424df5a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/8424df5a15087f9d2428687965fbaf1e2f74bfcd))
 - **FIX**: correct the kochava core dependency range separator. ([fa90f7d2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/fa90f7d22bd53818fba8a6d9b2d8b42720a430de))
 - **FIX**: guard kotlin plugin apply for agp 9 built-in kotlin ([#368](https://github.com/rudderlabs/rudder-sdk-flutter/issues/368)). ([4c25cc28](https://github.com/rudderlabs/rudder-sdk-flutter/commit/4c25cc2866543a226c9f6335757a9f33174da106))
 - **DOCS**: sdk-5570 record action approval and merge requirements. ([117ac00f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/117ac00f0f281596344e2dc6a9e89f58569d477a))


## 2026-09-10

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_integration_adjust_flutter` - `v2.3.6`](#rudder_integration_adjust_flutter---v236)
 - [`rudder_integration_amplitude_flutter` - `v2.3.6`](#rudder_integration_amplitude_flutter---v236)
 - [`rudder_integration_appcenter_flutter` - `v2.3.6`](#rudder_integration_appcenter_flutter---v236)
 - [`rudder_integration_firebase_flutter` - `v4.4.6`](#rudder_integration_firebase_flutter---v446)
 - [`rudder_integration_kochava_flutter` - `v2.3.6`](#rudder_integration_kochava_flutter---v236)
 - [`rudder_integration_leanplum_flutter` - `v2.3.6`](#rudder_integration_leanplum_flutter---v236)
 - [`rudder_plugin_android` - `v3.3.0`](#rudder_plugin_android---v330)
 - [`rudder_plugin_db_encryption` - `v1.5.6`](#rudder_plugin_db_encryption---v156)
 - [`rudder_plugin_ios` - `v3.3.0`](#rudder_plugin_ios---v330)
 - [`rudder_plugin_web` - `v3.3.0`](#rudder_plugin_web---v330)
 - [`rudder_sdk_flutter` - `v3.4.0`](#rudder_sdk_flutter---v340)
 - [`rudder_sdk_flutter_monorepo` - `v5.5.0`](#rudder_sdk_flutter_monorepo---v550)
 - [`rudder_sdk_flutter_platform_interface` - `v3.4.0`](#rudder_sdk_flutter_platform_interface---v340)
 - [`rudder_integration_braze_flutter` - `v2.7.3`](#rudder_integration_braze_flutter---v273)
 - [`rudder_integration_appsflyer_flutter` - `v2.1.7`](#rudder_integration_appsflyer_flutter---v217)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_integration_braze_flutter` - `v2.7.3`
 - `rudder_integration_appsflyer_flutter` - `v2.1.7`

---

#### `rudder_integration_adjust_flutter` - `v2.3.6`

 - **DOCS**: sdk-3672 improve adjust package score ([#350](https://github.com/rudderlabs/rudder-sdk-flutter/issues/350)). ([e7dcf8f7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e7dcf8f7a90535d28ded6d271494604109406d39))

#### `rudder_integration_amplitude_flutter` - `v2.3.6`

 - **DOCS**: sdk-3666 improve amplitude package score ([#349](https://github.com/rudderlabs/rudder-sdk-flutter/issues/349)). ([d753b0aa](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d753b0aa30adb341f5ff33941b1624b43e433a94))

#### `rudder_integration_appcenter_flutter` - `v2.3.6`

 - **DOCS**: sdk-3673 improve appcenter package score ([#352](https://github.com/rudderlabs/rudder-sdk-flutter/issues/352)). ([3cbb2037](https://github.com/rudderlabs/rudder-sdk-flutter/commit/3cbb20377b0fec59db68ab24734719c173f488fc))

#### `rudder_integration_firebase_flutter` - `v4.4.6`

 - **DOCS**: sdk-3674 improve firebase package score ([#351](https://github.com/rudderlabs/rudder-sdk-flutter/issues/351)). ([e0f6bffb](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e0f6bffbcbb4ef144096fd5ed5091dbf32fe19c6))

#### `rudder_integration_kochava_flutter` - `v2.3.6`

 - **DOCS**: sdk-3668 improve kochava package score ([#353](https://github.com/rudderlabs/rudder-sdk-flutter/issues/353)). ([0ac55107](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0ac55107089f6f2e75054066ef62352f2e11effe))

#### `rudder_integration_leanplum_flutter` - `v2.3.6`

 - **DOCS**: sdk-3670 improve leanplum package score ([#355](https://github.com/rudderlabs/rudder-sdk-flutter/issues/355)). ([744df4f6](https://github.com/rudderlabs/rudder-sdk-flutter/commit/744df4f6210b47a43498dd84816d7ee9f6ba0982))

#### `rudder_plugin_android` - `v3.3.0`

 - **FEAT**: add previous id support to alias ([#348](https://github.com/rudderlabs/rudder-sdk-flutter/issues/348)). ([b25d87f1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b25d87f1e9afbfcd9c8cb2236f420cedf605f81e))

#### `rudder_plugin_db_encryption` - `v1.5.6`

 - **FIX**: sdk-3675 add database encryption parameter types ([#354](https://github.com/rudderlabs/rudder-sdk-flutter/issues/354)). ([3b7c5929](https://github.com/rudderlabs/rudder-sdk-flutter/commit/3b7c5929c892b6dcca2a7c9bba670408c2f0a6e2))

#### `rudder_plugin_ios` - `v3.3.0`

 - **FEAT**: add previous id support to alias ([#348](https://github.com/rudderlabs/rudder-sdk-flutter/issues/348)). ([b25d87f1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b25d87f1e9afbfcd9c8cb2236f420cedf605f81e))

#### `rudder_plugin_web` - `v3.3.0`

 - **FEAT**: add previous id support to alias ([#348](https://github.com/rudderlabs/rudder-sdk-flutter/issues/348)). ([b25d87f1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b25d87f1e9afbfcd9c8cb2236f420cedf605f81e))

#### `rudder_sdk_flutter` - `v3.4.0`

 - **FEAT**: add previous id support to alias ([#348](https://github.com/rudderlabs/rudder-sdk-flutter/issues/348)). ([b25d87f1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b25d87f1e9afbfcd9c8cb2236f420cedf605f81e))

#### `rudder_sdk_flutter_monorepo` - `v5.5.0`

 - **FIX**: sdk-3675 add database encryption parameter types ([#354](https://github.com/rudderlabs/rudder-sdk-flutter/issues/354)). ([3b7c5929](https://github.com/rudderlabs/rudder-sdk-flutter/commit/3b7c5929c892b6dcca2a7c9bba670408c2f0a6e2))
 - **FIX**: sdk-5426 use sdk slack group for releases ([#343](https://github.com/rudderlabs/rudder-sdk-flutter/issues/343)). ([595a5039](https://github.com/rudderlabs/rudder-sdk-flutter/commit/595a5039f76499d44761000ad8854719393e1513))
 - **FIX**: sdk-5374 handle missing package tags ([#342](https://github.com/rudderlabs/rudder-sdk-flutter/issues/342)). ([39b4f599](https://github.com/rudderlabs/rudder-sdk-flutter/commit/39b4f599dc2325ca0d484559b5e97e894c5a97cb))
 - **FEAT**: add previous id support to alias ([#348](https://github.com/rudderlabs/rudder-sdk-flutter/issues/348)). ([b25d87f1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b25d87f1e9afbfcd9c8cb2236f420cedf605f81e))
 - **DOCS**: sdk-3666 improve amplitude package score ([#349](https://github.com/rudderlabs/rudder-sdk-flutter/issues/349)). ([d753b0aa](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d753b0aa30adb341f5ff33941b1624b43e433a94))
 - **DOCS**: sdk-3673 improve appcenter package score ([#352](https://github.com/rudderlabs/rudder-sdk-flutter/issues/352)). ([3cbb2037](https://github.com/rudderlabs/rudder-sdk-flutter/commit/3cbb20377b0fec59db68ab24734719c173f488fc))
 - **DOCS**: sdk-3670 improve leanplum package score ([#355](https://github.com/rudderlabs/rudder-sdk-flutter/issues/355)). ([744df4f6](https://github.com/rudderlabs/rudder-sdk-flutter/commit/744df4f6210b47a43498dd84816d7ee9f6ba0982))
 - **DOCS**: sdk-3672 improve adjust package score ([#350](https://github.com/rudderlabs/rudder-sdk-flutter/issues/350)). ([e7dcf8f7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e7dcf8f7a90535d28ded6d271494604109406d39))
 - **DOCS**: sdk-3668 improve kochava package score ([#353](https://github.com/rudderlabs/rudder-sdk-flutter/issues/353)). ([0ac55107](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0ac55107089f6f2e75054066ef62352f2e11effe))
 - **DOCS**: sdk-3674 improve firebase package score ([#351](https://github.com/rudderlabs/rudder-sdk-flutter/issues/351)). ([e0f6bffb](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e0f6bffbcbb4ef144096fd5ed5091dbf32fe19c6))
 - **DOCS**: sdk-5378 remove redundant slack guidance ([#345](https://github.com/rudderlabs/rudder-sdk-flutter/issues/345)). ([b95d7d1f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b95d7d1f5d82ab8802127753c24dd6e0accf058f))
 - **DOCS**: sdk-5378 capture flutter release validation ([#344](https://github.com/rudderlabs/rudder-sdk-flutter/issues/344)). ([bb14c119](https://github.com/rudderlabs/rudder-sdk-flutter/commit/bb14c1196d48eda3dd3f1c7668d7515a8a56f61b))

#### `rudder_sdk_flutter_platform_interface` - `v3.4.0`

 - **FEAT**: add previous id support to alias ([#348](https://github.com/rudderlabs/rudder-sdk-flutter/issues/348)). ([b25d87f1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b25d87f1e9afbfcd9c8cb2236f420cedf605f81e))

## 5.5.0

 - **FIX**: sdk-3675 add database encryption parameter types ([#354](https://github.com/rudderlabs/rudder-sdk-flutter/issues/354)). ([3b7c5929](https://github.com/rudderlabs/rudder-sdk-flutter/commit/3b7c5929c892b6dcca2a7c9bba670408c2f0a6e2))
 - **FIX**: sdk-5426 use sdk slack group for releases ([#343](https://github.com/rudderlabs/rudder-sdk-flutter/issues/343)). ([595a5039](https://github.com/rudderlabs/rudder-sdk-flutter/commit/595a5039f76499d44761000ad8854719393e1513))
 - **FIX**: sdk-5374 handle missing package tags ([#342](https://github.com/rudderlabs/rudder-sdk-flutter/issues/342)). ([39b4f599](https://github.com/rudderlabs/rudder-sdk-flutter/commit/39b4f599dc2325ca0d484559b5e97e894c5a97cb))
 - **FEAT**: add previous id support to alias ([#348](https://github.com/rudderlabs/rudder-sdk-flutter/issues/348)). ([b25d87f1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b25d87f1e9afbfcd9c8cb2236f420cedf605f81e))
 - **DOCS**: sdk-3666 improve amplitude package score ([#349](https://github.com/rudderlabs/rudder-sdk-flutter/issues/349)). ([d753b0aa](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d753b0aa30adb341f5ff33941b1624b43e433a94))
 - **DOCS**: sdk-3673 improve appcenter package score ([#352](https://github.com/rudderlabs/rudder-sdk-flutter/issues/352)). ([3cbb2037](https://github.com/rudderlabs/rudder-sdk-flutter/commit/3cbb20377b0fec59db68ab24734719c173f488fc))
 - **DOCS**: sdk-3670 improve leanplum package score ([#355](https://github.com/rudderlabs/rudder-sdk-flutter/issues/355)). ([744df4f6](https://github.com/rudderlabs/rudder-sdk-flutter/commit/744df4f6210b47a43498dd84816d7ee9f6ba0982))
 - **DOCS**: sdk-3672 improve adjust package score ([#350](https://github.com/rudderlabs/rudder-sdk-flutter/issues/350)). ([e7dcf8f7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e7dcf8f7a90535d28ded6d271494604109406d39))
 - **DOCS**: sdk-3668 improve kochava package score ([#353](https://github.com/rudderlabs/rudder-sdk-flutter/issues/353)). ([0ac55107](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0ac55107089f6f2e75054066ef62352f2e11effe))
 - **DOCS**: sdk-3674 improve firebase package score ([#351](https://github.com/rudderlabs/rudder-sdk-flutter/issues/351)). ([e0f6bffb](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e0f6bffbcbb4ef144096fd5ed5091dbf32fe19c6))
 - **DOCS**: sdk-5378 remove redundant slack guidance ([#345](https://github.com/rudderlabs/rudder-sdk-flutter/issues/345)). ([b95d7d1f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b95d7d1f5d82ab8802127753c24dd6e0accf058f))
 - **DOCS**: sdk-5378 capture flutter release validation ([#344](https://github.com/rudderlabs/rudder-sdk-flutter/issues/344)). ([bb14c119](https://github.com/rudderlabs/rudder-sdk-flutter/commit/bb14c1196d48eda3dd3f1c7668d7515a8a56f61b))


## 2026-09-03

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_integration_appsflyer_flutter` - `v2.1.6`](#rudder_integration_appsflyer_flutter---v216)
 - [`rudder_sdk_flutter_monorepo` - `v5.4.3`](#rudder_sdk_flutter_monorepo---v543)

---

#### `rudder_integration_appsflyer_flutter` - `v2.1.6`

 - **DOCS**: sdk-3669 improve appsflyer package score. ([a2c9ef7d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a2c9ef7d72612cf31b19ddca193c559f1dede4a9))

#### `rudder_sdk_flutter_monorepo` - `v5.4.3`

 - **FIX**: sdk-5377 verify publications through pub.dev. ([a2153b8d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a2153b8d2dbb6a44146e7b187b4cc7284ddbb29e))
 - **FIX**: sdk-5377 avoid persisting notification credentials. ([a0a7be86](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a0a7be8633226e3998fa22576e456d10e6071f3d))
 - **FIX**: sdk-5377 preserve early release failure alerts. ([1e700e59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/1e700e59307c092573d8fca758c72623c17b933b))
 - **FIX**: sdk-5376 pin publishing to the event commit. ([460b78b0](https://github.com/rudderlabs/rudder-sdk-flutter/commit/460b78b08e8ad183815da6b2e77553d7af032140))
 - **FIX**: sdk-5376 bind publishing to pub-dev environment. ([6a1d1532](https://github.com/rudderlabs/rudder-sdk-flutter/commit/6a1d1532092ad2282d0678bc44a8222975e602a2))
 - **FIX**: sdk-5376 exclude monorepo release tags. ([ec017b9a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ec017b9a7063966c8b08f0fbe248df22219b2a05))
 - **FIX**: sdk-5375 delay release write credentials. ([61524fa9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/61524fa92f830cf2abb7e021c7c9185051fa3cfd))
 - **FIX**: sdk-5375 validate release before creating tags. ([89083fe8](https://github.com/rudderlabs/rudder-sdk-flutter/commit/89083fe8e27be8a2a2932ed170b5b1581a74a9aa))
 - **DOCS**: sdk-3669 improve appsflyer package score. ([a2c9ef7d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a2c9ef7d72612cf31b19ddca193c559f1dede4a9))
 - **DOCS**: sdk-5378 align publication verification. ([dfca2720](https://github.com/rudderlabs/rudder-sdk-flutter/commit/dfca2720c1d15d1d3c2f1bb1452dbb1875f331e7))
 - **DOCS**: sdk-5378 remove unused release-please guidance. ([be72e6ce](https://github.com/rudderlabs/rudder-sdk-flutter/commit/be72e6ce83f44f16bbc2dc338f22114aa00f082b))
 - **DOCS**: sdk-5378 remove duplicate tag verification. ([c7470dd2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/c7470dd2346f8ddceec42a5c95fef7dbc7fbf6ca))
 - **DOCS**: sdk-5378 remove manual version preview. ([16a34813](https://github.com/rudderlabs/rudder-sdk-flutter/commit/16a34813a08eb4797d62e7e73a9b9757b91a3f9f))
 - **DOCS**: sdk-5378 clarify github app client id. ([8640bf14](https://github.com/rudderlabs/rudder-sdk-flutter/commit/8640bf1468b4a294ca50a13f9254c8fc3a75e91b))
 - **DOCS**: sdk-5378 match manifest dependency order. ([abd0fbdd](https://github.com/rudderlabs/rudder-sdk-flutter/commit/abd0fbdd306277717eab24966321a2c60588b6c3))
 - **DOCS**: sdk-5378 verify package tag provenance. ([893e12db](https://github.com/rudderlabs/rudder-sdk-flutter/commit/893e12dbedb82278d32223feecca45a3941c051c))
 - **DOCS**: sdk-5378 document the flutter release process. ([f3116494](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f311649429d04a63904128d91632085980102dd5))

## 5.4.3

 - **FIX**: sdk-5377 verify publications through pub.dev. ([a2153b8d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a2153b8d2dbb6a44146e7b187b4cc7284ddbb29e))
 - **FIX**: sdk-5377 avoid persisting notification credentials. ([a0a7be86](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a0a7be8633226e3998fa22576e456d10e6071f3d))
 - **FIX**: sdk-5377 preserve early release failure alerts. ([1e700e59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/1e700e59307c092573d8fca758c72623c17b933b))
 - **FIX**: sdk-5376 pin publishing to the event commit. ([460b78b0](https://github.com/rudderlabs/rudder-sdk-flutter/commit/460b78b08e8ad183815da6b2e77553d7af032140))
 - **FIX**: sdk-5376 bind publishing to pub-dev environment. ([6a1d1532](https://github.com/rudderlabs/rudder-sdk-flutter/commit/6a1d1532092ad2282d0678bc44a8222975e602a2))
 - **FIX**: sdk-5376 exclude monorepo release tags. ([ec017b9a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ec017b9a7063966c8b08f0fbe248df22219b2a05))
 - **FIX**: sdk-5375 delay release write credentials. ([61524fa9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/61524fa92f830cf2abb7e021c7c9185051fa3cfd))
 - **FIX**: sdk-5375 validate release before creating tags. ([89083fe8](https://github.com/rudderlabs/rudder-sdk-flutter/commit/89083fe8e27be8a2a2932ed170b5b1581a74a9aa))
 - **DOCS**: sdk-3669 improve appsflyer package score. ([a2c9ef7d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a2c9ef7d72612cf31b19ddca193c559f1dede4a9))
 - **DOCS**: sdk-5378 align publication verification. ([dfca2720](https://github.com/rudderlabs/rudder-sdk-flutter/commit/dfca2720c1d15d1d3c2f1bb1452dbb1875f331e7))
 - **DOCS**: sdk-5378 remove unused release-please guidance. ([be72e6ce](https://github.com/rudderlabs/rudder-sdk-flutter/commit/be72e6ce83f44f16bbc2dc338f22114aa00f082b))
 - **DOCS**: sdk-5378 remove duplicate tag verification. ([c7470dd2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/c7470dd2346f8ddceec42a5c95fef7dbc7fbf6ca))
 - **DOCS**: sdk-5378 remove manual version preview. ([16a34813](https://github.com/rudderlabs/rudder-sdk-flutter/commit/16a34813a08eb4797d62e7e73a9b9757b91a3f9f))
 - **DOCS**: sdk-5378 clarify github app client id. ([8640bf14](https://github.com/rudderlabs/rudder-sdk-flutter/commit/8640bf1468b4a294ca50a13f9254c8fc3a75e91b))
 - **DOCS**: sdk-5378 match manifest dependency order. ([abd0fbdd](https://github.com/rudderlabs/rudder-sdk-flutter/commit/abd0fbdd306277717eab24966321a2c60588b6c3))
 - **DOCS**: sdk-5378 verify package tag provenance. ([893e12db](https://github.com/rudderlabs/rudder-sdk-flutter/commit/893e12dbedb82278d32223feecca45a3941c051c))
 - **DOCS**: sdk-5378 document the flutter release process. ([f3116494](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f311649429d04a63904128d91632085980102dd5))


## 2026-09-01

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_plugin_android` - `v3.2.4`](#rudder_plugin_android---v324)
 - [`rudder_plugin_ios` - `v3.2.3`](#rudder_plugin_ios---v323)
 - [`rudder_sdk_flutter_monorepo` - `v5.4.2`](#rudder_sdk_flutter_monorepo---v542)
 - [`rudder_sdk_flutter` - `v3.3.5`](#rudder_sdk_flutter---v335)
 - [`rudder_plugin_db_encryption` - `v1.5.5`](#rudder_plugin_db_encryption---v155)
 - [`rudder_integration_leanplum_flutter` - `v2.3.5`](#rudder_integration_leanplum_flutter---v235)
 - [`rudder_integration_appcenter_flutter` - `v2.3.5`](#rudder_integration_appcenter_flutter---v235)
 - [`rudder_integration_braze_flutter` - `v2.7.2`](#rudder_integration_braze_flutter---v272)
 - [`rudder_integration_adjust_flutter` - `v2.3.5`](#rudder_integration_adjust_flutter---v235)
 - [`rudder_integration_appsflyer_flutter` - `v2.1.5`](#rudder_integration_appsflyer_flutter---v215)
 - [`rudder_integration_amplitude_flutter` - `v2.3.5`](#rudder_integration_amplitude_flutter---v235)
 - [`rudder_integration_firebase_flutter` - `v4.4.5`](#rudder_integration_firebase_flutter---v445)
 - [`rudder_integration_kochava_flutter` - `v2.3.5`](#rudder_integration_kochava_flutter---v235)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_sdk_flutter` - `v3.3.5`
 - `rudder_plugin_db_encryption` - `v1.5.5`
 - `rudder_integration_leanplum_flutter` - `v2.3.5`
 - `rudder_integration_appcenter_flutter` - `v2.3.5`
 - `rudder_integration_braze_flutter` - `v2.7.2`
 - `rudder_integration_adjust_flutter` - `v2.3.5`
 - `rudder_integration_appsflyer_flutter` - `v2.1.5`
 - `rudder_integration_amplitude_flutter` - `v2.3.5`
 - `rudder_integration_firebase_flutter` - `v4.4.5`
 - `rudder_integration_kochava_flutter` - `v2.3.5`

---

#### `rudder_plugin_android` - `v3.2.4`

 - **FIX**: dedupe integration factories across flutter engines ([#326](https://github.com/rudderlabs/rudder-sdk-flutter/issues/326)). ([c4605403](https://github.com/rudderlabs/rudder-sdk-flutter/commit/c4605403afc1aa26dbbbe9445fd57b301fa1ce79))

#### `rudder_plugin_ios` - `v3.2.3`

 - **FIX**: dedupe integration factories across flutter engines ([#326](https://github.com/rudderlabs/rudder-sdk-flutter/issues/326)). ([c4605403](https://github.com/rudderlabs/rudder-sdk-flutter/commit/c4605403afc1aa26dbbbe9445fd57b301fa1ce79))

#### `rudder_sdk_flutter_monorepo` - `v5.4.2`

 - **FIX**: dedupe integration factories across flutter engines ([#326](https://github.com/rudderlabs/rudder-sdk-flutter/issues/326)). ([c4605403](https://github.com/rudderlabs/rudder-sdk-flutter/commit/c4605403afc1aa26dbbbe9445fd57b301fa1ce79))

## 5.4.2

 - **FIX**: dedupe integration factories across flutter engines ([#326](https://github.com/rudderlabs/rudder-sdk-flutter/issues/326)). ([c4605403](https://github.com/rudderlabs/rudder-sdk-flutter/commit/c4605403afc1aa26dbbbe9445fd57b301fa1ce79))


## 2026-07-29

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_plugin_android` - `v3.2.3`](#rudder_plugin_android---v323)
 - [`rudder_plugin_ios` - `v3.2.2`](#rudder_plugin_ios---v322)
 - [`rudder_sdk_flutter_monorepo` - `v5.4.1`](#rudder_sdk_flutter_monorepo---v541)
 - [`rudder_sdk_flutter` - `v3.3.4`](#rudder_sdk_flutter---v334)
 - [`rudder_plugin_db_encryption` - `v1.5.4`](#rudder_plugin_db_encryption---v154)
 - [`rudder_integration_amplitude_flutter` - `v2.3.4`](#rudder_integration_amplitude_flutter---v234)
 - [`rudder_integration_appsflyer_flutter` - `v2.1.4`](#rudder_integration_appsflyer_flutter---v214)
 - [`rudder_integration_firebase_flutter` - `v4.4.4`](#rudder_integration_firebase_flutter---v444)
 - [`rudder_integration_kochava_flutter` - `v2.3.4`](#rudder_integration_kochava_flutter---v234)
 - [`rudder_integration_appcenter_flutter` - `v2.3.4`](#rudder_integration_appcenter_flutter---v234)
 - [`rudder_integration_adjust_flutter` - `v2.3.4`](#rudder_integration_adjust_flutter---v234)
 - [`rudder_integration_braze_flutter` - `v2.7.1`](#rudder_integration_braze_flutter---v271)
 - [`rudder_integration_leanplum_flutter` - `v2.3.4`](#rudder_integration_leanplum_flutter---v234)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_sdk_flutter` - `v3.3.4`
 - `rudder_plugin_db_encryption` - `v1.5.4`
 - `rudder_integration_amplitude_flutter` - `v2.3.4`
 - `rudder_integration_appsflyer_flutter` - `v2.1.4`
 - `rudder_integration_firebase_flutter` - `v4.4.4`
 - `rudder_integration_kochava_flutter` - `v2.3.4`
 - `rudder_integration_appcenter_flutter` - `v2.3.4`
 - `rudder_integration_adjust_flutter` - `v2.3.4`
 - `rudder_integration_braze_flutter` - `v2.7.1`
 - `rudder_integration_leanplum_flutter` - `v2.3.4`

---

#### `rudder_plugin_android` - `v3.2.3`

 - **FIX**(android): ship scoped ProGuard consumer rule via core 1.28.1 to restore R8 optimization ([#321](https://github.com/rudderlabs/rudder-sdk-flutter/issues/321)). ([e8e3ab7f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e8e3ab7fccb91669d4fee3121d9d761bfcfca639))

#### `rudder_plugin_ios` - `v3.2.2`

 - **FIX**(ios): raise Rudder pod floor to 1.32.2 for the app-hang/persistence fix ([#322](https://github.com/rudderlabs/rudder-sdk-flutter/issues/322)). ([a712f0cc](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a712f0cc68e515edfd3779c9d5cf5f7f9b13fc8e))

#### `rudder_sdk_flutter_monorepo` - `v5.4.1`

 - **FIX**(ios): raise Rudder pod floor to 1.32.2 for the app-hang/persistence fix ([#322](https://github.com/rudderlabs/rudder-sdk-flutter/issues/322)). ([a712f0cc](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a712f0cc68e515edfd3779c9d5cf5f7f9b13fc8e))
 - **FIX**(android): ship scoped ProGuard consumer rule via core 1.28.1 to restore R8 optimization ([#321](https://github.com/rudderlabs/rudder-sdk-flutter/issues/321)). ([e8e3ab7f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e8e3ab7fccb91669d4fee3121d9d761bfcfca639))

## 5.4.1

 - **FIX**(ios): raise Rudder pod floor to 1.32.2 for the app-hang/persistence fix ([#322](https://github.com/rudderlabs/rudder-sdk-flutter/issues/322)). ([a712f0cc](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a712f0cc68e515edfd3779c9d5cf5f7f9b13fc8e))
 - **FIX**(android): ship scoped ProGuard consumer rule via core 1.28.1 to restore R8 optimization ([#321](https://github.com/rudderlabs/rudder-sdk-flutter/issues/321)). ([e8e3ab7f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e8e3ab7fccb91669d4fee3121d9d761bfcfca639))


## 2026-07-16

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_integration_braze_flutter` - `v2.7.0`](#rudder_integration_braze_flutter---v270)
 - [`rudder_plugin_android` - `v3.2.2`](#rudder_plugin_android---v322)
 - [`rudder_sdk_flutter_monorepo` - `v5.4.0`](#rudder_sdk_flutter_monorepo---v540)
 - [`rudder_sdk_flutter` - `v3.3.3`](#rudder_sdk_flutter---v333)
 - [`rudder_plugin_db_encryption` - `v1.5.3`](#rudder_plugin_db_encryption---v153)
 - [`rudder_integration_appsflyer_flutter` - `v2.1.3`](#rudder_integration_appsflyer_flutter---v213)
 - [`rudder_integration_leanplum_flutter` - `v2.3.3`](#rudder_integration_leanplum_flutter---v233)
 - [`rudder_integration_adjust_flutter` - `v2.3.3`](#rudder_integration_adjust_flutter---v233)
 - [`rudder_integration_firebase_flutter` - `v4.4.3`](#rudder_integration_firebase_flutter---v443)
 - [`rudder_integration_amplitude_flutter` - `v2.3.3`](#rudder_integration_amplitude_flutter---v233)
 - [`rudder_integration_appcenter_flutter` - `v2.3.3`](#rudder_integration_appcenter_flutter---v233)
 - [`rudder_integration_kochava_flutter` - `v2.3.3`](#rudder_integration_kochava_flutter---v233)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_sdk_flutter` - `v3.3.3`
 - `rudder_plugin_db_encryption` - `v1.5.3`
 - `rudder_integration_appsflyer_flutter` - `v2.1.3`
 - `rudder_integration_leanplum_flutter` - `v2.3.3`
 - `rudder_integration_adjust_flutter` - `v2.3.3`
 - `rudder_integration_firebase_flutter` - `v4.4.3`
 - `rudder_integration_amplitude_flutter` - `v2.3.3`
 - `rudder_integration_appcenter_flutter` - `v2.3.3`
 - `rudder_integration_kochava_flutter` - `v2.3.3`

---

#### `rudder_integration_braze_flutter` - `v2.7.0`

 - **FEAT**(braze): bump braze android and ios integration minimum version to the latest ([#312](https://github.com/rudderlabs/rudder-sdk-flutter/issues/312)). ([0b0dff34](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0b0dff34af561648fef814d7ac4a7c51294e4a18))

#### `rudder_plugin_android` - `v3.2.2`

 - **FIX**(android): align Kotlin jvmTarget with Java compileOptions ([#309](https://github.com/rudderlabs/rudder-sdk-flutter/issues/309)). ([7b2f2cc4](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7b2f2cc4f51c6796e870c2d35c8b93f514ba7ecc))

#### `rudder_sdk_flutter_monorepo` - `v5.4.0`

 - **FIX**(ci): repair the release workflows after the App token migration ([#314](https://github.com/rudderlabs/rudder-sdk-flutter/issues/314)). ([5521f092](https://github.com/rudderlabs/rudder-sdk-flutter/commit/5521f092c9974690388424b5e21837d1f7538997))
 - **FIX**(ci): harden release workflow interpolation and file list (SEC-343). ([e87f285e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e87f285e6542d11061defa60e94a9acb4e37747b))
 - **FIX**: correct ryancyq/github-signed-commit parameters. ([14bd4ae3](https://github.com/rudderlabs/rudder-sdk-flutter/commit/14bd4ae3ccc1b86aa28499808c96d61bb5934e64))
 - **FIX**(android): align Kotlin jvmTarget with Java compileOptions ([#309](https://github.com/rudderlabs/rudder-sdk-flutter/issues/309)). ([7b2f2cc4](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7b2f2cc4f51c6796e870c2d35c8b93f514ba7ecc))
 - **FEAT**(braze): bump braze android and ios integration minimum version to the latest ([#312](https://github.com/rudderlabs/rudder-sdk-flutter/issues/312)). ([0b0dff34](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0b0dff34af561648fef814d7ac4a7c51294e4a18))

## 5.4.0

 - **FIX**(ci): repair the release workflows after the App token migration ([#314](https://github.com/rudderlabs/rudder-sdk-flutter/issues/314)). ([5521f092](https://github.com/rudderlabs/rudder-sdk-flutter/commit/5521f092c9974690388424b5e21837d1f7538997))
 - **FIX**(ci): harden release workflow interpolation and file list (SEC-343). ([e87f285e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e87f285e6542d11061defa60e94a9acb4e37747b))
 - **FIX**: correct ryancyq/github-signed-commit parameters. ([14bd4ae3](https://github.com/rudderlabs/rudder-sdk-flutter/commit/14bd4ae3ccc1b86aa28499808c96d61bb5934e64))
 - **FIX**(android): align Kotlin jvmTarget with Java compileOptions ([#309](https://github.com/rudderlabs/rudder-sdk-flutter/issues/309)). ([7b2f2cc4](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7b2f2cc4f51c6796e870c2d35c8b93f514ba7ecc))
 - **FEAT**(braze): bump braze android and ios integration minimum version to the latest ([#312](https://github.com/rudderlabs/rudder-sdk-flutter/issues/312)). ([0b0dff34](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0b0dff34af561648fef814d7ac4a7c51294e4a18))


## 2026-04-29

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_plugin_ios` - `v3.2.1`](#rudder_plugin_ios---v321)
 - [`rudder_sdk_flutter_monorepo` - `v5.3.2`](#rudder_sdk_flutter_monorepo---v532)
 - [`rudder_sdk_flutter` - `v3.3.2`](#rudder_sdk_flutter---v332)
 - [`rudder_plugin_db_encryption` - `v1.5.2`](#rudder_plugin_db_encryption---v152)
 - [`rudder_integration_leanplum_flutter` - `v2.3.2`](#rudder_integration_leanplum_flutter---v232)
 - [`rudder_integration_firebase_flutter` - `v4.4.2`](#rudder_integration_firebase_flutter---v442)
 - [`rudder_integration_adjust_flutter` - `v2.3.2`](#rudder_integration_adjust_flutter---v232)
 - [`rudder_integration_braze_flutter` - `v2.6.2`](#rudder_integration_braze_flutter---v262)
 - [`rudder_integration_appsflyer_flutter` - `v2.1.2`](#rudder_integration_appsflyer_flutter---v212)
 - [`rudder_integration_appcenter_flutter` - `v2.3.2`](#rudder_integration_appcenter_flutter---v232)
 - [`rudder_integration_kochava_flutter` - `v2.3.2`](#rudder_integration_kochava_flutter---v232)
 - [`rudder_integration_amplitude_flutter` - `v2.3.2`](#rudder_integration_amplitude_flutter---v232)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_sdk_flutter` - `v3.3.2`
 - `rudder_plugin_db_encryption` - `v1.5.2`
 - `rudder_integration_leanplum_flutter` - `v2.3.2`
 - `rudder_integration_firebase_flutter` - `v4.4.2`
 - `rudder_integration_adjust_flutter` - `v2.3.2`
 - `rudder_integration_braze_flutter` - `v2.6.2`
 - `rudder_integration_appsflyer_flutter` - `v2.1.2`
 - `rudder_integration_appcenter_flutter` - `v2.3.2`
 - `rudder_integration_kochava_flutter` - `v2.3.2`
 - `rudder_integration_amplitude_flutter` - `v2.3.2`

---

#### `rudder_plugin_ios` - `v3.2.1`

 - **FIX**(ios): remove _notification nil guard for cold-start lifecycle on Flutter 3.41+ ([#302](https://github.com/rudderlabs/rudder-sdk-flutter/issues/302)). ([f12dd884](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f12dd884985b20a5c948421722b9b32aad5a3191))

#### `rudder_sdk_flutter_monorepo` - `v5.3.2`

 - **FIX**(ios): remove _notification nil guard for cold-start lifecycle on Flutter 3.41+ ([#302](https://github.com/rudderlabs/rudder-sdk-flutter/issues/302)). ([f12dd884](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f12dd884985b20a5c948421722b9b32aad5a3191))
 - **FIX**(vuln): pin and bump action refs (SEC-171) ([#299](https://github.com/rudderlabs/rudder-sdk-flutter/issues/299)). ([7eae07f0](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7eae07f0766a7294f6ef45bf1c64175d657698f3))

## 5.3.2

 - **FIX**(ios): remove _notification nil guard for cold-start lifecycle on Flutter 3.41+ ([#302](https://github.com/rudderlabs/rudder-sdk-flutter/issues/302)). ([f12dd884](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f12dd884985b20a5c948421722b9b32aad5a3191))
 - **FIX**(vuln): pin and bump action refs (SEC-171) ([#299](https://github.com/rudderlabs/rudder-sdk-flutter/issues/299)). ([7eae07f0](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7eae07f0766a7294f6ef45bf1c64175d657698f3))


## 2026-03-02

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_plugin_android` - `v3.2.1`](#rudder_plugin_android---v321)
 - [`rudder_sdk_flutter_monorepo` - `v5.3.1`](#rudder_sdk_flutter_monorepo---v531)
 - [`rudder_sdk_flutter` - `v3.3.1`](#rudder_sdk_flutter---v331)
 - [`rudder_plugin_db_encryption` - `v1.5.1`](#rudder_plugin_db_encryption---v151)
 - [`rudder_integration_firebase_flutter` - `v4.4.1`](#rudder_integration_firebase_flutter---v441)
 - [`rudder_integration_amplitude_flutter` - `v2.3.1`](#rudder_integration_amplitude_flutter---v231)
 - [`rudder_integration_adjust_flutter` - `v2.3.1`](#rudder_integration_adjust_flutter---v231)
 - [`rudder_integration_kochava_flutter` - `v2.3.1`](#rudder_integration_kochava_flutter---v231)
 - [`rudder_integration_appsflyer_flutter` - `v2.1.1`](#rudder_integration_appsflyer_flutter---v211)
 - [`rudder_integration_appcenter_flutter` - `v2.3.1`](#rudder_integration_appcenter_flutter---v231)
 - [`rudder_integration_braze_flutter` - `v2.6.1`](#rudder_integration_braze_flutter---v261)
 - [`rudder_integration_leanplum_flutter` - `v2.3.1`](#rudder_integration_leanplum_flutter---v231)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_sdk_flutter` - `v3.3.1`
 - `rudder_plugin_db_encryption` - `v1.5.1`
 - `rudder_integration_firebase_flutter` - `v4.4.1`
 - `rudder_integration_amplitude_flutter` - `v2.3.1`
 - `rudder_integration_adjust_flutter` - `v2.3.1`
 - `rudder_integration_kochava_flutter` - `v2.3.1`
 - `rudder_integration_appsflyer_flutter` - `v2.1.1`
 - `rudder_integration_appcenter_flutter` - `v2.3.1`
 - `rudder_integration_braze_flutter` - `v2.6.1`
 - `rudder_integration_leanplum_flutter` - `v2.3.1`

---

#### `rudder_plugin_android` - `v3.2.1`

 - **FIX**(android): prevent memory leaks in multi-engine scenarios. ([e6cd6d35](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e6cd6d35855410448223992e082e440fe6519749))

#### `rudder_sdk_flutter_monorepo` - `v5.3.1`

 - **FIX**(android): prevent memory leaks in multi-engine scenarios. ([e6cd6d35](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e6cd6d35855410448223992e082e440fe6519749))

## 5.3.1

 - **FIX**(android): prevent memory leaks in multi-engine scenarios. ([e6cd6d35](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e6cd6d35855410448223992e082e440fe6519749))


## 2026-02-23

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_integration_appsflyer_flutter` - `v2.1.0`](#rudder_integration_appsflyer_flutter---v210)
 - [`rudder_sdk_flutter_monorepo` - `v5.3.0`](#rudder_sdk_flutter_monorepo---v530)

---

#### `rudder_integration_appsflyer_flutter` - `v2.1.0`

 - **FEAT**(appsflyer): bump the minimum appslfyer integration version to 2.4.0 ([#291](https://github.com/rudderlabs/rudder-sdk-flutter/issues/291)). ([2171785f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/2171785fd29b56bc94c690f2f088d46d26706124))

#### `rudder_sdk_flutter_monorepo` - `v5.3.0`

 - **FEAT**(appsflyer): bump the minimum appslfyer integration version to 2.4.0 ([#291](https://github.com/rudderlabs/rudder-sdk-flutter/issues/291)). ([2171785f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/2171785fd29b56bc94c690f2f088d46d26706124))

## 5.3.0

 - **FEAT**(appsflyer): bump the minimum appslfyer integration version to 2.4.0 ([#291](https://github.com/rudderlabs/rudder-sdk-flutter/issues/291)). ([2171785f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/2171785fd29b56bc94c690f2f088d46d26706124))


## 2026-01-28

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_integration_braze_flutter` - `v2.6.0`](#rudder_integration_braze_flutter---v260)
 - [`rudder_sdk_flutter_monorepo` - `v5.2.0`](#rudder_sdk_flutter_monorepo---v520)

---

#### `rudder_integration_braze_flutter` - `v2.6.0`

 - **FEAT**(braze): upgrade Rudder-Braze minimum version to 13.3.0 ([#284](https://github.com/rudderlabs/rudder-sdk-flutter/issues/284)). ([15010bfa](https://github.com/rudderlabs/rudder-sdk-flutter/commit/15010bfa6fe3862379c8b8d2e6567b67c7c9f5da))

#### `rudder_sdk_flutter_monorepo` - `v5.2.0`

 - **FEAT**(braze): upgrade Rudder-Braze minimum version to 13.3.0 ([#284](https://github.com/rudderlabs/rudder-sdk-flutter/issues/284)). ([15010bfa](https://github.com/rudderlabs/rudder-sdk-flutter/commit/15010bfa6fe3862379c8b8d2e6567b67c7c9f5da))

## 5.2.0

 - **FEAT**(braze): upgrade Rudder-Braze minimum version to 13.3.0 ([#284](https://github.com/rudderlabs/rudder-sdk-flutter/issues/284)). ([15010bfa](https://github.com/rudderlabs/rudder-sdk-flutter/commit/15010bfa6fe3862379c8b8d2e6567b67c7c9f5da))


## 2025-12-08

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_integration_braze_flutter` - `v2.5.0`](#rudder_integration_braze_flutter---v250)
 - [`rudder_sdk_flutter_monorepo` - `v5.1.0`](#rudder_sdk_flutter_monorepo---v510)

---

#### `rudder_integration_braze_flutter` - `v2.5.0`

 - **FEAT**(braze): bump braze android and ios sdk minimum version to the latest ([#281](https://github.com/rudderlabs/rudder-sdk-flutter/issues/281)). ([ce4868f4](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ce4868f4ab0107993c2c79a36605cb00dde2640b))

#### `rudder_sdk_flutter_monorepo` - `v5.1.0`

 - **FEAT**(braze): bump braze android and ios sdk minimum version to the latest ([#281](https://github.com/rudderlabs/rudder-sdk-flutter/issues/281)). ([ce4868f4](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ce4868f4ab0107993c2c79a36605cb00dde2640b))

## 5.1.0

 - **FEAT**(braze): bump braze android and ios sdk minimum version to the latest ([#281](https://github.com/rudderlabs/rudder-sdk-flutter/issues/281)). ([ce4868f4](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ce4868f4ab0107993c2c79a36605cb00dde2640b))


## 2025-10-23

### Changes

---

Packages with breaking changes:

 - [`rudder_integration_appsflyer_flutter` - `v2.0.0`](#rudder_integration_appsflyer_flutter---v200)
 - [`rudder_sdk_flutter_monorepo` - `v5.0.0`](#rudder_sdk_flutter_monorepo---v500)

Packages with other changes:

 - There are no other changes in this release.

---

#### `rudder_integration_appsflyer_flutter` - `v2.0.0`

 - **BREAKING** **FEAT**(appsflyer): bump the minimum ios version to the latest version ([#276](https://github.com/rudderlabs/rudder-sdk-flutter/issues/276)). ([fb766065](https://github.com/rudderlabs/rudder-sdk-flutter/commit/fb766065c59b56a9cfaa904817a6616d5f3c2412))

#### `rudder_sdk_flutter_monorepo` - `v5.0.0`

 - **BREAKING** **FEAT**(appsflyer): bump the minimum ios version to the latest version ([#276](https://github.com/rudderlabs/rudder-sdk-flutter/issues/276)). ([fb766065](https://github.com/rudderlabs/rudder-sdk-flutter/commit/fb766065c59b56a9cfaa904817a6616d5f3c2412))

## 5.0.0

> Note: This release has breaking changes.

 - **BREAKING** **FEAT**(appsflyer): bump the minimum ios version to the latest version ([#276](https://github.com/rudderlabs/rudder-sdk-flutter/issues/276)). ([fb766065](https://github.com/rudderlabs/rudder-sdk-flutter/commit/fb766065c59b56a9cfaa904817a6616d5f3c2412))


## 2025-10-06

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_integration_appsflyer_flutter` - `v1.5.0`](#rudder_integration_appsflyer_flutter---v150)
 - [`rudder_sdk_flutter_monorepo` - `v4.7.0`](#rudder_sdk_flutter_monorepo---v470)

---

#### `rudder_integration_appsflyer_flutter` - `v1.5.0`

 - **FEAT**: update AppsFlyer integration version for iOS to 2.8 and minimum platform to 13.0 ([#271](https://github.com/rudderlabs/rudder-sdk-flutter/issues/271)). ([15bcd31a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/15bcd31a17bb54b1c5974f4014b6b025ca58e3fe))

#### `rudder_sdk_flutter_monorepo` - `v4.7.0`

 - **FEAT**: update AppsFlyer integration version for iOS to 2.8 and minimum platform to 13.0 ([#271](https://github.com/rudderlabs/rudder-sdk-flutter/issues/271)). ([15bcd31a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/15bcd31a17bb54b1c5974f4014b6b025ca58e3fe))

## 4.7.0

 - **FEAT**: update AppsFlyer integration version for iOS to 2.8 and minimum platform to 13.0 ([#271](https://github.com/rudderlabs/rudder-sdk-flutter/issues/271)). ([15bcd31a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/15bcd31a17bb54b1c5974f4014b6b025ca58e3fe))


## 2025-08-28

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_integration_adjust_flutter` - `v2.3.0`](#rudder_integration_adjust_flutter---v230)
 - [`rudder_integration_amplitude_flutter` - `v2.3.0`](#rudder_integration_amplitude_flutter---v230)
 - [`rudder_integration_appcenter_flutter` - `v2.3.0`](#rudder_integration_appcenter_flutter---v230)
 - [`rudder_integration_appsflyer_flutter` - `v1.4.0`](#rudder_integration_appsflyer_flutter---v140)
 - [`rudder_integration_braze_flutter` - `v2.4.0`](#rudder_integration_braze_flutter---v240)
 - [`rudder_integration_firebase_flutter` - `v4.4.0`](#rudder_integration_firebase_flutter---v440)
 - [`rudder_integration_kochava_flutter` - `v2.3.0`](#rudder_integration_kochava_flutter---v230)
 - [`rudder_integration_leanplum_flutter` - `v2.3.0`](#rudder_integration_leanplum_flutter---v230)
 - [`rudder_plugin_android` - `v3.2.0`](#rudder_plugin_android---v320)
 - [`rudder_plugin_db_encryption` - `v1.5.0`](#rudder_plugin_db_encryption---v150)
 - [`rudder_plugin_ios` - `v3.2.0`](#rudder_plugin_ios---v320)
 - [`rudder_plugin_web` - `v3.2.0`](#rudder_plugin_web---v320)
 - [`rudder_sdk_flutter` - `v3.3.0`](#rudder_sdk_flutter---v330)
 - [`rudder_sdk_flutter_monorepo` - `v4.6.0`](#rudder_sdk_flutter_monorepo---v460)
 - [`rudder_sdk_flutter_platform_interface` - `v3.3.0`](#rudder_sdk_flutter_platform_interface---v330)

---

#### `rudder_integration_adjust_flutter` - `v2.3.0`

 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))

#### `rudder_integration_amplitude_flutter` - `v2.3.0`

 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))

#### `rudder_integration_appcenter_flutter` - `v2.3.0`

 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))

#### `rudder_integration_appsflyer_flutter` - `v1.4.0`

 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))

#### `rudder_integration_braze_flutter` - `v2.4.0`

 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))

#### `rudder_integration_firebase_flutter` - `v4.4.0`

 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))

#### `rudder_integration_kochava_flutter` - `v2.3.0`

 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))

#### `rudder_integration_leanplum_flutter` - `v2.3.0`

 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))

#### `rudder_plugin_android` - `v3.2.0`

 - **FIX**: npe and memory leak issue ([#245](https://github.com/rudderlabs/rudder-sdk-flutter/issues/245)). ([b9910994](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b991099452dfda6a9fd0c34ef801bb78a2bff85c))
 - **FIX**: prevent duplicate ActivityLifecycleCallbacks registration in android plugin ([#244](https://github.com/rudderlabs/rudder-sdk-flutter/issues/244)). ([f2e66be7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f2e66be768ca76f6bebe85cc344c4cfd0572b586))
 - **FEAT**: improve Flutter package score for core SDK plugins ([#259](https://github.com/rudderlabs/rudder-sdk-flutter/issues/259)). ([e489fa86](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e489fa8624e0742c35de38fd2f91b960754097c8))
 - **FEAT**: add track deep links flag to RudderConfigParser. ([d5bf24fe](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d5bf24feaf47a41b66c24952d2d8b161e76be02c))
 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))

#### `rudder_plugin_db_encryption` - `v1.5.0`

 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))

#### `rudder_plugin_ios` - `v3.2.0`

 - **FEAT**: improve Flutter package score for core SDK plugins ([#259](https://github.com/rudderlabs/rudder-sdk-flutter/issues/259)). ([e489fa86](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e489fa8624e0742c35de38fd2f91b960754097c8))
 - **FEAT**: log unsupported deep link tracking on Flutter iOS. ([caed4e1e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/caed4e1e72490bb1c7de4be93d16910f1b11ac4f))
 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))

#### `rudder_plugin_web` - `v3.2.0`

 - **FEAT**: improve Flutter package score for core SDK plugins ([#259](https://github.com/rudderlabs/rudder-sdk-flutter/issues/259)). ([e489fa86](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e489fa8624e0742c35de38fd2f91b960754097c8))
 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))

#### `rudder_sdk_flutter` - `v3.3.0`

 - **FEAT**: improve Flutter package score for core SDK plugins ([#259](https://github.com/rudderlabs/rudder-sdk-flutter/issues/259)). ([e489fa86](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e489fa8624e0742c35de38fd2f91b960754097c8))
 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))

#### `rudder_sdk_flutter_monorepo` - `v4.6.0`

 - **FIX**: npe and memory leak issue ([#245](https://github.com/rudderlabs/rudder-sdk-flutter/issues/245)). ([b9910994](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b991099452dfda6a9fd0c34ef801bb78a2bff85c))
 - **FIX**: prevent duplicate ActivityLifecycleCallbacks registration in android plugin ([#244](https://github.com/rudderlabs/rudder-sdk-flutter/issues/244)). ([f2e66be7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f2e66be768ca76f6bebe85cc344c4cfd0572b586))
 - **FEAT**: improve Flutter package score for core SDK plugins ([#259](https://github.com/rudderlabs/rudder-sdk-flutter/issues/259)). ([e489fa86](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e489fa8624e0742c35de38fd2f91b960754097c8))
 - **FEAT**: log unsupported deep link tracking on Flutter iOS. ([caed4e1e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/caed4e1e72490bb1c7de4be93d16910f1b11ac4f))
 - **FEAT**: add track deep links flag to RudderConfigParser. ([d5bf24fe](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d5bf24feaf47a41b66c24952d2d8b161e76be02c))
 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))
 - **FEAT**: add track deep links flag to mobile config map. ([710c7e1e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/710c7e1e561e85e737da488007eb3e19b8d419c0))
 - **FEAT**: add deep link tracking flag to mobile config. ([f633c1d8](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f633c1d81fa1f01947c58b7c7a14f366ea23c18f))

#### `rudder_sdk_flutter_platform_interface` - `v3.3.0`

 - **FEAT**: improve Flutter package score for core SDK plugins ([#259](https://github.com/rudderlabs/rudder-sdk-flutter/issues/259)). ([e489fa86](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e489fa8624e0742c35de38fd2f91b960754097c8))
 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))
 - **FEAT**: add track deep links flag to mobile config map. ([710c7e1e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/710c7e1e561e85e737da488007eb3e19b8d419c0))
 - **FEAT**: add deep link tracking flag to mobile config. ([f633c1d8](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f633c1d81fa1f01947c58b7c7a14f366ea23c18f))

## 4.6.0

 - **FIX**: npe and memory leak issue ([#245](https://github.com/rudderlabs/rudder-sdk-flutter/issues/245)). ([b9910994](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b991099452dfda6a9fd0c34ef801bb78a2bff85c))
 - **FIX**: prevent duplicate ActivityLifecycleCallbacks registration in android plugin ([#244](https://github.com/rudderlabs/rudder-sdk-flutter/issues/244)). ([f2e66be7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f2e66be768ca76f6bebe85cc344c4cfd0572b586))
 - **FEAT**: improve Flutter package score for core SDK plugins ([#259](https://github.com/rudderlabs/rudder-sdk-flutter/issues/259)). ([e489fa86](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e489fa8624e0742c35de38fd2f91b960754097c8))
 - **FEAT**: log unsupported deep link tracking on Flutter iOS. ([caed4e1e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/caed4e1e72490bb1c7de4be93d16910f1b11ac4f))
 - **FEAT**: add track deep links flag to RudderConfigParser. ([d5bf24fe](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d5bf24feaf47a41b66c24952d2d8b161e76be02c))
 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))
 - **FEAT**: add track deep links flag to mobile config map. ([710c7e1e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/710c7e1e561e85e737da488007eb3e19b8d419c0))
 - **FEAT**: add deep link tracking flag to mobile config. ([f633c1d8](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f633c1d81fa1f01947c58b7c7a14f366ea23c18f))


## 2025-08-11

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_plugin_db_encryption` - `v1.4.1`](#rudder_plugin_db_encryption---v141)
 - [`rudder_sdk_flutter_monorepo` - `v4.5.1`](#rudder_sdk_flutter_monorepo---v451)

---

#### `rudder_plugin_db_encryption` - `v1.4.1`

 - **DOCS**: clarify encryption key requirements in RudderDBEncryption constructor ([#241](https://github.com/rudderlabs/rudder-sdk-flutter/issues/241)). ([ab98b3f1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ab98b3f14e6c3e0a1ea5ba2bd02193d3a4e04bf5))

#### `rudder_sdk_flutter_monorepo` - `v4.5.1`

 - **DOCS**: clarify encryption key requirements in RudderDBEncryption constructor ([#241](https://github.com/rudderlabs/rudder-sdk-flutter/issues/241)). ([ab98b3f1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ab98b3f14e6c3e0a1ea5ba2bd02193d3a4e04bf5))

## 4.5.1

 - **DOCS**: clarify encryption key requirements in RudderDBEncryption constructor ([#241](https://github.com/rudderlabs/rudder-sdk-flutter/issues/241)). ([ab98b3f1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ab98b3f14e6c3e0a1ea5ba2bd02193d3a4e04bf5))


## 2025-08-11

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_plugin_db_encryption` - `v1.4.0`](#rudder_plugin_db_encryption---v140)
 - [`rudder_sdk_flutter_monorepo` - `v4.5.0`](#rudder_sdk_flutter_monorepo---v450)

---

#### `rudder_plugin_db_encryption` - `v1.4.0`

 - **FEAT**: enhance dbEncryption documentation ([#233](https://github.com/rudderlabs/rudder-sdk-flutter/issues/233)). ([94946e4a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/94946e4af6f9d19db70d2fe523f6fdb4c7d8d846))

#### `rudder_sdk_flutter_monorepo` - `v4.5.0`

 - **FEAT**: enhance dbEncryption documentation ([#233](https://github.com/rudderlabs/rudder-sdk-flutter/issues/233)). ([94946e4a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/94946e4af6f9d19db70d2fe523f6fdb4c7d8d846))

## 4.5.0

 - **FEAT**: enhance dbEncryption documentation ([#233](https://github.com/rudderlabs/rudder-sdk-flutter/issues/233)). ([94946e4a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/94946e4af6f9d19db70d2fe523f6fdb4c7d8d846))


## 2025-07-30

### Changes

---

Packages with breaking changes:

 - [`rudder_sdk_flutter_example` - `v0.1.0`](#rudder_sdk_flutter_example---v010)

Packages with other changes:

 - [`rudder_integration_amplitude_flutter` - `v2.2.1`](#rudder_integration_amplitude_flutter---v221)
 - [`rudder_sdk_flutter_monorepo` - `v4.4.1`](#rudder_sdk_flutter_monorepo---v441)

---

#### `rudder_sdk_flutter_example` - `v0.1.0`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: flutter android build issue ([#187](https://github.com/rudderlabs/rudder-sdk-flutter/issues/187)). ([0f3e21cc](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0f3e21cc5a74552d74fe13f43039f0f6d428a89c))
 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))
 - **FIX**: enable static framework setting in Kochava iOS Integration Podspec ([#166](https://github.com/rudderlabs/rudder-sdk-flutter/issues/166)). ([da517443](https://github.com/rudderlabs/rudder-sdk-flutter/commit/da517443dc52d912a9022f27c016bb918c760c10))
 - **FIX**: update the version of iOS SDK to address the Privacy Manifest issue ([#162](https://github.com/rudderlabs/rudder-sdk-flutter/issues/162)). ([08c9d23c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/08c9d23cbf3361cc63ce13ab20416d387991596a))
 - **FIX**: fixed issues with user session on android platform. ([937c9318](https://github.com/rudderlabs/rudder-sdk-flutter/commit/937c93188b920e9b64d435c03cfe60ec0a90f512))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))
 - **FEAT**: update braze integration to the latest version ([#206](https://github.com/rudderlabs/rudder-sdk-flutter/issues/206)). ([a5619dde](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a5619dde1f70511d7f521c1c14e740440fb0e06b))
 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))
 - **FEAT**: update firebase SDKs to the latest version ([#191](https://github.com/rudderlabs/rudder-sdk-flutter/issues/191)). ([6b21414d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/6b21414d6cc48035784fbade21a68efea9a7b2ca))
 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))
 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))
 - **FEAT**: implemented user session support in iOS plugin. ([48a01dee](https://github.com/rudderlabs/rudder-sdk-flutter/commit/48a01deee3633152685f1bddf137ec6d3833157d))
 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))
 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_integration_amplitude_flutter` - `v2.2.1`

 - **FIX**: address snyk issue in Amplitude integration ([#230](https://github.com/rudderlabs/rudder-sdk-flutter/issues/230)). ([dade6242](https://github.com/rudderlabs/rudder-sdk-flutter/commit/dade62428a0225b8ad6f73955fe9c19595bab26f))

#### `rudder_sdk_flutter_monorepo` - `v4.4.1`

 - **FIX**: address snyk issue in Amplitude integration ([#230](https://github.com/rudderlabs/rudder-sdk-flutter/issues/230)). ([dade6242](https://github.com/rudderlabs/rudder-sdk-flutter/commit/dade62428a0225b8ad6f73955fe9c19595bab26f))

## 4.4.1

 - **FIX**: address snyk issue in Amplitude integration ([#230](https://github.com/rudderlabs/rudder-sdk-flutter/issues/230)). ([dade6242](https://github.com/rudderlabs/rudder-sdk-flutter/commit/dade62428a0225b8ad6f73955fe9c19595bab26f))


## 2025-07-29

### Changes

---

Packages with breaking changes:

 - [`rudder_sdk_flutter_example` - `v0.1.0`](#rudder_sdk_flutter_example---v010)

Packages with other changes:

 - [`rudder_integration_adjust_flutter` - `v2.2.0`](#rudder_integration_adjust_flutter---v220)
 - [`rudder_integration_amplitude_flutter` - `v2.2.0`](#rudder_integration_amplitude_flutter---v220)
 - [`rudder_integration_appcenter_flutter` - `v2.2.0`](#rudder_integration_appcenter_flutter---v220)
 - [`rudder_integration_appsflyer_flutter` - `v1.3.0`](#rudder_integration_appsflyer_flutter---v130)
 - [`rudder_integration_braze_flutter` - `v2.3.0`](#rudder_integration_braze_flutter---v230)
 - [`rudder_integration_firebase_flutter` - `v4.3.0`](#rudder_integration_firebase_flutter---v430)
 - [`rudder_integration_kochava_flutter` - `v2.2.0`](#rudder_integration_kochava_flutter---v220)
 - [`rudder_integration_leanplum_flutter` - `v2.2.0`](#rudder_integration_leanplum_flutter---v220)
 - [`rudder_plugin_db_encryption` - `v1.3.0`](#rudder_plugin_db_encryption---v130)
 - [`rudder_plugin_web` - `v3.1.0`](#rudder_plugin_web---v310)
 - [`rudder_sdk_flutter` - `v3.2.0`](#rudder_sdk_flutter---v320)
 - [`rudder_sdk_flutter_monorepo` - `v4.4.0`](#rudder_sdk_flutter_monorepo---v440)
 - [`rudder_sdk_flutter_platform_interface` - `v3.2.0`](#rudder_sdk_flutter_platform_interface---v320)
 - [`rudder_plugin_android` - `v3.1.1`](#rudder_plugin_android---v311)
 - [`rudder_plugin_ios` - `v3.1.1`](#rudder_plugin_ios---v311)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_plugin_android` - `v3.1.1`
 - `rudder_plugin_ios` - `v3.1.1`

---

#### `rudder_sdk_flutter_example` - `v0.1.0`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: flutter android build issue ([#187](https://github.com/rudderlabs/rudder-sdk-flutter/issues/187)). ([0f3e21cc](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0f3e21cc5a74552d74fe13f43039f0f6d428a89c))
 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))
 - **FIX**: enable static framework setting in Kochava iOS Integration Podspec ([#166](https://github.com/rudderlabs/rudder-sdk-flutter/issues/166)). ([da517443](https://github.com/rudderlabs/rudder-sdk-flutter/commit/da517443dc52d912a9022f27c016bb918c760c10))
 - **FIX**: update the version of iOS SDK to address the Privacy Manifest issue ([#162](https://github.com/rudderlabs/rudder-sdk-flutter/issues/162)). ([08c9d23c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/08c9d23cbf3361cc63ce13ab20416d387991596a))
 - **FIX**: fixed issues with user session on android platform. ([937c9318](https://github.com/rudderlabs/rudder-sdk-flutter/commit/937c93188b920e9b64d435c03cfe60ec0a90f512))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))
 - **FEAT**: update braze integration to the latest version ([#206](https://github.com/rudderlabs/rudder-sdk-flutter/issues/206)). ([a5619dde](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a5619dde1f70511d7f521c1c14e740440fb0e06b))
 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))
 - **FEAT**: update firebase SDKs to the latest version ([#191](https://github.com/rudderlabs/rudder-sdk-flutter/issues/191)). ([6b21414d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/6b21414d6cc48035784fbade21a68efea9a7b2ca))
 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))
 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))
 - **FEAT**: implemented user session support in iOS plugin. ([48a01dee](https://github.com/rudderlabs/rudder-sdk-flutter/commit/48a01deee3633152685f1bddf137ec6d3833157d))
 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))
 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_integration_adjust_flutter` - `v2.2.0`

 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))

#### `rudder_integration_amplitude_flutter` - `v2.2.0`

 - **FIX**: address snyk issue in amplitude ([#222](https://github.com/rudderlabs/rudder-sdk-flutter/issues/222)). ([bc761348](https://github.com/rudderlabs/rudder-sdk-flutter/commit/bc7613483800924dd546d528661c2f30af0c7398))
 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))

#### `rudder_integration_appcenter_flutter` - `v2.2.0`

 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))

#### `rudder_integration_appsflyer_flutter` - `v1.3.0`

 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))

#### `rudder_integration_braze_flutter` - `v2.3.0`

 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))

#### `rudder_integration_firebase_flutter` - `v4.3.0`

 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))

#### `rudder_integration_kochava_flutter` - `v2.2.0`

 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))

#### `rudder_integration_leanplum_flutter` - `v2.2.0`

 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))

#### `rudder_plugin_db_encryption` - `v1.3.0`

 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))

#### `rudder_plugin_web` - `v3.1.0`

 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))

#### `rudder_sdk_flutter` - `v3.2.0`

 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))

#### `rudder_sdk_flutter_monorepo` - `v4.4.0`

 - **FIX**: address snyk issue in amplitude ([#222](https://github.com/rudderlabs/rudder-sdk-flutter/issues/222)). ([bc761348](https://github.com/rudderlabs/rudder-sdk-flutter/commit/bc7613483800924dd546d528661c2f30af0c7398))
 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))

#### `rudder_sdk_flutter_platform_interface` - `v3.2.0`

 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))

## 4.4.0

 - **FIX**: address snyk issue in amplitude ([#222](https://github.com/rudderlabs/rudder-sdk-flutter/issues/222)). ([bc761348](https://github.com/rudderlabs/rudder-sdk-flutter/commit/bc7613483800924dd546d528661c2f30af0c7398))
 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))


## 2025-05-13

### Changes

---

Packages with breaking changes:

 - [`rudder_sdk_flutter_example` - `v0.1.0`](#rudder_sdk_flutter_example---v010)

Packages with other changes:

 - [`rudder_integration_braze_flutter` - `v2.2.0`](#rudder_integration_braze_flutter---v220)
 - [`rudder_sdk_flutter_monorepo` - `v4.3.0`](#rudder_sdk_flutter_monorepo---v430)

---

#### `rudder_sdk_flutter_example` - `v0.1.0`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: flutter android build issue ([#187](https://github.com/rudderlabs/rudder-sdk-flutter/issues/187)). ([0f3e21cc](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0f3e21cc5a74552d74fe13f43039f0f6d428a89c))
 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))
 - **FIX**: enable static framework setting in Kochava iOS Integration Podspec ([#166](https://github.com/rudderlabs/rudder-sdk-flutter/issues/166)). ([da517443](https://github.com/rudderlabs/rudder-sdk-flutter/commit/da517443dc52d912a9022f27c016bb918c760c10))
 - **FIX**: update the version of iOS SDK to address the Privacy Manifest issue ([#162](https://github.com/rudderlabs/rudder-sdk-flutter/issues/162)). ([08c9d23c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/08c9d23cbf3361cc63ce13ab20416d387991596a))
 - **FIX**: fixed issues with user session on android platform. ([937c9318](https://github.com/rudderlabs/rudder-sdk-flutter/commit/937c93188b920e9b64d435c03cfe60ec0a90f512))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**: update braze integration to the latest version ([#206](https://github.com/rudderlabs/rudder-sdk-flutter/issues/206)). ([a5619dde](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a5619dde1f70511d7f521c1c14e740440fb0e06b))
 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))
 - **FEAT**: update firebase SDKs to the latest version ([#191](https://github.com/rudderlabs/rudder-sdk-flutter/issues/191)). ([6b21414d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/6b21414d6cc48035784fbade21a68efea9a7b2ca))
 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))
 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))
 - **FEAT**: implemented user session support in iOS plugin. ([48a01dee](https://github.com/rudderlabs/rudder-sdk-flutter/commit/48a01deee3633152685f1bddf137ec6d3833157d))
 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))
 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_integration_braze_flutter` - `v2.2.0`

 - **FEAT**: update braze integration to the latest version ([#206](https://github.com/rudderlabs/rudder-sdk-flutter/issues/206)). ([a5619dde](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a5619dde1f70511d7f521c1c14e740440fb0e06b))

#### `rudder_sdk_flutter_monorepo` - `v4.3.0`

 - **FEAT**: update braze integration to the latest version ([#206](https://github.com/rudderlabs/rudder-sdk-flutter/issues/206)). ([a5619dde](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a5619dde1f70511d7f521c1c14e740440fb0e06b))

## 4.3.0

 - **FEAT**: update braze integration to the latest version ([#206](https://github.com/rudderlabs/rudder-sdk-flutter/issues/206)). ([a5619dde](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a5619dde1f70511d7f521c1c14e740440fb0e06b))


## 2025-01-29

### Changes

---

Packages with breaking changes:

 - [`rudder_sdk_flutter_example` - `v0.1.0`](#rudder_sdk_flutter_example---v010)

Packages with other changes:

 - [`rudder_integration_adjust_flutter` - `v2.1.0`](#rudder_integration_adjust_flutter---v210)
 - [`rudder_integration_amplitude_flutter` - `v2.1.0`](#rudder_integration_amplitude_flutter---v210)
 - [`rudder_integration_appcenter_flutter` - `v2.1.0`](#rudder_integration_appcenter_flutter---v210)
 - [`rudder_integration_appsflyer_flutter` - `v1.2.0`](#rudder_integration_appsflyer_flutter---v120)
 - [`rudder_integration_braze_flutter` - `v2.1.0`](#rudder_integration_braze_flutter---v210)
 - [`rudder_integration_firebase_flutter` - `v4.2.0`](#rudder_integration_firebase_flutter---v420)
 - [`rudder_integration_kochava_flutter` - `v2.1.0`](#rudder_integration_kochava_flutter---v210)
 - [`rudder_integration_leanplum_flutter` - `v2.1.0`](#rudder_integration_leanplum_flutter---v210)
 - [`rudder_plugin_android` - `v3.1.0`](#rudder_plugin_android---v310)
 - [`rudder_plugin_db_encryption` - `v1.2.0`](#rudder_plugin_db_encryption---v120)
 - [`rudder_plugin_ios` - `v3.1.0`](#rudder_plugin_ios---v310)
 - [`rudder_sdk_flutter` - `v3.1.0`](#rudder_sdk_flutter---v310)
 - [`rudder_sdk_flutter_monorepo` - `v4.2.0`](#rudder_sdk_flutter_monorepo---v420)
 - [`rudder_sdk_flutter_platform_interface` - `v3.1.0`](#rudder_sdk_flutter_platform_interface---v310)
 - [`rudder_plugin_web` - `v3.0.2`](#rudder_plugin_web---v302)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_plugin_web` - `v3.0.2`

---

#### `rudder_sdk_flutter_example` - `v0.1.0`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: flutter android build issue ([#187](https://github.com/rudderlabs/rudder-sdk-flutter/issues/187)). ([0f3e21cc](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0f3e21cc5a74552d74fe13f43039f0f6d428a89c))
 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))
 - **FIX**: enable static framework setting in Kochava iOS Integration Podspec ([#166](https://github.com/rudderlabs/rudder-sdk-flutter/issues/166)). ([da517443](https://github.com/rudderlabs/rudder-sdk-flutter/commit/da517443dc52d912a9022f27c016bb918c760c10))
 - **FIX**: update the version of iOS SDK to address the Privacy Manifest issue ([#162](https://github.com/rudderlabs/rudder-sdk-flutter/issues/162)). ([08c9d23c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/08c9d23cbf3361cc63ce13ab20416d387991596a))
 - **FIX**: fixed issues with user session on android platform. ([937c9318](https://github.com/rudderlabs/rudder-sdk-flutter/commit/937c93188b920e9b64d435c03cfe60ec0a90f512))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))
 - **FEAT**: update firebase SDKs to the latest version ([#191](https://github.com/rudderlabs/rudder-sdk-flutter/issues/191)). ([6b21414d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/6b21414d6cc48035784fbade21a68efea9a7b2ca))
 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))
 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))
 - **FEAT**: implemented user session support in iOS plugin. ([48a01dee](https://github.com/rudderlabs/rudder-sdk-flutter/commit/48a01deee3633152685f1bddf137ec6d3833157d))
 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))
 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_integration_adjust_flutter` - `v2.1.0`

 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))

#### `rudder_integration_amplitude_flutter` - `v2.1.0`

 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))

#### `rudder_integration_appcenter_flutter` - `v2.1.0`

 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))

#### `rudder_integration_appsflyer_flutter` - `v1.2.0`

 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))

#### `rudder_integration_braze_flutter` - `v2.1.0`

 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))

#### `rudder_integration_firebase_flutter` - `v4.2.0`

 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))

#### `rudder_integration_kochava_flutter` - `v2.1.0`

 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))

#### `rudder_integration_leanplum_flutter` - `v2.1.0`

 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))

#### `rudder_plugin_android` - `v3.1.0`

 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))

#### `rudder_plugin_db_encryption` - `v1.2.0`

 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))

#### `rudder_plugin_ios` - `v3.1.0`

 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))

#### `rudder_sdk_flutter` - `v3.1.0`

 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))

#### `rudder_sdk_flutter_monorepo` - `v4.2.0`

 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))

#### `rudder_sdk_flutter_platform_interface` - `v3.1.0`

 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))

## 4.2.0

 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))


## 2024-11-13

### Changes

---

Packages with breaking changes:

 - [`rudder_sdk_flutter_example` - `v0.1.0`](#rudder_sdk_flutter_example---v010)

Packages with other changes:

 - [`rudder_integration_firebase_flutter` - `v4.1.0`](#rudder_integration_firebase_flutter---v410)
 - [`rudder_sdk_flutter_monorepo` - `v4.1.0`](#rudder_sdk_flutter_monorepo---v410)

---

#### `rudder_sdk_flutter_example` - `v0.1.0`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: flutter android build issue ([#187](https://github.com/rudderlabs/rudder-sdk-flutter/issues/187)). ([0f3e21cc](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0f3e21cc5a74552d74fe13f43039f0f6d428a89c))
 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))
 - **FIX**: enable static framework setting in Kochava iOS Integration Podspec ([#166](https://github.com/rudderlabs/rudder-sdk-flutter/issues/166)). ([da517443](https://github.com/rudderlabs/rudder-sdk-flutter/commit/da517443dc52d912a9022f27c016bb918c760c10))
 - **FIX**: update the version of iOS SDK to address the Privacy Manifest issue ([#162](https://github.com/rudderlabs/rudder-sdk-flutter/issues/162)). ([08c9d23c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/08c9d23cbf3361cc63ce13ab20416d387991596a))
 - **FIX**: fixed issues with user session on android platform. ([937c9318](https://github.com/rudderlabs/rudder-sdk-flutter/commit/937c93188b920e9b64d435c03cfe60ec0a90f512))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**: update firebase SDKs to the latest version ([#191](https://github.com/rudderlabs/rudder-sdk-flutter/issues/191)). ([6b21414d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/6b21414d6cc48035784fbade21a68efea9a7b2ca))
 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))
 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))
 - **FEAT**: implemented user session support in iOS plugin. ([48a01dee](https://github.com/rudderlabs/rudder-sdk-flutter/commit/48a01deee3633152685f1bddf137ec6d3833157d))
 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))
 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_integration_firebase_flutter` - `v4.1.0`

 - **FEAT**: update firebase SDKs to the latest version ([#191](https://github.com/rudderlabs/rudder-sdk-flutter/issues/191)). ([6b21414d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/6b21414d6cc48035784fbade21a68efea9a7b2ca))

#### `rudder_sdk_flutter_monorepo` - `v4.1.0`

 - **FEAT**: update firebase SDKs to the latest version ([#191](https://github.com/rudderlabs/rudder-sdk-flutter/issues/191)). ([6b21414d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/6b21414d6cc48035784fbade21a68efea9a7b2ca))

## 4.1.0

 - **FEAT**: update firebase SDKs to the latest version ([#191](https://github.com/rudderlabs/rudder-sdk-flutter/issues/191)). ([6b21414d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/6b21414d6cc48035784fbade21a68efea9a7b2ca))


## 2024-10-23

### Changes

---

Packages with breaking changes:

 - [`rudder_integration_firebase_flutter` - `v4.0.0`](#rudder_integration_firebase_flutter---v400)
 - [`rudder_sdk_flutter_example` - `v0.1.0`](#rudder_sdk_flutter_example---v010)

Packages with other changes:

 - [`rudder_integration_adjust_flutter` - `v2.0.1`](#rudder_integration_adjust_flutter---v201)
 - [`rudder_integration_amplitude_flutter` - `v2.0.1`](#rudder_integration_amplitude_flutter---v201)
 - [`rudder_integration_appcenter_flutter` - `v2.0.1`](#rudder_integration_appcenter_flutter---v201)
 - [`rudder_integration_appsflyer_flutter` - `v1.1.15`](#rudder_integration_appsflyer_flutter---v1115)
 - [`rudder_integration_braze_flutter` - `v2.0.1`](#rudder_integration_braze_flutter---v201)
 - [`rudder_integration_kochava_flutter` - `v2.0.1`](#rudder_integration_kochava_flutter---v201)
 - [`rudder_integration_leanplum_flutter` - `v2.0.1`](#rudder_integration_leanplum_flutter---v201)
 - [`rudder_plugin_android` - `v3.0.1`](#rudder_plugin_android---v301)
 - [`rudder_plugin_db_encryption` - `v1.1.2`](#rudder_plugin_db_encryption---v112)
 - [`rudder_plugin_ios` - `v3.0.1`](#rudder_plugin_ios---v301)
 - [`rudder_plugin_web` - `v3.0.1`](#rudder_plugin_web---v301)
 - [`rudder_sdk_flutter` - `v3.0.1`](#rudder_sdk_flutter---v301)
 - [`rudder_sdk_flutter_monorepo` - `v4.0.1`](#rudder_sdk_flutter_monorepo---v401)

---

#### `rudder_integration_firebase_flutter` - `v4.0.0`

 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))
 - **FIX**: made Appcenter, Appsflyer, Firebase iOS Modules as static_frameworks. ([ee0fb3e3](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee0fb3e367528c732ffc01f339984ec15ae92a5e))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))
 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_sdk_flutter_example` - `v0.1.0`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: flutter android build issue ([#187](https://github.com/rudderlabs/rudder-sdk-flutter/issues/187)). ([0f3e21cc](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0f3e21cc5a74552d74fe13f43039f0f6d428a89c))
 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))
 - **FIX**: enable static framework setting in Kochava iOS Integration Podspec ([#166](https://github.com/rudderlabs/rudder-sdk-flutter/issues/166)). ([da517443](https://github.com/rudderlabs/rudder-sdk-flutter/commit/da517443dc52d912a9022f27c016bb918c760c10))
 - **FIX**: update the version of iOS SDK to address the Privacy Manifest issue ([#162](https://github.com/rudderlabs/rudder-sdk-flutter/issues/162)). ([08c9d23c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/08c9d23cbf3361cc63ce13ab20416d387991596a))
 - **FIX**: fixed issues with user session on android platform. ([937c9318](https://github.com/rudderlabs/rudder-sdk-flutter/commit/937c93188b920e9b64d435c03cfe60ec0a90f512))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))
 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))
 - **FEAT**: implemented user session support in iOS plugin. ([48a01dee](https://github.com/rudderlabs/rudder-sdk-flutter/commit/48a01deee3633152685f1bddf137ec6d3833157d))
 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))
 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_integration_adjust_flutter` - `v2.0.1`

 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))

#### `rudder_integration_amplitude_flutter` - `v2.0.1`

 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))

#### `rudder_integration_appcenter_flutter` - `v2.0.1`

 - **FIX**: flutter android build issue ([#187](https://github.com/rudderlabs/rudder-sdk-flutter/issues/187)). ([0f3e21cc](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0f3e21cc5a74552d74fe13f43039f0f6d428a89c))
 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))

#### `rudder_integration_appsflyer_flutter` - `v1.1.15`

 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))

#### `rudder_integration_braze_flutter` - `v2.0.1`

 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))

#### `rudder_integration_kochava_flutter` - `v2.0.1`

 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))

#### `rudder_integration_leanplum_flutter` - `v2.0.1`

 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))

#### `rudder_plugin_android` - `v3.0.1`

 - **FIX**: flutter android build issue ([#187](https://github.com/rudderlabs/rudder-sdk-flutter/issues/187)). ([0f3e21cc](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0f3e21cc5a74552d74fe13f43039f0f6d428a89c))
 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))

#### `rudder_plugin_db_encryption` - `v1.1.2`

 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))

#### `rudder_plugin_ios` - `v3.0.1`

 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))

#### `rudder_plugin_web` - `v3.0.1`

 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))

#### `rudder_sdk_flutter` - `v3.0.1`

 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))

#### `rudder_sdk_flutter_monorepo` - `v4.0.1`

 - **FIX**: flutter android build issue ([#187](https://github.com/rudderlabs/rudder-sdk-flutter/issues/187)). ([0f3e21cc](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0f3e21cc5a74552d74fe13f43039f0f6d428a89c))
 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))

## 4.0.1

 - **FIX**: flutter android build issue ([#187](https://github.com/rudderlabs/rudder-sdk-flutter/issues/187)). ([0f3e21cc](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0f3e21cc5a74552d74fe13f43039f0f6d428a89c))
 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))


## 2024-09-26

### Changes

---

Packages with breaking changes:

 - [`rudder_integration_adjust_flutter` - `v2.0.0`](#rudder_integration_adjust_flutter---v200)
 - [`rudder_integration_amplitude_flutter` - `v2.0.0`](#rudder_integration_amplitude_flutter---v200)
 - [`rudder_integration_appcenter_flutter` - `v2.0.0`](#rudder_integration_appcenter_flutter---v200)
 - [`rudder_integration_braze_flutter` - `v2.0.0`](#rudder_integration_braze_flutter---v200)
 - [`rudder_integration_firebase_flutter` - `v3.0.0`](#rudder_integration_firebase_flutter---v300)
 - [`rudder_integration_kochava_flutter` - `v2.0.0`](#rudder_integration_kochava_flutter---v200)
 - [`rudder_integration_leanplum_flutter` - `v2.0.0`](#rudder_integration_leanplum_flutter---v200)
 - [`rudder_plugin_android` - `v3.0.0`](#rudder_plugin_android---v300)
 - [`rudder_plugin_ios` - `v3.0.0`](#rudder_plugin_ios---v300)
 - [`rudder_plugin_web` - `v3.0.0`](#rudder_plugin_web---v300)
 - [`rudder_sdk_flutter` - `v3.0.0`](#rudder_sdk_flutter---v300)
 - [`rudder_sdk_flutter_example` - `v0.1.0`](#rudder_sdk_flutter_example---v010)
 - [`rudder_sdk_flutter_monorepo` - `v4.0.0`](#rudder_sdk_flutter_monorepo---v400)
 - [`rudder_sdk_flutter_platform_interface` - `v3.0.0`](#rudder_sdk_flutter_platform_interface---v300)

Packages with other changes:

 - [`rudder_plugin_db_encryption` - `v1.1.1`](#rudder_plugin_db_encryption---v111)
 - [`rudder_integration_appsflyer_flutter` - `v1.1.14`](#rudder_integration_appsflyer_flutter---v1114)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_plugin_db_encryption` - `v1.1.1`
 - `rudder_integration_appsflyer_flutter` - `v1.1.14`

---

#### `rudder_integration_adjust_flutter` - `v2.0.0`

 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_integration_amplitude_flutter` - `v2.0.0`

 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_integration_appcenter_flutter` - `v2.0.0`

 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_integration_braze_flutter` - `v2.0.0`

 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_integration_firebase_flutter` - `v3.0.0`

 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_integration_kochava_flutter` - `v2.0.0`

 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_integration_leanplum_flutter` - `v2.0.0`

 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_plugin_android` - `v3.0.0`

 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_plugin_ios` - `v3.0.0`

 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_plugin_web` - `v3.0.0`

 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_sdk_flutter` - `v3.0.0`

 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_sdk_flutter_example` - `v0.1.0`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: enable static framework setting in Kochava iOS Integration Podspec ([#166](https://github.com/rudderlabs/rudder-sdk-flutter/issues/166)). ([da517443](https://github.com/rudderlabs/rudder-sdk-flutter/commit/da517443dc52d912a9022f27c016bb918c760c10))
 - **FIX**: update the version of iOS SDK to address the Privacy Manifest issue ([#162](https://github.com/rudderlabs/rudder-sdk-flutter/issues/162)). ([08c9d23c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/08c9d23cbf3361cc63ce13ab20416d387991596a))
 - **FIX**: fixed issues with user session on android platform. ([937c9318](https://github.com/rudderlabs/rudder-sdk-flutter/commit/937c93188b920e9b64d435c03cfe60ec0a90f512))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))
 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))
 - **FEAT**: implemented user session support in iOS plugin. ([48a01dee](https://github.com/rudderlabs/rudder-sdk-flutter/commit/48a01deee3633152685f1bddf137ec6d3833157d))
 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))
 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_sdk_flutter_monorepo` - `v4.0.0`

 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

#### `rudder_sdk_flutter_platform_interface` - `v3.0.0`

 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

## 4.0.0

> Note: This release has breaking changes.

 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))


## 2024-08-19

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_integration_adjust_flutter` - `v1.3.0`](#rudder_integration_adjust_flutter---v130)
 - [`rudder_integration_amplitude_flutter` - `v1.3.0`](#rudder_integration_amplitude_flutter---v130)
 - [`rudder_integration_appcenter_flutter` - `v1.4.0`](#rudder_integration_appcenter_flutter---v140)
 - [`rudder_integration_braze_flutter` - `v1.3.0`](#rudder_integration_braze_flutter---v130)
 - [`rudder_integration_firebase_flutter` - `v2.3.0`](#rudder_integration_firebase_flutter---v230)
 - [`rudder_integration_kochava_flutter` - `v1.2.0`](#rudder_integration_kochava_flutter---v120)
 - [`rudder_integration_leanplum_flutter` - `v1.3.0`](#rudder_integration_leanplum_flutter---v130)
 - [`rudder_plugin_android` - `v2.9.0`](#rudder_plugin_android---v290)
 - [`rudder_plugin_db_encryption` - `v1.1.0`](#rudder_plugin_db_encryption---v110)
 - [`rudder_plugin_ios` - `v2.9.0`](#rudder_plugin_ios---v290)
 - [`rudder_plugin_web` - `v2.8.0`](#rudder_plugin_web---v280)
 - [`rudder_sdk_flutter` - `v2.10.0`](#rudder_sdk_flutter---v2100)
 - [`rudder_sdk_flutter_example` - `v0.0.1`](#rudder_sdk_flutter_example---v001)
 - [`rudder_sdk_flutter_monorepo` - `v3.9.0`](#rudder_sdk_flutter_monorepo---v390)
 - [`rudder_sdk_flutter_platform_interface` - `v2.9.0`](#rudder_sdk_flutter_platform_interface---v290)
 - [`rudder_integration_appsflyer_flutter` - `v1.1.13`](#rudder_integration_appsflyer_flutter---v1113)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_integration_appsflyer_flutter` - `v1.1.13`

---

#### `rudder_integration_adjust_flutter` - `v1.3.0`

 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))

#### `rudder_integration_amplitude_flutter` - `v1.3.0`

 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))

#### `rudder_integration_appcenter_flutter` - `v1.4.0`

 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))

#### `rudder_integration_braze_flutter` - `v1.3.0`

 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))

#### `rudder_integration_firebase_flutter` - `v2.3.0`

 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))

#### `rudder_integration_kochava_flutter` - `v1.2.0`

 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))

#### `rudder_integration_leanplum_flutter` - `v1.3.0`

 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))

#### `rudder_plugin_android` - `v2.9.0`

 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))

#### `rudder_plugin_db_encryption` - `v1.1.0`

 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))

#### `rudder_plugin_ios` - `v2.9.0`

 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))

#### `rudder_plugin_web` - `v2.8.0`

 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))

#### `rudder_sdk_flutter` - `v2.10.0`

 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))

#### `rudder_sdk_flutter_example` - `v0.0.1`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: enable static framework setting in Kochava iOS Integration Podspec ([#166](https://github.com/rudderlabs/rudder-sdk-flutter/issues/166)). ([da517443](https://github.com/rudderlabs/rudder-sdk-flutter/commit/da517443dc52d912a9022f27c016bb918c760c10))
 - **FIX**: update the version of iOS SDK to address the Privacy Manifest issue ([#162](https://github.com/rudderlabs/rudder-sdk-flutter/issues/162)). ([08c9d23c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/08c9d23cbf3361cc63ce13ab20416d387991596a))
 - **FIX**: fixed issues with user session on android platform. ([937c9318](https://github.com/rudderlabs/rudder-sdk-flutter/commit/937c93188b920e9b64d435c03cfe60ec0a90f512))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))
 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))
 - **FEAT**: implemented user session support in iOS plugin. ([48a01dee](https://github.com/rudderlabs/rudder-sdk-flutter/commit/48a01deee3633152685f1bddf137ec6d3833157d))
 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_sdk_flutter_monorepo` - `v3.9.0`

 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))

#### `rudder_sdk_flutter_platform_interface` - `v2.9.0`

 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))

## 3.9.0

 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))


## 2024-05-17

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_integration_kochava_flutter` - `v1.1.3`](#rudder_integration_kochava_flutter---v113)
 - [`rudder_sdk_flutter_example` - `v0.0.1`](#rudder_sdk_flutter_example---v001)
 - [`rudder_sdk_flutter_monorepo` - `v3.8.2`](#rudder_sdk_flutter_monorepo---v382)

---

#### `rudder_integration_kochava_flutter` - `v1.1.3`

 - **FIX**: enable static framework setting in Kochava iOS Integration Podspec ([#166](https://github.com/rudderlabs/rudder-sdk-flutter/issues/166)). ([da517443](https://github.com/rudderlabs/rudder-sdk-flutter/commit/da517443dc52d912a9022f27c016bb918c760c10))

#### `rudder_sdk_flutter_example` - `v0.0.1`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: enable static framework setting in Kochava iOS Integration Podspec ([#166](https://github.com/rudderlabs/rudder-sdk-flutter/issues/166)). ([da517443](https://github.com/rudderlabs/rudder-sdk-flutter/commit/da517443dc52d912a9022f27c016bb918c760c10))
 - **FIX**: update the version of iOS SDK to address the Privacy Manifest issue ([#162](https://github.com/rudderlabs/rudder-sdk-flutter/issues/162)). ([08c9d23c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/08c9d23cbf3361cc63ce13ab20416d387991596a))
 - **FIX**: fixed issues with user session on android platform. ([937c9318](https://github.com/rudderlabs/rudder-sdk-flutter/commit/937c93188b920e9b64d435c03cfe60ec0a90f512))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))
 - **FEAT**: implemented user session support in iOS plugin. ([48a01dee](https://github.com/rudderlabs/rudder-sdk-flutter/commit/48a01deee3633152685f1bddf137ec6d3833157d))
 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_sdk_flutter_monorepo` - `v3.8.2`

 - **FIX**: enable static framework setting in Kochava iOS Integration Podspec ([#166](https://github.com/rudderlabs/rudder-sdk-flutter/issues/166)). ([da517443](https://github.com/rudderlabs/rudder-sdk-flutter/commit/da517443dc52d912a9022f27c016bb918c760c10))

## 3.8.2

 - **FIX**: enable static framework setting in Kochava iOS Integration Podspec ([#166](https://github.com/rudderlabs/rudder-sdk-flutter/issues/166)). ([da517443](https://github.com/rudderlabs/rudder-sdk-flutter/commit/da517443dc52d912a9022f27c016bb918c760c10))


## 2024-04-24

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_plugin_ios` - `v2.8.1`](#rudder_plugin_ios---v281)
 - [`rudder_sdk_flutter_example` - `v0.0.1`](#rudder_sdk_flutter_example---v001)
 - [`rudder_sdk_flutter_monorepo` - `v3.8.1`](#rudder_sdk_flutter_monorepo---v381)
 - [`rudder_sdk_flutter` - `v2.9.2`](#rudder_sdk_flutter---v292)
 - [`rudder_integration_firebase_flutter` - `v2.2.2`](#rudder_integration_firebase_flutter---v222)
 - [`rudder_integration_braze_flutter` - `v1.2.2`](#rudder_integration_braze_flutter---v122)
 - [`rudder_integration_appcenter_flutter` - `v1.3.2`](#rudder_integration_appcenter_flutter---v132)
 - [`rudder_plugin_db_encryption` - `v1.0.6`](#rudder_plugin_db_encryption---v106)
 - [`rudder_integration_leanplum_flutter` - `v1.2.2`](#rudder_integration_leanplum_flutter---v122)
 - [`rudder_integration_adjust_flutter` - `v1.2.2`](#rudder_integration_adjust_flutter---v122)
 - [`rudder_integration_kochava_flutter` - `v1.1.2`](#rudder_integration_kochava_flutter---v112)
 - [`rudder_integration_amplitude_flutter` - `v1.2.2`](#rudder_integration_amplitude_flutter---v122)
 - [`rudder_integration_appsflyer_flutter` - `v1.1.12`](#rudder_integration_appsflyer_flutter---v1112)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_sdk_flutter` - `v2.9.2`
 - `rudder_integration_firebase_flutter` - `v2.2.2`
 - `rudder_integration_braze_flutter` - `v1.2.2`
 - `rudder_integration_appcenter_flutter` - `v1.3.2`
 - `rudder_plugin_db_encryption` - `v1.0.6`
 - `rudder_integration_leanplum_flutter` - `v1.2.2`
 - `rudder_integration_adjust_flutter` - `v1.2.2`
 - `rudder_integration_kochava_flutter` - `v1.1.2`
 - `rudder_integration_amplitude_flutter` - `v1.2.2`
 - `rudder_integration_appsflyer_flutter` - `v1.1.12`

---

#### `rudder_plugin_ios` - `v2.8.1`

 - **FIX**: update the version of iOS SDK to address the Privacy Manifest issue ([#162](https://github.com/rudderlabs/rudder-sdk-flutter/issues/162)). ([08c9d23c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/08c9d23cbf3361cc63ce13ab20416d387991596a))

#### `rudder_sdk_flutter_example` - `v0.0.1`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: update the version of iOS SDK to address the Privacy Manifest issue ([#162](https://github.com/rudderlabs/rudder-sdk-flutter/issues/162)). ([08c9d23c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/08c9d23cbf3361cc63ce13ab20416d387991596a))
 - **FIX**: fixed issues with user session on android platform. ([937c9318](https://github.com/rudderlabs/rudder-sdk-flutter/commit/937c93188b920e9b64d435c03cfe60ec0a90f512))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))
 - **FEAT**: implemented user session support in iOS plugin. ([48a01dee](https://github.com/rudderlabs/rudder-sdk-flutter/commit/48a01deee3633152685f1bddf137ec6d3833157d))
 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_sdk_flutter_monorepo` - `v3.8.1`

 - **FIX**: update the version of iOS SDK to address the Privacy Manifest issue ([#162](https://github.com/rudderlabs/rudder-sdk-flutter/issues/162)). ([08c9d23c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/08c9d23cbf3361cc63ce13ab20416d387991596a))

## 3.8.1

 - **FIX**: update the version of iOS SDK to address the Privacy Manifest issue ([#162](https://github.com/rudderlabs/rudder-sdk-flutter/issues/162)). ([08c9d23c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/08c9d23cbf3361cc63ce13ab20416d387991596a))


## 2024-04-05

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_plugin_web` - `v2.7.0`](#rudder_plugin_web---v270)
 - [`rudder_sdk_flutter_example` - `v0.0.1`](#rudder_sdk_flutter_example---v001)
 - [`rudder_sdk_flutter_monorepo` - `v3.8.0`](#rudder_sdk_flutter_monorepo---v380)
 - [`rudder_sdk_flutter` - `v2.9.1`](#rudder_sdk_flutter---v291)
 - [`rudder_integration_firebase_flutter` - `v2.2.1`](#rudder_integration_firebase_flutter---v221)
 - [`rudder_integration_braze_flutter` - `v1.2.1`](#rudder_integration_braze_flutter---v121)
 - [`rudder_integration_appcenter_flutter` - `v1.3.1`](#rudder_integration_appcenter_flutter---v131)
 - [`rudder_plugin_db_encryption` - `v1.0.5`](#rudder_plugin_db_encryption---v105)
 - [`rudder_integration_leanplum_flutter` - `v1.2.1`](#rudder_integration_leanplum_flutter---v121)
 - [`rudder_integration_adjust_flutter` - `v1.2.1`](#rudder_integration_adjust_flutter---v121)
 - [`rudder_integration_kochava_flutter` - `v1.1.1`](#rudder_integration_kochava_flutter---v111)
 - [`rudder_integration_amplitude_flutter` - `v1.2.1`](#rudder_integration_amplitude_flutter---v121)
 - [`rudder_integration_appsflyer_flutter` - `v1.1.11`](#rudder_integration_appsflyer_flutter---v1111)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_sdk_flutter` - `v2.9.1`
 - `rudder_integration_firebase_flutter` - `v2.2.1`
 - `rudder_integration_braze_flutter` - `v1.2.1`
 - `rudder_integration_appcenter_flutter` - `v1.3.1`
 - `rudder_plugin_db_encryption` - `v1.0.5`
 - `rudder_integration_leanplum_flutter` - `v1.2.1`
 - `rudder_integration_adjust_flutter` - `v1.2.1`
 - `rudder_integration_kochava_flutter` - `v1.1.1`
 - `rudder_integration_amplitude_flutter` - `v1.2.1`
 - `rudder_integration_appsflyer_flutter` - `v1.1.11`

---

#### `rudder_plugin_web` - `v2.7.0`

 - **FEAT**: upgraded the dependency version of js in web plugin. ([cb67f7c5](https://github.com/rudderlabs/rudder-sdk-flutter/commit/cb67f7c5818fb716da69f77f836ed873f63a3e0a))

#### `rudder_sdk_flutter_example` - `v0.0.1`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: fixed issues with user session on android platform. ([937c9318](https://github.com/rudderlabs/rudder-sdk-flutter/commit/937c93188b920e9b64d435c03cfe60ec0a90f512))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))
 - **FEAT**: implemented user session support in iOS plugin. ([48a01dee](https://github.com/rudderlabs/rudder-sdk-flutter/commit/48a01deee3633152685f1bddf137ec6d3833157d))
 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_sdk_flutter_monorepo` - `v3.8.0`

 - **FEAT**: upgraded the dependency version of js in web plugin. ([cb67f7c5](https://github.com/rudderlabs/rudder-sdk-flutter/commit/cb67f7c5818fb716da69f77f836ed873f63a3e0a))

## 3.8.0

 - **FEAT**: upgraded the dependency version of js in web plugin. ([cb67f7c5](https://github.com/rudderlabs/rudder-sdk-flutter/commit/cb67f7c5818fb716da69f77f836ed873f63a3e0a))


## 2024-02-26

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_integration_adjust_flutter` - `v1.2.0`](#rudder_integration_adjust_flutter---v120)
 - [`rudder_integration_amplitude_flutter` - `v1.2.0`](#rudder_integration_amplitude_flutter---v120)
 - [`rudder_integration_appcenter_flutter` - `v1.3.0`](#rudder_integration_appcenter_flutter---v130)
 - [`rudder_integration_braze_flutter` - `v1.2.0`](#rudder_integration_braze_flutter---v120)
 - [`rudder_integration_firebase_flutter` - `v2.2.0`](#rudder_integration_firebase_flutter---v220)
 - [`rudder_integration_kochava_flutter` - `v1.1.0`](#rudder_integration_kochava_flutter---v110)
 - [`rudder_integration_leanplum_flutter` - `v1.2.0`](#rudder_integration_leanplum_flutter---v120)
 - [`rudder_plugin_android` - `v2.8.0`](#rudder_plugin_android---v280)
 - [`rudder_plugin_ios` - `v2.8.0`](#rudder_plugin_ios---v280)
 - [`rudder_plugin_web` - `v2.6.0`](#rudder_plugin_web---v260)
 - [`rudder_sdk_flutter` - `v2.9.0`](#rudder_sdk_flutter---v290)
 - [`rudder_sdk_flutter_example` - `v0.0.1`](#rudder_sdk_flutter_example---v001)
 - [`rudder_sdk_flutter_monorepo` - `v3.7.0`](#rudder_sdk_flutter_monorepo---v370)
 - [`rudder_plugin_db_encryption` - `v1.0.4`](#rudder_plugin_db_encryption---v104)
 - [`rudder_integration_appsflyer_flutter` - `v1.1.10`](#rudder_integration_appsflyer_flutter---v1110)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_plugin_db_encryption` - `v1.0.4`
 - `rudder_integration_appsflyer_flutter` - `v1.1.10`

---

#### `rudder_integration_adjust_flutter` - `v1.2.0`

 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))

#### `rudder_integration_amplitude_flutter` - `v1.2.0`

 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))

#### `rudder_integration_appcenter_flutter` - `v1.3.0`

 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))

#### `rudder_integration_braze_flutter` - `v1.2.0`

 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))

#### `rudder_integration_firebase_flutter` - `v2.2.0`

 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))

#### `rudder_integration_kochava_flutter` - `v1.1.0`

 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))

#### `rudder_integration_leanplum_flutter` - `v1.2.0`

 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))

#### `rudder_plugin_android` - `v2.8.0`

 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))

#### `rudder_plugin_ios` - `v2.8.0`

 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))

#### `rudder_plugin_web` - `v2.6.0`

 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))

#### `rudder_sdk_flutter` - `v2.9.0`

 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))

#### `rudder_sdk_flutter_example` - `v0.0.1`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: fixed issues with user session on android platform. ([937c9318](https://github.com/rudderlabs/rudder-sdk-flutter/commit/937c93188b920e9b64d435c03cfe60ec0a90f512))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))
 - **FEAT**: implemented user session support in iOS plugin. ([48a01dee](https://github.com/rudderlabs/rudder-sdk-flutter/commit/48a01deee3633152685f1bddf137ec6d3833157d))
 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_sdk_flutter_monorepo` - `v3.7.0`

 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))

## 3.7.0

 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))


## 2023-12-20

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_plugin_android` - `v2.7.0`](#rudder_plugin_android---v270)
 - [`rudder_plugin_db_encryption` - `v1.0.3`](#rudder_plugin_db_encryption---v103)
 - [`rudder_plugin_ios` - `v2.7.0`](#rudder_plugin_ios---v270)
 - [`rudder_sdk_flutter` - `v2.8.0`](#rudder_sdk_flutter---v280)
 - [`rudder_sdk_flutter_example` - `v0.0.1`](#rudder_sdk_flutter_example---v001)
 - [`rudder_sdk_flutter_monorepo` - `v3.6.0`](#rudder_sdk_flutter_monorepo---v360)
 - [`rudder_sdk_flutter_platform_interface` - `v2.8.0`](#rudder_sdk_flutter_platform_interface---v280)
 - [`rudder_integration_firebase_flutter` - `v2.1.4`](#rudder_integration_firebase_flutter---v214)
 - [`rudder_integration_braze_flutter` - `v1.1.4`](#rudder_integration_braze_flutter---v114)
 - [`rudder_integration_appcenter_flutter` - `v1.2.4`](#rudder_integration_appcenter_flutter---v124)
 - [`rudder_integration_leanplum_flutter` - `v1.1.4`](#rudder_integration_leanplum_flutter---v114)
 - [`rudder_integration_adjust_flutter` - `v1.1.4`](#rudder_integration_adjust_flutter---v114)
 - [`rudder_integration_amplitude_flutter` - `v1.1.4`](#rudder_integration_amplitude_flutter---v114)
 - [`rudder_integration_appsflyer_flutter` - `v1.1.9`](#rudder_integration_appsflyer_flutter---v119)
 - [`rudder_plugin_web` - `v2.5.1`](#rudder_plugin_web---v251)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_integration_firebase_flutter` - `v2.1.4`
 - `rudder_integration_braze_flutter` - `v1.1.4`
 - `rudder_integration_appcenter_flutter` - `v1.2.4`
 - `rudder_integration_leanplum_flutter` - `v1.1.4`
 - `rudder_integration_adjust_flutter` - `v1.1.4`
 - `rudder_integration_amplitude_flutter` - `v1.1.4`
 - `rudder_integration_appsflyer_flutter` - `v1.1.9`
 - `rudder_plugin_web` - `v2.5.1`

---

#### `rudder_plugin_android` - `v2.7.0`

 - **FEAT**: added support for configuring gzip compression of the payload to data plane. ([31823a24](https://github.com/rudderlabs/rudder-sdk-flutter/commit/31823a246920a77f50e0011d07ec5c822ca79c02))

#### `rudder_plugin_db_encryption` - `v1.0.3`

 - **FIX**: fixed db encryption plugin import error when linking as static library. ([43241255](https://github.com/rudderlabs/rudder-sdk-flutter/commit/43241255a67f4db12f398c658a4d77d2ddbcfe92))

#### `rudder_plugin_ios` - `v2.7.0`

 - **FEAT**: added support for configuring gzip compression of the payload to data plane. ([31823a24](https://github.com/rudderlabs/rudder-sdk-flutter/commit/31823a246920a77f50e0011d07ec5c822ca79c02))

#### `rudder_sdk_flutter` - `v2.8.0`

 - **FEAT**: added support for configuring gzip compression of the payload to data plane. ([31823a24](https://github.com/rudderlabs/rudder-sdk-flutter/commit/31823a246920a77f50e0011d07ec5c822ca79c02))

#### `rudder_sdk_flutter_example` - `v0.0.1`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: fixed issues with user session on android platform. ([937c9318](https://github.com/rudderlabs/rudder-sdk-flutter/commit/937c93188b920e9b64d435c03cfe60ec0a90f512))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**: implemented user session support in iOS plugin. ([48a01dee](https://github.com/rudderlabs/rudder-sdk-flutter/commit/48a01deee3633152685f1bddf137ec6d3833157d))
 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_sdk_flutter_monorepo` - `v3.6.0`

 - **FIX**: fixed db encryption plugin import error when linking as static library. ([43241255](https://github.com/rudderlabs/rudder-sdk-flutter/commit/43241255a67f4db12f398c658a4d77d2ddbcfe92))
 - **FEAT**: added support for configuring gzip compression of the payload to data plane. ([31823a24](https://github.com/rudderlabs/rudder-sdk-flutter/commit/31823a246920a77f50e0011d07ec5c822ca79c02))

#### `rudder_sdk_flutter_platform_interface` - `v2.8.0`

 - **FEAT**: added support for configuring gzip compression of the payload to data plane. ([31823a24](https://github.com/rudderlabs/rudder-sdk-flutter/commit/31823a246920a77f50e0011d07ec5c822ca79c02))

## 3.6.0

 - **FIX**: fixed db encryption plugin import error when linking as static library. ([43241255](https://github.com/rudderlabs/rudder-sdk-flutter/commit/43241255a67f4db12f398c658a4d77d2ddbcfe92))
 - **FEAT**: added support for configuring gzip compression of the payload to data plane. ([31823a24](https://github.com/rudderlabs/rudder-sdk-flutter/commit/31823a246920a77f50e0011d07ec5c822ca79c02))


## 2023-12-07

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_plugin_android` - `v2.6.0`](#rudder_plugin_android---v260)
 - [`rudder_plugin_ios` - `v2.6.0`](#rudder_plugin_ios---v260)
 - [`rudder_plugin_web` - `v2.5.0`](#rudder_plugin_web---v250)
 - [`rudder_sdk_flutter` - `v2.7.0`](#rudder_sdk_flutter---v270)
 - [`rudder_sdk_flutter_example` - `v0.0.1`](#rudder_sdk_flutter_example---v001)
 - [`rudder_sdk_flutter_monorepo` - `v3.5.0`](#rudder_sdk_flutter_monorepo---v350)
 - [`rudder_sdk_flutter_platform_interface` - `v2.7.0`](#rudder_sdk_flutter_platform_interface---v270)
 - [`rudder_integration_firebase_flutter` - `v2.1.3`](#rudder_integration_firebase_flutter---v213)
 - [`rudder_integration_braze_flutter` - `v1.1.3`](#rudder_integration_braze_flutter---v113)
 - [`rudder_integration_appcenter_flutter` - `v1.2.3`](#rudder_integration_appcenter_flutter---v123)
 - [`rudder_plugin_db_encryption` - `v1.0.2`](#rudder_plugin_db_encryption---v102)
 - [`rudder_integration_leanplum_flutter` - `v1.1.3`](#rudder_integration_leanplum_flutter---v113)
 - [`rudder_integration_adjust_flutter` - `v1.1.3`](#rudder_integration_adjust_flutter---v113)
 - [`rudder_integration_amplitude_flutter` - `v1.1.3`](#rudder_integration_amplitude_flutter---v113)
 - [`rudder_integration_appsflyer_flutter` - `v1.1.8`](#rudder_integration_appsflyer_flutter---v118)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_integration_firebase_flutter` - `v2.1.3`
 - `rudder_integration_braze_flutter` - `v1.1.3`
 - `rudder_integration_appcenter_flutter` - `v1.2.3`
 - `rudder_plugin_db_encryption` - `v1.0.2`
 - `rudder_integration_leanplum_flutter` - `v1.1.3`
 - `rudder_integration_adjust_flutter` - `v1.1.3`
 - `rudder_integration_amplitude_flutter` - `v1.1.3`
 - `rudder_integration_appsflyer_flutter` - `v1.1.8`

---

#### `rudder_plugin_android` - `v2.6.0`

 - **FIX**: fixed un-necessary migration preferences from native to flutter bridge. ([7d5c455d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7d5c455d3e73b6a0c93242bf149c97eed7cf80ec))
 - **FIX**: fixed issues with user session on android platform. ([937c9318](https://github.com/rudderlabs/rudder-sdk-flutter/commit/937c93188b920e9b64d435c03cfe60ec0a90f512))
 - **FEAT**: added api to get session id. ([73944370](https://github.com/rudderlabs/rudder-sdk-flutter/commit/73944370f3dab43b776c32900186dc92d9a58078))
 - **FEAT**: auto recording screen views as well on the Flutter-Android Bridge and minor improvements. ([595913e1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/595913e121db8e0e1e5e8cf62dc786be11a1fefd))
 - **FEAT**: added initial changes for user session feature on android platform. ([07a03d39](https://github.com/rudderlabs/rudder-sdk-flutter/commit/07a03d39574001c21ba2e9eb75d7194636868b59))

#### `rudder_plugin_ios` - `v2.6.0`

 - **FEAT**: added api to get session id. ([73944370](https://github.com/rudderlabs/rudder-sdk-flutter/commit/73944370f3dab43b776c32900186dc92d9a58078))
 - **FEAT**: reading sessionTimeOutMillis on iOS platform. ([1d81844a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/1d81844af738fc803caf6d1014e5203eda150ff0))
 - **FEAT**: implemented user session support in iOS plugin. ([48a01dee](https://github.com/rudderlabs/rudder-sdk-flutter/commit/48a01deee3633152685f1bddf137ec6d3833157d))

#### `rudder_plugin_web` - `v2.5.0`

 - **FEAT**: added api to get session id. ([73944370](https://github.com/rudderlabs/rudder-sdk-flutter/commit/73944370f3dab43b776c32900186dc92d9a58078))
 - **FEAT**: added initial changes for user session feature on web platform. ([9844c370](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9844c3705ae0a80c3e378e0396fa32301f7b1932))

#### `rudder_sdk_flutter` - `v2.7.0`

 - **FEAT**: added api to get session id. ([73944370](https://github.com/rudderlabs/rudder-sdk-flutter/commit/73944370f3dab43b776c32900186dc92d9a58078))
 - **FEAT**: added support for user session in flutter plugin. ([2ef6f8e9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/2ef6f8e9a78523fe0bb1fe8289fbb47a971210f0))

#### `rudder_sdk_flutter_example` - `v0.0.1`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: fixed issues with user session on android platform. ([937c9318](https://github.com/rudderlabs/rudder-sdk-flutter/commit/937c93188b920e9b64d435c03cfe60ec0a90f512))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**: implemented user session support in iOS plugin. ([48a01dee](https://github.com/rudderlabs/rudder-sdk-flutter/commit/48a01deee3633152685f1bddf137ec6d3833157d))
 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_sdk_flutter_monorepo` - `v3.5.0`

 - **FIX**: fixed default value for session timeout in millis for web platform to 30 mins. ([3c0cca02](https://github.com/rudderlabs/rudder-sdk-flutter/commit/3c0cca02cc6cae682f2dfdd94c8bb66a92811423))
 - **FIX**: fixed un-necessary migration preferences from native to flutter bridge. ([7d5c455d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7d5c455d3e73b6a0c93242bf149c97eed7cf80ec))
 - **FIX**: updated default session time out for mobile platforms. ([761b5ce0](https://github.com/rudderlabs/rudder-sdk-flutter/commit/761b5ce0cf6d740523a64bf4c21be13fad284406))
 - **FIX**: fixed issues with user session on android platform. ([937c9318](https://github.com/rudderlabs/rudder-sdk-flutter/commit/937c93188b920e9b64d435c03cfe60ec0a90f512))
 - **FIX**: upgraded watcher to 1.1.0 to fix pre-commit-hook build issues. ([8894f826](https://github.com/rudderlabs/rudder-sdk-flutter/commit/8894f82664eb50eed32d634743a4307e049c668e))
 - **FEAT**: added api to get session id. ([73944370](https://github.com/rudderlabs/rudder-sdk-flutter/commit/73944370f3dab43b776c32900186dc92d9a58078))
 - **FEAT**: reading sessionTimeOutMillis on iOS platform. ([1d81844a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/1d81844af738fc803caf6d1014e5203eda150ff0))
 - **FEAT**: auto recording screen views as well on the Flutter-Android Bridge and minor improvements. ([595913e1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/595913e121db8e0e1e5e8cf62dc786be11a1fefd))
 - **FEAT**: added support for different session configuration between mobile and web platforms. ([ede1ff3d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ede1ff3d4a651655818b572ff16403640ed25845))
 - **FEAT**: added initial changes for user session feature on web platform. ([9844c370](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9844c3705ae0a80c3e378e0396fa32301f7b1932))
 - **FEAT**: added initial changes for user session feature on android platform. ([07a03d39](https://github.com/rudderlabs/rudder-sdk-flutter/commit/07a03d39574001c21ba2e9eb75d7194636868b59))
 - **FEAT**: implemented user session support in iOS plugin. ([48a01dee](https://github.com/rudderlabs/rudder-sdk-flutter/commit/48a01deee3633152685f1bddf137ec6d3833157d))
 - **FEAT**: added support for user session in flutter plugin. ([2ef6f8e9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/2ef6f8e9a78523fe0bb1fe8289fbb47a971210f0))

#### `rudder_sdk_flutter_platform_interface` - `v2.7.0`

 - **FIX**: fixed default value for session timeout in millis for web platform to 30 mins. ([3c0cca02](https://github.com/rudderlabs/rudder-sdk-flutter/commit/3c0cca02cc6cae682f2dfdd94c8bb66a92811423))
 - **FIX**: updated default session time out for mobile platforms. ([761b5ce0](https://github.com/rudderlabs/rudder-sdk-flutter/commit/761b5ce0cf6d740523a64bf4c21be13fad284406))
 - **FEAT**: added api to get session id. ([73944370](https://github.com/rudderlabs/rudder-sdk-flutter/commit/73944370f3dab43b776c32900186dc92d9a58078))
 - **FEAT**: added support for different session configuration between mobile and web platforms. ([ede1ff3d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ede1ff3d4a651655818b572ff16403640ed25845))
 - **FEAT**: added support for user session in flutter plugin. ([2ef6f8e9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/2ef6f8e9a78523fe0bb1fe8289fbb47a971210f0))

## 3.5.0

 - **FIX**: fixed default value for session timeout in millis for web platform to 30 mins. ([3c0cca02](https://github.com/rudderlabs/rudder-sdk-flutter/commit/3c0cca02cc6cae682f2dfdd94c8bb66a92811423))
 - **FIX**: fixed un-necessary migration preferences from native to flutter bridge. ([7d5c455d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7d5c455d3e73b6a0c93242bf149c97eed7cf80ec))
 - **FIX**: updated default session time out for mobile platforms. ([761b5ce0](https://github.com/rudderlabs/rudder-sdk-flutter/commit/761b5ce0cf6d740523a64bf4c21be13fad284406))
 - **FIX**: fixed issues with user session on android platform. ([937c9318](https://github.com/rudderlabs/rudder-sdk-flutter/commit/937c93188b920e9b64d435c03cfe60ec0a90f512))
 - **FIX**: upgraded watcher to 1.1.0 to fix pre-commit-hook build issues. ([8894f826](https://github.com/rudderlabs/rudder-sdk-flutter/commit/8894f82664eb50eed32d634743a4307e049c668e))
 - **FEAT**: added api to get session id. ([73944370](https://github.com/rudderlabs/rudder-sdk-flutter/commit/73944370f3dab43b776c32900186dc92d9a58078))
 - **FEAT**: reading sessionTimeOutMillis on iOS platform. ([1d81844a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/1d81844af738fc803caf6d1014e5203eda150ff0))
 - **FEAT**: auto recording screen views as well on the Flutter-Android Bridge and minor improvements. ([595913e1](https://github.com/rudderlabs/rudder-sdk-flutter/commit/595913e121db8e0e1e5e8cf62dc786be11a1fefd))
 - **FEAT**: added support for different session configuration between mobile and web platforms. ([ede1ff3d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ede1ff3d4a651655818b572ff16403640ed25845))
 - **FEAT**: added initial changes for user session feature on web platform. ([9844c370](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9844c3705ae0a80c3e378e0396fa32301f7b1932))
 - **FEAT**: added initial changes for user session feature on android platform. ([07a03d39](https://github.com/rudderlabs/rudder-sdk-flutter/commit/07a03d39574001c21ba2e9eb75d7194636868b59))
 - **FEAT**: implemented user session support in iOS plugin. ([48a01dee](https://github.com/rudderlabs/rudder-sdk-flutter/commit/48a01deee3633152685f1bddf137ec6d3833157d))
 - **FEAT**: added support for user session in flutter plugin. ([2ef6f8e9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/2ef6f8e9a78523fe0bb1fe8289fbb47a971210f0))


## 2023-10-10

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_integration_appcenter_flutter` - `v1.2.2`](#rudder_integration_appcenter_flutter---v122)
 - [`rudder_integration_appsflyer_flutter` - `v1.1.7`](#rudder_integration_appsflyer_flutter---v117)
 - [`rudder_integration_braze_flutter` - `v1.1.2`](#rudder_integration_braze_flutter---v112)
 - [`rudder_integration_firebase_flutter` - `v2.1.2`](#rudder_integration_firebase_flutter---v212)
 - [`rudder_plugin_android` - `v2.5.0`](#rudder_plugin_android---v250)
 - [`rudder_plugin_db_encryption` - `v1.0.1`](#rudder_plugin_db_encryption---v101)
 - [`rudder_plugin_ios` - `v2.5.0`](#rudder_plugin_ios---v250)
 - [`rudder_sdk_flutter` - `v2.6.0`](#rudder_sdk_flutter---v260)
 - [`rudder_sdk_flutter_example` - `v0.0.1`](#rudder_sdk_flutter_example---v001)
 - [`rudder_sdk_flutter_monorepo` - `v3.4.0`](#rudder_sdk_flutter_monorepo---v340)
 - [`rudder_sdk_flutter_platform_interface` - `v2.6.0`](#rudder_sdk_flutter_platform_interface---v260)
 - [`rudder_integration_leanplum_flutter` - `v1.1.2`](#rudder_integration_leanplum_flutter---v112)
 - [`rudder_integration_adjust_flutter` - `v1.1.2`](#rudder_integration_adjust_flutter---v112)
 - [`rudder_integration_amplitude_flutter` - `v1.1.2`](#rudder_integration_amplitude_flutter---v112)
 - [`rudder_plugin_web` - `v2.4.1`](#rudder_plugin_web---v241)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_integration_leanplum_flutter` - `v1.1.2`
 - `rudder_integration_adjust_flutter` - `v1.1.2`
 - `rudder_integration_amplitude_flutter` - `v1.1.2`
 - `rudder_plugin_web` - `v2.4.1`

---

#### `rudder_integration_appcenter_flutter` - `v1.2.2`

 - **FIX**: made Appcenter, Appsflyer, Firebase iOS Modules as static_frameworks. ([ee0fb3e3](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee0fb3e367528c732ffc01f339984ec15ae92a5e))

#### `rudder_integration_appsflyer_flutter` - `v1.1.7`

 - **FIX**: made Appcenter, Appsflyer, Firebase iOS Modules as static_frameworks. ([ee0fb3e3](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee0fb3e367528c732ffc01f339984ec15ae92a5e))

#### `rudder_integration_braze_flutter` - `v1.1.2`

 - **FIX**: made Braze Device Mode iOS module as a static_framework. ([011d0cb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/011d0cb78cf6492d277b2676dd38f9a3404ba11c))

#### `rudder_integration_firebase_flutter` - `v2.1.2`

 - **FIX**: made Appcenter, Appsflyer, Firebase iOS Modules as static_frameworks. ([ee0fb3e3](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee0fb3e367528c732ffc01f339984ec15ae92a5e))

#### `rudder_plugin_android` - `v2.5.0`

 - **FEAT**: added support for db encryption plugin across android, iOS, core plugin. ([90cbb7ea](https://github.com/rudderlabs/rudder-sdk-flutter/commit/90cbb7eaf5b767f57bf92d49863653fe6432fb97))

#### `rudder_plugin_db_encryption` - `v1.0.1`

 - **FIX**: changed rudder import header in dbencryption plugin. ([819e9253](https://github.com/rudderlabs/rudder-sdk-flutter/commit/819e925309ef365330406299128446927dea6427))

#### `rudder_plugin_ios` - `v2.5.0`

 - **FEAT**: added support for db encryption plugin across android, iOS, core plugin. ([90cbb7ea](https://github.com/rudderlabs/rudder-sdk-flutter/commit/90cbb7eaf5b767f57bf92d49863653fe6432fb97))

#### `rudder_sdk_flutter` - `v2.6.0`

 - **FEAT**: added support for db encryption plugin across android, iOS, core plugin. ([0ff4f304](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0ff4f30414dbdaa0c7f336c70ebfb32c0cfcf273))

#### `rudder_sdk_flutter_example` - `v0.0.1`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_sdk_flutter_monorepo` - `v3.4.0`

 - **FIX**: changed rudder import header in dbencryption plugin. ([819e9253](https://github.com/rudderlabs/rudder-sdk-flutter/commit/819e925309ef365330406299128446927dea6427))
 - **FIX**: made Braze Device Mode iOS module as a static_framework. ([011d0cb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/011d0cb78cf6492d277b2676dd38f9a3404ba11c))
 - **FIX**: made Appcenter, Appsflyer, Firebase iOS Modules as static_frameworks. ([ee0fb3e3](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee0fb3e367528c732ffc01f339984ec15ae92a5e))
 - **FEAT**: added support for db encryption plugin across android, iOS, core plugin. ([0ff4f304](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0ff4f30414dbdaa0c7f336c70ebfb32c0cfcf273))
 - **FEAT**: added support for db encryption plugin across android, iOS, core plugin. ([90cbb7ea](https://github.com/rudderlabs/rudder-sdk-flutter/commit/90cbb7eaf5b767f57bf92d49863653fe6432fb97))
 - **FEAT**: added new package for db encryption feature. ([5ab24c91](https://github.com/rudderlabs/rudder-sdk-flutter/commit/5ab24c9132f788da8b30a5a3252dad2a5d278221))

#### `rudder_sdk_flutter_platform_interface` - `v2.6.0`

 - **FEAT**: added support for db encryption plugin across android, iOS, core plugin. ([90cbb7ea](https://github.com/rudderlabs/rudder-sdk-flutter/commit/90cbb7eaf5b767f57bf92d49863653fe6432fb97))

## 3.4.0

 - **FIX**: changed rudder import header in dbencryption plugin. ([819e9253](https://github.com/rudderlabs/rudder-sdk-flutter/commit/819e925309ef365330406299128446927dea6427))
 - **FIX**: made Braze Device Mode iOS module as a static_framework. ([011d0cb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/011d0cb78cf6492d277b2676dd38f9a3404ba11c))
 - **FIX**: made Appcenter, Appsflyer, Firebase iOS Modules as static_frameworks. ([ee0fb3e3](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee0fb3e367528c732ffc01f339984ec15ae92a5e))
 - **FEAT**: added support for db encryption plugin across android, iOS, core plugin. ([0ff4f304](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0ff4f30414dbdaa0c7f336c70ebfb32c0cfcf273))
 - **FEAT**: added support for db encryption plugin across android, iOS, core plugin. ([90cbb7ea](https://github.com/rudderlabs/rudder-sdk-flutter/commit/90cbb7eaf5b767f57bf92d49863653fe6432fb97))
 - **FEAT**: added new package for db encryption feature. ([5ab24c91](https://github.com/rudderlabs/rudder-sdk-flutter/commit/5ab24c9132f788da8b30a5a3252dad2a5d278221))


## 2023-09-21

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_plugin_android` - `v2.4.1`](#rudder_plugin_android---v241)
 - [`rudder_plugin_ios` - `v2.4.1`](#rudder_plugin_ios---v241)
 - [`rudder_sdk_flutter_example` - `v0.0.1`](#rudder_sdk_flutter_example---v001)
 - [`rudder_sdk_flutter_monorepo` - `v3.3.1`](#rudder_sdk_flutter_monorepo---v331)
 - [`rudder_sdk_flutter` - `v2.5.1`](#rudder_sdk_flutter---v251)
 - [`rudder_integration_firebase_flutter` - `v2.1.1`](#rudder_integration_firebase_flutter---v211)
 - [`rudder_integration_braze_flutter` - `v1.1.1`](#rudder_integration_braze_flutter---v111)
 - [`rudder_integration_appcenter_flutter` - `v1.2.1`](#rudder_integration_appcenter_flutter---v121)
 - [`rudder_integration_leanplum_flutter` - `v1.1.1`](#rudder_integration_leanplum_flutter---v111)
 - [`rudder_integration_adjust_flutter` - `v1.1.1`](#rudder_integration_adjust_flutter---v111)
 - [`rudder_integration_amplitude_flutter` - `v1.1.1`](#rudder_integration_amplitude_flutter---v111)
 - [`rudder_integration_appsflyer_flutter` - `v1.1.6`](#rudder_integration_appsflyer_flutter---v116)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_sdk_flutter` - `v2.5.1`
 - `rudder_integration_firebase_flutter` - `v2.1.1`
 - `rudder_integration_braze_flutter` - `v1.1.1`
 - `rudder_integration_appcenter_flutter` - `v1.2.1`
 - `rudder_integration_leanplum_flutter` - `v1.1.1`
 - `rudder_integration_adjust_flutter` - `v1.1.1`
 - `rudder_integration_amplitude_flutter` - `v1.1.1`
 - `rudder_integration_appsflyer_flutter` - `v1.1.6`

---

#### `rudder_plugin_android` - `v2.4.1`

 - **FIX**: upgraded the version of android sdk to fix the invalid json issue. ([9cc51ec8](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9cc51ec8e6e6b82e83142e00c8fefb9855c84060))

#### `rudder_plugin_ios` - `v2.4.1`

 - **FIX**: removed dbencryption implementation on iOS temporarily. ([cd9a49b8](https://github.com/rudderlabs/rudder-sdk-flutter/commit/cd9a49b8f49322da6a1d0fcd3b892d6e11172997))

#### `rudder_sdk_flutter_example` - `v0.0.1`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_sdk_flutter_monorepo` - `v3.3.1`

 - **FIX**: upgraded the version of android sdk to fix the invalid json issue. ([9cc51ec8](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9cc51ec8e6e6b82e83142e00c8fefb9855c84060))
 - **FIX**: removed dbencryption implementation on iOS temporarily. ([cd9a49b8](https://github.com/rudderlabs/rudder-sdk-flutter/commit/cd9a49b8f49322da6a1d0fcd3b892d6e11172997))

## 3.3.1

 - **FIX**: upgraded the version of android sdk to fix the invalid json issue. ([9cc51ec8](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9cc51ec8e6e6b82e83142e00c8fefb9855c84060))
 - **FIX**: removed dbencryption implementation on iOS temporarily. ([cd9a49b8](https://github.com/rudderlabs/rudder-sdk-flutter/commit/cd9a49b8f49322da6a1d0fcd3b892d6e11172997))


## 2023-09-04

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_integration_adjust_flutter` - `v1.1.0`](#rudder_integration_adjust_flutter---v110)
 - [`rudder_integration_amplitude_flutter` - `v1.1.0`](#rudder_integration_amplitude_flutter---v110)
 - [`rudder_integration_appcenter_flutter` - `v1.2.0`](#rudder_integration_appcenter_flutter---v120)
 - [`rudder_integration_braze_flutter` - `v1.1.0`](#rudder_integration_braze_flutter---v110)
 - [`rudder_integration_firebase_flutter` - `v2.1.0`](#rudder_integration_firebase_flutter---v210)
 - [`rudder_integration_leanplum_flutter` - `v1.1.0`](#rudder_integration_leanplum_flutter---v110)
 - [`rudder_plugin_android` - `v2.4.0`](#rudder_plugin_android---v240)
 - [`rudder_plugin_ios` - `v2.4.0`](#rudder_plugin_ios---v240)
 - [`rudder_plugin_web` - `v2.4.0`](#rudder_plugin_web---v240)
 - [`rudder_sdk_flutter` - `v2.5.0`](#rudder_sdk_flutter---v250)
 - [`rudder_sdk_flutter_example` - `v0.0.1`](#rudder_sdk_flutter_example---v001)
 - [`rudder_sdk_flutter_monorepo` - `v3.3.0`](#rudder_sdk_flutter_monorepo---v330)
 - [`rudder_sdk_flutter_platform_interface` - `v2.5.0`](#rudder_sdk_flutter_platform_interface---v250)
 - [`rudder_integration_appsflyer_flutter` - `v1.1.5`](#rudder_integration_appsflyer_flutter---v115)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_integration_appsflyer_flutter` - `v1.1.5`

---

#### `rudder_integration_adjust_flutter` - `v1.1.0`

 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))

#### `rudder_integration_amplitude_flutter` - `v1.1.0`

 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))

#### `rudder_integration_appcenter_flutter` - `v1.2.0`

 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))

#### `rudder_integration_braze_flutter` - `v1.1.0`

 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))

#### `rudder_integration_firebase_flutter` - `v2.1.0`

 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))

#### `rudder_integration_leanplum_flutter` - `v1.1.0`

 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))

#### `rudder_plugin_android` - `v2.4.0`

 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))

#### `rudder_plugin_ios` - `v2.4.0`

 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))

#### `rudder_plugin_web` - `v2.4.0`

 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))

#### `rudder_sdk_flutter` - `v2.5.0`

 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))

#### `rudder_sdk_flutter_example` - `v0.0.1`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_sdk_flutter_monorepo` - `v3.3.0`

 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))

#### `rudder_sdk_flutter_platform_interface` - `v2.5.0`

 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))

## 3.3.0

 - **FEAT**: added support for encrypting events persisted in sqlite3 db ([#118](https://github.com/rudderlabs/rudder-sdk-flutter/issues/118)). ([24175a59](https://github.com/rudderlabs/rudder-sdk-flutter/commit/24175a59dafee3aeafa858b4b633ebf8e09836ac))
 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))


## 2023-08-10

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_plugin_web` - `v2.3.1`](#rudder_plugin_web---v231)
 - [`rudder_sdk_flutter_example` - `v0.0.1`](#rudder_sdk_flutter_example---v001)
 - [`rudder_sdk_flutter_monorepo` - `v3.2.1`](#rudder_sdk_flutter_monorepo---v321)
 - [`rudder_sdk_flutter` - `v2.4.1`](#rudder_sdk_flutter---v241)
 - [`rudder_integration_firebase_flutter` - `v2.0.6`](#rudder_integration_firebase_flutter---v206)
 - [`rudder_integration_braze_flutter` - `v1.0.7`](#rudder_integration_braze_flutter---v107)
 - [`rudder_integration_appcenter_flutter` - `v1.1.7`](#rudder_integration_appcenter_flutter---v117)
 - [`rudder_integration_leanplum_flutter` - `v1.0.7`](#rudder_integration_leanplum_flutter---v107)
 - [`rudder_integration_adjust_flutter` - `v1.0.7`](#rudder_integration_adjust_flutter---v107)
 - [`rudder_integration_amplitude_flutter` - `v1.0.7`](#rudder_integration_amplitude_flutter---v107)
 - [`rudder_integration_appsflyer_flutter` - `v1.1.4`](#rudder_integration_appsflyer_flutter---v114)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_sdk_flutter` - `v2.4.1`
 - `rudder_integration_firebase_flutter` - `v2.0.6`
 - `rudder_integration_braze_flutter` - `v1.0.7`
 - `rudder_integration_appcenter_flutter` - `v1.1.7`
 - `rudder_integration_leanplum_flutter` - `v1.0.7`
 - `rudder_integration_adjust_flutter` - `v1.0.7`
 - `rudder_integration_amplitude_flutter` - `v1.0.7`
 - `rudder_integration_appsflyer_flutter` - `v1.1.4`

---

#### `rudder_plugin_web` - `v2.3.1`

 - **FIX**: fixed in-valid method call in web plugin due to merge issues. ([af3e4d48](https://github.com/rudderlabs/rudder-sdk-flutter/commit/af3e4d48094a51f524d6362f040d50ee807a3f83))

#### `rudder_sdk_flutter_example` - `v0.0.1`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_sdk_flutter_monorepo` - `v3.2.1`

 - **FIX**: fixed in-valid method call in web plugin due to merge issues. ([af3e4d48](https://github.com/rudderlabs/rudder-sdk-flutter/commit/af3e4d48094a51f524d6362f040d50ee807a3f83))

## 3.2.1

 - **FIX**: fixed in-valid method call in web plugin due to merge issues. ([af3e4d48](https://github.com/rudderlabs/rudder-sdk-flutter/commit/af3e4d48094a51f524d6362f040d50ee807a3f83))


## 2023-08-10

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_integration_appcenter_flutter` - `v1.1.6`](#rudder_integration_appcenter_flutter---v116)
 - [`rudder_plugin_android` - `v2.3.0`](#rudder_plugin_android---v230)
 - [`rudder_plugin_ios` - `v2.3.0`](#rudder_plugin_ios---v230)
 - [`rudder_plugin_web` - `v2.3.0`](#rudder_plugin_web---v230)
 - [`rudder_sdk_flutter` - `v2.4.0`](#rudder_sdk_flutter---v240)
 - [`rudder_sdk_flutter_example` - `v0.0.1`](#rudder_sdk_flutter_example---v001)
 - [`rudder_sdk_flutter_monorepo` - `v3.2.0`](#rudder_sdk_flutter_monorepo---v320)
 - [`rudder_sdk_flutter_platform_interface` - `v2.4.0`](#rudder_sdk_flutter_platform_interface---v240)
 - [`rudder_integration_firebase_flutter` - `v2.0.5`](#rudder_integration_firebase_flutter---v205)
 - [`rudder_integration_braze_flutter` - `v1.0.6`](#rudder_integration_braze_flutter---v106)
 - [`rudder_integration_leanplum_flutter` - `v1.0.6`](#rudder_integration_leanplum_flutter---v106)
 - [`rudder_integration_adjust_flutter` - `v1.0.6`](#rudder_integration_adjust_flutter---v106)
 - [`rudder_integration_amplitude_flutter` - `v1.0.6`](#rudder_integration_amplitude_flutter---v106)
 - [`rudder_integration_appsflyer_flutter` - `v1.1.3`](#rudder_integration_appsflyer_flutter---v113)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_integration_firebase_flutter` - `v2.0.5`
 - `rudder_integration_braze_flutter` - `v1.0.6`
 - `rudder_integration_leanplum_flutter` - `v1.0.6`
 - `rudder_integration_adjust_flutter` - `v1.0.6`
 - `rudder_integration_amplitude_flutter` - `v1.0.6`
 - `rudder_integration_appsflyer_flutter` - `v1.1.3`

---

#### `rudder_integration_appcenter_flutter` - `v1.1.6`

 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))

#### `rudder_plugin_android` - `v2.3.0`

 - **FIX**: bumped the native sdk versions to the latest. ([0c70262e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0c70262e040d455ce0eeff40b14d64fdcd6f3553))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed issue of sending extras as separate object in traits for both identify and group on web platform. ([10207a35](https://github.com/rudderlabs/rudder-sdk-flutter/commit/10207a3550c928708029a2d1725e39b6a9a6ece8))
 - **FEAT**: added better support for integrations object and custom context on web platform. ([27c75e21](https://github.com/rudderlabs/rudder-sdk-flutter/commit/27c75e21192dfb0b468ab8947c8c1ca28d86125f))
 - **FEAT**: added enums to set data residency server. ([5add7438](https://github.com/rudderlabs/rudder-sdk-flutter/commit/5add743827960c418c96d061b79820b8e20c7283))
 - **FEAT**: added support for sending custom context from the flutter sdk. ([21f7238a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/21f7238a9e1bd31151e4df1e2d5ee502b153df4e))
 - **FEAT**: added support for data residency. ([0d29dc15](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0d29dc1561695147e9722d152161fa0b555b193f))

#### `rudder_plugin_ios` - `v2.3.0`

 - **FIX**: bumped the native sdk versions to the latest. ([0c70262e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0c70262e040d455ce0eeff40b14d64fdcd6f3553))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed issue of sending extras as separate object in traits for both identify and group on web platform. ([10207a35](https://github.com/rudderlabs/rudder-sdk-flutter/commit/10207a3550c928708029a2d1725e39b6a9a6ece8))
 - **FEAT**: added better support for integrations object and custom context on web platform. ([27c75e21](https://github.com/rudderlabs/rudder-sdk-flutter/commit/27c75e21192dfb0b468ab8947c8c1ca28d86125f))
 - **FEAT**: added enums to set data residency server. ([5add7438](https://github.com/rudderlabs/rudder-sdk-flutter/commit/5add743827960c418c96d061b79820b8e20c7283))
 - **FEAT**: added support for sending custom context from the flutter sdk. ([21f7238a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/21f7238a9e1bd31151e4df1e2d5ee502b153df4e))
 - **FEAT**: added support for data residency. ([0d29dc15](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0d29dc1561695147e9722d152161fa0b555b193f))

#### `rudder_plugin_web` - `v2.3.0`

 - **FIX**: options in-correctly passed to alias api of js sdk. ([39913281](https://github.com/rudderlabs/rudder-sdk-flutter/commit/39913281593f9328c312bd1dd97c8a466944c529))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed issue of sending extras as separate object in traits for both identify and group on web platform. ([10207a35](https://github.com/rudderlabs/rudder-sdk-flutter/commit/10207a3550c928708029a2d1725e39b6a9a6ece8))
 - **FEAT**: added better support for integrations object and custom context on web platform. ([27c75e21](https://github.com/rudderlabs/rudder-sdk-flutter/commit/27c75e21192dfb0b468ab8947c8c1ca28d86125f))

#### `rudder_sdk_flutter` - `v2.4.0`

 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FEAT**: added list of features in the core package. ([d2b03993](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d2b039932f7142c763e6bef434c39f2c99ffa687))

#### `rudder_sdk_flutter_example` - `v0.0.1`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_sdk_flutter_monorepo` - `v3.2.0`

 - **FIX**: options in-correctly passed to alias api of js sdk. ([39913281](https://github.com/rudderlabs/rudder-sdk-flutter/commit/39913281593f9328c312bd1dd97c8a466944c529))
 - **FIX**: bumped the native sdk versions to the latest. ([0c70262e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0c70262e040d455ce0eeff40b14d64fdcd6f3553))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**: fixed issue of sending extras as separate object in traits for both identify and group on web platform. ([10207a35](https://github.com/rudderlabs/rudder-sdk-flutter/commit/10207a3550c928708029a2d1725e39b6a9a6ece8))
 - **FEAT**: added list of features in the core package. ([d2b03993](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d2b039932f7142c763e6bef434c39f2c99ffa687))
 - **FEAT**: added better support for integrations object and custom context on web platform. ([27c75e21](https://github.com/rudderlabs/rudder-sdk-flutter/commit/27c75e21192dfb0b468ab8947c8c1ca28d86125f))
 - **FEAT**: added enums to set data residency server. ([5add7438](https://github.com/rudderlabs/rudder-sdk-flutter/commit/5add743827960c418c96d061b79820b8e20c7283))
 - **FEAT**: added support for sending custom context from the flutter sdk. ([21f7238a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/21f7238a9e1bd31151e4df1e2d5ee502b153df4e))
 - **FEAT**: added support for data residency. ([0d29dc15](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0d29dc1561695147e9722d152161fa0b555b193f))

#### `rudder_sdk_flutter_platform_interface` - `v2.4.0`

 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed issue of sending extras as separate object in traits for both identify and group on web platform. ([10207a35](https://github.com/rudderlabs/rudder-sdk-flutter/commit/10207a3550c928708029a2d1725e39b6a9a6ece8))
 - **FEAT**: added better support for integrations object and custom context on web platform. ([27c75e21](https://github.com/rudderlabs/rudder-sdk-flutter/commit/27c75e21192dfb0b468ab8947c8c1ca28d86125f))
 - **FEAT**: added enums to set data residency server. ([5add7438](https://github.com/rudderlabs/rudder-sdk-flutter/commit/5add743827960c418c96d061b79820b8e20c7283))
 - **FEAT**: added support for sending custom context from the flutter sdk. ([21f7238a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/21f7238a9e1bd31151e4df1e2d5ee502b153df4e))
 - **FEAT**: added support for data residency. ([0d29dc15](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0d29dc1561695147e9722d152161fa0b555b193f))

## 3.2.0

 - **FIX**: options in-correctly passed to alias api of js sdk. ([39913281](https://github.com/rudderlabs/rudder-sdk-flutter/commit/39913281593f9328c312bd1dd97c8a466944c529))
 - **FIX**: bumped the native sdk versions to the latest. ([0c70262e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0c70262e040d455ce0eeff40b14d64fdcd6f3553))
 - **FIX**: updated dart sdk version constraints across all packages to >=2.17.6. ([ca4a589a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ca4a589addcd631d9501599052eaec11d8ec7391))
 - **FIX**: fixed build issues in example android app. ([f6dfb180](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f6dfb1802dfeff217dd8c5003701ac4a09dab0a6))
 - **FIX**: fix build issues on android sample app. ([44b999be](https://github.com/rudderlabs/rudder-sdk-flutter/commit/44b999bed8c0d3271a84ea72e5fea356f84d7430))
 - **FIX**: fixed issue of sending extras as separate object in traits for both identify and group on web platform. ([10207a35](https://github.com/rudderlabs/rudder-sdk-flutter/commit/10207a3550c928708029a2d1725e39b6a9a6ece8))
 - **FEAT**: added list of features in the core package. ([d2b03993](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d2b039932f7142c763e6bef434c39f2c99ffa687))
 - **FEAT**: added better support for integrations object and custom context on web platform. ([27c75e21](https://github.com/rudderlabs/rudder-sdk-flutter/commit/27c75e21192dfb0b468ab8947c8c1ca28d86125f))
 - **FEAT**: added enums to set data residency server. ([5add7438](https://github.com/rudderlabs/rudder-sdk-flutter/commit/5add743827960c418c96d061b79820b8e20c7283))
 - **FEAT**: added support for sending custom context from the flutter sdk. ([21f7238a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/21f7238a9e1bd31151e4df1e2d5ee502b153df4e))
 - **FEAT**: added support for data residency. ([0d29dc15](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0d29dc1561695147e9722d152161fa0b555b193f))


## 2023-06-02

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_plugin_web` - `v2.2.3`](#rudder_plugin_web---v223)
 - [`rudder_sdk_flutter` - `v2.3.3`](#rudder_sdk_flutter---v233)
 - [`rudder_sdk_flutter_example` - `v0.0.1`](#rudder_sdk_flutter_example---v001)
 - [`rudder_sdk_flutter_monorepo` - `v3.1.2`](#rudder_sdk_flutter_monorepo---v312)
 - [`rudder_integration_firebase_flutter` - `v2.0.4`](#rudder_integration_firebase_flutter---v204)
 - [`rudder_integration_appcenter_flutter` - `v1.1.5`](#rudder_integration_appcenter_flutter---v115)
 - [`rudder_integration_leanplum_flutter` - `v1.0.5`](#rudder_integration_leanplum_flutter---v105)
 - [`rudder_integration_braze_flutter` - `v1.0.5`](#rudder_integration_braze_flutter---v105)
 - [`rudder_integration_adjust_flutter` - `v1.0.5`](#rudder_integration_adjust_flutter---v105)
 - [`rudder_integration_amplitude_flutter` - `v1.0.5`](#rudder_integration_amplitude_flutter---v105)
 - [`rudder_integration_appsflyer_flutter` - `v1.1.2`](#rudder_integration_appsflyer_flutter---v112)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_integration_firebase_flutter` - `v2.0.4`
 - `rudder_integration_appcenter_flutter` - `v1.1.5`
 - `rudder_integration_leanplum_flutter` - `v1.0.5`
 - `rudder_integration_braze_flutter` - `v1.0.5`
 - `rudder_integration_adjust_flutter` - `v1.0.5`
 - `rudder_integration_amplitude_flutter` - `v1.0.5`
 - `rudder_integration_appsflyer_flutter` - `v1.1.2`

---

#### `rudder_plugin_web` - `v2.2.3`

 - **FIX**: removed dependency on intl package. ([e6459c0c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e6459c0c17b97e37e7249c00a3f3e689201da6b6))

#### `rudder_sdk_flutter` - `v2.3.3`

 - **FIX**: removed dependency on intl package. ([e6459c0c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e6459c0c17b97e37e7249c00a3f3e689201da6b6))

#### `rudder_sdk_flutter_example` - `v0.0.1`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_sdk_flutter_monorepo` - `v3.1.2`

 - **FIX**: removed dependency on intl package. ([e6459c0c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e6459c0c17b97e37e7249c00a3f3e689201da6b6))

## 3.1.2

 - **FIX**: removed dependency on intl package. ([e6459c0c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/e6459c0c17b97e37e7249c00a3f3e689201da6b6))


## 2023-05-22

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_sdk_flutter_example` - `v0.0.1`](#rudder_sdk_flutter_example---v001)
 - [`rudder_sdk_flutter_monorepo` - `v3.1.1`](#rudder_sdk_flutter_monorepo---v311)
 - [`rudder_sdk_flutter_platform_interface` - `v2.3.1`](#rudder_sdk_flutter_platform_interface---v231)
 - [`rudder_integration_firebase_flutter` - `v2.0.3`](#rudder_integration_firebase_flutter---v203)
 - [`rudder_plugin_android` - `v2.2.2`](#rudder_plugin_android---v222)
 - [`rudder_integration_braze_flutter` - `v1.0.4`](#rudder_integration_braze_flutter---v104)
 - [`rudder_sdk_flutter` - `v2.3.2`](#rudder_sdk_flutter---v232)
 - [`rudder_integration_appcenter_flutter` - `v1.1.4`](#rudder_integration_appcenter_flutter---v114)
 - [`rudder_plugin_web` - `v2.2.2`](#rudder_plugin_web---v222)
 - [`rudder_plugin_ios` - `v2.2.2`](#rudder_plugin_ios---v222)
 - [`rudder_integration_leanplum_flutter` - `v1.0.4`](#rudder_integration_leanplum_flutter---v104)
 - [`rudder_integration_adjust_flutter` - `v1.0.4`](#rudder_integration_adjust_flutter---v104)
 - [`rudder_integration_amplitude_flutter` - `v1.0.4`](#rudder_integration_amplitude_flutter---v104)
 - [`rudder_integration_appsflyer_flutter` - `v1.1.1`](#rudder_integration_appsflyer_flutter---v111)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_integration_firebase_flutter` - `v2.0.3`
 - `rudder_plugin_android` - `v2.2.2`
 - `rudder_integration_braze_flutter` - `v1.0.4`
 - `rudder_sdk_flutter` - `v2.3.2`
 - `rudder_integration_appcenter_flutter` - `v1.1.4`
 - `rudder_plugin_web` - `v2.2.2`
 - `rudder_plugin_ios` - `v2.2.2`
 - `rudder_integration_leanplum_flutter` - `v1.0.4`
 - `rudder_integration_adjust_flutter` - `v1.0.4`
 - `rudder_integration_amplitude_flutter` - `v1.0.4`
 - `rudder_integration_appsflyer_flutter` - `v1.1.1`

---

#### `rudder_sdk_flutter_example` - `v0.0.1`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_sdk_flutter_monorepo` - `v3.1.1`

 - **FIX**: replace usage of intl package with custom logic. ([5e941211](https://github.com/rudderlabs/rudder-sdk-flutter/commit/5e941211e3165a83cf5b954d21a6a2170880c089))

#### `rudder_sdk_flutter_platform_interface` - `v2.3.1`

 - **FIX**: replace usage of intl package with custom logic. ([5e941211](https://github.com/rudderlabs/rudder-sdk-flutter/commit/5e941211e3165a83cf5b954d21a6a2170880c089))

## 3.1.1

 - **FIX**: replace usage of intl package with custom logic. ([5e941211](https://github.com/rudderlabs/rudder-sdk-flutter/commit/5e941211e3165a83cf5b954d21a6a2170880c089))


## 2023-04-05

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_integration_appsflyer_flutter` - `v1.1.0`](#rudder_integration_appsflyer_flutter---v110)
 - [`rudder_sdk_flutter_example` - `v0.0.1`](#rudder_sdk_flutter_example---v001)
 - [`rudder_sdk_flutter_monorepo` - `v3.1.0`](#rudder_sdk_flutter_monorepo---v310)

---

#### `rudder_integration_appsflyer_flutter` - `v1.1.0`

 - **FEAT**(rudder_integration_appsflyer_flutter): added initial changes for the development of appsflyer device mod. ([559fbdad](https://github.com/rudderlabs/rudder-sdk-flutter/commit/559fbdadd07386113b0125dcb488b86512013ac0))
 - **DOCS**(rudder_integration_appsflyer_flutter): fixed minor issues in readme. ([db02d351](https://github.com/rudderlabs/rudder-sdk-flutter/commit/db02d3519a9e434cabfc7cf62e2efde18038c923))
 - **DOCS**(rudder_integration_appsflyer_flutter): updated readme file to include platform specific steps to be taken. ([df06325c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/df06325ceff03226e915c8761ca8c694165ae535))

#### `rudder_sdk_flutter_example` - `v0.0.1`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_sdk_flutter_monorepo` - `v3.1.0`

 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FEAT**(rudder_integration_appsflyer_flutter): added initial changes for the development of appsflyer device mod. ([559fbdad](https://github.com/rudderlabs/rudder-sdk-flutter/commit/559fbdadd07386113b0125dcb488b86512013ac0))
 - **DOCS**(rudder_integration_appsflyer_flutter): fixed minor issues in readme. ([db02d351](https://github.com/rudderlabs/rudder-sdk-flutter/commit/db02d3519a9e434cabfc7cf62e2efde18038c923))
 - **DOCS**(rudder_integration_appsflyer_flutter): updated readme file to include platform specific steps to be taken. ([df06325c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/df06325ceff03226e915c8761ca8c694165ae535))

## 3.1.0

 - **FIX**(rudder_sdk_flutter_example): fixed the issue of automatic screen events being sent before SDK initialization. ([9f43689b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9f43689b3dff57251f43344a0704abb0073a8767))
 - **FEAT**(rudder_integration_appsflyer_flutter): added initial changes for the development of appsflyer device mod. ([559fbdad](https://github.com/rudderlabs/rudder-sdk-flutter/commit/559fbdadd07386113b0125dcb488b86512013ac0))
 - **DOCS**(rudder_integration_appsflyer_flutter): fixed minor issues in readme. ([db02d351](https://github.com/rudderlabs/rudder-sdk-flutter/commit/db02d3519a9e434cabfc7cf62e2efde18038c923))
 - **DOCS**(rudder_integration_appsflyer_flutter): updated readme file to include platform specific steps to be taken. ([df06325c](https://github.com/rudderlabs/rudder-sdk-flutter/commit/df06325ceff03226e915c8761ca8c694165ae535))


## 2023-02-22

### Changes

---

Packages with breaking changes:

 - There are no breaking changes in this release.

Packages with other changes:

 - [`rudder_integration_adjust_flutter` - `v1.0.3`](#rudder_integration_adjust_flutter---v103)
 - [`rudder_integration_amplitude_flutter` - `v1.0.3`](#rudder_integration_amplitude_flutter---v103)
 - [`rudder_integration_appcenter_flutter` - `v1.1.3`](#rudder_integration_appcenter_flutter---v113)
 - [`rudder_integration_braze_flutter` - `v1.0.3`](#rudder_integration_braze_flutter---v103)
 - [`rudder_integration_firebase_flutter` - `v2.0.2`](#rudder_integration_firebase_flutter---v202)
 - [`rudder_integration_leanplum_flutter` - `v1.0.3`](#rudder_integration_leanplum_flutter---v103)
 - [`rudder_plugin_android` - `v2.2.1`](#rudder_plugin_android---v221)
 - [`rudder_plugin_ios` - `v2.2.1`](#rudder_plugin_ios---v221)
 - [`rudder_plugin_web` - `v2.2.1`](#rudder_plugin_web---v221)
 - [`rudder_sdk_flutter` - `v2.3.1`](#rudder_sdk_flutter---v231)
 - [`rudder_sdk_flutter_example` - `v0.0.0+1`](#rudder_sdk_flutter_example---v0001)
 - [`rudder_sdk_flutter_monorepo` - `v3.0.1`](#rudder_sdk_flutter_monorepo---v301)

---

#### `rudder_integration_adjust_flutter` - `v1.0.3`

 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))

#### `rudder_integration_amplitude_flutter` - `v1.0.3`

 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))

#### `rudder_integration_appcenter_flutter` - `v1.1.3`

 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))

#### `rudder_integration_braze_flutter` - `v1.0.3`

 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))

#### `rudder_integration_firebase_flutter` - `v2.0.2`

 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))

#### `rudder_integration_leanplum_flutter` - `v1.0.3`

 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))

#### `rudder_plugin_android` - `v2.2.1`

 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))

#### `rudder_plugin_ios` - `v2.2.1`

 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))

#### `rudder_plugin_web` - `v2.2.1`

 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))

#### `rudder_sdk_flutter` - `v2.3.1`

 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))

#### `rudder_sdk_flutter_example` - `v0.0.0+1`

 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))

#### `rudder_sdk_flutter_monorepo` - `v3.0.1`

 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))

## 3.0.1

 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))


## 2023-01-12

### Changes

---

Packages with breaking changes:

 - [`rudder_sdk_flutter_monorepo` - `v3.0.0`](#rudder_sdk_flutter_monorepo---v300)

Packages with other changes:

 - [`rudder_integration_adjust_flutter` - `v1.0.2`](#rudder_integration_adjust_flutter---v102)
 - [`rudder_integration_amplitude_flutter` - `v1.0.2`](#rudder_integration_amplitude_flutter---v102)
 - [`rudder_integration_appcenter_flutter` - `v1.1.2`](#rudder_integration_appcenter_flutter---v112)
 - [`rudder_integration_braze_flutter` - `v1.0.2`](#rudder_integration_braze_flutter---v102)
 - [`rudder_integration_leanplum_flutter` - `v1.0.2`](#rudder_integration_leanplum_flutter---v102)
 - [`rudder_plugin_android` - `v2.2.0`](#rudder_plugin_android---v220)
 - [`rudder_plugin_ios` - `v2.2.0`](#rudder_plugin_ios---v220)
 - [`rudder_plugin_web` - `v2.2.0`](#rudder_plugin_web---v220)
 - [`rudder_sdk_flutter` - `v2.3.0`](#rudder_sdk_flutter---v230)
 - [`rudder_sdk_flutter_example` - `v0.0.1`](#rudder_sdk_flutter_example---v001)
 - [`rudder_sdk_flutter_platform_interface` - `v2.3.0`](#rudder_sdk_flutter_platform_interface---v230)
 - [`rudder_integration_firebase_flutter` - `v2.0.1`](#rudder_integration_firebase_flutter---v201)

Packages with dependency updates only:

> Packages listed below depend on other packages in this workspace that have had changes. Their versions have been incremented to bump the minimum dependency versions of the packages they depend upon in this project.

 - `rudder_integration_firebase_flutter` - `v2.0.1`

---

#### `rudder_sdk_flutter_monorepo` - `v3.0.0`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FIX**: handle storage properties unavailable issue for Leanplum ios device mode ([#59](https://github.com/rudderlabs/rudder-sdk-flutter/issues/59)). ([f2eb2c7a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f2eb2c7ae9c01a4556d6b6bd4db46264c666e7e0))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))
 - **BREAKING** **CHANGE**: upgraded to Rudder-Firebase SDK 3.0.0 ([#68](https://github.com/rudderlabs/rudder-sdk-flutter/issues/68)). ([70a3c607](https://github.com/rudderlabs/rudder-sdk-flutter/commit/70a3c6074f40b8dd442353f4b27d7f07a21acd19))

#### `rudder_integration_adjust_flutter` - `v1.0.2`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))

#### `rudder_integration_amplitude_flutter` - `v1.0.2`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))

#### `rudder_integration_appcenter_flutter` - `v1.1.2`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))

#### `rudder_integration_braze_flutter` - `v1.0.2`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))

#### `rudder_integration_leanplum_flutter` - `v1.0.2`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))

#### `rudder_plugin_android` - `v2.2.0`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_plugin_ios` - `v2.2.0`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_plugin_web` - `v2.2.0`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_sdk_flutter` - `v2.3.0`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_sdk_flutter_example` - `v0.0.1`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

#### `rudder_sdk_flutter_platform_interface` - `v2.3.0`

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))

## 3.0.0

> Note: This release has breaking changes.

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))
 - **FIX**: fixed rudder_logger un-initialized issue ([#69](https://github.com/rudderlabs/rudder-sdk-flutter/issues/69)). ([118fb52b](https://github.com/rudderlabs/rudder-sdk-flutter/commit/118fb52b7011282f3200be3d47a30cc548563350))
 - **FIX**: handle storage properties unavailable issue for Leanplum ios device mode ([#59](https://github.com/rudderlabs/rudder-sdk-flutter/issues/59)). ([f2eb2c7a](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f2eb2c7ae9c01a4556d6b6bd4db46264c666e7e0))
 - **FEAT**(monorepo): updated android & ios sdk version range in plugins to start from 1.8.1 & 1.8.0. ([32346cc9](https://github.com/rudderlabs/rudder-sdk-flutter/commit/32346cc9e0da51e7cdca1daf5ab2a1ac2b8b1a88))
 - **BREAKING** **CHANGE**: upgraded to Rudder-Firebase SDK 3.0.0 ([#68](https://github.com/rudderlabs/rudder-sdk-flutter/issues/68)). ([70a3c607](https://github.com/rudderlabs/rudder-sdk-flutter/commit/70a3c6074f40b8dd442353f4b27d7f07a21acd19))

