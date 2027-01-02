# RAIN Dependency and License Decision Register

**Status:** WO-01 initial dependency set is pinned in the version catalog and included in the app/core build; exact resolution, compilation and license audit remain subject to CI and R5 verification.  
**Policy:** Verify exact artifact, version, transitive dependencies, license, notices, ABI and maintenance status before adding it to Gradle.

## 1. Approved architectural candidates (version selection deferred)

| Component | Purpose | R4 direction | License/provenance gate |
|---|---|---|---|
| Kotlin / Coroutines / Flow | Language and asynchronous state | Preferred | Verify exact Kotlin and kotlinx artifacts and notices |
| Jetpack Compose / Material 3 | UI | Preferred | Verify exact AndroidX artifacts and licenses |
| Hilt + KSP | Dependency injection | Preferred | Verify exact plugin/artifact versions and generated-code behavior |
| Room + DataStore | Persistence/preferences | Preferred | Verify schema tooling, migrations and artifact notices |
| WorkManager | Deferrable work | Preferred for refresh/maintenance | Do not use as a substitute for UIDT on long user-initiated transfers |
| AndroidX WebKit + System WebView | Browser | Preferred initial engine | System WebView updates independently; test supported APIs |
| AndroidX Media3 | Playback/session | Preferred player backend | Verify exact artifact set, stable release and license notices |
| OkHttp (optional) | HTTP transport | Candidate only if needed | Verify artifact and transitive licenses; centralize timeouts and redirects |
| Android JobScheduler UIDT | Long user-initiated transfers | Preferred on API 34+ where eligible | Platform API; verify target SDK and runtime conditions |

## 2. Explicitly blocked or excluded

| Component/source | Evidence | Decision |
|---|---|---|
| GreenTuber org.factor.kju.extractor | Decompilation package and KiwiStreamExtractor; no exact upstream/version/commit/license evidence | No code reuse. Treat as provenance-blocked; implement clean adapter or clean-room provider after license review |
| GreenTuber us.shandian.giga | DownloadManagerService and DownloadMission classes; exact upstream/version/license not established in supplied archive | No code reuse until provenance and license are proven |
| NewPipe Extractor public upstream | Public repository and SkyTubeTeam artifact identify GPL-3.0 | Comparison reference only. Do not assume Kju is this upstream; any adoption requires app-license compatibility and distribution review |
| RAIN com.liulishuo.filedownloader | FileDownloader task/service classes and filedownloader.properties present; exact dependency version/build metadata unavailable | Reimplement the required task lifecycle against verified platform/library APIs; do not copy decompiled implementation |
| RAIN InShot XPlayer / libfanplayer.so | PlayerActivity inheritance and native binary evidence; exact license/version unknown | Do not reuse |
| RAIN FFmpegKit / libav* binaries | FFmpegKit calls and native libraries present; build flags determine licensing obligations | Do not reuse binaries; evaluate only a reproducible upstream build and exact configuration if a transcoder becomes necessary |
| RAIN libdtcore.so | ARM64 native library present; origin/source/license unknown | Do not reuse |
| Rhino | Used by Kju extractor for JavaScript-assisted extraction; no need in core/browser | Do not add unless a verified provider adapter requires it; isolate and verify license |
| Google/Meta/Yandex/Unity/AppLovin and other ad SDKs | Both prototypes contain advertising/attribution integrations | Prohibited; never add |
| Billing/VIP/StopAds/payment SDKs | GreenTuber manifest/UI and RAIN monetization residue | Prohibited; never add |

## 3. License policy

- The current RAIN repository has no root LICENSE file and no Gradle dependency graph.
- Prefer permissively licensed, maintained dependencies for the initial implementation.
- No GPL/AGPL dependency may be added merely because a prototype contains a similar package. First establish the app's distribution/license compatibility and obtain the exact upstream/version/notice.
- Preserve all required notices and produce an SBOM/license report before R5 integration acceptance.
- Native libraries require source provenance, ABI inventory, build flags and license review; a filename or decompiled import is not sufficient evidence.
- No dependency is considered approved until its exact coordinate/version and license are recorded here and in the build version catalog.

## 4. Required dependency audit outputs

For every selected dependency record:
- Maven/Gradle coordinate and exact version.
- Direct/transitive dependency tree.
- License identifier and source URL.
- Required NOTICE/COPYING/attribution files.
- Native ABI payloads and source build provenance, if any.
- Security advisories and minimum supported Android API.
- Whether the dependency introduces analytics, ads, billing, attribution or network calls.

