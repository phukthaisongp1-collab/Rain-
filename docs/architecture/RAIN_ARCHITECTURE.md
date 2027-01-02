# RAIN Architecture and Technical Specification

**Document status:** R4 — Architecture baseline  
**Revision date:** 2027-01-02 (Asia/Bangkok)  
**Source of truth:** DEVELOPMENT_PLAN.md, R1/R2 research reports and completed R3 Capability Parity Matrix  
**Implementation status:** R5 is in progress. WO-01 and WO-02 are complete; WO-03 Browser foundation has been reworked but is awaiting full CI/runtime acceptance. WO-04 through WO-09 have not started.

## 1. Architecture objectives

RAIN is one on-device Android application combining the user-facing capabilities found in RAIN-Research and GreenTuber-Research while excluding all advertising and monetization systems.

The architecture must:
1. Preserve browser navigation, tabs, history, bookmarks, browser-originated media detection and file downloads.
2. Add media discovery, provider-based extraction, stream selection, playlists, channel feeds, comments/live chat where supported, shorts, audio/video playback, subtitles and background playback.
3. Route browser and extractor download requests into one persistent download engine.
4. Provide one player session and queue contract with replaceable playback-source adapters.
5. Use scoped storage and SAF, least-privilege permissions, safe WebView configuration and explicit source-session boundaries.
6. Run entirely on the Android device. Sites connect directly to their normal destination services; RAIN does not require a RAIN backend/server.
7. Keep every RAIN feature free. No ads, VIP/Premium, paid RAIN membership, billing, IAP, payments, credits, ad attribution or paid feature locks.
8. Establish and retain the new RAIN application identity; create RAIN-owned signing credentials for release when explicitly approved.

Static-source evidence is not runtime proof. Every external provider, native dependency and background workflow must pass implementation acceptance tests before being marked complete.

## 2. High-level architecture

### 2.1 Layers and ownership

| Layer | Owner | Responsibility | Must not do |
|---|---|---|---|
| Composition root | :app | Application startup, navigation graph, dependency injection, feature assembly, platform integration | Contain provider-specific parsing or duplicate feature business logic |
| Contract authority | :core | Stable interfaces, shared value objects, typed results/errors and cross-feature event contracts | Know the feature-module list, contain feature implementations, or import feature packages |
| Presentation | Feature packages under :app | Compose screens, ViewModels, UI state and user actions | Access provider internals or platform storage directly |
| Domain | Feature packages under :app | Use cases, capability rules, task/player state machines and validation | Depend on Android UI classes or other feature implementations |
| Data/platform | Feature packages under :app | Room/DataStore repositories, WebView, Media3, SAF, WorkManager/JobScheduler and network adapters | Leak cookies, credentials or source-specific headers through generic contracts |

Start with two Gradle modules: :app and :core. Keep features in clearly separated packages until their APIs and ownership stabilize. Split a feature into its own Gradle module only when it has a stable public contract and the build/test boundary provides a concrete benefit.

### 2.2 Dependency direction

- :app may depend on :core and feature implementations.
- Feature packages may depend on :core, Android platform APIs and their own data adapters.
- Feature A must not import Feature B implementation classes.
- Cross-feature calls use injected :core contracts; the composition root binds implementations.
- :core must not contain browser, extractor, player, downloader, module registry or monetization implementation logic.

### 2.3 Initial package layout

- :app/app, navigation, di
- :app/feature/browser/{ui,domain,data,engine}
- :app/feature/discovery/{ui,domain,data}
- :app/feature/extractor/{domain,providers,network}
- :app/feature/player/{ui,domain,media3,session}
- :app/feature/download/{ui,domain,engine,storage}
- :app/feature/library/{ui,domain,data}
- :app/feature/social/{ui,domain,adapters}
- :app/feature/settings/{ui,domain,data}
- :app/feature/notifications/{ui,domain,workers}
- :app/data/{local,database,dao,entity,preferences}
- :app/platform/{web,storage,permissions,notifications,security}
- :core/{contract,model,result,event,error}

Package boundaries are mandatory even before separate Gradle feature modules are created.

## 3. Core contracts

### 3.1 Contract rules

