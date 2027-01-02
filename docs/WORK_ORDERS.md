# RAIN R5 Implementation Work Orders

**Prepared during:** R4 Architecture and Specification  
**Status:** Drafted for execution after R4 exit criteria are verified  
**Architecture:** ../architecture/RAIN_ARCHITECTURE.md  
**Parity source:** ../research/R3_CAPABILITY_PARITY_MATRIX.md

## Work-order rules

- Implement against the R4 architecture and R3 capability matrix.
- Keep all features free and omit all advertising, VIP/Premium, paid membership, billing, payments, credits, ad attribution and monetization SDKs.
- Do not copy decompiled prototype code or native binaries.
- Treat `com.rain.browser` as the new RAIN application identity; do not inherit identity/signing material from an unrelated legacy app.
- Create RAIN-owned signing credentials only under an explicitly approved release-preparation task; do not publish an official APK without approval.
- Do not create/publish an official APK without explicit owner approval.
- Every work order must include automated tests and a Work Log entry with exact evidence.
- A feature is complete only after its end-to-end acceptance tests pass.

## Current execution status

| Work order | Status | Evidence / remaining gate |
|---|---|---|
| WO-01 | Complete | Clean-checkout CI run 53143155090 on commit 126d21ba27ed0518839861e353115fd0cf247fe3 passed. The committed Gradle 9.6.1 wrapper was used without generation; wrapper JAR checksum verified; debug build, app/core unit tests, manifest/runtime monetization exclusion scans, clean Android API 36 install, MainActivity process check and APK metadata assertions all passed. This closes the WO-01 acceptance criteria. Full dependency license/provenance and SBOM review remains tracked under WO-09. |
| WO-02 | Complete | CI run `53174619534` on source commit `5ede8175660f48b1bdb7d5094faafad40331dbc0` completed successfully. `BrowserTabCommands` in the architecture-approved `:app/feature/browser/domain` package compiled against existing `:core` contracts; wrapper verification, `:app:assembleDebug`, `:app:testDebugUnitTest`, `:core:check`, merged-manifest/runtime monetization exclusion scans, clean Android API 36 install/launch, APK metadata assertions and `connectedDebugAndroidTest` all passed. Job log confirms Android instrumentation ran on API 36 and Gradle ended `BUILD SUCCESSFUL`. CI: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53174619534. No official APK/release was created or published. |
| WO-03 | In progress | CI #86 `53288790966` still failed 7/8 on API 36 at the same native WebView provider SIGTRAP. A second lifecycle defect was found in `releaseAll()`: screen disposal still destroyed attached WebViews before Compose released them. Commit `f1e1f1383fa753113d704aa8e3cc7fbf05f8ef76` now defers screen-wide teardown through AndroidView `onRelease`. The API 35 full verification run for this exact source head is required before closure; API 36 provider compatibility remains tracked for WO-09. Work Log section 63 records the correction. |
| WO-04 | Not started | Provider/extractor adapters |
| WO-05 | Not started | Media3 player/session |
| WO-06 | Not started | Unified download engine |
| WO-07 | Not started | Room persistence and library |
| WO-08 | Not started | Social saver/settings/notifications |
| WO-09 | Not started | Integration/security/parity acceptance |

## Execution order

| ID | Work order | Main output | Depends on |
|---|---|---|---|
| WO-01 | Repository/build scaffold and compatibility baseline | Reproducible Kotlin/Gradle project with app/core modules, version catalog and identity guardrails | R4 |
| WO-02 | Core contracts and app composition | Stable models, typed results/errors, interfaces, DI bindings and navigation shell | WO-01 |
| WO-03 | Browser foundation | WebView engine adapter, home/address/search, tabs, navigation, history, bookmarks and secure file chooser | WO-02 |
| WO-04 | Provider/extractor framework | Provider registry, capability model, URL resolver, search/detail/stream/subtitle adapters and typed source errors | WO-02 |
| WO-05 | Unified player | Media3 player/session, queue, local/remote sources, audio focus, background controls, progress and subtitles | WO-02, WO-04 |
| WO-06 | Unified download engine | Persistent task state, browser/extractor producers, resume/retry/cancel, SAF finalization and UIDT/WorkManager scheduling | WO-02, WO-03, WO-04 |
| WO-07 | Library and persistence | Room schema/migrations, history, bookmarks, playlists, subscriptions/feed groups, local media and cache cleanup | WO-02, WO-03, WO-04, WO-05, WO-06 |
| WO-08 | Social saver, settings and notifications | SAF-based WhatsApp status support, safe public-link adapters, privacy settings, opt-in source notifications | WO-03, WO-06, WO-07 |
| WO-09 | Integration, security and parity acceptance | End-to-end tests, merged-manifest/dependency/license scans, Android 13–16 behavior and parity report | WO-03 through WO-08 |


