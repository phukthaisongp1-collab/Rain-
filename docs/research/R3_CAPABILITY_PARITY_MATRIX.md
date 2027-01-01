# R3 — Cross-Prototype Capability Parity Matrix

**Status:** Complete — static-source comparison and classification  
**Updated:** 2027-01-01 (Asia/Bangkok)  
**Inputs:** [R1 RAIN-Research Analysis](R1_RAIN_RESEARCH_ANALYSIS.md), [R2 GreenTuber Analysis](R2_GREENTUBER_RESEARCH_ANALYSIS.md)

## 1. Purpose and evidence rules

This document consolidates the user-facing capability evidence found in both supplied research archives and defines how those capabilities should coexist in one RAIN application.

Evidence is currently **static decompiled-source evidence**. A class, screen, manifest declaration, database table, or imported library proves that a code path or integration point exists in the archive; it does not by itself prove successful runtime behavior, current service compatibility, or complete workflow behavior. All such unknowns remain explicit below.

Classification vocabulary:

- **RAIN-Research candidate:** capability primarily evidenced in RAIN-Research.
- **GreenTuber candidate:** capability primarily evidenced in GreenTuber-Research.
- **Overlap:** both prototypes contain related behavior; RAIN should implement one coherent workflow.
- **Keep / adapt:** relevant to the owner's combined-capability goal, subject to security, compatibility, and license checks.
- **Exclude:** prohibited monetization or unsafe/unjustified integration.
- **Investigate:** evidence is incomplete or runtime/provenance/legal conditions are unresolved.

No prototype code has been reused. The two source archives remain read-only.

## 2. Combined capability-parity matrix