**Current decision:** The architecture selects categories and interfaces, not exact artifact versions. Exact versions are pinned in WO-01 only after the build scaffold and license audit.


## 5. WO-01 initial pinned version set

Versions were checked against official release documentation on 2027-01-01. These are the initial stable pins for the debug scaffold; CI must resolve and compile them before they are treated as validated.

| Tool/library | Version | Reason / compatibility note |
|---|---:|---|
| Android Gradle Plugin | 9.4.1 | Stable patch in the 9.4 line; requires Gradle 9.6.0 or newer and JDK 17 |
| Gradle | 9.6.1 | Stable patch satisfying AGP 9.4 minimum |
| Kotlin | 2.5.0 | Latest stable language/tooling release at this checkpoint |
| KSP2 | 2.3.15 | Official Kotlin KSP quick-start pairs this release with Kotlin 2.5.0 |
| Compose compiler plugin | 2.5.0 | Kotlin Compose compiler plugin version tracks Kotlin |
| Compose BOM | 2026.06.00 | Stable BOM; avoids Compose UI 1.12.1 which requires compileSdk 37 |
| Hilt | 2.61 | Current Dagger/Hilt release in official setup documentation |
| Room 3 | 3.0.3 | Stable Room 3 release; use androidx.room3 artifacts and KSP compiler |
| DataStore | 1.2.1 | Stable release line before 1.3.0; selected to retain minSdk 23 |
| WorkManager | 2.11.2 | Retains API 23 minSdk compatibility; 2.12.0 raises minSdk to API 24 |
| Media3 | 1.11.1 | Stable ExoPlayer/MediaSession release |
| WebKit | 1.15.0 | Last stable AndroidX WebKit line with minSdk 23 support; 1.16.0+ requires API 24 |
| Activity Compose | 1.13.0 | Stable release |
| Lifecycle | 2.10.0 | Stable release compatible with compileSdk 36 |
| Navigation Compose | 2.9.8 | Stable release compatible with compileSdk 36 |
| Coroutines | 1.11.0 | Kotlin coroutine runtime/test baseline |
| AndroidX SQLite framework | 2.7.1 | Implements Room 3 AndroidSQLiteDriver using Android framework SQLite; Apache-2.0; exact artifact `androidx.sqlite:sqlite-framework` |

Official references:
- Android Gradle Plugin release and Gradle/JDK compatibility: https://developer.android.com/build/releases/about-agp and https://developer.android.com/build/releases/agp-9-4-0-release-notes
- Kotlin 2.5.0 and KSP 2.3.15: https://kotlinlang.org/docs/releases.html and https://kotlinlang.org/docs/ksp-quickstart.html
- Compose BOM: https://developer.android.com/develop/ui/compose/bom (selected 2026.06.00 stable BOM)
- Hilt 2.61: https://dagger.dev/hilt/gradle-setup
- Room 3.0.3: https://developer.android.com/jetpack/androidx/releases/room3
- WorkManager 2.12.0 minSdk change and prior 2.11.x line: https://developer.android.com/jetpack/androidx/releases/work
- Media3 1.11.1: https://developer.android.com/jetpack/androidx/releases/media3
- DataStore 1.3.0: https://developer.android.com/jetpack/androidx/releases/datastore
- WebKit 1.15.0: https://developer.android.com/jetpack/androidx/releases/webkit (1.15.0 raises minSdk to 23; 1.16.0 raises it to 24)
- Activity 1.13.0 / Lifecycle 2.10.0 / Navigation 2.9.8: the respective AndroidX release pages.
- Kotlin metadata JVM 2.5.0: https://kotlinlang.org/docs/metadata-jvm.html; Hilt KSP compatibility rationale: https://github.com/google/dagger/issues/5415.

If any version fails dependency resolution or introduces an incompatible transitive dependency, adjust only that dependency with a recorded reason and update the version catalog and this register together.


## 6. WO-01 compatibility correction — AndroidX WebKit

On 2027-01-01, CI run `53124039648` failed during `:app:processDebugMainManifest` because `androidx.webkit:webkit:1.18.0` declares `minSdk 24`, while the RAIN application must retain `minSdk 23`. Official AndroidX release notes identify 1.15.0 as the release that raises WebKit minSdk to 23 and 1.16.0 as the release that raises it to 24. Therefore pin WebKit to `1.15.0`; do not raise the app minSdk. This is a compatibility pin, not an endorsement of 1.16+ APIs. Revisit only if the product's Android 6 support requirement changes.