## Capability-to-work-order traceability

| R3 capability group | Implementing work order(s) |
|---|---|
| Browser home, navigation, tabs, history, bookmarks, deep links and browser media detection | WO-03 |
| Browser file downloads and browser-originated media candidates | WO-03, WO-06 |
| Provider URL routing, search, media detail, channels, playlists, shorts, music, comments, live chat, subtitles and source restrictions | WO-04 |
| Video/audio playback, queue, resume, background playback, MediaSession and captions | WO-05 |
| Browser file, browser media, extractor stream and subtitle download; pause/resume/retry/cancel; track pairing | WO-06 |
| Local library, local/remote playlists, watch/search history, subscriptions, feed groups, SAF and video cleanup | WO-07 |
| WhatsApp status SAF flow and safe public/authorized social URLs | WO-08 |
| Settings, language, notification preferences and opt-in content updates | WO-08 |
| Ads/VIP/Premium/billing/payments/attribution/promotional catalog exclusion | WO-01, WO-09 |
| Dependency provenance, native libraries, runtime compatibility and end-to-end parity verification | WO-01, WO-09 |

## WO-01 — Repository/build scaffold and compatibility baseline

**Inputs**
- Current repository tree and README.
- New RAIN application identity and build baseline from R4 architecture.
- R4 architecture build baseline.

**Tasks**
1. Create Gradle Kotlin DSL settings/build files and Gradle wrapper.
2. Create :app and :core modules.
3. Add version catalog and pin stable plugin/library versions.
4. Configure Kotlin, Compose, Hilt/KSP, Room/KSP, Coroutines, DataStore, WorkManager, AndroidX WebKit and Media3.
5. Preserve applicationId com.rain.browser.
6. Set the initial application version to `versionName 1.0.0` and `versionCode 1`; validate minSdk 23 against every resolved dependency.
7. Do not import or reuse signing material from another app. Provision new RAIN release signing only with explicit approval.

**Acceptance**
- Clean checkout syncs and builds a debug variant.
- App builds and installs as a clean first installation on supported Android devices.
- Application ID and version metadata identify the new RAIN app; no legacy package/signature compatibility is assumed.
- Merged manifest has no ad, billing, analytics or attribution SDK residue.

## WO-02 — Core contracts and app composition

**Tasks**
1. Define shared IDs, models, typed results and error hierarchy.
2. Define BrowserGateway, BrowserMediaDetector, MediaResolver, DiscoveryRepository, PlayerGateway, DownloadGateway, LibraryGateway, SettingsGateway and NotificationGateway.
3. Bind implementations only in the app composition root.
4. Add navigation shell and dependency-injection graph.
5. Enforce package dependency rules.

**Acceptance**
- Core compiles without importing feature packages.
- Feature packages compile against core contracts.
- Contract unit tests cover null/partial metadata and typed failure mapping.
- No sensitive request/session headers appear in core APIs or event models.

## WO-03 — Browser foundation

**Tasks**
1. Implement BrowserEngine adapter using Android System WebView.
2. Add address/query classifier, navigation, tabs, back/forward/reload and renderer recovery.
3. Add browser history, bookmarks and tab persistence.
4. Add safe file chooser and external intent validation.
5. Add custom home and configurable search provider.
6. Add browser media detection that emits safe candidates only.

**Acceptance**
- Navigate, redirect, reload, back/forward, switch/close/restore tabs.
- History/bookmarks CRUD and process recreation pass.
- File chooser uses SAF; denial/revocation is handled.
- No cookie/session data crosses into extractor/download contracts.
- Unsafe URL schemes and hostile intents are rejected.

**Latest runtime evidence — CI #80**
- Run: `53250143210`, URL: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53250143210.
- Build, app unit tests, Core checks, Android instrumentation Kotlin compilation, manifest/dependency monetization scans, helper-script validation, API 36 emulator readiness, clean install, MainActivity launch, process detection and APK metadata checks passed.
- Connected instrumentation executed 8 tests: 7 passed and 1 failed. The sole failure was `BrowserWebViewNavigationTest.webViewSupportsRedirectBackForwardReloadAndFreshRendererRestore`.
- The test logcat records the RAIN process terminating with native `SIGTRAP` in `libwebviewchromium.so` while the test had launched `MainActivity` and separately instantiated a second `BrowserWebViewController`/WebView. The tombstone contains one unsymbolicated Chromium frame; it does not prove a specific Chromium or application defect.
- The other 7 connected tests passed, including database recreation, tab/history/bookmark lifecycle, persisted search provider and SAF picker/URI checks.

