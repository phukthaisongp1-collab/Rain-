# R2 — GreenTuber-Research Reverse-Engineering Analysis

**Status:** In progress  
**Started:** 2027-01-01 (Asia/Bangkok)  
**Source archive:** `GreenTuber-Research-Full.zip` (Library asset; read-only)  
**Repository:** `phukthaisongp1-collab/Rain-` / `main`

## 1. Objective and evidence policy

Analyze the GreenTuber prototype's archive, manifest, first-party component structure, extractor, search/discovery, player, queue, and download paths. This is an initial static-source pass. Decompiled source is evidence of code structure and intended workflows, not proof of live service availability or runtime success.

The source archive was not modified. No code has been copied into RAIN.

## 2. Archive inventory — verified

The Library archive was retrieved and inspected as a ZIP file.

| Item | Observed |
|---|---:|
| ZIP entries, including directories | 25,428 |
| File entries | 23,888 |
| Compressed archive size | 47,954,990 bytes |
| Java source files in base decompilation | 22,153 |
| Java files under first-party package `by.green.tuber` | 322 |
| Java files under `org.factor.kju.extractor` | 163 |
| APK artifacts | 3 |

Archive structure includes:

- `App-Research/APK/base.apk`
- `App-Research/APK/split_config.th.apk`
- `App-Research/APK/split_config.xxhdpi.apk`
- `App-Research/Decompiled/base/sources/`
- `App-Research/Decompiled/base/resources/`
- Decompiled language and density split resources.

This archive is also an APK decompilation, not a confirmed original Gradle project. Build scripts, original dependency declarations, and original source repository provenance are not yet established.

## 3. Application identity and platform metadata — verified

Source: `App-Research/Decompiled/base/resources/AndroidManifest.xml`

- Package: `by.green.tuber`
- Version name: `0.2.0.6`
- Version code: `155`
- Minimum SDK: `23`
- Target SDK: `36`
- Compile SDK metadata: `36`
- Application class: `by.green.tuber.App`
- Launcher activity: `by.green.tuber.MainActivity`
- Main activity is declared `singleTask` and supports normal launcher and Android TV leanback launch.
- App declares HTTP/HTTPS and custom `greentuber://watch` routing through `RouterActivity`.
- Manifest counts: 29 activities, 15 services, 13 receivers, 10 providers, 13 metadata entries, and 20 uses-permission declarations.

These values describe the prototype only and are not automatically suitable for the RAIN app.

## 4. First-party component map — initial source evidence

There are 322 Java files under `by.green.tuber`, organized into feature groups including:

- `fragments` (77 files): search/list, video detail, related content, and other discovery screens.
- `player` (33 files): player service, playback queue, player controls, adaptive playback support, and helper UI.
- `util` (33 files): shared utilities and dialogs.
- `pot` (30 files): app-specific feature/support classes.
- `settings` (24 files): settings screens and preferences.
- `views` (24 files): reusable UI components.
- `network` (20 files): network request and response handling.
- `local` (9 files): account/local-state components.
- `notifications` (7 files): notification and worker classes.
- `streams` (5 files): stream/file handling.
- `database` (4 files): persistence.
- `download` (4 files): download UI and dialogs.

### App and navigation

- `MainActivity` is the main host activity, with fragment/navigation and lifecycle handling.
- `RouterActivity` handles incoming HTTP/HTTPS, custom `greentuber://watch`, media-play-from-search, NDEF, and share intents; a nested FetcherService is declared.
- `AccountActivity`, `AccActivity`, `SafetyActivity`, settings, error, feedback, and update activities are present.
- `PanicResponderActivity` is declared for a panic-trigger action.
- `StopAdsActivity`, `VipActivity`, account/sign-up flows and related screens are prototype monetization/account surfaces and are not to be carried into RAIN unless an unrelated free capability can be separated and justified.

### Search and content discovery