| Capability / workflow | RAIN-Research evidence | GreenTuber evidence | Classification and RAIN target | Dependencies / integration notes | Verification required |
|---|---|---|---|---|---|
| Browser home and web navigation | `MainActivity`, `BrowserActivity`, `qg3`, `te5`; home/search surface, WebView, navigation controls | `RouterActivity` accepts HTTP/HTTPS and app deep links; no equivalent full browser surface confirmed | **RAIN-Research candidate — Keep / adapt.** One full browser surface with home, URL navigation, search, back/forward, reload, and external/deep-link routing | Android WebView; URL intent resolver; browser state owner | Navigate HTTP/HTTPS, redirects, errors, downloads, deep links, process recreation |
| Tabs and per-tab state | `BrowserActivity` tab coordinator; `qg3` per-tab WebView composition; tab count/new-tab controls | No full multi-tab browser equivalent found | **RAIN-Research candidate — Keep / adapt.** Isolated tab state, active-tab switching, create/close/restore | WebView lifecycle and memory pressure; tab persistence | Multi-tab navigation, close/restore, renderer crash, memory pressure, process death |
| Address/search entry | Browser address/search controls and search-entry home | `SearchFragment`, `SearchHistory`, service lookup and extractor search | **Overlap — Keep both intents in one entry surface.** URL navigation remains browser-owned; media search routes to extractor discovery | Input classifier; default web search provider; extractor service registry | URL-vs-query routing, malformed input, search history, provider settings |
| Browser history and bookmarks | `HistoryActivity`, `BookmarkActivity` | `search_history`, `stream_history`, `stream_state`; no equivalent web-bookmark system confirmed | **RAIN-Research candidate + GreenTuber media history — Keep.** Separate browser visits/bookmarks from media search/watch history | Room persistence; independent retention and CRUD rules | Add/edit/delete/search, duplicate URLs, restore, retention, migration |
| Browser media detection | Browser download FAB, parsing indicator, video count, URL + candidate-media event path in `BrowserActivity` | Extractor resolves a known service URL; no general browser detector confirmed | **RAIN-Research candidate — Keep / adapt.** Browser-originated detection must be independent of extractor service support | Site-specific detector/parser; WebView boundary; user consent; no broad cookie export | Supported-site fixtures, false positives, redirects, authenticated content, private-data isolation |
| Extractor service routing | Browser parsing path exists; exact parser collaborators partly obfuscated | `p057eb.g` service lookup, `p057eb.m` registry; YouTube/Kiwi and PeerTube plus content/feed service families | **GreenTuber candidate — Keep / replace only after provenance review.** Pluggable service registry with explicit unsupported-service errors | Kju extractor provenance unresolved; service IDs must not leak into generic app contracts | URL resolution, unsupported service, service ID stability, endpoint changes |
| Media search and discovery | Browser web search only confirmed as a general search surface | `SearchFragment.N1`, extractor search provider, RxJava async requests, service registry, search history | **GreenTuber candidate — Keep / adapt.** Search media/services without requiring browser navigation | Extractor/search provider; pagination; Coroutines/Flow adapter if app uses Kotlin coroutines | Search result correctness, paging, empty/error states, history, rate limits |
| Discovery categories and feeds | No equivalent complete feed registry confirmed | Trending/news/music/games/films, subscriptions, history, liked, watch later, library, shorts, notifications, PeerTube service classes; feed/group tables | **GreenTuber candidate — Keep where supported.** Model each as a discovery source, do not hardcode one source's IDs into UI | Service capabilities vary; optional categories and unsupported-state UI | Per-service capability matrix, feed refresh, paging, stale data, offline cache |
| Media detail and metadata | Browser page and parse-result entry points | `VideoDetailFragment`, stream models, metadata and selection state | **GreenTuber candidate — Keep / adapt.** One detail model for title, creator, duration, description, thumbnails, related content and available actions | Extractor metadata mapping; nullable/partial fields | Missing metadata, unavailable/private/deleted content, related items |
| Stream/format selection | Browser parser candidate media list; exact selection model not fully traced | `KiwiStreamExtractor`, stream models, `DownloadDialog` video/audio/subtitle selection and compatible track pairing | **GreenTuber candidate — Keep / adapt.** Present quality, container, codec, bitrate, language and delivery method when known | Extractor format model; mux/merge pipeline; source restrictions | Format ordering, video-only + audio pairing, unsupported codecs, expiry |
| Adaptive streaming (SABR/UMP) | No equivalent SABR subsystem confirmed | `player/abr/v2`: `SabrSessionManager`, `SabrSession`, `SabrSegmentStore`, `SabrMediaAssembler`, `UmpStreamReader`, response/track/segment classes | **GreenTuber candidate — Investigate, then adapt only if feasible and licensed.** Isolate behind extractor playback-source adapter; do not make SABR a global player dependency | Kju provenance and protocol behavior unresolved; segment cache and assembler security/performance | Current endpoint traces, segment recovery, track switching, live streams, failure fallback |
| Video playback | `BasePlayerActivity`, `VideoPlayerActivity`, `AcePlayerActivity`, `XVideoView`, ExoPlayer-derived references, FFmpegKit | `PlayerService`, ExoPlayer APIs, player type selection, extractor streams and SABR path | **Overlap — one RAIN player contract.** Choose backend(s) only after codec, license, maintenance and SABR tests | Competing player stacks; avoid shipping duplicate engines without evidence | Codec/container matrix, network streams, local files, rotation, renderer failure, device coverage |
| Audio and background playback | Audio preview and player activity paths | Service-owned player lifecycle; foreground mediaPlayback service and player modes | **Overlap — Keep.** Background audio, audio-only source selection, foreground controls and interruption handling | Audio focus, media session, foreground-service rules, notification permission | Screen-off playback, calls/audio focus, Bluetooth/headset, task removal, service recreation |
| Playback queue | Playlist/player classes; exact mutation semantics need more tracing | `PlayQueueActivity`, queue key handoff, queue item models, player type | **GreenTuber candidate + RAIN player compatibility — Keep.** Unified queue with add/remove/reorder/current item and repeat/shuffle if confirmed | Queue model and persistence; queue item identity across sources | Queue mutation, next/previous, repeat/shuffle, restore after process death |
| Playback progress/resume | Player state and playlist references; full persistence not confirmed | `stream_state`, `stream_history`; playback progress table | **GreenTuber candidate — Keep.** Persist position and completion state with user controls | Room schema; privacy and retention policy | Resume accuracy, completed items, deleted media, migrations |
| Captions/subtitles | No complete subtitle workflow confirmed in inspected RAIN sources | Subtitle stream selection; TTML handling in `DownloadDialog` | **GreenTuber candidate — Keep.** Display and download captions where source provides them | Subtitle formats, language metadata, renderer and mux support | VTT/SRT/TTML parsing, sync, language selection, download output |
| Browser-originated downloads | RAIN old/activity/DownloadActivity.java, old/activity/WebDownloadActivity.java, defpackage/p64.java, defpackage/o64.java, defpackage/el1.java; WebDownloadActivity reads task state from FileDownloader IPC and invokes the app download coordinator | Not a general browser-download detector | **RAIN-Research candidate — Keep / adapt.** Browser-originated file downloads feed the common transfer engine | com.liulishuo.filedownloader task model/IPC/services; filedownloader.properties sets separate-process mode, 3 concurrent network tasks by default, FIFO pending queue, and progress sync thresholds | Direct file, redirects, pause/cancel/resume, process death, network loss, SAF destination, duplicate tasks |
| Extractor-originated downloads | Some parser/download path; exact stream selection is less clear | `DownloadDialog`, video/audio/subtitle selection, pairing, SABR metadata | **GreenTuber candidate — Keep / adapt.** Download chosen media streams and captions; merge compatible tracks when required | Extractor stream expiry, muxer, format compatibility, storage | Audio/video merge, subtitles, expiry/retry, output integrity |
| Shared download manager | RAIN actual transfer engine is com.liulishuo.filedownloader service family (FileDownloadService SharedMainProcessService, SeparateProcessService, DownloadTransferService) coordinated through defpackage task/IPC classes; defpackage/o64.java creates tasks and defpackage/p64.java handles app-level completion/file processing. industries.deepthought.core.service.DownloadService is a separate splash-started HTTP fetcher for JSON-configured app icons/covers/background images, not the media download manager. NotifyService is a foreground navigation notification; NotificationWorker is a WorkManager task scheduled from FCM. | GreenTuber us.shandian.giga.service.DownloadManagerService uses DownloadMission/FinishedMission, network callbacks, preferences, binder/handler and a foreground service | **Overlap — one persistent transfer engine.** RAIN must merge browser-file and extractor-stream requests into one RAIN-owned task model. Do not port the promotional asset fetch service as a downloader. | RAIN FileDownloader separate process and task DB; GreenTuber Giga manager and SAF StoredFileHelper; exact upstream versions/licenses are not proven from the APKs. Keep task state separate from media metadata. | Concurrent jobs, pause/resume/cancel, process death, network changes, output integrity, storage revocation, foreground-service policy, notification actions |
| File destinations and storage | `ChooseFolderActivity`, `SelectLocationActivity`, gallery/folder screens; legacy storage footprint | `StoredFileHelper`, SAF/document-provider URI handling, file picker | **Overlap — Keep with modern platform model.** SAF/scoped storage only; avoid legacy broad storage access | URI permission persistence; Android-version differences; file naming | SAF providers, revocation, collision, rename, delete, low storage |
| Local media library | `GalleryActivity`, `PlayerFolderActivity`, `AllVideosActivity`, image/audio preview | Download/local file and database integration | **RAIN-Research candidate + GreenTuber storage — Keep.** Browse and play user-owned local media | MediaStore + SAF; permission minimization | Indexing, folder navigation, sorting, missing files, external storage |
| Playlists | Player playlist bean candidates; full workflow not completely traced | `playlists`, `playlist_stream_join`, `remote_playlists` | **GreenTuber candidate — Keep.** Local playlists and remote extractor playlists are distinct types | Stable media identity; ordering; remote source availability | CRUD, reorder, duplicates, remote refresh, missing entries |
| Channel subscriptions and grouped feeds | No equivalent complete channel-feed model confirmed | `subscriptions`, `feed_group`, join table, `feed_last_updated`; subscription/feed services | **GreenTuber candidate — Keep if free and user-controlled.** These are content-channel follows, not paid RAIN membership | Polling/background limits; service-specific support; privacy | Subscribe/unsubscribe, grouping, refresh scheduling, notification opt-in |
| Social/status saver | RAIN WhatsSaverActivity, StatusVideoActivity, StatusImageActivity, SelectFolderActivity; Facebook FbActivity/LoginFbActivity; Instagram InsActivity/LoginInsActivity. WhatsApp flow reads user-selected document trees via DocumentsContract; Facebook checks WebView cookies and launches parsing; Instagram has embedded WebView login and parser activity. | No matching first-party feature confirmed | **RAIN-Research candidate — Keep / adapt with safety boundaries.** Preserve user-authorized WhatsApp status access via SAF. Social URL parsing may support public/authorized content; do not transfer login cookies/session secrets to generic extractors or bypass private/paid content. | SAF persisted URI grants; platform terms and authentication; Facebook/Instagram WebView currently enable JavaScript, DOM storage, third-party cookies and mixed content, so the prototype login implementation is not safe to port as-is. | User-selected folder/revocation, public URL parsing, authenticated-session isolation, cookie non-persistence, platform-policy review, share/repost permissions |
| Share and deep links | Browser intent filters and app share-related screens | `RouterActivity` supports VIEW, SEND text, HTTP/HTTPS, `greentuber://watch`, media-play-from-search and NFC | **Overlap — Keep.** One intent router dispatches URL, media, text and supported deep links to the correct subsystem | Android exported-component validation; untrusted intent input | Malformed intents, hostile URLs, duplicate dispatch, cold/warm launch |
| Notifications and background work | `NotifyService`, `NotificationWorker`, download service family | Notification service, player service, download manager service, workers and boot receiver | **Overlap — Keep only justified work.** Separate download progress, playback controls, and optional new-content notifications | Android 13+ notification permission; foreground service types; Doze quotas | Permission denied, reboot, task removal, user stop, notification actions |
| Settings, security and localization | RAIN SettingsActivity, SecurityActivity, SecurityAddActivity, LanguageActivity; security activities inherit custom password/security base classes but precise vault/auth workflow is not fully decoded. | GreenTuber MainSettingsFragment, PlayerSettingsFragment, VideoAudioSettingsFragment, DownloadSettingsFragment, HistorySettingsFragment, NotificationSettingsFragment, AppearanceSettingsFragment and ContentSettingsFragment. | **Overlap — one settings model.** Include browser/privacy/search, player/audio/video, downloads, storage, history/retention, notifications, appearance and language. Treat RAIN security/vault behavior as an unverified feature candidate until exact semantics are traced. | Preference migration; strip SDK-only/ad preferences; no credentials or tokens in generic settings | Defaults, persistence, migration, accessibility, localization, privacy/security behavior and settings-to-feature integration |
| Account and authentication | Social-login helpers and account flows require further review | `AccountActivity`, signup/local account and service authentication paths | **Investigate.** No RAIN account or paid membership by default; only optional source authentication where a free feature genuinely requires it | Secure credential storage; source-specific auth; avoid collecting unnecessary data | Identify account necessity, sign-in/out, token/session storage, data deletion |
| Translation / TTS / other utilities | RAIN first-party package inventory has no identified translation or text-to-speech feature class. | GreenTuber first-party package scan found no translation/TTS workflow; search hits are resource/library strings or generic search/related-item classes, not evidence of a feature. | **Not present in supplied first-party source evidence.** No separate RAIN translation/TTS feature is required by R1/R2 parity unless later product requirements add it. | Do not invent a feature from generic strings; preserve localization (language selection) as a separate settings capability. | No parity test required unless a real entry point is found in later source/runtime evidence |
| Advertising / attribution | Multiple ad SDKs, ad services/resources, ad ID and attribution components | Google/Yandex Ads, AppMetrica, ad UI, ad ID/AdServices and install-referrer components | **Exclude.** No ad SDK, ad network, tracking/ad identifier or ad-serving code in RAIN | Remove transitive SDKs, manifest entries, resources, initialization and remote config | Dependency graph, merged manifest, resource scan, runtime network audit |
| VIP / Premium / billing / payments | No clear first-party paid tier found in app-owned package; ad/attribution SDKs present | `VipActivity`, `StopAdsActivity`, Billing permission and purchase-related integration | **Exclude.** No paid membership, subscriptions, billing, IAP, payment, credits or paid feature locks | Distinguish free content-channel follows from paid membership; third-party source restrictions remain source-owned | Source/dependency/manifest scan and UI/workflow audit |

