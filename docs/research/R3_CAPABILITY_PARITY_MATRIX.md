# R3 — Cross-Prototype Capability Parity Matrix

**Status:** In progress  
**Started:** 2027-01-01 (Asia/Bangkok)  
**Inputs:** [R1 RAIN-Research Analysis](R1_RAIN_RESEARCH_ANALYSIS.md), [R2 GreenTuber Analysis](R2_GREENTUBER_RESEARCH_ANALYSIS.md)

## 1. Purpose

Unify the evidence from both research prototypes into a single capability inventory for RAIN. This matrix is based on static decompiled-source evidence. It does not assert that prototype runtime behavior has been reproduced or that third-party endpoints still work.

## 2. Combined capability matrix

| Capability | RAIN-Research evidence | GreenTuber evidence | RAIN target / integration direction | Verification still required |
|---|---|---|---|---|
| Web browser | BrowserActivity, WebView subclass te5, qg3 browser/tab UI, MainActivity | RouterActivity handles web/deep links; no equivalent full browser surface confirmed | Full browser module with tabs, navigation, address/search, history, bookmarks, downloads, fullscreen, file chooser | Browser runtime tests and full WebView interaction inventory |
| Search and discovery | Browser address/search surface; web navigation | SearchFragment, service registry, search history, feed categories | Unified discovery UI: browser search plus extractor-backed media search/feed | Endpoint/service compatibility, pagination, suggestions |
| Content detail | Browser pages and media parse result | VideoDetailFragment, metadata/stream model handling | Dedicated media detail screen with metadata, related content, available formats | Field mapping and error-state tests |
| Media detection from browser | BrowserActivity download FAB, parsing indicator, candidate media list, CookieManager handoff | Not a general browser detector | Browser media discovery independent of extractor search; safe cookie/session handling | Site-specific detection and privacy tests |
| Stream extraction | Browser parse/download entry points; exact parser collaborators need tracing | Kju service registry, KiwiStreamExtractor, stream models, Rhino JS runtime | Pluggable extractor subsystem with service routing, safe script execution, explicit unsupported/error states | Upstream provenance/license; current service support |
| Video playback | BasePlayerActivity, VideoPlayerActivity, AcePlayerActivity, XVideoView, ExoPlayer-derived references, FFmpegKit | PlayerService, ExoPlayer, SABR/UMP pipeline | One player engine abstraction supporting extracted streams, local files, video/audio modes, lifecycle and fallback | Codec/device tests, media session, audio focus, SABR |
| Audio playback | PreviewAudioActivity; AcePlayerActivity player path | PlayerService and player modes; audio stream selection | Background audio playback, controls, queue and lifecycle | Runtime background playback and interruption tests |
| Playback queue | Playlist bean and custom player classes; queue behavior requires tracing | playqueue package and PlayQueueActivity | Unified queue supporting add/remove/reorder/current item and persistence where applicable | Queue mutation, restore, shuffle/repeat tests |
| Adaptive streaming | No equivalent SABR subsystem confirmed | SABR/UMP session, segment store, assembler, response processor, track reader | Implement/retain compatible adaptive streaming only if provenance and protocol feasibility are established | Protocol behavior and live endpoint tests |
| Download from browser | BrowserActivity parse flow, ParseDownloadActivity, DownloadActivity, WebDownloadActivity, NotifyService/Worker | Not equivalent browser-detection path | Browser-originated download tasks into unified transfer engine | Detection accuracy and transfer lifecycle tests |
| Download extracted streams | Some parser/download path; exact stream selection still under trace | DownloadDialog with video/audio/subtitle selection, compatible audio pairing, SABR handling | Extractor download workflow with separate video/audio/subtitle choices and mux/merge support where needed | Stream compatibility, merge, captions and output tests |
| Download manager | DownloadActivity, WebDownloadActivity, NotifyService, NotificationWorker, DownloadService/FileDownloader declarations | DownloadManagerService and service binding | One persistent task engine with pause/resume/cancel/retry/progress/notifications | Process death, network changes, queue persistence |
| Storage/file handling | ChooseFolderActivity, SelectLocationActivity, GalleryActivity and folder/player screens | StoredFileHelper, SAF/document-provider/URI support | Modern SAF/scoped storage, file naming/collision handling, user-selected destinations | Android version and URI permission tests |
| History/bookmarks | HistoryActivity, BookmarkActivity | search_history, stream_history, stream_state tables | Browser history/bookmarks plus media search/watch history and resume progress | Persistence/retention and CRUD tests |
| Playlists/subscriptions/feeds | No matching complete subsystem confirmed | Room tables for playlists, subscriptions, feed groups and remote playlists | Media library, playlists, optional subscriptions/feed categories as supported | Data model, account requirements, offline behavior |
| Local media library | GalleryActivity, PlayerFolderActivity, AllVideosActivity, preview screens | Local database, DownloadActivity, file picker | Local media browsing, playback, sorting and management | File permission and media indexing tests |
| Social/status saver | WhatsApp/Facebook/Instagram activity groups | No matching first-party feature confirmed | Include only if useful/legal/feasible and source workflows are verified | Auth/session, platform terms, privacy and behavior |
| Settings/security/language | SettingsActivity, SecurityActivity, LanguageActivity | Settings fragments, safety/account settings | Unified settings, privacy/security, playback/download controls, localization | Preference schema and UX mapping |
| Notifications/background | NotifyService, NotificationWorker | NotificationService/workers, PlayerService, DownloadManagerService | Separate media-playback and download task notifications; user-controllable background work | Android background restrictions and notification permission |
| Account/authentication | Social login helpers and app flows require more review | AccountActivity, signup/local account and service auth support | No RAIN paid account system; optional sign-in only where needed for a free user-requested source feature | Identify optional vs mandatory auth, privacy and secure storage |
| Monetization | Ad SDKs and ad lifecycle components | Explicit Ads, StopAds, VIP, billing and purchase integration | Exclude all ads, paid membership, billing, purchase, subscriptions and paid feature locks | Dependency/manifest/resource scan of RAIN build |

