## 3.0.0-beta.0

> Note: This release has breaking changes.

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

## 2.8.0

 - **FEAT**: add swift package manager support to the braze plugin ([#382](https://github.com/rudderlabs/rudder-sdk-flutter/issues/382)). ([fb9fbcd7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/fb9fbcd708bd15d1864536e5b472d839af81ef27))

## 2.7.4

 - **FIX**: raise ios deployment target to 15.0 for xcode 26 compatibility ([#369](https://github.com/rudderlabs/rudder-sdk-flutter/issues/369)). ([a80a8375](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a80a837515000beea7de80936db0eafaf8965134))

## 2.7.3

 - Update a dependency to the latest release.

## 2.7.2

 - Update a dependency to the latest release.

## 2.7.1

 - Update a dependency to the latest release.

## 2.7.0

 - **FEAT**(braze): bump braze android and ios integration minimum version to the latest ([#312](https://github.com/rudderlabs/rudder-sdk-flutter/issues/312)). ([0b0dff34](https://github.com/rudderlabs/rudder-sdk-flutter/commit/0b0dff34af561648fef814d7ac4a7c51294e4a18))

## 2.6.2

 - Update a dependency to the latest release.

## 2.6.1

 - Update a dependency to the latest release.

## 2.6.0

 - **FEAT**(braze): upgrade Rudder-Braze minimum version to 13.3.0 ([#284](https://github.com/rudderlabs/rudder-sdk-flutter/issues/284)). ([15010bfa](https://github.com/rudderlabs/rudder-sdk-flutter/commit/15010bfa6fe3862379c8b8d2e6567b67c7c9f5da))

## 2.5.0

 - **FEAT**(braze): bump braze android and ios sdk minimum version to the latest ([#281](https://github.com/rudderlabs/rudder-sdk-flutter/issues/281)). ([ce4868f4](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ce4868f4ab0107993c2c79a36605cb00dde2640b))

## 2.4.0

 - **FEAT**(core): remove WASM-incompatible logger dependency ([#250](https://github.com/rudderlabs/rudder-sdk-flutter/issues/250)). ([9afa5541](https://github.com/rudderlabs/rudder-sdk-flutter/commit/9afa5541ba400ff8c3ce628371c085c64a319d0d))

## 2.3.0

 - **FEAT**: add Wasm support ([#218](https://github.com/rudderlabs/rudder-sdk-flutter/issues/218)). ([74f4a3e2](https://github.com/rudderlabs/rudder-sdk-flutter/commit/74f4a3e23e4c282b2d3548a3e6a6b4b8659f4035))

## 2.2.0

 - **FEAT**: update braze integration to the latest version ([#206](https://github.com/rudderlabs/rudder-sdk-flutter/issues/206)). ([a5619dde](https://github.com/rudderlabs/rudder-sdk-flutter/commit/a5619dde1f70511d7f521c1c14e740440fb0e06b))

## 2.1.0

 - **FEAT**: make flutter packages compatible with gradle v8xx ([#199](https://github.com/rudderlabs/rudder-sdk-flutter/issues/199)). ([ebb80e80](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ebb80e80d87028370ef6c86ecc2afc0521719ec8))

## 2.0.1

 - **FIX**: version conflict issues ([#186](https://github.com/rudderlabs/rudder-sdk-flutter/issues/186)). ([d1009f71](https://github.com/rudderlabs/rudder-sdk-flutter/commit/d1009f719d3297e36941d0b0def4b30a004c91f0))

## 2.0.0

> Note: This release has breaking changes.

 - **BREAKING** **FEAT**: web config options update to the latest ([#179](https://github.com/rudderlabs/rudder-sdk-flutter/issues/179)). ([ee8c1eb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/ee8c1eb76f93ff61cf5fc0f05b75a1794ad31810))

## 1.3.0

 - **FEAT**: use the sqlcipher-android library in db encryption android plugin ([#174](https://github.com/rudderlabs/rudder-sdk-flutter/issues/174)). ([b0abeb1d](https://github.com/rudderlabs/rudder-sdk-flutter/commit/b0abeb1d9063e56dca5f756225ad9b62c03616b8))

## 1.2.2

 - Update a dependency to the latest release.

## 1.2.1

 - Update a dependency to the latest release.

## 1.2.0

 - **FEAT**: added kochava device mode support ([#152](https://github.com/rudderlabs/rudder-sdk-flutter/issues/152)). ([7de30862](https://github.com/rudderlabs/rudder-sdk-flutter/commit/7de3086291a0355a474aa81b5be91906dd00bb70))

## 1.1.4

 - Update a dependency to the latest release.

## 1.1.3

 - Update a dependency to the latest release.

## 1.1.2

 - **FIX**: made Braze Device Mode iOS module as a static_framework. ([011d0cb7](https://github.com/rudderlabs/rudder-sdk-flutter/commit/011d0cb78cf6492d277b2676dd38f9a3404ba11c))

## 1.1.1

 - Update a dependency to the latest release.

## 1.1.0

 - **FEAT**: made deviceId collection configurable and de-coupled anonymousid and deviceId ([#117](https://github.com/rudderlabs/rudder-sdk-flutter/issues/117)). ([28611542](https://github.com/rudderlabs/rudder-sdk-flutter/commit/28611542be971ddd389b011c77a3b5d82b6d7fff))

## 1.0.7

 - Update a dependency to the latest release.

## 1.0.6

 - Update a dependency to the latest release.

## 1.0.5

 - Update a dependency to the latest release.

## 1.0.4

 - Update a dependency to the latest release.

## 1.0.3

 - **FIX**: fixed flutter engine hasn't started running issue ([#78](https://github.com/rudderlabs/rudder-sdk-flutter/issues/78)). ([53f9965e](https://github.com/rudderlabs/rudder-sdk-flutter/commit/53f9965e63c0ec36e3b298956c1df1a231f5a2e0))

## 1.0.2

 - **REFACTOR**: add melos monorepo tooling, code analysis, precommit hooks ([#58](https://github.com/rudderlabs/rudder-sdk-flutter/issues/58)). ([f5523f2f](https://github.com/rudderlabs/rudder-sdk-flutter/commit/f5523f2fb41b723f1d0b1c090fbc880a79049aab))

## 0.0.1-dev.1

* TODO: Describe initial release.

### 0.0.1-dev.2

* Updated Android SDK dependency

### 1.0.0

* Stable release of Flutter Braze Device Mode

### 1.0.1

* Fixed the issues in the podspec file of the iOS Module