- Contracts describe capabilities and data, not concrete feature classes.
- Public methods are suspend functions or Flow where asynchronous state is required.
- Every operation returns a typed result or a documented domain error; raw exceptions must not cross UI boundaries.
- IDs are stable value objects, not database row indices or provider-specific implementation objects.
- Optional metadata is nullable and must not be fabricated.
- Events contain only the minimum non-sensitive metadata needed to complete the action.
- Never pass Cookie, Authorization, Token or Referer values through core contracts, generic events, logs or persisted task metadata.
- If a provider genuinely requires request/session material, keep it inside that provider's private adapter and in memory for the shortest possible duration.

### 3.2 Required contracts

| Contract | Required operations | Primary consumer |
|---|---|---|
| BrowserGateway | Navigate, reload, back/forward, open/close/select tab, observe tab state, create bookmark, read browser history | Browser UI / app router |
| BrowserMediaDetector | Inspect a browser-originated request/document signal and return safe media candidates | Browser engine |
| MediaResolver | Resolve URL to provider, query provider capability, return media detail and stream metadata | Discovery / shared intent router |
| DiscoveryRepository | Search, browse category, browse channel/playlist, load comments/live chat where supported, paginate and refresh feeds | Discovery UI |
| PlayerGateway | Prepare, play, pause, seek, set speed, select track, observe playback state and queue | Player UI / notifications |
| DownloadGateway | Enqueue, observe, pause, resume, cancel, retry and remove download tasks | Browser, extractor and download UI |
| LibraryGateway | List local media, manage local playlists, read playback progress, request user-confirmed delete | Library UI |
| SettingsGateway | Read/update typed app settings and observe changes | Feature ViewModels |
| NotificationGateway | Publish download/playback/source notifications and update opt-in subscription notifications | Player/download/feed workers |

Shared immutable models include BrowserTabId, BrowserTab, BrowserVisit, Bookmark, ProviderId, ProviderCapabilities, MediaId, MediaItem, MediaCreator, MediaCollection, MediaStream, AudioTrack, SubtitleTrack, MediaFormat, DeliveryMethod, PlaybackItem, PlaybackQueue, PlaybackState, DownloadId, DownloadOrigin, DownloadRequest, DownloadTask, DownloadState, PlaylistId, Playlist, PlaylistEntry, Subscription, FeedGroup, AppError, ProviderError, StorageError and PermissionState.

Provider IDs are internal identifiers; user-facing text must use localized provider labels and not expose internal numeric IDs. Exact Kotlin signatures and serialization formats are specified in implementation work orders; do not duplicate implementations in :core.

## 4. Feature architecture

### 4.1 Browser

**Engine decision:** Use Android System WebView as the initial browser engine because RAIN-Research's inspected browser path is built on Android WebView. Keep an engine adapter boundary so a future engine can be evaluated without rewriting browser UI or history logic.

Responsibilities:
- Address/query classifier: explicit URL, host-like input, search query and supported deep-link routing.
- Tab coordinator: create, close, select, restore and discard tabs under memory pressure.
- Navigation: back/forward/reload, redirects, page errors, downloads, file chooser and external intent handling.
- Browser history, bookmarks and tab state.
- Custom home page and search-provider setting.
- Safe media detection adapter, separate from general browser navigation.
- Browser security and privacy controls.

Security defaults:
- Safe Browsing enabled where supported.
- Browser navigation must support both HTTP and HTTPS. Cleartext is allowed at the app network-policy layer for browser navigation and user-initiated browser-originated transfers; provider APIs and RAIN internal requests must enforce HTTPS unless a documented provider endpoint requires otherwise.
- JavaScript and DOM storage enabled only as required for ordinary browsing; no privileged JavaScript bridge by default.
- If a JavaScript bridge is later required, restrict it to a strict origin allowlist and expose only non-privileged methods.
- File/content access from WebView disabled unless a narrowly scoped feature requires it.
- Third-party cookies are not enabled globally by default.
- WebView cookies remain inside the WebView-managed browser profile. Do not export them to extractors or download workers.
- Validate all external intents and reject unsafe schemes such as javascript:, file: and untrusted intent: payloads.
- A tab is a navigation/state unit; it is not automatically an isolated cookie jar. Do not claim per-tab account isolation unless an engine/profile implementation proves it.

### 4.2 Browser media detection

Browser media detection and provider extraction are independent producers:
1. Browser navigation/resource signals produce browser-originated media candidates.
2. The user chooses a candidate.
3. The selected candidate becomes a BROWSER_MEDIA download request or a playback source.
4. Extractor provider resolution is not required for ordinary browser file downloads.