| WhatsApp status browsing and save | WhatsSaverActivity, image/video status tabs, SAF document-tree query and preview/share/repost activities | No matching first-party feature confirmed | **RAIN-Research candidate — Keep / adapt.** Use SAF and user-selected folder permissions; never scrape private app databases or bypass OS permissions. | Persisted SAF URI grants, document provider variability and WhatsApp version/layout changes | First-run folder selection, grant persistence/revocation, images/videos, duplicate handling, preview/share, unsupported folder state |
| Local video cleanup | AllVideosActivity and VideoCleaningActivity build a selectable video list and use MediaStore.createDeleteRequest for deletion confirmation | No equivalent cleaner confirmed | **RAIN-Research candidate — Keep / adapt.** Offer a transparent local-media cleanup tool with explicit item selection and Android system confirmation. | MediaStore permissions and API-level differences; do not silently delete or use broad storage access | Item selection, size totals, delete confirmation/cancel, permission denial, already-missing files |
| Comments and live chat | No equivalent first-party comment/live-chat workflow confirmed | CommentsFragment, SecondCommentsFragment, CommentsFragmentShorts and LiveChatFragment | **GreenTuber candidate — Keep where the source service supports it.** Show comments and live chat as source capabilities, not guaranteed universal features. | Extractor service capabilities and live/live-chat endpoint support; moderation and account requirements | Service capability flags, paging, disabled/empty states, live-chat refresh, unavailable/restricted content |
| Channel and creator browsing | Browser can navigate arbitrary channel pages but no native creator model confirmed | ChannelFragment, ChannelMainFragment, ChannelDescriptionFragment, short-channel and channel-list fragments | **GreenTuber candidate — Keep / adapt.** Creator pages, videos, shorts, playlists and metadata should be represented through service-neutral models. | Extractor channel/playlist abstractions; source-specific fields | Channel URL resolution, paging, metadata gaps, deleted/private channels |
| Shorts / vertical short-form media | No dedicated short-form feed confirmed | ShortsHomeFragment, ShortItemFragment, shorts comments and service registry | **GreenTuber candidate — Keep / adapt.** A dedicated vertical short-form feed and item navigation, only for services that expose it. | Service-specific short URL and feed support; player lifecycle/gesture interactions | Feed paging, swipe navigation, playback continuity, comments and share routing |
| Music discovery and music detail | Local audio preview/player candidates but no service-backed music catalog confirmed | Music search/detail, charts, new releases, all-music fragments and music service registry | **GreenTuber candidate — Keep / adapt.** Music search, charts/releases, detail and audio-only playback where supported. | Service capability registry, audio stream formats, paid-content restrictions | Music search/detail, audio-only source, queue, unsupported/paid source state |
| Local and remote playlists | RAIN player playlist types exist; full workflow not completely traced | Local playlist CRUD, append/create dialogs, remote playlist detail and Room join tables | **Overlap — Keep.** Local playlists must work without a service account; remote playlists remain source-backed and may fail if unavailable. | Stable item identity, Room migration, remote source/service ID | Create/edit/delete/reorder, duplicates, empty playlists, remote refresh, missing entries |
| Source access restrictions | RAIN social parser has login-dependent paths; no evidence of bypass capability intended | Extractor exposes age, geographic, private, paid and premium exception classes | **Keep restrictions honest; never bypass.** Surface source-required sign-in, unavailable/private/age/geographic/paid errors. These are not RAIN monetization. | Provider terms, auth and content rights | Error mapping, no accidental fallback to private content, no fake free-unlock path |
| RAIN promotional remote asset fetch | SplashActivity starts industries.deepthought.core.service.DownloadService; service reads JSON and fetches app_icon, app_cover and bg_img assets into local storage | Ad/monetization and remote configuration components exist | **Exclude.** This is not the user download feature and is not part of the RAIN parity target. | Remote-configured promotional/app catalog payload; HTTP asset fetching; service has no user download task semantics | Verify no equivalent service, URLs, SDK or payload is retained in RAIN build |
| Push messaging / marketing notifications | FCMService converts remote messages into NotificationWorker input; DownloaderApp initializes Adjust attribution, Firebase Analytics and app-open ad manager | GreenTuber has NotificationService, PushWorker, VideoNotifWorker, SearchWorker, subscription feed workers and boot receiver | **Split by purpose.** Exclude RAIN ad/attribution/marketing push. Keep opt-in source-content notifications and download/playback notifications only when user-controlled. | Firebase/Adjust/ad coupling in prototype; GreenTuber WorkManager scheduling and subscription state | Dependency audit, notification opt-in, source refresh, permission denial, no ad/tracking traffic |
| Picture-in-picture / floating player | No confirmed first-party PiP API path found in inspected RAIN source | No confirmed enterPictureInPictureMode/overlay path found in GreenTuber first-party source; popup hits are not proof of a player mode | **Not evidenced in supplied builds.** Do not count as an R1/R2 parity requirement or claim implemented; revisit only if runtime/UI evidence shows it. | Android PiP API, playback service integration if later required | No test until a genuine feature entry point is found |
## 3. Normalized integration contracts (R3 recommendation)