**Follow-up source commit**
- Commit `6abd9127f37a8bd47bd20dcd74d2ca43ffd1b3fb` completes the navigation-test fixture change: it obtains the app's injected singleton controller, creates the tab through BrowserGateway, and uses gateway navigation to trigger the real BrowserScreen/WebView composition.
- The test retains redirect, back, forward, reload and fresh-WebView restoration checks. CI #82 was automatically queued for this exact source commit; no result is claimed yet.

**Corrective action**
- Replace the test's independently constructed controller with the controller injected into the launched `MainActivity`; create the test tab through the real `BrowserGateway`. This removes the test-only second controller/WebView and exercises the app's actual singleton controller and composition lifecycle.
- Keep the redirect/back/forward/reload/fresh-WebView assertions intact. This is a test-fixture isolation correction, not a relaxation of the Browser acceptance criteria.
- Re-run connected instrumentation only after the source and documentation update is committed. If the native crash persists, investigate the new artifact/tombstone; do not infer a root cause from the one-frame stack.

**Current status**
- WO-03 remains **In progress**. CI #80 is failed because of the one native WebView test failure; it is not a full acceptance pass.
- Download transfer remains WO-06; file chooser `MODE_SAVE` remains unsupported by design; real OS renderer-death recovery is not yet force-simulated; dependency provenance/license/SBOM remains WO-09.
- No official APK/release was created or published.

## WO-04 — Provider/extractor framework

**Tasks**
1. Implement provider registry and capability descriptors.
2. Implement URL-to-provider resolution and typed unsupported errors.
3. Implement search, media detail, channel, playlist, comments/live-chat, shorts, music category/chart/release, feed and stream metadata interfaces.
4. Add subtitle and source-restriction error models.
5. Add provider fixtures and compatibility harness.
6. Do not reuse GreenTuber Kju code until exact provenance/license is cleared.

**Acceptance**
- Each provider advertises only implemented capabilities.
- Search/detail/stream errors map to user-visible states.
- Private, paid, age-restricted and geographic restrictions are never bypassed.
- No source credential/cookie is logged or passed through generic contracts.

## WO-05 — Unified player

**Tasks**
1. Implement Media3-backed PlayerGateway and media session.
2. Implement queue, play/pause/seek/speed/track selection and progress persistence.
3. Implement local, browser-candidate and extractor stream source adapters.
4. Add background audio playback and notification controls.
5. Add subtitles/captions where the provider supplies compatible tracks.

**Acceptance**
- Local and remote audio/video play on supported devices.
- Queue next/previous and resume progress work.
- Audio focus, noisy-route, screen-off and service recreation tests pass.
- Unsupported codecs/protocols fail with a clear typed error.

## WO-06 — Unified download engine

**Tasks**
1. Implement Room-backed DownloadTask state machine and bounded concurrency.
2. Implement browser file, browser media, extractor stream and subtitle producers.
3. Implement HTTP Range/ETag-safe resume and retry.
4. Stage resumable content in app-private temporary files; finalize to SAF after integrity checks.
5. Implement video/audio pairing and mux only through a verified compatible adapter.
6. Use UIDT jobs for long user-initiated transfers on API 34+; WorkManager for deferrable work; older-platform fallback follows current OS policy.
7. Implement notifications and task controls.

**Acceptance**
- Pause/resume/cancel/retry and process-death recovery pass.
- Network loss and expired stream produce deterministic state/error.
- Low disk, SAF grant revocation and duplicate destination are handled.
- Browser and extractor tasks share one queue/task history.
- No raw cookies or auth headers are persisted.

## WO-07 — Library and persistence

**Tasks**
1. Implement Room entities/DAOs/repositories and explicit migrations.
2. Implement browser history/bookmarks, media search/watch history and playback progress.
3. Implement local and remote playlists, subscriptions and feed groups.
4. Implement local media browsing through MediaStore/SAF.
5. Implement user-confirmed local video cleanup and deletion, including selection and size summary.
6. Implement temporary cache expiration (default 24 hours) without deleting explicit user downloads.

**Acceptance**
- Database migration preserves existing user data.
- CRUD, sorting, duplicate handling and missing-file states pass.
- Delete operation always uses explicit user/system confirmation.
- Cache expiry never deletes an explicit download.

## WO-08 — Social saver, settings and notifications