Detection must not silently scrape or forward authentication state. Candidate records may contain source URL, safe MIME/format hints, title, size if known and originating tab ID. Sensitive headers and cookies remain outside the contract.

### 4.3 Discovery and provider extraction

Use a provider-adapter architecture:
- ProviderRegistry is an internal implementation detail in the extractor feature; it is not owned by :core.
- Each provider declares supported operations: URL resolution, search, channel, playlist, comments, live chat, shorts, music, streams, subtitles and notifications.
- Unsupported operations return a typed UnsupportedCapability result rather than fake empty success.
- Normalize provider metadata into shared models while preserving provider-specific fields only in provider-private storage.
- Support anonymous access where the source allows it. Sign-in is optional and source-specific.
- Preserve source restrictions for paid, private, age-restricted, geographic and unavailable content. RAIN must never bypass provider restrictions or offer a paid-content unlock.
- Do not port GreenTuber's decompiled Kju or Giga code. Exact upstream/version/license was not established. Implement clean adapters against a separately verified dependency or a clean-room provider implementation after provenance and license review.
- Rhino/JavaScript extraction, if ever required, must run inside the provider adapter with no Android UI, file, storage or app-privileged bridge.

SABR/UMP is a provider-specific streaming path. Keep it behind a playback-source adapter. It must not become a dependency of the player UI or generic player contract. Do not enable it until current protocol behavior, implementation provenance, license, segment recovery and device performance are verified.

### 4.4 Player

**Preferred backend:** AndroidX Media3 ExoPlayer and MediaSession. GreenTuber uses ExoPlayer 2 APIs; Media3 is the current AndroidX home for ExoPlayer and provides a shared Player interface and media-session integration. Pin a stable version in the version catalog after the project build scaffold exists.

Responsibilities:
- One player session and queue model.
- Local file, browser candidate and extractor stream source adapters.
- Audio-only and video playback.
- Playback speed, seek, track selection, subtitle selection and resume position.
- Background playback, audio focus, noisy-route handling and media-session controls.
- Playback notification and service lifecycle.
- Clear error mapping for unsupported codec/container, expired stream and provider restriction.

Do not port RAIN's InShot XPlayer/FFmpegKit stack or GreenTuber's decompiled player code. Evaluate only independently verifiable dependencies. Avoid shipping FFmpegKit by default; use platform/Media3 capabilities first. Add a transcoder only when a measured parity requirement cannot be met otherwise and its exact license/build configuration is cleared.

### 4.5 Download engine

One RAIN-owned persistent transfer engine serves all origins:
- BROWSER_FILE
- BROWSER_MEDIA
- EXTRACTOR_STREAM
- SUBTITLE

A normalized request includes task ID, origin kind, source URI, safe metadata, selected track information, expected size when known, destination handle and collision policy. It must not persist raw session credentials or sensitive request headers.

Task state machine:

CREATED -> QUEUED -> RESOLVING -> DOWNLOADING
DOWNLOADING -> PAUSED -> QUEUED
DOWNLOADING -> RETRY_WAIT -> QUEUED
DOWNLOADING -> FINALIZING -> COMPLETED
Any active state -> FAILED or CANCELED

Requirements:
- Persist task state and byte progress in Room.
- Use HTTP Range only when the server advertises compatible range behavior; validate ETag/Last-Modified before resuming.
- Use bounded concurrency and per-host limits.
- Use temporary app-private staging files for resumable writes. Finalize/copy to the selected SAF destination only after integrity checks; handle low disk and revoked URI grants.
- Video-only and audio-only streams may be paired only when codec/container/timing compatibility is validated. Keep muxing behind a separate adapter.
- Subtitle files are independent tasks unless the user explicitly chooses a supported mux workflow.
- Redact source URLs where they contain sensitive query material in logs and notifications.

**Background execution policy:**
- Android 14+ (API 34+): use User-Initiated Data Transfer Jobs for long-running downloads explicitly started by the user and requiring progress visibility.
- Use WorkManager for deferrable/short network work such as feed refresh and retryable maintenance tasks.
- For older supported Android versions, use a user-visible foreground transfer service only where required and permitted by that platform version.
- Do not rely on an unrestricted long-running dataSync foreground service on Android 15/16. Android 15 adds dataSync duration restrictions; Android 16 applies job quotas to jobs started from foreground services. Re-evaluate against current platform rules when implementing.
- Never restart a user download from BOOT_COMPLETED without a valid platform-supported user-initiated path and user-visible state.

### 4.6 Storage and local library