These are cross-prototype integration decisions, not yet implementation specifications. R4 must turn them into versioned interfaces and acceptance criteria.

### 3.1 Two independent media acquisition paths

Keep browser detection and extractor resolution as separate producers:

- **Browser detection path:** active browser tab + URL/document context -> zero or more browser media candidates.
- **Extractor path:** user-entered/shared media URL -> service resolution -> media detail -> one or more stream/subtitle candidates.

Both paths should create a normalized download request only after the user selects an item. A browser candidate must not be forced through the extractor registry, and an extractor stream must not be treated as a generic browser download.

Proposed normalized download task data:

- Stable task ID and origin kind (`BROWSER_FILE`, `BROWSER_MEDIA`, `EXTRACTOR_STREAM`, `SUBTITLE`).
- Source URI and optional source/service identifier.
- Selected stream/track metadata, expected size when known, MIME/container/codec when known.
- Destination handle (SAF URI or app-owned file reference), display name and collision policy.
- Lifecycle state, bytes transferred, timestamps, retry/error summary, and user-visible actions.
- Sensitive request/session material must not be persisted in logs or exposed through generic cross-module events.

The download engine owns task lifecycle, persistence, retry policy, notifications and destination writing. Producers do not each own a separate queue/service.

### 3.2 One player contract, replaceable playback backends

