# RAIN Dependency and License Decision Register

**Status:** R4 candidate register; no dependency has been added to a build yet.  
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
