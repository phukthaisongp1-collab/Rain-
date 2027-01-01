# R2 — GreenTuber-Research Reverse-Engineering Analysis

**Status:** Complete (static-source analysis; runtime behavior not tested)  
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


## 11. Additional source tracing and refined findings

### Extractor engine implementation

- `org.factor.kju.extractor.serv.extractors.KiwiStreamExtractor` is a concrete extractor implementation extending the package's stream-extractor base class.
- Its decompiled source imports Rhino JavaScript engine APIs (`org.mozilla.javascript.Context`, `Function`, and `ScriptableObject`) alongside stream/format models and network/HTTP types. This is evidence that the implementation includes JavaScript execution as part of its extraction/decryption workflow; the exact script inputs and execution boundary require security review.
- The source has explicit handling for age restriction, unavailable content, geographic restriction, paid content, private content, and parsing errors.
- The archive has 163 extractor-package Java files, but many service-specific implementations appear to be absent, folded into the custom Kiwi extractor, or represented by obfuscated/dependency code. The service coverage must not be inferred from package count. The exact upstream source and supported platforms remain unverified.
- The use of Rhino means RAIN must treat extracted scripts and remote metadata as untrusted input, isolate execution, constrain resources, and avoid exposing app secrets or privileged APIs to the JS runtime.

### Search and detail flow

- `SearchFragment` contains query entry/editor callbacks, focus and keyboard handling, asynchronous result callbacks, result interaction, and an extraction call that can throw `ExtractionException`.
- `VideoDetailFragment` is a central workflow coordinator: it consumes extractor stream objects, handles stream-related UI, creates/updates player queue entries, and exposes download-related operations.
- This establishes a high-level flow: search/query → result list → video detail → stream selection → player queue/service or download dialog. Exact request URLs, pagination cursors, and mapping fields still require tracing into the obfuscated network/extractor collaborators.

### Player and adaptive streaming

- `PlayerService` is declared as a foreground media-playback service and implements create/start/destroy/task-removed lifecycle callbacks.
- `PlayQueueActivity` has seek/progress tracking and queue interaction methods.
- The `player/abr/v2` package contains explicit SABR/UMP session, segment-store, media-assembly, response-processing, segment-location, and track-reader classes. This is a substantial implementation surface, not merely a generic ExoPlayer wrapper.
- The exact media engine version and how SABR is integrated into its data-source/track pipeline remain to be established. No claim of successful playback or current YouTube compatibility is made.

### Download and file output

- `DownloadDialog` has a stream-selection adapter, service connection callbacks, progress controls, and methods that accept a `StoredFileHelper` and Android `Uri`.
- `DownloadManagerService` is a separate service under `us.shandian.giga.service`; the manifest declares it with foreground-service type `dataSync`.
- `StoredFileHelper` references Android document-provider and storage APIs, including `DocumentsContract`, which indicates support for URI/document-tree based output in addition to legacy filesystem paths.
- This source suggests a distinct download manager from RAIN-Research's browser media-detection flow. RAIN's unified design should preserve both workflows: browser-originated media downloads and extractor-selected stream downloads, while implementing one coherent transfer/storage engine.

### Monetization code confirmed in app-owned package

A focused scan of the first-party `by.green.tuber` Java sources found:
- VIP-related references in `VipActivity`, `DialogShareVip`, home/account and other UI classes.
- Billing/purchase references in `StopAdsActivity` and `MainActivity`.
- Ad-related references in `DefaultHomeFragment`, network/utility classes, `StopAdsFragment`, and other screens.
- Manifest declares `com.android.vending.BILLING`, Google Mobile Ads, Yandex Mobile Ads, ad identifier and AdServices permissions, plus VIP/StopAds activities and resources.

Therefore these are not merely third-party transitive SDK declarations: the app-owned source has explicit ad/VIP/purchase integration points. They are excluded from RAIN. The functional free portions of search, detail, player, queue, and download must be separated from monetization UI rather than discarded wholesale.

### Storage and transport security