- `fragments/list/search/SearchFragment` is the dedicated search fragment. It contains query/editor callbacks, focus handling, asynchronous request/response callbacks, result-list interaction, and a method declared to throw `ExtractionException`.
- `fragments/detail/VideoDetailFragment` is a large detail screen. It directly references `org.factor.kju.extractor.stream` types and includes stream-selection, player-queue, and download-related interaction methods.
- Related-items fragments and list fragments are present.
- Extractor exception types cover parsing, no-auth, ReCaptcha, age restriction, geographic restriction, private/unavailable/unsupported content, and paid-content cases. These are important error states for a robust user workflow.

### Extractor and stream selection

- The archive contains 163 Java files under `org.factor.kju.extractor`, including search, stream, channel, playlist, link-handler, extractor, and exception packages.
- The app uses `org.factor.kju.extractor.stream` models for stream selection and detail-to-player handoff.
- `VideoDetailFragment` has a method taking stream metadata and stream-info objects, and methods that create/update playback queue entries.
- `KiwiStreamExtractor` is present under the extractor package.
- The exact upstream project/fork, service coverage, parser implementation, supported codecs/containers, and license must be identified before any reuse. The class namespace alone is not sufficient provenance.

### Playback and queue

- `player/PlayerService` is an Android service with create/start/destroy/task-removed lifecycle methods and foreground media playback declaration.
- `player/PlayQueueActivity` provides a dedicated queue UI with seek/progress callbacks and queue mutation methods.
- `VideoDetailFragment` connects stream metadata to player/queue objects and interacts with the player service.
- `player/abr/v2` includes `SabrSessionManager`, `SabrSession`, `SabrSegmentStore`, `SabrMediaAssembler`, `UmpStreamReader`, `SabrResponseProcessor`, `SabrSegmentLocator`, and `SabrTrackReader`. This is direct evidence of a SABR/UMP-oriented adaptive streaming implementation path in the decompiled source.
- Player settings include `PlayerSettingsFragment` and `VideoAudioSettingsFragment`.
- Runtime playback success, codec compatibility, service resilience, and SABR behavior are not yet tested.

### Downloads and storage

- `download/DownloadActivity` and `download/DownloadDialog` provide the app-level download UI.
- The manifest declares `us.shandian.giga.service.DownloadManagerService`.
- `DownloadDialog` binds to a service and references extractor stream types, file destination handling, and `StoredFileHelper`.
- `streams/io/StoredFileHelper` is responsible for file/URI/storage handling; it must be assessed for scoped-storage compatibility before any adaptation.
- Download manager service, queue persistence, pause/resume/cancel behavior, retry handling, and notification details require deeper source tracing.

## 5. Monetization and excluded systems — confirmed presence

The manifest and source contain explicit monetization systems:

- `com.android.vending.BILLING` permission and Google Play Billing service queries.
- Google Mobile Ads metadata, services, and activity declarations.
- Yandex Mobile Ads initialization/provider/activity declarations.
- `StopAdsActivity`, `VipActivity`, VIP artwork/resources, and ad-related dialogs such as `DialogDownloadAds`.
- Advertising identifier and Android AdServices permissions.
- AppMetrica/attribution and install-referrer-related components.

These are prototype-only and must be excluded from RAIN, including their SDKs, permissions, manifest components, resources, APIs, and paid-tier feature locks.

The extractor also defines exceptions for paid content, Kiwi Music Premium, and SoundCloud Go+ content. These appear to represent upstream content-access restrictions, not RAIN paid membership. RAIN must not add its own paid tier; it should handle third-party source restrictions honestly and not attempt to bypass access controls.

## 6. Permissions and platform risks

The manifest includes notifications, boot-completed, internet, wake lock, network state, legacy storage, system alert window, foreground service, package deletion, advertising identifier, AdServices, billing, and foreground-service data-sync/media-playback permissions.

The app also declares `usesCleartextTraffic=true` and requests legacy external storage. These are security/privacy and platform-compatibility risks and must not be copied without a clear, narrowly scoped justification. RAIN should default to HTTPS, modern scoped storage/Storage Access Framework, least-privilege permissions, and explicit foreground-service types.

## 7. Provisional capability inventory