- Use Room for metadata and task state.
- Use DataStore for typed preferences.
- Use MediaStore for shared media discovery and user-confirmed deletion.
- Use Storage Access Framework for user-selected folders and documents; persist URI grants only when needed.
- Do not request MANAGE_EXTERNAL_STORAGE or legacy broad storage permissions.
- Do not silently delete or overwrite a user's media.
- Explicit user downloads persist until user deletion. Temporary segment/offline cache is bounded and may be cleaned automatically; initial default cache retention is 24 hours.
- Handle missing files, moved files, provider-specific SAF behavior, revoked grants and storage exhaustion.

### 4.7 Social saver

- WhatsApp status browsing may use user-selected SAF document trees and persisted URI permissions.
- Facebook/Instagram support must not directly port prototype WebView login/cookie scraping.
- Default scope is public or user-authorized content accessible without transferring session secrets.
- Any future authenticated provider integration must have a documented platform-policy review, explicit user action, isolated credential storage and a threat model. It must not export WebView cookies to the extractor or download engine.

### 4.8 Settings, accounts and notifications

- No RAIN paid account or membership system.
- Optional source authentication is permitted only when the specific source feature requires it; keep source accounts separate from RAIN identity.
- Settings cover search provider, browser privacy, playback, downloads, storage, history/cache retention, appearance, language and opt-in content notifications.
- Notifications are limited to user-requested download progress, playback controls and opt-in source updates.
- Exclude Adjust, AppMetrica, advertising analytics, ad attribution, marketing push, ad IDs and ad SDKs.

## 5. Persistence model

Room owns structured records; DataStore owns small settings. Suggested initial entities:

| Entity | Key fields | Retention |
|---|---|---|
| BrowserTab | tabId, URL, title, selected state, last access | Restore active/recent tabs; discard stale tab snapshots under memory policy |
| BrowserVisit | visitId, URL, title, visitedAt | User-configurable history; clearable |
| Bookmark | bookmarkId, URL, title, folder, createdAt | Until user deletes |
| MediaItem | mediaId, providerId, URL, title, creator, duration, thumbnail, metadata JSON | Metadata cache; user-clearable |
| SearchHistory | query, providerId, createdAt | User-configurable; clearable |
| PlaybackHistory | mediaId, lastPosition, duration, updatedAt, completed | User-configurable; clearable |
| Playlist / PlaylistEntry | playlistId, entryId, mediaId, position | Until user deletes |
| Subscription / FeedGroup | providerId, sourceId, groupId, refresh state | Until user unsubscribes/deletes |
| DownloadTask | taskId, origin, source metadata, destination URI, state, bytes, timestamps | Keep completed task history until user clears; never persist secrets |
| CacheEntry | cacheKey, file, size, lastAccess, expiresAt | Expire temporary cache; default 24 hours |

Database migrations must be explicit and tested. RAIN is a new application with no prior installed RAIN database or user files to migrate. Design the initial schema for a clean first install; future migrations must preserve RAIN-created user data.

## 6. Build, identity and compatibility baseline

| Setting | R4 baseline | Notes |
|---|---|---|
| Application ID | com.rain.browser | New RAIN application ID selected for this repository; no legacy app identity is being inherited |
| First target version name | 1.0.0 | Product target |
| First target version code | 1 | First install of the new RAIN application |
| compileSdk / targetSdk | 36 | Target Android 16; review platform changes before release |
| minSdk | 23 | New-app baseline selected from the supported prototype capability floor; validate dependencies and target devices |
| Language | Kotlin | Keep Java interop only where a verified dependency requires it |
| Build | Gradle Kotlin DSL + version catalog | Pin plugin/dependency versions; use reproducible builds |
| UI | Jetpack Compose + Material 3 | WebView and Media3 views hosted through AndroidView where required |
| DI | Hilt + KSP | App composition root owns bindings |
| Async | Coroutines + Flow | Adapt third-party Rx APIs behind adapters only if unavoidable |
| Persistence | Room + DataStore | Room for relational/history/task state; DataStore for preferences |
| Player | AndroidX Media3 | Stable version selected during R5 dependency audit |
| Browser | Android System WebView | System-updated engine; engine adapter keeps future options open |
| Background | WorkManager + JobScheduler UIDT | Select by task type and Android API level |
| Tests | JUnit, AndroidX Test, Compose UI tests | Unit, instrumentation, integration and security suites |

