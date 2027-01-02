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
| WO-03 | In progress | Complete Browser foundation rework committed as `5147331c572058faa4090f2a868f951b472361fb` (not yet CI-verified). Includes System WebView controller, secure URL/intent handling, Room tabs/history/bookmarks, Google-default configurable search provider (DuckDuckGo in Settings), SAF upload picker, renderer recovery, media detection and signed-URL redaction before persistence. CI #72 (`53230757437`) passed build/unit/exclusion scans and clean API 36 install/launch/process/metadata checks, but instrumentation did not start because the emulator action split a multi-line shell conditional. The emulator flow is now isolated in `ci/run_android_emulator.sh`, with instrumentation diagnostics in `ci/run_android_instrumentation.sh`; final rework still requires a fresh full CI run and runtime evidence. CI #73 (`53237681466`) failed before compilation because the Compose Foundation alias used the invalid group `androidx.compose.ui`; corrected to `androidx.compose.foundation:foundation` in `232a23a3969049554bafcfc123ccf22cf1dd731c`. Added Room KSP schema export and CI schema artifact capture. Next run must verify the corrected dependency graph and generated schema. CI #73 follow-up documentation commit: `1fd2c4d6051fe1fb0feffc2d66ab95fc710d4285`. Architecture/work-log/dependency documentation update: `b2f26b460f7af9976b865891a2326270857c19ab`. Renderer death is not forcibly simulated; download transfer remains WO-06; MODE_SAVE is intentionally unsupported. |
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