Expose a common player session and queue model to the UI. A playback source adapter resolves local files, direct browser media candidates, extractor streams and (if validated) SABR/UMP sources. The player backend must not depend on browser UI or extractor-specific service IDs.

Player responsibilities include prepare/play/pause/seek, playback state, current item, queue operations, audio focus, media session, foreground notification, lifecycle recovery and error reporting. Backend selection is an internal capability decision based on stream type/codec/protocol and device support.

Do not select ExoPlayer, FFmpegKit, XVideoView or the SABR stack solely because a class exists in a prototype. Compare upstream source, current maintenance, license, Android compatibility, codec coverage, and test evidence first.

### 3.3 Separate browser and media persistence domains

Keep distinct records for:
- Browser tabs, visits, bookmarks and browser settings.
- Media search history, media watch history and playback progress.
- Local/remote playlists and playlist entries.
- Channel follows, feed groups and feed refresh state.
- Download tasks and destination references.
- Local media index/cache metadata.

Do not conflate browser history with media watch history. Apply retention and user-clear controls by data category. Channel follows are free content preferences and must not be interpreted as paid subscriptions or a RAIN membership tier.

### 3.4 Shared routing and event boundaries

One application-level intent router validates untrusted incoming intents and dispatches:
- HTTP/HTTPS URLs to browser navigation or a media resolver according to explicit user action.
- Supported media deep links to the extractor/detail flow.
- Shared text to URL/query classification.
- Local media URIs to the player/library.
- File downloads to the transfer engine.

Cross-component messages should carry stable IDs and non-sensitive metadata. Do not pass raw cookies, authorization headers, tokens, or other session secrets through generic event buses or persistent task records.

### 3.5 Storage, background execution and permissions

Use scoped storage and Storage Access Framework for user-selected destinations. Persist URI grants only when required and handle revocation. Use a foreground service only for user-visible ongoing playback or transfer where Android policy requires it; use scheduled work for deferrable refresh tasks. Request notification/media permissions contextually and handle denial without breaking core browsing/playback.

## 4. Dependency and compatibility conflict report

| Area | Evidence / conflict | R3 decision | R4 investigation / control |
|---|---|---|---|
| Browser engine | RAIN-Research uses Android WebView; GreenTuber uses extractor/URL routing rather than a second browser engine | Keep one WebView browser module; extractor is separate | WebView security settings, renderer recovery, file chooser, download interception, safe browsing |
| Player engine | RAIN-Research has multiple player paths (XVideoView, Ace/XPlayer, FFmpegKit, ExoPlayer-derived references); GreenTuber has service-owned ExoPlayer and SABR path | One player abstraction; backend choice remains open | Exact artifacts/versions/licenses, ABI/native payloads, codec coverage, maintenance and SABR compatibility |
| Async model | GreenTuber search/download code uses RxJava; RAIN includes WorkManager CoroutineWorker and EventBus patterns | Do not propagate mixed async frameworks into new contracts | Prefer one RAIN-native async boundary; adapt any approved legacy library behind adapters |
| Persistence | GreenTuber generated Room schema; RAIN uses mixed app preferences/obfuscated components | One RAIN-owned schema, not direct database import | Inspect full entities/DAOs/preferences; migrations and retention |
| Storage | RAIN manifest contains legacy storage permissions; GreenTuber includes legacy storage and SAF helper | Scoped storage + SAF; reject broad legacy access | Android API behavior, persisted URI grants, MediaStore and export paths |
| JavaScript execution | Kju `KiwiStreamExtractor` imports Rhino APIs; RAIN browser uses WebView JavaScript as web content | Keep extractor script execution isolated from browser JS and app privileges | Identify exact script origin, sandboxing, resource limits, bridge exposure, update integrity |
| Download lifecycle | RAIN has several service/worker candidates; GreenTuber has DownloadManagerService | One task model and one transfer owner | Foreground service vs WorkManager split, persistence, retry, network callback and process death |
| Third-party native libraries | RAIN archive includes `libdtcore.so`; player archive includes FFmpeg-related/native candidates | No native binary reuse until provenance, ABI and license are known | Identify symbols/metadata, ABI, source and notices; rebuild from verifiable upstream if approved |
| Analytics/ads/billing | Both archives contain ad/attribution components; GreenTuber explicitly includes billing/VIP | Exclude all monetization and ad/attribution SDKs | Gradle dependency tree, merged manifest, resources, network endpoints and runtime traffic |
| Licensing | Both inputs are decompiled APKs; Kju fork origin is not established | No code reuse until exact upstream/version/license/notice is proven | SBOM, source provenance, license compatibility, attribution and source-distribution obligations |