**Tasks**
1. Implement WhatsApp status access through user-selected SAF folder only.
2. Implement only public/authorized social URL support; no WebView cookie scraping.
3. Add settings for privacy, search, player, download, storage, history, appearance and notifications.
4. Add opt-in subscription/feed notifications and download/playback notifications.
5. Keep source accounts optional and separate from RAIN identity.

**Acceptance**
- SAF selection/revocation and image/video status handling pass.
- No Facebook/Instagram session cookie export or hidden login scraping.
- Notification permission denial does not break browsing/playback/download UI.
- No marketing, ad or paid membership notifications.

## WO-09 — Integration, security and parity acceptance

**Tasks**
1. Run full unit, instrumentation and integration suites.
2. Test Android API 33, 34, 35 and 36 behavior.
3. Run dependency/license inventory and native binary provenance scan.
4. Scan source, resources and merged manifest for ad/billing/analytics/attribution remnants.
5. Test upgrade install, data preservation, process death, background limits and network failures.
6. Update the R3 parity matrix with implementation evidence and remaining gaps.

**Acceptance**
- Each implemented capability passes its end-to-end workflow.
- No excluded monetization component is present in dependency graph, manifest, resources or runtime network traces.
- License notices and dependency provenance are complete.
- No release APK or publishing action is performed without owner approval.

## R5 completion reporting

Each work order must report:
- Exact commit and files changed.
- Tests/builds and environment.
- Evidence per acceptance criterion.
- Remaining failures and known limitations.
- Whether the R3 capability row is implemented, partially implemented, blocked or excluded.


**Latest runtime evidence — CI #82 (2027-01-02)**
- Run: `53252776082`, URL: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53252776082; tested source `6abd9127f37a8bd47bd20dcd74d2ca43ffd1b3fb`.
- Build, unit tests, Core checks, instrumentation compilation, monetization scans and emulator clean-install/launch checks passed. Connected instrumentation: 7/8 passed; the sole failure remains `BrowserWebViewNavigationTest.webViewSupportsRedirectBackForwardReloadAndFreshRendererRestore`.
- Artifact `18448396310` contains XML and per-test logcat. PID 3740 terminated with native `SIGTRAP` in `libwebviewchromium.so`; the tombstone has one unsymbolicated frame and no Java fatal exception. The underlying root cause remains unproven.
- The prior duplicate-controller fixture was removed, but that correction did not resolve the crash. Review found the test's recovery phase manually destroys a WebView still owned by Compose and attaches a replacement through `Activity.addContentView()`, bypassing BrowserScreen's production `rendererRevision` recomposition lifecycle. This is a test-lifecycle mismatch and plausible trigger, not confirmed native root cause.
- Next: make recovery assertions follow the production Compose replacement lifecycle with deterministic synchronization; do not weaken/remove recovery assertions. Inspect fresh tombstone/provider metadata if the crash persists.
- WO-03 remains **In progress**. No full acceptance or official release is claimed.


**Follow-up — Compose-owned recovery test**
- Source commit: `8a11b6f80425c305327ec810490e352ad89c3c26`.
- Removed manual `Activity.addContentView()` replacement attachment from the navigation test. The test now requests recovery, switches to a temporary tab to allow Compose to dispose the previous AndroidView, returns to the original tab so BrowserScreen recreates the WebView through its normal factory, and verifies the restored page path using JavaScript evaluation.
- Redirect/back/forward/reload and recovery assertions remain intact. This validates Compose ownership and recreation, not an actual OS renderer-process death event.
- A new CI run is queued by the source commit; review its exact connected-test XML and logcat before deciding whether the native SIGTRAP is resolved. WO-03 remains **In progress**.


**Latest runtime evidence — CI #83 (2027-01-02)**
- Run: `53275944359`, URL: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53275944359; source head `8a11b6f80425c305327ec810490e352ad89c3c26`.
- Build, unit tests, Core checks, instrumentation Kotlin compilation, monetization scans and helper syntax checks passed.
- Emulator failed before app installation and before connected instrumentation. Artifact `18456254974` shows Package Manager/Activity Manager/Window services unavailable while ADB still reports the device online. Logcat shows Watchdog killing `system_server` after a 60-second main-thread block in ActivityManagerService; no RAIN instrumentation test ran.
- The readiness diagnostic then exited prematurely because `head -c 120` was called with an empty package-probe variable. Corrected in `ci/run_android_emulator.sh` using safe Bash substring expansion. This fixes the harness diagnostic path, not the emulator Watchdog issue.
- WO-03 remains **In progress**. The Compose-owned WebView recovery test is still unverified by connected instrumentation; rerun CI and inspect Watchdog evidence if the emulator fails again.