| Capability | Evidence | Status | Remaining verification |
|---|---|---|---|
| Search/content discovery | SearchFragment, MainActivity, extractor search package | Source candidate confirmed | Trace service queries, pagination, suggestions, filters, history |
| Video detail | VideoDetailFragment | Source candidate confirmed | Trace metadata, related items, error handling, user actions |
| Extractor/stream selection | 163 extractor files, stream models, KiwiStreamExtractor | Source candidate confirmed | Establish upstream provenance, supported services, format selection, signatures |
| Adaptive SABR/UMP playback | player/abr/v2 classes | Source candidate confirmed | Trace request protocol, segment lifecycle, fallback and error recovery |
| Player service | PlayerService, manifest foreground mediaPlayback | Source candidate confirmed | Trace notification/media session, audio focus, task removal, lifecycle |
| Playback queue | PlayQueueActivity, playqueue package | Source candidate confirmed | Trace add/remove/reorder/repeat/shuffle/persistence |
| Downloads | DownloadActivity, DownloadDialog, DownloadManagerService | Source candidate confirmed | Trace enqueue, service binding, pause/resume/cancel, retries, file output |
| File/storage management | StoredFileHelper, FilePickerActivityHelper | Source candidate confirmed | Trace SAF, URI permissions, naming, collisions, cleanup |
| Account/sign-in | AccountActivity, signup/local account fragments | Unverified/review | Determine whether optional account is needed for free functions; no RAIN paid accounts |
| Notifications/background workers | notifications package, boot receiver, services | Source candidate confirmed | Trace schedules, user controls, privacy, Android background restrictions |
| VIP/ads/billing | manifest, VipActivity, StopAdsActivity, billing permission | Excluded | Ensure none of these enter RAIN |

## 8. License and provenance gate

The archive includes a large extractor package under `org.factor.kju.extractor`, AndroidX/third-party libraries, Yandex/Google advertising SDKs, AppMetrica, and other bundled dependencies. The exact source project, version, license, notices, and modifications of the extractor fork are not yet verified.

Before reuse:
1. Identify the extractor's upstream repository and exact version/commit.
2. Inspect bundled LICENSE/NOTICE/copyright resources.
3. Check app-level and dependency-level redistribution/modification terms.
4. Exclude ad, billing, VIP, analytics/attribution SDKs unless a non-monetization component is proven necessary and independently approved by project constraints.
5. Prefer official maintained libraries or clean reimplementation where decompiled provenance is uncertain.

No code has been reused from this archive.

## 9. Open questions and next R2 actions

1. Identify extractor upstream, version, supported services, and license.
2. Trace SearchFragment request execution, query model, pagination, and result mapping.
3. Trace VideoDetailFragment stream loading, stream/format selection, captions/subtitles, related items, and player/download handoff.
4. Trace PlayerService, media session, notification, audio focus, queue, and lifecycle.
5. Trace SABR/UMP request, segment storage, media assembly, and fallback behavior.
6. Trace DownloadDialog and DownloadManagerService including persistence, retries, notifications, and SAF output.
7. Identify database schema and preference/settings model.
8. Scan app-owned source/resources for VIP/premium/payment/billing references and separate them from upstream extractor content restriction errors.
9. Audit network endpoints, telemetry, account behavior, cleartext traffic, and privacy-sensitive data.
10. Complete license/provenance review.
11. Update this report and `docs/WORK_LOG.md` at each meaningful checkpoint.

## 10. Verification performed in this pass

- Retrieved `GreenTuber-Research-Full.zip` from the Library.
- Enumerated ZIP entries, file types, and source package counts.
- Read the base decoded Android manifest.
- Inspected first-party MainActivity, SearchFragment, VideoDetailFragment, PlayerService, PlayQueueActivity, DownloadActivity, DownloadDialog, network manager, StoredFileHelper, DownloadManagerService, App, and VipActivity source declarations.
- Identified the extractor package and SABR/UMP source classes.
- No build, installation, runtime interaction, network capture, unit test, or instrumentation test was run.