### Public upstream reference — not proof of Kju provenance

The public NewPipe Extractor project describes itself as a streaming-site extraction library and its repository identifies GPL-3.0 licensing. A current Maven Central artifact published by SkyTube Team also identifies the NewPipe Extractor artifact and GPL-3.0. These references establish that a similarly named upstream project exists; **they do not prove that GreenTuber's `org.factor.kju.extractor` package is that project, a particular fork, or a compatible version**. Kju remains a provenance blocker until source fingerprints, package history, notices and exact license are matched.

- [TeamNewPipe/NewPipe — supported services and project license](https://github.com/TeamNewPipe/NewPipe)
- [SkyTubeTeam/NewPipeExtractor artifact metadata](https://central.sonatype.com/artifact/io.github.skytubeteam/extractor)

## 5. Risk register

| ID | Risk | Impact | Current evidence / confidence | Mitigation and exit condition |
|---|---|---|---|---|
| R3-01 | Kju extractor and Giga download manager provenance/license unknown | Legal and maintenance risk; may block code reuse | GreenTuber packages org.factor.kju.extractor and us.shandian.giga; exact upstream commit/version/fork and notices are absent; NewPipe public repository is GPL-3.0 but is not proof of this binary's exact origin | No decompiled reuse. In R4 select a clean-room implementation or a verified upstream artifact only after license compatibility and attribution review; keep source restrictions intact |
| R3-02 | Extractor endpoint/protocol may be stale | Media search/playback/download may fail despite source presence | Static source only; no live endpoint test | Build a service compatibility test harness and explicit unsupported/error states |
| R3-03 | SABR/UMP complexity and protocol drift | Playback/download instability and high maintenance | Class family proves implementation path exists, not current operation | Isolate behind source adapter; test current protocol and fallback before adoption |
| R3-04 | Conflicting player stacks/native dependencies | APK size, ABI failures, license conflicts, device regressions | Multiple player implementations and FFmpeg/native references | Choose backend based on measured coverage and legal provenance; avoid redundant engines |
| R3-05 | Browser media detection may expose session secrets | Account/privacy compromise | CookieManager access and cookie handoff candidate in BrowserActivity | Do not export cookies by default; explicit per-site policy, least privilege, redaction, security tests |
| R3-06 | Multiple download mechanisms compete for files/tasks | Duplicate tasks, inconsistent pause/resume and corrupted output | RAIN FileDownloader IPC service family plus a separate splash-started promotional asset fetch service; GreenTuber us.shandian.giga DownloadManagerService | Single RAIN transfer engine and normalized task state; explicitly exclude the promotional asset service; process-death and network-change tests |
| R3-07 | Legacy storage/cleartext settings are unsafe/outdated | Data exposure and Android compatibility failures | Manifest evidence in both archives | HTTPS by default, SAF/scoped storage, least-privilege permissions |
| R3-08 | Ad/VIP/billing SDK residue survives integration | Violates product constraints, privacy and policy risk | Explicit SDK/manifest/UI evidence in both archives | Automated dependency/manifest/resource/source scans and runtime network audit |
| R3-09 | Social saver includes embedded Facebook/Instagram login and cookie-based parsing; WhatsApp status access depends on SAF | Privacy, terms and account-security risk | LoginFbActivity/LoginInsActivity enable WebView JavaScript, DOM storage and third-party cookies; FbActivity reads the Facebook WebView cookie; WhatsApp uses DocumentsContract | Keep WhatsApp SAF flow; redesign social login/session handling; never persist or export raw cookies; only support lawful user-authorized content and comply with platform rules |
| R3-10 | Decompiled source is incomplete/obfuscated | False behavior assumptions and missing build dependencies | Both archives are decompiled APK trees; no original Gradle projects confirmed | Use source evidence only as a map; independently specify and test RAIN behavior |
| R3-11 | Background work restricted by Android lifecycle/OS policy | Missed notifications, interrupted downloads/playback | Services/workers declared; runtime not tested | Define foreground vs deferrable work and test modern Android versions |
| R3-12 | Account and telemetry behavior unclear | Unnecessary data collection or broken source integrations | Account/analytics components present; full flow unresolved | Minimize telemetry; no tracking SDK by default; optional source auth only when necessary |

## 6. Exclusion accounting

The following are excluded regardless of whether present in either prototype:

- Banner, interstitial, rewarded, native, video or other advertisements.
- Ad mediation/network SDKs, ad identifiers, ad-serving APIs and ad attribution/referrer integrations.
- VIP, Premium, paid membership, paid subscription tiers, Stop Ads purchases or paid feature gates.
- Billing, in-app purchases, payment processing, credits, top-ups and monetization APIs.
- Analytics/attribution components that exist solely to support advertising or monetization.

Do not confuse the excluded paid-membership concept with free content-channel follows, local playlists, or source-provided feeds. Those are ordinary user features and remain candidates when technically supported.

Also do not bypass restrictions imposed by third-party content providers (for example, paid content, private media, or authentication). RAIN itself remains free; source-owned access restrictions must be represented honestly.

## 7. R3 completion assessment and remaining work

### Completed in this R3 checkpoint

- Combined the main browser, discovery, extractor, player, queue, download, storage, persistence, social-saver, account, notification, settings and monetization capability families from both research reports.
- Classified overlap versus prototype-specific capabilities and documented a target direction for each.
- Defined candidate boundaries for browser detection, extractor resolution, shared download tasks, player sessions, routing and persistence.
- Recorded dependency conflicts and a 12-item risk register.
- Clarified that GreenTuber content-channel follows are not paid RAIN memberships.
- Added a provenance caveat: public NewPipe Extractor GPL-3.0 references are not evidence that Kju is that upstream or has the same license.

### R3 closure — completed at static-source comparison level

The completion gate is satisfied for the evidence available in the two supplied archives:

1. The first-party user-facing component families are inventoried and classified in the capability matrix. Additional rows cover comments/live chat, channels, shorts, music discovery, local/remote playlists, WhatsApp status access, local video cleanup, source access restrictions, push notifications, promotional asset fetching, and PiP/floating-player evidence (not found).
2. RAIN's actual FileDownloader engine is distinguished from the unrelated industries.deepthought.core.service.DownloadService promotional asset fetcher. The matrix records the FileDownloader task/IPC/service classes and filedownloader.properties process/concurrency configuration.
3. RAIN's social-saver flows are traced to the extent supported by decompiled source: WhatsApp uses SAF document-tree access; Facebook/Instagram use embedded WebView login and cookie-dependent parsing. The unsafe legacy login/session design is explicitly rejected as a direct port.
4. GreenTuber's service-backed discovery, comments/live chat, channel browsing, shorts, music, player, queue, playlists, subscriptions/feed groups, notifications, stream selection and downloads are classified. Paid/private/age/geographic source restrictions remain respected and are not RAIN monetization.
5. Player/dependency provenance is recorded with explicit limits: RAIN contains XVideoView/XPlayer/FFmpegKit and native libraries including libdtcore.so, libfanplayer.so and FFmpeg components; GreenTuber uses ExoPlayer 2 APIs, Rhino and custom SABR/UMP classes. Exact versions/build graphs/licenses cannot be reconstructed from these decompiled archives.
6. Kju extractor and Giga downloader packages have no exact upstream commit/version/license evidence in the supplied archive. Public NewPipe GPL-3.0 information is treated only as a comparison signal, not as proof of Kju/Giga identity. RAIN has no root LICENSE or Gradle build files in the current repository, so app-level license compatibility and a complete SBOM remain R4 gates.
7. Advertising, attribution, billing, VIP/StopAds, promotional app catalogs and marketing push paths are explicitly excluded. Free channel follows, local playlists and user-requested content feeds remain ordinary feature candidates.

### Open risks carried into R4 (not R3 blockers)

- Runtime service compatibility, playback, downloads, background execution and device-specific storage remain untested.
- Kju/Giga exact provenance, player/native dependency versions and all transitive licenses remain unresolved; no decompiled code or binary is approved for reuse.
- Endpoint freshness, social-platform terms, login/session isolation, telemetry/account privacy and native binary provenance require design-time decisions and later runtime validation.
- The two archives are decompiled APKs rather than complete original Gradle projects. GreenTuber build metadata reports NO_VALID_GIT_FOUND; RAIN build metadata exposes revision 3a53698538c624d1a6b554a27610989ace083ed8 but not the source repository identity.
## 8. R3 completion gate

R3 is complete only when every discovered user-facing capability from both prototypes has a classification, evidence reference, integration direction or justified exclusion, dependency/provenance note, and verification plan. Open runtime or provenance questions may remain as explicit risks, but no unresolved capability may be silently dropped and no static-source inference may be reported as runtime proof.

**R3 status: Complete — static-source comparison and classification.** This closes the R3 documentation gate only; it does not claim runtime behavior, license clearance, implementation, or feature acceptance. R4 must resolve the carried risks and convert the integration recommendations into architecture contracts and work orders.


## 9. First-party inventory closure and source evidence

### RAIN-Research first-party package inventory

The decompiled app-owned package videoplayer.videodownloader.downloader contains 74 Java files, grouped as:

- activity/: BrowserActivity/MainActivity, settings, security, language, folder selection, player activities and feedback.
- old/activity/: download list/detail, browser history/bookmarks, help, local image/audio previews and destination selection.
- twelve/activity/: splash, parse-download UI, all-videos, gallery, image previews, player folders and video player.
- twelve/facebook/, twelve/instagram/, twelve/whatsapp/: social URL parsing/login and WhatsApp status workflows.
- twelve/videoclean/: local video cleaner and selectable video metadata.
- service/: notification foreground service, FCM receiver service and WorkManager notification worker.
- lifecycle/, view/, utils/, app/, ads/: lifecycle helpers, UI widgets, WorkManager utility, application startup and app-open ad manager.

Important inspected paths:
- Browser: activity/BrowserActivity.java, activity/MainActivity.java, defpackage/qg3.java, defpackage/te5.java.
- Download: old/activity/DownloadActivity.java, old/activity/WebDownloadActivity.java, twelve/activity/ParseDownloadActivity.java, defpackage/o64.java, defpackage/p64.java, defpackage/el1.java, com/liulishuo/filedownloader/services/*, assets/filedownloader.properties.
- Separate promotional asset fetch: industries/deepthought/core/service/DownloadService.java, called by twelve/activity/SplashActivity.java.
- Player: activity/BasePlayerActivity.java, activity/AcePlayerActivity.java, twelve/activity/VideoPlayerActivity.java, androidx/appcompat/widget/XVideoView.java.
- Social saver: Facebook, Instagram and WhatsApp classes listed in the social/status saver row.
- Local media: twelve/activity/AllVideosActivity.java, GalleryActivity.java, PlayerFolderActivity.java, twelve/videoclean/VideoCleaningActivity.java.
- Notifications/monetization: service/NotifyService.java, service/FCMService.java, service/NotificationWorker.java, app/DownloaderApp.java, ads/MyAppOpenManager.java.

### GreenTuber-Research first-party package inventory

The by.green.tuber package contains 322 Java files. Main user-facing groups include 77 fragments, 33 player classes, 24 settings classes, 20 network classes, 9 local-account/library classes, 7 notification classes, 5 stream-I/O classes, 4 database classes and 4 download classes. Main components include RouterActivity, MainActivity, AccountActivity, SafetyActivity, VipActivity, StopAdsActivity, PlayerService and the us.shandian.giga download-manager package.

The detailed feature groups are classified in Section 2. Comments/live chat, channel pages, shorts, music categories, local/remote playlists, subscription groups, source notification workers and local account/library entry points are explicitly accounted for.

### Final R3 source cross-check — 2027-01-01

The final closure pass re-opened the supplied archives read-only and cross-checked the most consequential integration rows against concrete source files:

- **RAIN transfer engine:** `com/liulishuo/filedownloader/services/FileDownloadService$SharedMainProcessService.java`, `FileDownloadService$SeparateProcessService.java`, `DownloadTransferService.java`, `com/liulishuo/filedownloader/model/FileDownloadModel.java`, `assets/filedownloader.properties`, `old/activity/WebDownloadActivity.java`, `defpackage/o64.java` and `defpackage/p64.java`. These establish a FileDownloader service/IPC task path, separate-process configuration, task model and app completion/file-processing collaborators. This is source-level evidence only; the archive does not establish a reproducible build or current operational reliability.
- **RAIN social saver:** `twelve/whatsapp/activity/WhatsSaverActivity.java` uses `DocumentsContract`, `takePersistableUriPermission` and persisted URI grants for user-selected document-tree access. `StatusVideoActivity.java` is a local status preview path. `facebook/activity/LoginFbActivity.java` and `instagram/activity/LoginInsActivity.java` embed WebViews and enable third-party cookies; `facebook/activity/FbActivity.java` reads a WebView cookie before parsing. This supports the matrix decision to preserve user-authorized SAF access but not port the legacy social login/cookie design.
- **GreenTuber download and storage:** `by/green/tuber/download/DownloadDialog.java`, `DownloadManagerService.java`, `DownloadActivity.java`, `settings/DownloadSettingsFragment.java` and `us/shandian/giga` source paths support stream-choice, background manager and storage destination integration points. `StoredFileHelper` wraps file/SAF handling. These do not prove downloads succeed against current endpoints or every document provider.
- **GreenTuber extraction and adaptive delivery:** `org/factor/kju/extractor/serv/extractors/KiwiStreamExtractor.java` is a large concrete extractor implementation and includes SABR-related logic; the `player/abr/v2` class family includes session, segment store, media assembler, response processor and track reader. The exact upstream commit, license, protocol freshness and runtime behavior remain unknown, so the matrix's investigate/provenance gate remains in force.
- **Cross-archive inventory:** The two source archives were re-enumerated and targeted first-party source paths re-read. The supplied archives were not modified. No code was copied or reused.

This cross-check strengthens source-path evidence for the already-classified rows; it does not change the R3 scope or convert static findings into runtime claims.

### Evidence interpretation

- Decompiled source and manifest declarations support the existence of components and code paths, not successful runtime behavior.
- A missing first-party class or API call is recorded as "not evidenced in supplied archive", not proof that a remote-configured or external behavior never existed.
- Duplicate RAIN decompilation trees were previously hash-compared: 30,639 Java paths in each tree, 30,620 exact matches and 19 differences. They are near-duplicates, not independent corroborating implementations.
- No runtime test, online endpoint check, network capture, build, install, device test, dependency graph or SBOM was run during R3.