## 7. WO-01 compatibility correction — AndroidX DataStore

CI run `53125514237` passed Gradle setup, Wrapper generation and checksum verification, then failed during manifest merge because `androidx.datastore:datastore-core-android:1.3.0` declares minSdk 24. RAIN retains minSdk 23. Pin DataStore to stable `1.2.1` (official AndroidX release notes list it as the stable release) pending CI confirmation of the resolved artifact's manifest compatibility. Do not use `tools:overrideLibrary` and do not raise minSdk merely to bypass manifest validation. Official release notes: https://developer.android.com/jetpack/androidx/releases/datastore.


## 8. Kotlin metadata compatibility for Hilt (WO-01)

- Kotlin compiler: 2.5.0; Hilt/Dagger: 2.61.
- CI run 53126527896 failed at `:app:hiltJavaCompileDebug` because the processor's `kotlin-metadata-jvm` reader only accepted metadata through 2.4.0 while Kotlin 2.5.0 emits metadata 2.5.0.
- Apply the documented KSP-scoped compatibility fix: add `org.jetbrains.kotlin:kotlin-metadata-jvm:2.5.0` to the same `ksp` configuration as `hilt-compiler`. Do not globally force dependency resolution or downgrade Kotlin solely to hide the processor mismatch.
- Reference: Dagger issue #5415, Kotlin 2.5.0 support and maintainer workaround: https://github.com/google/dagger/issues/5415.


## 9. Kotlin metadata JVM processor dependency

| Artifact | Version | Configuration | Purpose / license |
|---|---:|---|---|
| org.jetbrains.kotlin:kotlin-metadata-jvm | 2.5.0 | KSP processor path | Lets Hilt's annotation processor read metadata emitted by Kotlin 2.5.0; Kotlin project artifact under Kotlin license; include in dependency/SBOM audit. |

CI validation is pending; the pinned dependency is not declared fully verified until `:app:assembleDebug`, unit tests and dependency checks pass.


## 10. Preflight audit status (2027-01-01)

- The pinned build toolchain is internally compatible: AGP 9.4.1 requires Gradle 9.6.0 or newer and JDK 17; Kotlin 2.5.0 supports Gradle 8.14–9.8.1 and AGP through 9.4.1. RAIN uses Gradle 9.6.1 and JDK 17. Do not change these pins based only on the earlier minSdk/metadata errors.
- CI run 53137307345 completed the debug build, app unit-test task, core unit-test task, merged-manifest exclusion scan and runtime dependency exclusion scan successfully. The emulator first-launch step had not completed at the time of this audit, so this run is not a full WO-01 pass.
- Build success does not close the dependency license/provenance gate. Exact license identifiers, upstream license URLs, NOTICE/COPYING obligations, transitive dependency review and a generated SBOM/license report remain outstanding for the selected dependency set.
- The CI exclusion patterns were expanded to include additional common analytics, crash-reporting, attribution and install-referrer artifacts. These automated scans are defense-in-depth, not a substitute for the required complete dependency/license inventory.
- Official compatibility references: https://developer.android.com/build/releases/agp-9-4-0-release-notes ; https://kotlinlang.org/docs/gradle-configure-project.html ; https://kotlinlang.org/docs/whatsnew25.html.


## 11. WO-03 Room driver addition (2027-01-02)

- Added `androidx.sqlite:sqlite-framework:2.7.1` for Room 3's `AndroidSQLiteDriver`. The driver uses Android framework SQLite; no custom native SQLite binary was added.
- Room remains pinned to `androidx.room3:room3-runtime:3.0.3` and `androidx.room3:room3-compiler:3.0.3` via KSP.
- Official references: https://developer.android.com/jetpack/androidx/releases/room3 and https://developer.android.com/jetpack/androidx/releases/sqlite.
- The artifact/version is recorded for dependency traceability. Full transitive license, NOTICE, security advisory and SBOM review remains open under WO-09.


## 12. Compose Foundation coordinate correction (2027-01-02)

- CI #73 found the newly used Compose Foundation alias resolving as the nonexistent `androidx.compose.ui:foundation` coordinate.
- Corrected it to `androidx.compose.foundation:foundation`, with its version supplied by the existing Compose BOM `2026.06.00`.
- The coordinate correction is in source commit `232a23a3969049554bafcfc123ccf22cf1dd731c`. A successful dependency-resolution/build run is still required before treating it as verified.
- Compose Foundation is an AndroidX artifact under Apache-2.0. Full transitive license/SBOM review remains WO-09.