RAIN has no inherited signing credentials, keystore, certificate or installed database. Create RAIN-owned release signing material only through an explicitly approved release-preparation task. Do not create or publish an official APK during R4. Validate clean installation and first-run persistence before any release candidate.

## 7. Permissions and security model

Request permissions only at the moment a user invokes the feature that needs them.

| Permission/capability | Reason | Policy |
|---|---|---|
| INTERNET | Browser, provider requests and downloads | Required |
| POST_NOTIFICATIONS | Download/playback/content notifications | Runtime request; core browsing works if denied |
| FOREGROUND_SERVICE / mediaPlayback type permissions | Background playback when required by target SDK | Only for actual playback session |
| RUN_USER_INITIATED_JOBS | User-initiated data transfer jobs on supported Android versions | Declare only if UIDT implementation is used |
| Media read permissions | Local video/audio library if MediaStore access requires them | Request granular media access; support denial/partial access |
| SAF URI grant | User-selected folders/files | User action only; persist grant only while feature needs it |

Security requirements:
- HTTPS is the default for provider/internal network clients. Cleartext is permitted only for user-visible browser navigation and explicitly user-initiated browser-originated transfers; provider/internal clients must enforce HTTPS unless a documented exception is approved.
- No advertising ID, tracking SDK or third-party analytics.
- No raw Cookie/Authorization/Token/Referer in core events, database task records, logs or crash reports.
- Redact URLs with sensitive query parameters.
- Keep WebView browser cookies separate from provider-specific extraction.
- Validate deep links and untrusted intents.
- No remote code execution or privileged JavaScript bridge.
- Provider JavaScript execution is isolated and resource-limited.
- Use Android Keystore-backed encryption for any approved credentials; never store credentials in plain preferences.
- No RAIN server or cloud account is required.

## 8. UI and navigation baseline

- One application navigation graph with top-level destinations for Browser, Discover, Downloads, Library and Settings.
- Browser retains tabs, address/search, navigation, history and bookmarks.
- Discover contains provider search, trending/category feeds, channels, playlists, shorts and supported comments/live chat.
- Player is a single full-screen/mini-player surface driven by the shared player session.
- Downloads is a single task list for browser and extractor origins.
- Library separates local media, playlists, subscriptions/feed groups and history.
- Settings are organized by browser, search, player, downloads, privacy/storage, notifications and appearance.
- Use RAIN's approved visual direction and localized strings; do not reproduce proprietary assets from either prototype.
- No ad tiles, sponsored placements, VIP entry points, paid upsell or promotional catalog.

## 9. Testing and acceptance strategy

### 9.1 Unit tests

- URL/query classification and deep-link validation.
- Provider registry capability flags and unsupported-operation mapping.
- Media metadata normalization and stream compatibility.
- Download state machine, retry policy, HTTP Range validation, file naming and task deduplication.
- Playlist ordering and playback progress/resume.
- Room migrations and cache expiration.
- Permission-denied and SAF-grant-revoked error mapping.
- Sensitive-data redaction.

### 9.2 Instrumentation and integration tests

- WebView navigation, tabs, redirects, renderer crash/recovery, file chooser and process recreation.
- Browser media detection with local fixtures and false-positive tests.
- Provider adapter fixtures for search, detail, stream, subtitles, errors and pagination.
- Media3 playback for local and remote audio/video, queue, audio focus, background session and service recreation.
- Download resume, process death, network loss, low disk, SAF destination and revoked grant.
- Android 13/14/15/16 notification, UIDT and background restrictions.
- Local library and user-confirmed MediaStore deletion.
- Social saver SAF folder selection and safe URL-only behavior.

### 9.3 Security and exclusion tests

- No ad/billing/analytics SDK in dependency graph or merged manifest.
- No AD_ID, attribution/referrer or ad-serving permission.
- No VIP/Premium/StopAds/billing/payment UI or code path.
- No Cookie/Authorization/Token/Referer in core events, persisted tasks or logs.
- WebView unsafe schemes, untrusted intents and JavaScript bridge restrictions.
- No cleartext traffic from provider/internal service clients; HTTP is permitted only for user-visible browser navigation and explicitly user-initiated browser-originated transfers.
- Dependency/license report and native binary provenance inventory generated before implementation acceptance.

### 9.4 Capability acceptance

A capability is complete only after its end-to-end user workflow passes. A screen or class existing is not enough. The R3 matrix defines each feature's evidence and verification method; R5 work orders will map each acceptance test to an implemented capability.