- The manifest sets `usesCleartextTraffic=true`; RAIN should not copy this global allowance.
- Legacy external-storage permissions and `requestLegacyExternalStorage=true` are declared. RAIN should use scoped storage and the Storage Access Framework where appropriate.
- `SYSTEM_ALERT_WINDOW`, package-delete, boot receiver, and broad background-service permissions are also present; each must be justified independently before inclusion.
- The archive contains an RxJava Apache-2.0 copyright notice and jsoup README, but this is not a complete dependency license inventory. The extractor's provenance/license is still unknown.

## 12. Current R2 assessment

R2 static-source analysis is **complete** within the limits of the decompiled archive. The archive inventory, manifest baseline, primary feature/component map, first-party monetization presence, extractor/JavaScript engine evidence, SABR/UMP class inventory, and download/storage entry points are documented. The main remaining work is tracing exact data contracts and collaborator implementations, identifying extractor upstream provenance and service coverage, and auditing dependencies/network/privacy behavior.

No runtime behavior, live extraction, playback, download, or build compatibility has been validated. Those remain explicitly unverified.


## 13. Extractor service registry — direct source evidence

Further tracing identified the app's service registry:

- `p057eb.g` provides service lookup by numeric ID and URL matching.
- `p057eb.m` declares the immutable service list. The decompiled registry includes:
  - YouTube (ID 1).
  - Trending (2), Subscriptions (3), History (4), Music (5), Games (6), Films (7).
  - Channel subscriptions (8), Liked (9), Watch Later (10), Library (11), Notifications (12), Shorts (15).
  - Music Full (14), Music Chart (27), Music New Release (26).
  - PeerTube (55).
- The service registry is not simply a list of external websites: several entries are YouTube content feeds/categories (Trending, Subs, History, Shorts, etc.), while PeerTube is a separate platform service.
- `p057eb.g.f(String)` selects the service whose URL handler matches the supplied URL; `p057eb.g.e(int)` resolves a service by ID and throws an ExtractionException for unknown IDs.
- `VideoDetailFragment.L1(...)` stores service ID, URL, title, queue item, and stream metadata; it then calls the extractor service lookup `p057eb.g.e(serviceId)`. `G1(...)` routes selected media into the detail/player state and handles a content-not-available condition for a YouTube URL.
- This establishes the architecture as a service-registry-based extractor with explicit service routing and feed categories. It does not prove current service endpoints work online.

## 14. R2 updated capability mapping

The R2 feature model now has a clearer end-to-end flow:

1. **Discovery:** MainActivity hosts navigation/fragments; SearchFragment accepts search input and requests extractor-backed results; service registry provides service-specific feed categories such as trending, subscriptions, history, shorts, and music.
2. **Content detail:** VideoDetailFragment loads metadata and stream objects, handles related items and errors, and stores selected service/URL/title state.
3. **Playback:** Detail workflow maps stream selection into a playback queue; PlayerService owns background media playback; PlayQueueActivity exposes queue controls.
4. **Download:** Detail/download dialog selects stream/file output, binds to DownloadManagerService, and uses StoredFileHelper/URI-based storage.
5. **Adaptive delivery:** SABR/UMP classes provide a specialized segment/session pipeline for supported adaptive streams.

This is source-level architecture evidence only. Runtime compatibility and current endpoint behavior remain unverified.


## 15. Service implementation class mapping

The service registry's concrete source classes include:

| Registry item | Decompiled class | Source comment / role |
|---|---|---|
| YouTube main service | `Bb.C0516g` | `KiwiService` |
| Trending | `Bb.G` | `TrendsNewsService` |
| Subscriptions | `Bb.y` | `SubsService` |
| History | `Bb.C0514e` | `HistoryService` |
| Music | `Bb.q` | `MusicService` |
| Games | `Bb.C` | `TrendsGamesService` |
| Channel subscriptions | `Bb.C0512c` | `ChannelsSubsService` |
| Watch later | `Bb.u` | `SeeLaterService` |
| Liked | `Bb.k` | `LikedService` |
| Shorts | `Bb.w` | `ShortsService` |
| Library | `Bb.i` | `LibraryService` |
| Notifications | `Bb.s` | `NotificationService` |
| Films | `Bb.A` | `TrendsFilmsService` |
| Music full | `Bb.q` and derived service classes | Music service family |
| Music new release | `Bb.o` | `MusicNewReleaseService` |