## 3. Important integration decisions (provisional)

1. **One browser, not two browser stacks.** RAIN-Research is the source of the browser/tab/navigation behavior. GreenTuber contributes deep-link and share routing, not a second browser UI.
2. **Two media acquisition paths must coexist.** Preserve browser-originated media detection and extractor-originated stream selection. They should enqueue into one download engine rather than remain separate transfer implementations.
3. **One player abstraction.** RAIN-Research contains multiple player implementations; GreenTuber adds a service-owned ExoPlayer/SABR pipeline and queue. RAIN should expose one player contract and choose compatible backends internally after provenance/technical review.
4. **Extractor is a distinct subsystem.** GreenTuber provides service registry, search/feed abstractions, stream models, error types, and a custom Kiwi extractor. Do not copy the decompiled extractor until its origin/license are verified.
5. **Storage must be modernized.** Both prototypes use legacy storage declarations; GreenTuber also has SAF/URI support. RAIN should use scoped storage and SAF, not global legacy-storage or cleartext allowances.
6. **Persistence needs a unified model.** Preserve browser history/bookmarks, media search/watch history, playback progress, playlists, downloads, and local library capabilities without importing ad-only databases.
7. **No monetization.** Remove ad SDKs, VIP/StopAds UI, billing permissions, payment/purchase code, ad identifiers, ad resources, and paid-tier gating. Do not remove unrelated media/browser features as collateral damage.
8. **Source code reuse remains gated.** R1/R2 archives are APK decompilations. No decompiled app code has been reused. Verify upstream source, license, notices, exact version and modifications before any reuse.

## 4. Evidence gaps and risks

- Neither archive provides a verified original Gradle project in the inspected inventory.
- Both are decompiled APK source trees; obfuscation and decompiler transformations may hide or distort behavior.
- Runtime behavior, online service compatibility, and device-specific behavior have not been tested.
- RAIN-Research's BrowserActivity cookie handoff and GreenTuber's Rhino-backed extractor require security/privacy review.
- GreenTuber's Kju extractor origin/license and service coverage remain unverified.
- The RAIN-Research and GreenTuber player implementations differ; codec/stream support and SABR integration must be proven before choosing a backend.
- Account/social-saver flows may depend on third-party authentication or violate platform terms; they must be assessed before inclusion.
- Excluded monetization systems are embedded in both prototypes and require dependency/manifest/resource-level removal, not only hiding screens.

## 5. R3 next actions

1. Normalize both prototypes' full manifest/dependency inventories and separate app-owned from SDK-owned components.
2. Map every remaining first-party feature class to a row in this matrix or explicitly classify it as excluded/unverified.
3. Identify Kju extractor upstream/version/license and check player/download dependency provenance.
4. Resolve player backend strategy and define browser-detection vs extractor-download contracts.
5. Define shared download task model, persistence model, media metadata model, and player queue model.
6. Convert this matrix into R4 architecture boundaries and acceptance criteria.
7. Update this matrix and `docs/WORK_LOG.md` when new evidence changes a classification.

## 6. Completion gate

R3 is complete when every discovered user-facing capability from both R1 and R2 has a classification, integration direction, explicit exclusion/alternative where applicable, and a verification plan. Unknown runtime behavior may remain unknown, but must be visible in the matrix and must not be claimed as implemented.