## 10. Architecture decisions (ADR summary)

| ADR | Decision | Rationale | Revisit condition |
|---|---|---|---|
| ADR-001 | :app composition root + thin :core contracts; features initially package-separated | Clear boundaries without premature Gradle module proliferation | Split modules when stable APIs/build isolation justify it |
| ADR-002 | Android System WebView behind BrowserEngine adapter | Direct RAIN prototype evidence and system-updated engine | Revisit only if browser acceptance tests require unsupported engine capabilities |
| ADR-003 | Browser detection and provider extraction remain separate producers | Prevents coupling arbitrary web downloads to provider extractors | Revisit only with measured source evidence |
| ADR-004 | One persistent download engine and task model | Removes duplicate RAIN/Giga download implementations | No alternate engine unless a documented platform constraint requires it |
| ADR-005 | AndroidX Media3 for player/session backend | Unified ExoPlayer and MediaSession integration | Revisit if codec/protocol tests fail or license/maintenance changes |
| ADR-006 | Room + DataStore; SAF/scoped storage | Durable task/history state and modern Android storage | Revisit after installed-app database compatibility audit |
| ADR-007 | UIDT for long user-initiated downloads on API 34+; WorkManager for deferrable work | Aligns with Android 14–16 background execution guidance | Reassess against target SDK and platform policy at implementation time |
| ADR-008 | No decompiled Kju/Giga/XPlayer/FFmpeg binaries or ad SDK reuse | Provenance/license uncertainty and hard monetization exclusions | Only a verified upstream artifact with license compatibility may be added |

## 11. R4 exit criteria

R4 is complete when:
- The architecture, package/module boundaries and dependency direction are accepted by the codebase.
- Exact core contract signatures and shared models are specified.
- Browser, provider, player, download, storage and notification responsibilities are unambiguous.
- Persistence entities and migration approach are specified.
- Permission, privacy, WebView and background-execution rules are explicit.
- Build identity and upgrade compatibility constraints are documented.
- R5 work orders have inputs, outputs, dependencies, acceptance tests and exclusions.
- The dependency/provenance gate for every selected library is documented.

**Current R4 state:** Architecture baseline drafted. No implementation or build has been performed.


## 12. Platform references

The background-execution choices above follow the Android platform guidance:
- [Foreground service changes](https://developer.android.com/develop/background-work/services/fgs/changes): Android 15 adds dataSync foreground-service duration restrictions; Android 16 applies job quotas to jobs started from foreground services.
- [User-initiated data transfer jobs](https://developer.android.com/develop/background-work/background-tasks/uidt): API 34+ JobScheduler path for long-running user-started downloads with visible progress.
- [Data transfer background-task options](https://developer.android.com/develop/background-work/background-tasks/data-transfer-options): WorkManager for deferrable work and UIDT for user-started long transfers.
- [AndroidX Media3 releases](https://developer.android.com/jetpack/androidx/releases/media3): Media3 is the AndroidX home for ExoPlayer and MediaSession integration.
- [Media3 ExoPlayer setup](https://developer.android.com/media/media3/exoplayer/hello-world): lifecycle expectations for creating, preparing and releasing the player.

These are design references, not substitutes for API-level instrumentation tests against the target SDK and supported Android versions.


## 13. WO-03 Browser implementation checkpoint (2027-01-02)

- The Browser feature uses an Android System WebView controller behind the Core `BrowserGateway` contract. The controller, media detector and search settings repository are shared singleton services assembled by the `:app` composition root; Core remains Android-free.
- Room owns tab snapshots, history and bookmarks. WebView owns cookies and its internal history stack. Persisted URLs are sanitized to remove known token/signature query parameters and secret fragments; raw active URLs/media candidates remain transient in memory.
- Google is the default search provider. DuckDuckGo is configurable from the Settings destination and the choice is persisted in DataStore. The Browser home/address UI remains RAIN-branded without Google logo/branding.
- The secure file picker uses SAF for open/upload modes only, validates returned content URIs, handles cancellation/revocation and rejects save mode. Browser-originated download transfer is delegated to WO-06.
- Renderer-process recovery is handled in the WebView controller with a bounded fresh-WebView restoration attempt. A fresh-view restore path is instrumented; forcibly killing the platform renderer process remains a runtime verification item.
- WO-03 remains In progress until the full clean API 36 CI path and connected instrumentation tests pass. Static source review is not runtime acceptance evidence.