The class names above are decompiler symbols; the embedded “compiled from” comments provide the semantic source names. Some services share a base implementation and must be reviewed before assuming independent backend support. PeerTube is registered separately as service ID 55, but its complete class mapping and runtime support still need verification.

## 16. Detailed download selection evidence

Direct inspection of `DownloadDialog.a1(StoredFileHelper)` confirms distinct output modes for video, audio, and subtitles. It selects stream objects by the user's selected track indices, checks storage permission, validates compatible primary/secondary stream delivery methods, and handles video-only stream pairing with an audio stream. It also detects SABR download metadata and checks whether SABR download support remains enabled. Subtitle output has a distinct path, including TTML handling.

This is stronger evidence than a generic “download dialog exists”: the prototype models separate video/audio/subtitle track choices and compatibility checks. RAIN's acceptance criteria should preserve these workflows where legally and technically feasible, with a unified queue and SAF-backed file output.

## 17. Extractor provenance and remaining license blocker

The decompiled service class comments identify this as a Kju extractor implementation (`KiwiService`, `KiwiStreamExtractor`) but do not identify an authoritative upstream repository URL, exact source version, or license for the modified extractor. The archive's `META-INF/COPYRIGHT` is an RxJava Apache-2.0 notice and `META-INF/README.md` describes jsoup under MIT; neither establishes the license of the Kju extractor itself.

**Reuse decision:** Do not copy or redistribute the decompiled extractor source into RAIN until its origin, exact version, license, and modifications are independently verified. Treat it as behavioral research only for now.


## 18. Player lifecycle and persistence schema — additional source evidence

### Player service lifecycle

Direct inspection of `PlayerService` confirms:

- `onCreate()` initializes the playback controller and player dependencies.
- `onStartCommand()` reads a serialized queue reference from intent extra `play_queue_key` and player mode from `player_type`, then configures the appropriate player implementation.
- It handles `android.intent.action.MEDIA_BUTTON` and stops itself when no active player/queue is available.
- `onDestroy()` releases the player controller.
- `onTaskRemoved()` conditionally tears down the player process/controller.
- The service imports ExoPlayer APIs and the Kju extractor; the manifest declares it as foreground media playback.

This establishes a service-owned playback lifecycle with explicit queue handoff and player-type selection. The complete media-session/notification/audio-focus policy still requires deeper tracing.

### Room database schema

`AppDatabase_Impl` is a generated Room implementation (schema version 4) and creates these core tables:

- `subscriptions` with service ID, URL, name, avatar, subscriber count, and description.
- `search_history` with creation date, service ID, and search term.
- `streams` with service ID, URL, title, stream type, duration, uploader, thumbnail, view count, and upload date metadata.
- `stream_history` and `stream_state` for playback history and progress.
- `playlists` and `playlist_stream_join` for local playlists and ordered stream membership.
- `remote_playlists` for extractor-provided playlists.
- `feed`, `feed_group`, `feed_group_subscription_join`, and `feed_last_updated` for subscription feeds and grouping.

The schema demonstrates durable search/history, playback-resume, playlists, subscriptions, and feed organization. RAIN should preserve the user-visible data workflows without copying GreenTuber's monetization or account gating. A full entity/DAO mapping and migration policy remain to be designed in R4.

## 19. R2 static-source completion boundary

The static-source research deliverable now covers archive inventory, app identity, component structure, service registry, search routing, detail/stream selection, player service lifecycle, SABR/UMP classes, download track selection, SAF-oriented file handling, Room persistence schema, monetization exclusion surfaces, and known license/provenance blockers.

The following remain explicitly **unverified**, and must not be represented as passed:
- Live extractor endpoint/service compatibility and current supported sources.
- Actual runtime search, player, SABR, and download behavior.
- Complete media-session, audio-focus, notification, and worker scheduling semantics.
- Exact Kju upstream source/version/license and all transitive dependency licenses.
- Full endpoint/telemetry/account privacy assessment.
- Device-specific storage and foreground-service behavior.

R2 static-source analysis can be closed with these limitations recorded. Runtime verification belongs to the later RAIN implementation/integration acceptance plan; it is not possible to infer a successful runtime from decompiled source alone.
