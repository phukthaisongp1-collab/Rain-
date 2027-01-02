# RAIN — Engineering Work Log & AI Handoff

> This file is the durable project continuity record. Update it in the same work session as the code, tests, configuration, or project-plan changes it describes.
> Last verified against repository: 2027-01-02 (Asia/Bangkok).

## 1. Purpose

This log allows another AI agent or developer to continue RAIN without access to previous chat conversations. Repository state and checked-in evidence take precedence over conversational summaries. Never claim a task, test, or feature is complete without evidence.

## 2. Project Identity and Goal

- Repository: `phukthaisongp1-collab/Rain-`
- Default branch: `main`
- Application name: RAIN
- Product: one unified Android application.
- Owner's primary success criterion: RAIN must provide capabilities equivalent to the combined capabilities of both research prototypes:
  - `RAIN-Research-Full.zip`
  - `GreenTuber-Research-Full.zip`
- This means capability/workflow parity, not merely a basic browser or a visual imitation.
- Product features included in RAIN are intended to be available free of charge.

## 3. Fixed Product Exclusions

Do not include or reintroduce:
- Ads or advertising SDKs/services/APIs.
- VIP, Premium, paid membership, or subscription tiers.
- In-app purchases, payment, credits, or top-up systems.
- Paid-tier feature locks or membership-based access restrictions.
- Related monetization code and services.

Also respect licenses, attribution, security, and privacy obligations. Do not modify source research archives during analysis.

## 4. Delegated Technical Authority

The owner has delegated technical discretion to the developer/AI working on RAIN to choose architecture, development approach, reuse versus rewrite, integration strategy, implementation order, and technical problem-solving methods in pursuit of capability parity.

Routine technical decisions do not require repeated owner approval. Record material decisions and rationale. Ask the owner only for product-level decisions not already specified, conflicts with explicit constraints, or separately reserved approvals.

The delegation does NOT authorize changing the product goal, silently dropping prototype capabilities, ignoring licenses/security/privacy, changing signing credentials or release configuration, creating official release APKs, or publishing releases without explicit approval.

## 5. Research Inputs and Provenance

The owner confirmed that the two prototype archives are in the ChatGPT Library and identified them as:
- `RAIN-Research-Full.zip`
- `GreenTuber-Research-Full.zip`

Important continuity note: these archives are Library assets, not yet confirmed as files committed into this GitHub repository. A future agent must retrieve them from the Library/file context using the available Files capability. Do not invent local paths or assume archive contents until inspected.

## 6. Roadmap

| Phase | Scope | Status |
|---|---|---|
| R1 | Analyze RAIN-Research archive and trace its source/runtime behavior | Complete (static-source analysis; runtime not tested) |
| R2 | Analyze GreenTuber-Research archive and trace its source/runtime behavior | Complete (static-source analysis; runtime not tested) |
| R3 | Compare prototypes; produce integration mapping, capability-parity matrix, dependency conflicts, and risks | Complete (static-source comparison; runtime and license clearance not tested) |
| R4 | Define RAIN architecture, interfaces, implementation specifications, and acceptance criteria | Complete (architecture/specification baseline; no implementation/build performed) |
| R5 | Implement and verify the unified application | In progress (WO-01 and WO-02 complete; WO-03 reworked, final verification pending) |

The detailed roadmap and phase gates are in DEVELOPMENT_PLAN.md. R3 evidence is in the parity matrix; R4 architecture, contracts, data model, security model, dependency register, exit checklist and R5 work orders are linked from the latest appended work-log entry.
## 7. Mandatory Work-Recording Protocol

For every meaningful work session, update this file and any affected specification before ending the session. Record enough detail that a new agent can reproduce or continue the work.

Each work-log entry must include:

1. **Date/time and agent/session context** — timezone Asia/Bangkok where available.
2. **Objective and scope** — the exact task and phase/work order.
3. **Starting state** — branch, commit SHA, relevant files, and known preconditions.
4. **Inspection/research performed** — archives/files/classes/functions/resources examined, commands or tool operations used where useful, and evidence locations.
5. **Changes made** — exact paths, behavior changed, important implementation details, and reason for each change.
6. **Decisions** — alternatives considered, selected approach, rationale, and constraints.
7. **Verification** — exact tests/builds/checks run, environment, commands, results, and evidence. Clearly distinguish not run, failed, blocked, and passed.
8. **Known limitations and risks** — unresolved questions, missing evidence, compatibility/license concerns, and regressions to watch.
9. **Current status** — Not started / In progress / Blocked / Complete; do not use Complete without satisfying the acceptance gate.
10. **Next actions** — ordered, concrete steps with target files or areas and prerequisites.
11. **Handoff instructions** — what the next AI should read first, what state must be preserved, and what must not be repeated or changed.
12. **GitHub traceability** — commit SHA(s), branch, and links to relevant files/commits when available.

Do not fabricate commands, outputs, test results, file paths, source details, or commit identifiers. If a detail is unknown, explicitly write `Unknown / not yet verified`.

## 8. Current Verified Baseline

As of 2027-01-01:
- `docs/DEVELOPMENT_PLAN.md` exists on `main`.
- The plan states the combined-prototype capability-parity goal, free/no-monetization constraints, R1–R5 workflow, evidence-based completion gates, and delegated technical authority.
- The plan was updated in commit `06d5a66c3516813a9d64edc7d1eebc05b9536a24`; the file was fetched again from GitHub and the new mandate text was verified.
- R1–R5 were recorded as Not started in the plan at the last verification.
- No source-code implementation or prototype reverse-engineering work is recorded as completed in this log yet.
- Build/test status: Not run / no implementation baseline established.
- The precise archive contents, source completeness, licenses, and runtime behavior remain to be inspected directly.

## 9. Handoff — What the Next AI Must Do

1. Read this file completely.
2. Read `docs/DEVELOPMENT_PLAN.md` completely and follow its constraints.
3. Retrieve `RAIN-Research-Full.zip` and `GreenTuber-Research-Full.zip` from the user's Library; inspect actual contents rather than relying on previous chat summaries.
4. Start R1 only: inventory the RAIN-Research archive, identify project/source structure, manifests, components, dependencies, permissions, and main workflows. Trace behavior with evidence.
5. Record findings and update this work log with exact evidence before marking R1 complete.
6. Then proceed to R2, R3, R4, and R5 in roadmap order unless verified technical dependencies justify a documented adjustment.

Do not claim the prototype analysis is already complete. Do not start implementation before the research and architecture gates have been satisfied, unless the owner changes the plan.

## 10. Work Session Record — 2027-01-01 (Asia/Bangkok)

- **Request:** The owner requires detailed, ongoing records of what has been done and the exact current state so another AI/developer can continue without losing continuity.
- **Action:** Reviewed the existing `docs/WORK_LOG.md` on `main`. It already contains the required handoff protocol, project mandate, fixed exclusions, roadmap, verified baseline, and next-agent instructions.
- **Repository evidence:** The file was fetched from GitHub at `docs/WORK_LOG.md`; blob SHA at review time: `e4e435c65904b8a13c19249c4af7e55590e95e8f`.
- **Current change in this session:** No source-code files, build files, or prototype archives were modified. No new implementation or reverse-engineering task was started.
- **Verification:** Existing handoff documentation was read from GitHub. No Android build, unit test, instrumentation test, or runtime test was run.
- **Current phase status:** R1, R2, R3, R4, and R5 remain Not started in the last recorded baseline. The actual contents of both Library archives still require direct inspection.
- **Next action:** Begin R1 by retrieving `RAIN-Research-Full.zip` from the user's Library and inventorying the actual archive contents. Record exact paths and evidence; do not rely on unverified prior descriptions.
- **Handoff:** The next AI must read Sections 1–9 of this file and `docs/DEVELOPMENT_PLAN.md` before starting work. Continue appending dated entries to this log at every meaningful checkpoint.

## 11. Work Session Record — 2027-01-01 (Asia/Bangkok)

- **Request:** The owner explicitly requires RAIN design/project documentation to be maintained on GitHub and updated whenever project changes occur.
- **Policy confirmed:** GitHub `main` is the durable documentation source. For each meaningful change to requirements, architecture, implementation, tests, status, or technical decisions, update the relevant specification/design document and append a traceable entry to this work log in the same work session.
- **Inspection:** Fetched `docs/DEVELOPMENT_PLAN.md` and `docs/WORK_LOG.md` from `main`. Confirmed that the plan already records the combined-prototype capability-parity mandate, delegated technical authority, fixed exclusions, and handoff requirements. Confirmed that the work log already exists and contains the detailed recording protocol.
- **Documentation change:** Removed a duplicated progress/handoff section from `docs/DEVELOPMENT_PLAN.md`, retaining the single canonical work-recording policy and its requirement to update the log and plan when relevant.
- **Plan commit:** `4dab188630beb467ffff5706f67622e7dd3197f8`.
- **Files changed:** `docs/DEVELOPMENT_PLAN.md` only. No source code, build configuration, research archive, signing configuration, or release workflow was changed.
- **Verification:** GitHub update operation returned the commit SHA above. A subsequent fetch verification is still required. No Android build, unit test, instrumentation test, or runtime test was run because this was a documentation-only maintenance task.
- **Current project phase:** R1–R5 remain Not started according to the last recorded project baseline; this session did not perform prototype reverse engineering or implementation.
- **Next action:** Fetch both documentation files from `main` to verify the latest state, then begin R1 by retrieving and inspecting `RAIN-Research-Full.zip` from the Library. Record evidence and update the relevant documents as work progresses.
- **Handoff:** Read this log and `docs/DEVELOPMENT_PLAN.md` before continuing. Do not infer prototype contents or claim phase completion without direct evidence.



## 12. Work Session Record — R1 Started — 2027-01-01 (Asia/Bangkok)

- **Owner instruction:** “เริ่มเลย” — begin the first roadmap phase, R1.
- **Objective:** Inspect `RAIN-Research-Full.zip` directly and establish the initial evidence-backed inventory. R1 remains in progress until its completion gate is met.
- **Repository/branch:** `phukthaisongp1-collab/Rain-`, `main`.
- **Starting documentation state:** `docs/DEVELOPMENT_PLAN.md` and `docs/WORK_LOG.md` were fetched from GitHub before editing. No source-code or build changes were made.
- **Research input:** Retrieved `RAIN-Research-Full.zip` from the Library (113,644,054 bytes) and materialized it at `/mnt/data/files/RAIN-Research-Full.zip` for read-only inspection. The archive itself was not modified.
- **Archive evidence:** ZIP inspection reported 69,944 entries (65,745 files), 340,473,509 uncompressed bytes, three APK artifacts, Java source files in two decompilation/report trees, a primary app package with 74 Java files, 9,629 `defpackage` Java files, and native artifact `Native/lib/arm64-v8a/libdtcore.so`. Duplicate-tree equivalence remains unverified.
- **Manifest evidence:** Read `Decompiled/resources/AndroidManifest.xml`. It identifies package `videoplayer.videodownloader.downloader`, version 2.0.1 / code 101, min SDK 32, target SDK 36, compile SDK metadata 37, application class `DownloaderApp`, launcher `SplashActivity`, and main activity `MainActivity`.
- **Source evidence inspected:** `activity/MainActivity.java`, `activity/BrowserActivity.java`, `activity/ThemableBrowserActivity.java`, `activity/BasePlayerActivity.java`, `activity/AcePlayerActivity.java`, `twelve/activity/VideoPlayerActivity.java`, `twelve/activity/ParseDownloadActivity.java`, `old/activity/DownloadActivity.java`, `old/activity/HistoryActivity.java`, `old/activity/BookmarkActivity.java`, `app/DownloaderApp.java`, and `service/NotifyService.java`. Also read bundled BrowserActivity and ThemableBrowserActivity report summaries and the Research-Reports README.
- **Verified initial findings:** The source contains browser/WebView, history/bookmark, download, player, gallery/folder, settings/security/language, and social/status-saver candidate components. BrowserActivity is a large WebView-oriented activity; MainActivity extends it. Download and playback call paths are not yet fully traced.
- **Monetization exclusion finding:** The manifest/resources/source include ad SDK and attribution artifacts (including Google Mobile Ads, AppLovin, InMobi, Chartboost, Fyber, MBridge/Mintegral, Vungle, Bigo, Moloco, Unity Ads, OM SDK/MRAID resources, and ad-related permissions). These are prototype artifacts only and must not enter RAIN. Paid membership/payment presence has not yet been exhaustively checked.
- **Documentation created:** `docs/research/R1_RAIN_RESEARCH_ANALYSIS.md` — initial archive inventory, manifest facts, component map, provisional capability inventory, exclusions, limitations, and next actions.
- **Documentation status update:** `docs/DEVELOPMENT_PLAN.md` now marks R1 as In progress and links the analysis report.
- **Commits:** R1 report `5595e5b639515fdf8061f753914ad5e41f528d58`; plan status `6babdba02144d8e5035c593ce5e74bdea4827008`. Work-log update is being committed separately.
- **Verification:** Archive enumeration and source/manifest reads completed. No Android build, install, runtime interaction, network trace, unit test, or instrumentation test was run. No PASS claim is made.
- **Risks/unknowns:** Decompiled/obfuscated sources; two possibly overlapping decompilation trees; no original build project yet confirmed; native library purpose/license unknown; exact browser/download/player workflows unknown; full dependency/license and purchase/premium scan incomplete.
- **Current status:** R1 — In progress. R2–R5 remain Not started. No implementation has begun.
- **Next actions:** Compare decompilation trees; normalize app-owned manifest components; trace browser tabs/navigation/history/bookmarks/permissions/download interception; trace download parser/transfer/storage/services; trace player engine/queue/lifecycle; scan purchase/premium/payment terms; audit dependency/license provenance and native library.
- **Handoff:** Read `docs/DEVELOPMENT_PLAN.md` and `docs/research/R1_RAIN_RESEARCH_ANALYSIS.md`. Continue using the Library archive as read-only input. Do not infer runtime behavior from class names alone and do not reuse decompiled code without provenance/license review.


## 13. Work Session Record — R1 Static Analysis Closed; R2 Started — 2027-01-01 (Asia/Bangkok)

- **Owner instruction:** Complete R1 without requiring repeated prompts, then proceed directly to R2.
- **R1 additional source tracing:** Inspected `BrowserActivity.onCreate()`, `qg3`, `te5`, player activities, download activities/services, and manifest component declarations. Confirmed BrowserActivity's browser UI composition and controls, a custom WebView subclass, browser/tab coordinator, download FAB/parsing indicators, cookie access, fullscreen callback handling, dedicated parse/download UI, download management activity, notification service/worker, and multiple player stacks.
- **R1 decompilation tree comparison:** Both `Decompiled/sources` and `Browser-Report/sources` contain 30,639 Java files each. Relative-path comparison found 30,639 matching paths; 30,620 files were byte-identical and 19 differed. The trees are highly overlapping but not exactly identical. This refines the earlier preliminary note that duplicate-tree equivalence was unverified.
- **R1 paid-flow keyword scan:** Scanned text files in the decompiled archive for premium/VIP/subscription/purchase/payment/billing/paywall terms. No corresponding matches were found in the first-party `videoplayer.videodownloader.downloader` Java package for premium, VIP, subscription, purchase, billingclient, or paywall; one generic payment string occurs in generated `R.java`. Third-party SDK trees contain many such terms. This is not proof against remote/runtime-configured monetization.
- **R1 documentation:** Expanded `docs/research/R1_RAIN_RESEARCH_ANALYSIS.md` with browser composition, download/player call-path evidence, manifest footprint, paid-flow scan, and completion assessment. Static-source analysis is marked complete; runtime/device behavior remains unverified and explicitly outside this static analysis claim.
- **R1 report commit:** `01197897c0880a31bec1c02c93326fee17651071`.
- **Plan update:** `docs/DEVELOPMENT_PLAN.md` now records R1 as `Complete (static-source analysis; runtime behavior not tested)` and R2 as `In progress`.
- **Plan commit:** `762e4232fe2cb7e2ab273e478f71ad31145179b0`.
- **R2 input:** Retrieved `GreenTuber-Research-Full.zip` from Library and materialized read-only at `/mnt/data/files/GreenTuber-Research-Full.zip` (47,954,990 bytes).
- **R2 archive inventory:** 25,428 ZIP entries (23,888 files), 22,153 Java files in base decompilation, 322 Java files under `by.green.tuber`, 163 Java files under `org.factor.kju.extractor`, and three APK artifacts.
- **R2 manifest evidence:** Package `by.green.tuber`, version 0.2.0.6 / code 155, min SDK 23, target SDK 36, compile SDK metadata 36, application class `by.green.tuber.App`, launcher `MainActivity`; 29 activities, 15 services, 13 receivers, 10 providers, 13 metadata entries, and 20 permissions.
- **R2 source evidence inspected:** MainActivity, SearchFragment, VideoDetailFragment, PlayerService, PlayQueueActivity, DownloadActivity, DownloadDialog, network manager, StoredFileHelper, DownloadManagerService, App, VipActivity, extractor package file inventory, and SABR/UMP classes.
- **R2 initial findings:** Search/content discovery, detail/stream selection, extractor exception handling, player service, queue, download manager, file storage, and SABR/UMP adaptive streaming are present in source. The app declares billing permission and Google/Yandex ad systems plus VIP/StopAds activities; all monetization SDKs/features are excluded from RAIN. Extractor paid-content exceptions appear to concern upstream content access, not a RAIN paid tier.
- **R2 documentation created:** `docs/research/R2_GREENTUBER_RESEARCH_ANALYSIS.md` with archive inventory, manifest facts, component map, provisional capability matrix, exclusions, license gate, and remaining trace tasks.
- **R2 report commit:** `0166a16cc0b8c9111cba953a65170cc8ddc4482a`.
- **Verification:** Archive enumeration and static source/manifest inspection completed for this checkpoint. No Android build, installation, runtime test, network capture, unit test, or instrumentation test was run.
- **Current status:** R1 static-source analysis complete; R1 runtime behavior remains untested. R2 in progress. R3–R5 not started. No implementation or prototype code reuse has begun.
- **Next actions:** Deep-trace extractor provenance/service coverage; SearchFragment request/pagination; VideoDetailFragment stream selection and player/download handoff; PlayerService/media session/queue; SABR/UMP segment handling; DownloadDialog/DownloadManagerService/SAF; database/preferences; account and analytics/privacy behavior; license/notice inventory.
- **Handoff:** Read `docs/DEVELOPMENT_PLAN.md`, `docs/research/R1_RAIN_RESEARCH_ANALYSIS.md`, and `docs/research/R2_GREENTUBER_RESEARCH_ANALYSIS.md`. Continue R2 without asking the owner to prompt each step. Keep archives read-only and do not reuse code until provenance/license checks pass.


## 14. Work Session Record — R2 Deep Source Trace — 2027-01-01 (Asia/Bangkok)

- **Objective:** Continue R2 without waiting for another owner prompt; trace the extractor service registry, search request, video-detail handoff, and download track selection.
- **Search flow inspected:** `SearchFragment.N1(String)` validates non-empty input, resolves a service using `p057eb.g.f(url)`, applies service-specific URL support rules (including a PeerTube-only path when a feature condition is false), and launches an asynchronous RxJava request. The request builder uses the selected service's link handler and search provider to construct a query and invoke the extractor search implementation. The UI records searched terms and reports extraction errors with service ID/context.
- **Service registry inspected:** `p057eb.g` resolves services by ID and URL; `p057eb.m` declares an immutable service list. It includes YouTube (ID 1), Trending (2), Subscriptions (3), History (4), Music (5), Games (6), Films (7), ChannelSubs (8), Liked (9), WatchLater (10), Library (11), Notifications (12), Shorts (15), MusicFull (14), MusicNewRelease (26), MusicChart (27), and PeerTube (55).
- **Concrete service classes inspected:** Decompiled class comments identify `Bb.C0516g` as KiwiService, `Bb.G` TrendsNewsService, `Bb.y` SubsService, `Bb.C0514e` HistoryService, `Bb.q` MusicService, `Bb.C` TrendsGamesService, `Bb.C0512c` ChannelsSubsService, `Bb.u` SeeLaterService, `Bb.k` LikedService, `Bb.w` ShortsService, `Bb.i` LibraryService, `Bb.s` NotificationService, `Bb.A` TrendsFilmsService, and `Bb.o` MusicNewReleaseService.
- **Detail/player flow inspected:** `VideoDetailFragment.L1(...)` stores service ID, URL, title, queue item and stream metadata, then resolves the service via `p057eb.g.e(serviceId)`. `G1(...)` routes selection into detail/player state and handles unavailable YouTube content. The detail fragment directly uses extractor stream models and queue entries.
- **Download selection inspected:** `DownloadDialog.a1(StoredFileHelper)` has separate video, audio, and subtitle paths. It uses selected track indices, checks storage permission, pairs video-only streams with compatible audio streams, checks delivery-method compatibility, handles TTML subtitles, and checks SABR download metadata/support state.
- **Extractor runtime evidence:** `KiwiStreamExtractor` extends the extractor stream base class and imports Rhino JavaScript runtime APIs plus stream/format models. It handles multiple restriction/error classes. This indicates a JS-assisted extraction/decryption surface and requires strict isolation/security if a comparable engine is implemented.
- **Download/storage evidence:** `DownloadManagerService` has foreground-service and network callback lifecycle methods. `StoredFileHelper` uses document-provider APIs including `DocumentsContract` and URI-based file handling. RAIN should not copy legacy global cleartext/legacy-storage settings.
- **License findings:** `META-INF/COPYRIGHT` identifies RxJava Apache-2.0 notice and `META-INF/README.md` describes jsoup MIT; neither establishes the Kju extractor's license. Extractor source reuse remains blocked pending authoritative provenance and license verification.
- **Documentation updates:** Expanded `docs/research/R2_GREENTUBER_RESEARCH_ANALYSIS.md` with service class mapping, exact search/service routing, download track compatibility, SABR/UMP, and license blocker.
- **Latest R2 report commit:** `8edbedbfb95c4bf6feff7fb694f1a8bbf9cd868f`.
- **Verification:** Static decompiled source inspection only. No online extraction, runtime playback/download, Android build, install, or automated test was run.
- **Current status:** R1 static-source analysis complete; R2 in progress. R3–R5 not started.
- **Next actions:** Trace player service/media session and SABR data path; map database and settings persistence; identify network endpoints and analytics; audit all app-owned VIP/ad references and remove/omit paths in RAIN; determine extractor upstream/license; finish R2 findings and acceptance limitations.
- **Handoff:** Continue from R2 report Sections 11–17. Preserve archive read-only status and do not reuse Kju extractor or monetization code without license/provenance clearance.


## 15. Work Session Record — R2 Static Analysis Closed; R3 Started — 2027-01-01 (Asia/Bangkok)

- **Owner instruction:** Finish R1 and continue to R2 without waiting for additional prompts. R1 and R2 static-source analysis checkpoints have now been completed and R3 was started immediately.
- **R2 additional source tracing:** Inspected `SearchFragment.N1(String)` and its async extractor search call, `p057eb.g` service lookup, `p057eb.m` service registry, service implementation classes, `VideoDetailFragment.L1/G1/U1`, `DownloadDialog.a1`, `PlayerService` lifecycle, `StoredFileHelper`, `DownloadManagerService`, and `AppDatabase_Impl`.
- **Service registry evidence:** Source registry includes YouTube, PeerTube, and app feed/content service families: trending/news, subscriptions, history, music, games, films, channel subscriptions, liked, watch later, library, notifications, shorts, music full, new releases and charts. Registry IDs and concrete decompiled class names are in the R2 report.
- **Download evidence:** DownloadDialog selects separate video/audio/subtitle tracks; checks storage permission; handles video-only/audio pairing, delivery compatibility, TTML subtitle output, and SABR-specific download support.
- **Playback evidence:** PlayerService initializes the playback controller, accepts queue key and player type intent extras, handles media-button intents, releases controller on destroy, and responds to task removal. It imports ExoPlayer and Kju extractor types.
- **Persistence evidence:** Room schema version 4 includes subscriptions, search_history, streams, stream_history, stream_state, playlists, playlist_stream_join, remote_playlists, feed, feed_group, feed_group_subscription_join, and feed_last_updated.
- **R2 report updates:** Added service implementation map, exact search routing, download track selection, player lifecycle, Room schema, and explicit R2 static-analysis completion boundary.
- **R2 report commits:** Additional analysis commits `660a47877e91666fe18c5d6fb19f12f0677e88a9`, `8edbedbfb95c4bf6feff7fb694f1a8bbf9cd868f`, `f0cbc181c445075c109a9d8a64a70ebbb6ee18c0`; final R2 closure commit `8ce10eebc5d65f91d59a89d7683eb28e2d80c840`.
- **R2 limitations:** No live service calls, build, install, playback, download, network capture, or device test. Kju upstream/license, endpoint freshness, complete media session/audio focus behavior, and complete telemetry/account review remain unverified. The report does not claim these have passed.
- **R3 started:** Created `docs/research/R3_CAPABILITY_PARITY_MATRIX.md` with the combined feature matrix, provisional integration directions, exclusions, evidence gaps, and R3 completion gate.
- **R3 matrix commit:** `9d369384780b871490626e229a2e1ad9ed33d867`.
- **Plan status update:** `docs/DEVELOPMENT_PLAN.md` now records R1 and R2 as Complete (static-source analysis; runtime behavior not tested), R3 as In progress, and links all three research documents.
- **Plan commit:** `6aff853002123c7a6afca200436cac27c3615563`.
- **Current status:** R1 static-source analysis complete; R2 static-source analysis complete; R3 in progress; R4 and R5 not started. No app implementation or prototype code reuse has begun.
- **Next actions:** Normalize manifests and dependency provenance across both archives; map all first-party feature groups to the parity matrix; assess Kju extractor and player/download dependency licensing; decide shared browser-detection/extractor/download/player contracts; define persistence and acceptance criteria for R4.
- **Handoff:** Read DEVELOPMENT_PLAN.md, R1 report, R2 report, R3 matrix, and this work log. Keep runtime unknowns explicit and do not reuse decompiled code without provenance/license review.


## 16. Work Session Record — R3 Capability and Integration Analysis Expanded — 2027-01-01 16:48 (Asia/Bangkok)

- **Objective:** Continue R3 Cross-Prototype Comparison from the existing parity matrix, using the already verified R1/R2 static-source reports. No owner prompt was required for routine technical analysis.
- **Starting state:** Branch `main`. Before changes, fetched and verified `docs/DEVELOPMENT_PLAN.md`, `docs/WORK_LOG.md`, `docs/research/R1_RAIN_RESEARCH_ANALYSIS.md`, `docs/research/R2_GREENTUBER_RESEARCH_ANALYSIS.md`, and `docs/research/R3_CAPABILITY_PARITY_MATRIX.md`. The existing R3 matrix was 72 lines and already marked In progress. The current plan also marked R1/R2 static-source analysis Complete and R3 In progress.
- **R3 matrix change:** Replaced `docs/research/R3_CAPABILITY_PARITY_MATRIX.md` with an expanded evidence-based comparison. Added detailed rows for browser navigation/tabs/address/history/bookmarks, browser media detection, extractor routing/search/feed/detail/stream selection, SABR/UMP, video/audio/background playback, queue/resume/subtitles, browser and extractor downloads, shared download manager, SAF/storage/local library, playlists/channel follows, social saver, intents/deep links, notifications/background work, settings/security/localization, account/authentication, unverified translation/TTS utilities, and excluded ads/VIP/billing/payments.
- **Integration analysis added:** Defined separate browser-detection and extractor-resolution producers feeding one normalized download task model; one player session/queue contract with replaceable backends; separated browser/media persistence domains; a validated shared intent router; and scoped-storage/SAF plus Android background-work constraints. These are R3 recommendations for R4 specification, not implemented code.
- **Dependency conflict report added:** Compared WebView, player stacks (XVideoView/Ace/XPlayer/FFmpegKit/ExoPlayer/SABR), RxJava vs Coroutine/WorkManager patterns, Room/persistence, legacy storage vs SAF, Rhino script execution, download service ownership, native dependencies and monetization SDK residue.
- **Risk register added:** Recorded 12 risks covering Kju provenance, endpoint drift, SABR protocol complexity, player conflicts, cookie/session exposure, duplicate download engines, storage/security, monetization residue, social-saver/platform constraints, decompilation uncertainty, Android background restrictions and account/telemetry privacy.
- **License research:** Public references show the TeamNewPipe project and a SkyTubeTeam NewPipe Extractor artifact identify GPL-3.0. This does not establish that GreenTuber's `org.factor.kju.extractor` is the same upstream/version/fork. The matrix explicitly preserves Kju provenance as unresolved; no source was copied. References: https://github.com/TeamNewPipe/NewPipe and https://central.sonatype.com/artifact/io.github.skytubeteam/extractor.
- **Product constraint clarification:** The matrix distinguishes free content-channel follows/feed subscriptions from prohibited paid RAIN membership/subscription tiers. It also states that RAIN must not bypass third-party paid/private/authentication restrictions.
- **Verification:** Fetched the current files from GitHub `main` before editing and updated the matrix using its current blob SHA. Static-source documentation analysis only. No build, unit/instrumentation test, emulator/device test, runtime playback/download, network capture, dependency graph or SBOM was run.
- **Current status:** R1 static-source analysis Complete; R2 static-source analysis Complete; R3 In progress. R4/R5 not started. No app implementation or prototype code reuse has begun.
- **Remaining R3 work:** Complete the first-party component/resource inventory; trace RAIN download service/FileDownloader and social-saver workflows; identify Kju exact upstream/version/license; identify player artifact/native dependency provenance; review endpoints/account/telemetry; then convert verified decisions into R4 architecture and acceptance criteria.
- **Handoff:** Read `docs/DEVELOPMENT_PLAN.md`, R1, R2, the expanded R3 matrix, and this work log. Continue R3 from Section 7 of the matrix. Do not mark R3 complete until every discovered user-facing capability is accounted for and each unresolved item has an explicit disposition. Do not change release/signing configuration or create/publish an official APK.


## 17. Work Session Record — R3 Closed; Cross-Prototype Inventory Complete — 2027-01-01 16:56 (Asia/Bangkok)

- **Owner instruction:** "ทำ r3 ให้เสร็จเลย ไม่ต้องหยุด" — continue through R3 completion without pausing for another start instruction.
- **Repository/branch:** `phukthaisongp1-collab/Rain-`, branch `main`. Research archives were read-only. No application source implementation was started.
- **Archive verification:** Re-listed and materialized the Library originals `RAIN-Research-Full.zip` (113,644,054 bytes) and `GreenTuber-Research-Full.zip` (47,954,990 bytes). ZIP inventory reconfirmed 69,944 RAIN entries and 25,428 GreenTuber entries.
- **RAIN first-party inventory:** Re-enumerated 74 app-owned Java files under `videoplayer.videodownloader.downloader`: 13 activity, 14 old activity/view, 28 twelve feature, 3 service, 6 lifecycle, 6 view, plus app/utils/ads/R.java. Accounted for browser, tab, history/bookmark, downloads, player, local library, WhatsApp/Facebook/Instagram, video cleaning, settings/security/language, notifications and ad-related application startup.
- **RAIN download-engine correction and trace:** Inspected `old/activity/WebDownloadActivity.java`, `defpackage/el1.java`, `defpackage/o64.java`, `defpackage/p64.java`, `defpackage/q22.java`, `defpackage/r22.java`, `defpackage/t22.java`, FileDownloader service classes and `assets/filedownloader.properties`. The actual media/file transfer engine is the `com.liulishuo.filedownloader` service/IPC family. The properties file sets `process.non-separate=false` (separate process), default max network concurrency 3, FIFO pending queue and progress-sync thresholds. WebDownloadActivity queries task state and routes transfer completion/processing through app coordinator classes.
- **Important service distinction:** `industries.deepthought.core.service.DownloadService` is not the media download engine. Its `d(File,String)` method performs HTTP GET into a local file for JSON-specified `app_icon`, `app_cover` and `bg_img` assets. `SplashActivity.onCreate()` starts this service. It is classified as a promotional/remote asset fetch path and excluded from RAIN. `NotifyService` is a foreground notification/navigation service; `FCMService` schedules `NotificationWorker` using remote-message payload data.
- **RAIN social saver trace:** Inspected `LoginInsActivity`, `InsActivity`, `LoginFbActivity`, `FbActivity`, `WhatsSaverActivity`, `StatusVideoActivity` and `StatusImageActivity`. Facebook and Instagram use embedded WebView login; login WebViews enable JavaScript, DOM storage, third-party cookies and mixed content. Facebook parser checks a Facebook WebView cookie. WhatsApp status browser queries a user-selected SAF document tree and exposes image/video preview/share/repost. R3 keeps the WhatsApp SAF capability candidate, but rejects direct port of the prototype's unsafe social-login/session implementation; any future social extraction must be user-authorized and privacy/platform-policy reviewed.
- **Local video cleanup trace:** Inspected `AllVideosActivity.java` and `VideoCleaningActivity.java`. The app builds a selectable video list and requests deletion through Android `MediaStore.createDeleteRequest`, rather than silently deleting media. Classified as a RAIN feature candidate with explicit system confirmation.
- **Player/native dependency evidence:** RAIN player paths include `BasePlayerActivity` + custom `XVideoView`, `AcePlayerActivity` extending InShot XPlayer, FFmpegKit calls and split APK native libraries including `libdtcore.so`, `libfanplayer.so`, `libffmpegkit.so`, `libavcodec.so`, `libavformat.so`, `libavfilter.so`, `libavutil.so`, `libswresample.so` and `libswscale.so`. Exact versions, build flags, ABI provenance and licenses remain unverified.
- **GreenTuber first-party inventory:** Re-enumerated 322 Java files under `by.green.tuber`, including 77 fragments, 33 player, 24 settings, 20 network, 9 local/account, 7 notifications, 5 stream-I/O, 4 database and 4 download classes. Additional user-visible families now explicitly mapped: comments/live chat, channels, shorts, music charts/releases, local/remote playlists, feed groups, source notifications, source-access restrictions and optional account/sign-in.
- **GreenTuber download/player evidence:** Inspected `us/shandian/giga/service/DownloadManagerService.java`, `PlayerService.java`, `PlayerFragment.java`, `VideoDetailFragment.java`, `CommentsFragment.java`, `LiveChatFragment.java`, `ShortsHomeFragment.java`, `MainFragment.java`, `RouterActivity.java` and `NotificationService.java`. Download manager uses DownloadMission/FinishedMission with a foreground service, network callback and preferences. PlayerService uses ExoPlayer 2 APIs and a service-owned queue/player lifecycle. Kju extractor imports Rhino and custom SABR/UMP code. No first-party PiP/overlay invocation was found; class/resource strings alone are not treated as proof.
- **License/provenance assessment:** GreenTuber contains `org.factor.kju.extractor` and `us.shandian.giga`, but no exact upstream commit/version/license evidence was present. GitHub code search returned no exact hits for `org.factor.kju.extractor` or `KiwiStreamExtractor`. NewPipe's public repository and SkyTubeTeam Maven artifact identify GPL-3.0; this is only a comparison signal and does not prove Kju/Giga identity. GreenTuber build metadata reports `NO_VALID_GIT_FOUND`. RAIN build metadata exposes revision `3a53698538c624d1a6b554a27610989ace083ed8` but not source repository identity. Current RAIN repo has no root LICENSE or Gradle build files. No decompiled code or binary is approved for reuse.
- **Matrix expansion:** Added explicit parity rows for WhatsApp status browsing/save, local video cleanup, comments/live chat, channel browsing, shorts, music discovery, local/remote playlists, source access restrictions, promotional asset fetch exclusion, push/marketing split and PiP/floating-player not evidenced. Updated download-engine, social-saver, settings/security and translation/TTS classifications. Added first-party package inventory and exact source evidence appendix.
- **Risk disposition:** R3's open runtime/provenance/license issues are explicitly carried into R4 rather than silently dropped. R4 must resolve dependency/license compatibility, native provenance, endpoint freshness, social authentication/session security, account/telemetry privacy and device lifecycle behavior before implementation choices are finalized.
- **Product constraints:** Advertising/attribution, ad SDKs, app-open ads, VIP/StopAds, billing, paid membership, promotional app catalog/fetch paths and marketing push are excluded. Free content-channel follows, local playlists and user-requested feeds remain normal user features. Third-party source paid/private/age/geographic restrictions must not be bypassed.
- **R3 completion decision:** Every discovered first-party user-facing capability group from both supplied archives now has a classification, evidence path, RAIN target or justified exclusion, dependency/provenance note and verification plan. Runtime behavior and legal clearance remain unverified, as permitted by the R3 completion gate when recorded as risks. **R3 is Complete at static-source comparison level only.**
- **Documentation commits:** Matrix expanded/closed: `c0b7ae9cc66693bf09165ff021703f850f1295b3`; table alignment correction: `e606822ab9cd4f10b35769caa0f5fda5b78fad20`; plan R3 status update: `9a2f00fbe1cabe78c0066259379f121cac7b3b49`. Work Log roadmap and this entry are being recorded in the current commit.
- **Verification:** Re-fetched the matrix from GitHub main after writes and checked table row structure (six columns), closure statement and risk dispositions. No build, unit/instrumentation test, emulator/device test, runtime playback/download, network capture, endpoint test, dependency graph or SBOM was run. No source or APK was built or installed.
- **Current status:** R1 Complete (static-source analysis); R2 Complete (static-source analysis); R3 Complete (static-source comparison); R4 Ready to start; R5 Not started. RAIN app implementation remains unstarted in this repository.
- **Next action:** Proceed directly to R4. Use the completed matrix as input to architecture boundaries, module contracts, persistence schemas, download/player/source adapters, security/privacy model, dependency/license decision records and acceptance work orders. Do not reuse Kju/Giga decompiled code or native binaries without provenance/license clearance. Do not change signing/release configuration or create/publish an official APK.
- **Handoff:** Read `docs/DEVELOPMENT_PLAN.md`, `docs/WORK_LOG.md`, R1, R2 and the completed R3 matrix. R3 must not be reopened merely because runtime testing and license verification are later R4/R5 work; reopen only if new evidence materially changes the capability inventory or a classification.


## 18. Work Session Record — R4 Architecture and Specification Completed — 2027-01-01 16:56 (Asia/Bangkok)

- **Objective:** Continue autonomously after R3 closure; define RAIN architecture, stable contracts, persistence, security, dependency gates and R5 work orders.
- **Repository/branch:** phukthaisongp1-collab/Rain-, branch main. Starting point included completed R3 matrix and R3 work-log closure. No application code, Gradle build or APK was created.
- **Architecture document created:** docs/architecture/RAIN_ARCHITECTURE.md (362+ lines). Defines :app composition root, thin :core contract authority, package-first feature boundaries, dependency direction, browser/WebView, separate browser media detection/provider extraction, provider adapters, Media3 player/session, unified download task state machine, SAF/scoped storage, social-saver boundaries, notifications, settings, Room/DataStore persistence, SDK/identity baseline, permissions, security rules, tests, ADR summary and R4 exit criteria.
- **Core contracts created and expanded:** docs/architecture/CORE_CONTRACTS.md. Defines pure Kotlin result/error types, SafeUrl, BrowserGateway, BrowserMediaDetector, MediaResolver, DiscoveryRepository, PlayerGateway, DownloadGateway, LibraryGateway, SettingsGateway and NotificationGateway, plus shared browser/media/player/download/playlist/feed/settings models. Contracts intentionally exclude Android UI/Context/WebView/Room types and sensitive Cookie/Authorization/Token/Referer fields.
- **Persistence specification created:** docs/architecture/DATA_MODEL.md. Defines Room entities for browser tabs/history/bookmarks, media/search/playback history, playlists, subscriptions/feed groups, download tasks and cache entries; indexes, retention, sensitive-data rules and additive migration requirements.
- **Security model created:** docs/architecture/SECURITY_THREAT_MODEL.md. Records trust boundaries and 12 threats, including WebView bridge abuse, URL/deep-link injection, cookie leakage, provider script isolation, signed URL logging, malicious filenames, SAF revocation, ads/analytics residue, social login scraping, background restrictions and update migration.
- **Dependency/license register created:** docs/architecture/DEPENDENCY_LICENSE_REGISTER.md. Marks Kotlin/Compose/Hilt/Room/DataStore/WorkManager/WebKit/Media3 as candidate categories subject to exact artifact/version/license verification. Explicitly blocks decompiled Kju/Giga/XPlayer/FFmpeg/FileDownloader/native binary reuse without exact provenance and license. Notes current repository has no root LICENSE or Gradle dependency graph.
- **R5 work orders created:** docs/WORK_ORDERS.md. Defines WO-01 through WO-09 for build scaffold, contracts, browser, extractor, player, download engine, library/persistence, social/settings/notifications and integration/security/parity acceptance. Added capability-to-work-order traceability for R3 groups.
- **Android platform research:** Official Android guidance confirms UIDT jobs are available for long user-initiated transfers from API 34; WorkManager remains appropriate for deferrable/short tasks; Android 15 adds dataSync FGS time limits; Android 16 applies job quotas to work started from FGS. AndroidX Media3 is the current AndroidX home for ExoPlayer and MediaSession. References are included in RAIN_ARCHITECTURE.md Section 12.
- **R4 exit checklist:** docs/architecture/R4_EXIT_CHECKLIST.md created. Architecture boundaries, exact contracts, persistence, security, background policy, dependency gates and work orders are marked complete at specification level. Installed-base manifest/database inspection, exact dependency versions, runtime provider checks and Android API testing are explicitly carried into R5.
- **Key architecture decisions:** Start with :app + :core and package-separated features; use Android System WebView behind an adapter; keep browser media detection separate from extractor; use one RAIN-owned download engine; use Media3 for player/session; use Room + DataStore + SAF; use UIDT for eligible API 34+ user transfers and WorkManager for deferrable work. Do not reuse decompiled prototype code/native binaries. No ads, billing, paid membership, attribution or marketing push.
- **Build/identity constraints:** Preserve applicationId com.rain.browser, first target versionName 1.0.0 and versionCode above installed base code 10; minSdk 23 remains provisional pending installed-base verification; compile/target SDK 36 baseline. Signing/keystore/release workflow remain unchanged; no official APK was created.
- **Documentation commits:** Architecture 5abae6e3924e8095b9a2b15e6a4d357e8aa8ec85; platform references 7876dc033263c9bed31140762c532e153a63ef5b; R5 work orders 5ea54671865670fe1a204a7f179ac9d9244532fe; capability traceability 726dc46d4e85069eaf759cefd890e1ba94708dec; core contract specification 86ed84f15be765690e17dbbac0b04765c1ce0703, model definitions 63abf52535dac0ff63421514f91fd3b18e987c31, interface completion 7896d154be9a399f94c66800048ddac8391a7450, MediaCreator normalization 1d323bfa891815b8dd178a002d99a37a1285fa27; data model b5909ca5089d679fd43cb5dae82621f001707018; security model e9553453eaf646049caeee5d8db612bdf6360553; dependency register 1dd185258e7ec0e787da53e10c21c65eb6dfdbdf, pinned versions 07b21a02e5aeb565ae93769d790c216a7045229f; R4 checklist b94d4417e883ce20d98489358863442f4b547345; plan R4 status 56f8845e83fbb434cc716af12a580c5484c65dce. Later HTTP/security refinements: manifest f90c625fba5016433dc5c32be27b8e3ba3caddee, architecture 1a56e6c7404a9a1615d72e7fcdc35a7013b0ed8e, security ffaefb53ddd1fdaf4e0f324f3d81791b340256ab.
- **Verification:** Files were created/updated on main. No Kotlin compile, Gradle sync/build, unit/instrumentation test, emulator/device test, live provider request, dependency resolution or SBOM was run. The contracts are design artifacts, not compiled code.
- **Current status:** R1 Complete (static-source analysis); R2 Complete (static-source analysis); R3 Complete (static-source comparison); R4 Complete (architecture/specification baseline); R5 Ready to start. No app implementation or APK exists in this repository at this checkpoint.
- **Next action:** Begin WO-01: inspect current repository tree and installed-base compatibility evidence; create reproducible Gradle Kotlin DSL scaffold with :app and :core, preserve app identity/signing constraints, pin verified dependencies and build debug variant only. Do not publish or create official APK.
- **Handoff:** Read DEVELOPMENT_PLAN.md, WORK_LOG.md, R3 matrix, RAIN_ARCHITECTURE.md, CORE_CONTRACTS.md, DATA_MODEL.md, SECURITY_THREAT_MODEL.md, DEPENDENCY_LICENSE_REGISTER.md, R4_EXIT_CHECKLIST.md and WORK_ORDERS.md before implementation.

## 19. Work Session Record — R5 WO-01 Build Scaffold Started — 2027-01-01 17:06 (Asia/Bangkok)

- **Objective:** Begin R5 autonomously after R4 completion, starting with WO-01 repository/build scaffold and a debug-only CI pipeline.
- **Repository/branch:** phukthaisongp1-collab/Rain-, branch main.
- **Build files created:** settings.gradle.kts, root build.gradle.kts, gradle/libs.versions.toml, gradle.properties, app/build.gradle.kts and core/build.gradle.kts. Project starts with :app (Android application/composition root) and :core (pure Kotlin/JVM contract module). Feature implementations remain unstarted.
- **Pinned toolchain/dependencies:** AGP 9.4.1; Gradle 9.6.1; Kotlin 2.5.0; KSP 2.3.15; Compose compiler plugin 2.5.0; Compose BOM 2026.06.00; Hilt 2.61; Room 3.0.3; DataStore 1.3.0; WorkManager 2.11.2 (keeps minSdk 23); Media3 1.11.1; WebKit 1.18.0; Activity Compose 1.13.0; Lifecycle 2.10.0; Navigation Compose 2.9.8; Coroutines 1.11.0. Exact coordinates and license checks are recorded in DEPENDENCY_LICENSE_REGISTER.md.
- **Application scaffold:** Added Android manifest, strings/styles, Hilt Application, Compose MainActivity shell, neon pink/cyan dark theme and CoreMarker. Initial identity config is applicationId com.rain.browser, versionName 1.0.0, versionCode 11, minSdk 23, compileSdk/targetSdk 36. Installed-base package/signature/database verification remains mandatory before upgrade-install claims.
- **Manifest/security adjustment:** HTTP and HTTPS navigation are supported because RAIN is a browser. App manifest permits cleartext so ordinary HTTP sites work; provider/internal service clients must enforce HTTPS unless a documented source exception is approved. Removed explicit configChanges override so Android can recreate Activity normally. No ad, analytics, billing or media/storage broad permissions were added.
- **CI workflow:** Added .github/workflows/android-ci.yml. CI installs Android 36, uses JDK 17 and Gradle 9.6.1, and runs only assembleDebug + unit tests. It does not create or publish a release APK.
- **Initial CI attempt:** Run 53123211906 failed before Gradle setup because android-actions/setup-android@v3 attempted to install a package named "tools" which sdkmanager no longer exposes. This was an environment/setup failure, not a Kotlin/Gradle compile result.
- **CI correction:** Replaced setup-android action with direct sdkmanager license acceptance and explicit installation of platforms;android-36 and build-tools;36.0.0. Corrected workflow commit 78ed1d38f8c0c2532ad394cf9fea42e2d27149ae. Follow-up run 53123294215 passed SDK installation and Gradle 9.6.1 setup and was running :app:assembleDebug/:app:testDebugUnitTest at the time of this entry.
- **Dependency pin correction:** Updated gradle/libs.versions.toml to Compose BOM 2026.06.00, Navigation Compose 2.9.8 and Lifecycle 2.10.0 to keep compileSdk/targetSdk at API 36. Version catalog correction commit d7eb6aa037901e5da17ed54ec289d822fe3f84ea; dependency register correction commit bf0d3d54e43fc4de295b018e4e43bdfafa3687a2.
- **Gradle Wrapper:** Not yet committed. CI uses gradle/actions/setup-gradle@v4 to provision the pinned Gradle distribution. Wrapper JAR/scripts must be generated from a trusted Gradle 9.6.1 installation and verified against the official distribution checksum before commit.
- **README:** Updated with project status, build baseline, commands, exclusions and verification warnings.
- **Commits:** Build settings 86d14723c5506ee4924d999ac9e7e517daf5f3a6; root Gradle 7c41136962fe3a447bda4d22ae9a3b4eb35ed81d; version catalog ebd79ab7720b5e4809e9cf30e42da465ec315ef7; app build 215eeb38f93a3170c3c924890f4b43299c8a6e8d; core build fc13ccaa3afd6154657fabd8cbab4b5b50096723; manifest 2c3ef349fabd98e39b13ed92991142675ff56097; MainActivity 943179b49b1f7ca338ffd4e3326ae49d6497db8c; theme a8a2bf6a4ebe0d5d89d7c61183d712c9c18028d4; CI initial 51d7405f771fa0c09ca975c7ecb0fe92d20892a6; CI fix 78ed1d38f8c0c2532ad394cf9fea42e2d27149ae; README b5a144ff2e28a2238c9c4e631cdb9ea307c1a904.
- **Verification:** GitHub Actions run 53123294215 passed Android SDK installation and Gradle 9.6.1 setup; build/test step was still running. No successful build or tests are claimed yet. No install-over-existing-app test, signing test, live provider test or device test has run. No official APK was created.
- **Current status:** R1–R4 complete at their documented research/specification levels. R5 in progress, WO-01 scaffold created, build verification pending.
- **Next action:** Read CI logs after run 53123294215 completes, fix any build configuration errors, generate and verify the Gradle Wrapper, then continue WO-02 core contracts and tests. Keep all release/signing actions blocked.


## 20. Work Session Record — R5 WO-02 Core Contracts Implemented — 2027-01-01 17:10 (Asia/Bangkok)

- **Objective:** Implement the R4 core contract specification in the new pure Kotlin :core module and add unit coverage.
- **Files added:** core/src/main/kotlin/com/rain/core/result/AppResult.kt (6ad35547a1cb3c44fd6f8ed65e919808aae0097e); model/Identifiers.kt (296791ffe480e195bb2095831c4dc22e3c858330), BrowserModels.kt (01faf2458613d803ab25cf6c3ee05e668e8da37f), MediaModels.kt (f203c9de8b8fdb93b2e3d885e3c5aad092c1d759), PlaybackModels.kt (56c47af172a5dbac4d94f750a065df6fe7bbee5f), DownloadModels.kt (f107a55834b7e07a3737d4a360cb826d78728c7e), SettingsModels.kt (6f36a9f892b84b906da3db7c9a4e438dfd3268b8); contract/BrowserContracts.kt (d6a3766dd49804bab56156edbff303f666936af8), MediaContracts.kt (00ad872955ac6ec6d762d558b7278c83dba69535), PlayerContracts.kt (cda5595330d2dce2dd55fa4492ac439bfbe21873), DownloadContracts.kt (07353db649a3294c609cbc410d2917ba7e803e3c), LibrarySettingsContracts.kt (a567dac0e8883d8829a4c953e53e045935f417f6); domain/DownloadStateMachine.kt (6bac8c7ee6b81b120ad9d1a6eaf1183aa1ef1245).
- **Core implementation:** Added AppResult/AppError/AppErrorCode; value IDs and SafeUrl parser; browser tab/history/bookmark/resource/media-candidate models; provider capabilities and media/stream/comment/chat models; player item/source/snapshot/queue; download request/task/status/origin; settings/permission models; and all R4 gateway interfaces.
- **Security properties:** SafeUrl accepts HTTP/HTTPS only, rejects non-network schemes, embedded userinfo credentials, invalid ports, malformed URLs and overlong values. The core models do not expose Cookie, Authorization, Token or Referer fields. DownloadTask intentionally omits source URLs and raw request headers.
- **Download state machine:** Added explicit transition allow-list and typed INVALID_STATE failure. Supports create/queue/resolve/download/pause/retry/finalize/complete/fail/cancel transitions; completed/canceled tasks are terminal; retry from FAILED increments retryCount.
- **Tests added:** SafeUrlTest (e9fb1294e88216ded213e231173f3ec7487930a8) covers HTTPS/HTTP acceptance, unsafe schemes, embedded credentials and malformed input. DownloadStateMachineTest (697be58968ed5cf2adfee96387e6af9d5ed7a55b) covers valid transfer transitions, rejection of transitions from COMPLETED and retry-count increments. Core test dependencies commit bd38233a8821d7c317cb71dd8a8ee4e2efa9b13d; CI core-test task commit 3970124c3eb14a9d18eeecd68f4e8d7177d9a7a8.
- **Build changes:** Added JUnit and kotlinx-coroutines-test to :core test dependencies; updated CI command to run :core:test in addition to app debug assemble and app unit tests. Updated CORE_CONTRACTS.md field names to match implementation.
- **Work-order tracking:** WORK_ORDERS.md now marks WO-01 and WO-02 In progress with their remaining acceptance gates; WO-03–WO-09 remain Not started.
- **CI status:** Run 53123294215 reached Gradle build and failed at AAR metadata validation because Navigation Compose 2.10.2, Lifecycle 2.11.0 and Compose UI 1.12.1 require compileSdk 37 while the product baseline is Android 16 API 36. The response is to pin API-36-compatible stable releases (Navigation 2.9.8, Lifecycle 2.10.0 and Compose BOM 2026.06.00), rather than raise targetSdk to Android 17 preview. The updated workflow runs Gradle 9.6.1 and generates a Wrapper artifact after a successful build, verifying official Gradle distribution and wrapper JAR SHA-256 values before upload. A subsequent CI run is still required to validate the revised pins.
- **Wrapper checksums:** Gradle 9.6.1 binary distribution SHA-256: 9c0f7faeeb306cb14e4279a3e084ca6b596894089a0638e68a07c945a32c9e14. Official wrapper JAR SHA-256: 497c8c2a7e5031f6aa847f88104aa80a93532ec32ee17bdb8d1d2f67a194a9c7. Values are sourced from Gradle's release checksum page and are enforced by the CI wrapper-generation step.
- **Verification:** Source files were committed to main. No Kotlin compile or unit test has passed yet; CI is the next verification. No app install, upgrade, signing, device test, provider request or official APK has been performed.
- **Current status:** R1–R4 complete at their documented levels. R5 in progress: WO-01 scaffold created; WO-02 core contracts and tests authored; build verification pending.
- **Next action:** Allow the active CI job to finish; inspect complete Gradle logs; fix compile/dependency failures; commit the generated Gradle Wrapper only after checksum verification; then finish WO-02 tests before beginning WO-03 browser implementation.
- **Handoff:** Review WORK_ORDERS.md, RAIN_ARCHITECTURE.md, CORE_CONTRACTS.md, core source/tests and the latest Android CI run. Do not claim PASS until CI reports successful build and tests. Preserve package/signing/release constraints.


## 21. Work Session Record — R3 Final Closure Reconciliation — 2027-01-01 (Asia/Bangkok)

- **Owner request:** Complete R3 without stopping for another approval.
- **Repository/branch:** `phukthaisongp1-collab/Rain-`, `main`.
- **Starting state:** `docs/DEVELOPMENT_PLAN.md` already recorded R1, R2 and R3 as Complete at static-source level; `docs/research/R3_CAPABILITY_PARITY_MATRIX.md` contained a complete matrix, R3 closure assessment, 12-item risk register and explicit runtime/license caveats, but its document header still said In progress. `docs/WORK_LOG.md` contains older baseline/handoff sections that predate later R1–R5 work; the chronological later entries and current plan supersede those older snapshots.
- **Archive retrieval:** Retrieved the read-only Library assets `RAIN-Research-Full.zip` (113,644,054 bytes) and `GreenTuber-Research-Full.zip` (47,954,990 bytes) and materialized them at `/mnt/data/rain-r3-audit/`. The archives were not modified.
- **Final cross-check — RAIN:** Re-enumerated archive and inspected `twelve/whatsapp/activity/WhatsSaverActivity.java`, `StatusVideoActivity.java`, `facebook/activity/LoginFbActivity.java`, `facebook/activity/FbActivity.java`, `instagram/activity/LoginInsActivity.java`, `old/activity/DownloadActivity.java`, `twelve/activity/ParseDownloadActivity.java`, `com/liulishuo/filedownloader/services/FileDownloadService$SharedMainProcessService.java`, `FileDownloadService$SeparateProcessService.java`, `DownloadTransferService.java`, `com/liulishuo/filedownloader/model/FileDownloadModel.java`, `assets/filedownloader.properties`, and the already-mapped `defpackage/o64.java`, `p64.java`, `el1.java` paths.
- **RAIN evidence conclusions:** WhatsApp status browsing uses user-selected SAF document-tree access and persisted URI permissions; Facebook/Instagram prototype login embeds WebViews with third-party cookies and Facebook parsing reads WebView cookies. The latter is explicitly not approved for direct port. The actual user file-transfer candidate is the com.liulishuo FileDownloader service/IPC family; the unrelated splash-started promotional asset fetch service remains excluded.
- **Final cross-check — GreenTuber:** Re-inspected `by/green/tuber/download/DownloadDialog.java`, `DownloadManagerService.java`, `DownloadActivity.java`, `settings/DownloadSettingsFragment.java`, `us/shandian/giga` paths, `org/factor/kju/extractor/serv/extractors/KiwiStreamExtractor.java`, and `player/abr/v2` session/segment/assembler/reader paths.
- **GreenTuber evidence conclusions:** Source contains stream-selection and background download-manager code, SAF/file helper integration, a concrete Kiwi extractor and SABR/UMP implementation classes. Current endpoint compatibility, exact upstream commit/version/license, and successful runtime behavior remain unverified.
- **R3 coverage:** Re-read all matrix rows. Browser, tabs, address/search, history/bookmarks, browser media detection, service routing, search/discovery/feed, detail/metadata, stream selection, SABR/UMP, video/audio/background playback, queue/progress, subtitles, browser/extractor downloads, unified transfer manager, destinations/storage, local media, playlists, subscriptions, social/status saver, share/deep links, notifications/background work, settings/security/localization, account/authentication, translation/TTS evidence, ads/VIP/payment exclusions, WhatsApp status, local video cleanup, comments/live chat, channel/creator pages, shorts, music, source restrictions, promotional asset fetch, push/marketing separation and PiP evidence are all classified with integration direction and verification plan.
- **R3 decisions:** Keep the matrix's explicit restrictions: no ads/attribution/billing/VIP/premium/paid-tier code; do not bypass private, age, geographic or paid content restrictions; do not reuse decompiled code/binaries without exact provenance/license clearance; preserve only user-authorized SAF status access from the legacy social flows; keep browser and extractor acquisition paths separate behind RAIN contracts; unify downloads and player through RAIN-owned contracts.
- **Documentation change:** Updated the R3 matrix header from In progress to Complete — static-source comparison and classification, and added the final source cross-check record. Commit: `1a0660fd097f5e6f58b1f88a54e3e2431ef418a3`.
- **Verification:** Both ZIPs were enumerated and targeted decompiled source files read. Matrix classification and completion gate were checked. No runtime/device/emulator tests, live endpoint checks, network captures, build, installation, license clearance, dependency graph or SBOM were performed. No code was reused.
- **Current phase status:** R1 Complete (static source); R2 Complete (static source); R3 Complete (static-source comparison and classification); R4 Complete (architecture/specification baseline); R5 In progress. R3 documentation gate is closed; runtime/provenance risks are explicitly carried into R4/R5 and do not become implied PASS claims.
- **Next action:** Continue R5 work orders in `docs/WORK_ORDERS.md` without reopening R3. First obtain successful CI build/test evidence for WO-01/WO-02, then proceed through the remaining implementation work orders. Keep the capability matrix as the traceability source and update it only when new implementation/runtime evidence changes a row.
- **Handoff:** Read the latest `docs/DEVELOPMENT_PLAN.md`, this chronological log, `docs/research/R3_CAPABILITY_PARITY_MATRIX.md`, `docs/architecture/RAIN_ARCHITECTURE.md`, `CORE_CONTRACTS.md`, `WORK_ORDERS.md` and latest CI run. The older sections 8–9 of this log are historical snapshots, not current status.


## 22. R5 / WO-01 — scaffold compatibility repair (2027-01-01, Asia/Bangkok)

**Objective and scope**
- Continue WO-01 repository/build scaffold and compatibility baseline on `main`.
- Preserve `applicationId com.rain.browser`, `minSdk 23`, `compileSdk 36`, `versionCode 11` (greater than the known installed-base code 10), and `versionName 1.0.0`.
- Do not modify signing credentials, keystore, signing certificate, release workflow, or create/publish an official APK.

**Starting state**
- Repository: `phukthaisongp1-collab/Rain-`; branch: `main`.
- Starting head observed: `800ca8375ac5200d1ecfbeb80e7665e1d49f8e63`.
- Existing scaffold already contained `:app`, `:core`, Kotlin DSL settings, version catalog, Compose shell, Hilt/KSP, Room, DataStore, WorkManager, Media3, WebKit, and Android CI.
- No committed Gradle Wrapper files were present: `gradlew`, `gradle/wrapper/gradle-wrapper.jar`, and `gradle/wrapper/gradle-wrapper.properties` returned 404 from the repository contents API.

**Inspection and diagnosis**
- Inspected `settings.gradle.kts`, root `build.gradle.kts`, `gradle/libs.versions.toml`, `gradle.properties`, `app/build.gradle.kts`, `app/src/main/AndroidManifest.xml`, `MainActivity.kt`, `RainApplication.kt`, `styles.xml`, and `.github/workflows/android-ci.yml`.
- Inspected CI run `53124039648` / job `164505973559`: dependency resolution proceeded to manifest processing, which failed because `androidx.webkit:webkit:1.18.0` requires minSdk 24 while RAIN is required to retain minSdk 23.
- Official AndroidX WebKit release notes show 1.15.0 is the stable line that raised minSdk to 23, while 1.16.0 raised it to 24. References: https://developer.android.com/jetpack/androidx/releases/webkit and https://developer.android.com/jetpack/androidx/releases/webkit?authuser=51.
- Existing app configuration confirms applicationId `com.rain.browser`, minSdk 23, compileSdk 36, targetSdk 36, versionCode 11, versionName 1.0.0. This is configuration evidence only; installed APK signing/database compatibility has not been verified.

**Changes made**
1. `gradle/libs.versions.toml`: pinned AndroidX WebKit from 1.18.0 to 1.15.0 to retain API 23 support.
2. `docs/architecture/DEPENDENCY_LICENSE_REGISTER.md`: corrected WebKit version/reason and documented the CI failure and compatibility decision.
3. `docs/WORK_ORDERS.md`: updated WO-01 remaining-gate status.
4. `.github/workflows/android-ci.yml`: moved Gradle Wrapper generation and checksum verification before the build; changed build invocation to `./gradlew --no-daemon :app:assembleDebug :app:testDebugUnitTest :core:test`; uploads generated wrapper files as a CI artifact.

**Commits**
- Version catalog WebKit pin: `aa3b7fb03feb631091e0ad78cef67a20c2df2785`.
- Dependency/license register: `ba6757d42455c6bbea6eb5656eae0bb8efd855a2`.
- Work-order status: `c374b5844c1fcec55cc66c08b486312ad6703714`.
- CI wrapper/build sequence: `4d0b7b3ddcb8448cee904dd609d24c30476dc4c2`.

**Verification**
- Verified the changed version catalog and documentation were fetched back from GitHub `main`.
- New CI run `53125514237` targets commit `4d0b7b3ddcb8448cee904dd609d24c30476dc4c2`; at the time of this entry it was queued, so no successful build/test claim is made.
- Earlier CI run `53124039648` failed at manifest merge due to WebKit 1.18.0 minSdk 24.
- No local Gradle build, emulator install, installed-base upgrade test, merged-manifest scan, dependency/license SBOM, or signing-certificate comparison was run in this session.

**Known limitations / open gates**
- Gradle Wrapper files are still absent from the committed repository. The updated workflow generates, checksum-verifies, and uploads wrapper files at CI time, then uses the generated `./gradlew`; the generated wrapper artifact must still be incorporated into the repository to satisfy a normal clean-checkout wrapper requirement.
- Existing installed-base APK/signing certificate and Room/database state have not been inspected in this session. Do not infer signing continuity from applicationId/versionCode.
- Build/test result remains pending; no debug APK is to be treated as official or distributed.
- The dependency register is an initial pin record, not a completed transitive license/SBOM audit.
- Manifest's broad HTTP support and permissions remain subject to later security review; do not silently alter product behavior in this scaffold task.

**Current status**
- WO-01: In progress.
- WO-02: In progress; its compile/unit-test evidence is pending the same CI run.
- R5: In progress.

**Next actions**
1. Check CI run `53125514237`; inspect logs and correct any next build blocker without changing minSdk 23 or compileSdk 36.
2. Retrieve the generated Gradle Wrapper artifact and commit the verified wrapper files to `main`, or document the exact tooling limitation if artifact transfer cannot be completed.
3. Retrieve and inspect the actual installed-base APK evidence; compare package/version/signing certificate and database migration assumptions before claiming upgrade compatibility.
4. Run merged-manifest and resolved dependency scans for ads, billing, analytics, attribution, and licensing; record exact outputs.
5. Close WO-01 only after clean checkout build/test and installed-base compatibility acceptance are evidenced.

**Handoff**
- Read this entry, `docs/WORK_ORDERS.md`, and `docs/architecture/DEPENDENCY_LICENSE_REGISTER.md` first.
- Preserve `minSdk 23`, `compileSdk 36`, `applicationId com.rain.browser`, and versionCode greater than 10.
- Do not reset/force-update `main`, do not create a feature branch, and do not change signing/release settings.


## 23. R5 / WO-01 — first-version baseline and DataStore compatibility follow-up (2027-01-01, Asia/Bangkok)

**Versioning clarification**
- RAIN `versionName 1.0.0` is the first product version. Do not increment it for ordinary build-compatibility fixes during this initial implementation.
- Android `versionCode 11` is the install-order integer required to upgrade over the legacy installed base at `versionCode 10`; it does not mean RAIN has already had eleven public releases.
- Preserve `applicationId com.rain.browser`, `minSdk 23`, `compileSdk 36`, `versionName 1.0.0`, and `versionCode 11` unless the owner explicitly approves a versioning change.

**Latest CI evidence**
- Run `53125514237`, commit `4d0b7b3ddcb8448cee904dd609d24c30476dc4c2`, completed with failure.
- Gradle 9.6.1 setup and verification succeeded.
- Gradle Wrapper generation, distribution checksum verification, and artifact upload succeeded. Artifact ID: `18395343686`.
- Build then failed at `:app:processDebugMainManifest`: `androidx.datastore:datastore-core-android:1.3.0` declares minSdk 24. This is the next compatibility blocker after WebKit was pinned to 1.15.0.

**Change made**
- `gradle/libs.versions.toml`: DataStore pinned from 1.3.0 to 1.2.1, the stable previous release line, to preserve API 23 compatibility.
- `docs/architecture/DEPENDENCY_LICENSE_REGISTER.md`: recorded the pin and CI evidence.
- `docs/WORK_ORDERS.md`: recorded the next WO-01 validation gate.
- Official DataStore release reference: https://developer.android.com/jetpack/androidx/releases/datastore.

**Status and limits**
- DataStore 1.2.1 compatibility is not yet verified by CI; the next build must confirm its resolved AAR manifest supports minSdk 23.
- Gradle Wrapper was generated and uploaded by CI, but is not yet committed in the repository.
- No successful app build, unit-test suite, emulator/device installation, legacy app upgrade, signing-certificate comparison, or database migration test has been demonstrated.
- WO-01 remains In progress. RAIN 1.0.0 is not yet ready for release.


## 24. Owner correction — RAIN is a genuinely new application and repository (2027-01-01, Asia/Bangkok)

**Owner clarification and verified repository evidence**
- Owner explicitly confirmed that RAIN is genuinely new, created today, and has no previous RAIN app, source tree, installed base, signing identity or database carried over from an earlier project.
- GitHub repository metadata for `phukthaisongp1-collab/Rain-` reports `created_at = 2027-01-01T07:03:38Z` (14:03:38 Thailand time), default branch `main`, and no releases at the time of inspection.
- The repository creation timestamp and commit history independently confirm creation on 2027-01-01. The current repository must be treated as the sole RAIN project source of truth.

**Correction to prior assumptions**
- Earlier R4/R5 notes incorrectly carried forward a legacy installed-app assumption: upgrade from versionCode 10, target versionCode 11, preserving an old signing certificate/keystore, and auditing an old Room database. These assumptions are withdrawn and superseded by this entry.
- `com.rain.browser` remains the Application ID selected for this new app, not an identity being preserved from an old app.
- The first product release remains `versionName 1.0.0`; the initial Android `versionCode` is `1`.
- No upgrade-over-install test, old app signing comparison, old database migration, or old app data preservation requirement applies.
- RAIN must create its own signing identity for a future approved release; no unrelated signing material may be reused.

**Changes made to align the repository**
- `app/build.gradle.kts`: set initial `versionCode = 1` while retaining `versionName = 1.0.0`, `applicationId = com.rain.browser`, minSdk 23 and SDK 36 baseline.
- `docs/architecture/RAIN_ARCHITECTURE.md`: replaced legacy identity/database/upgrade assumptions with new-app and first-install requirements.
- `docs/DEVELOPMENT_PLAN.md`: corrected WO-01 status narrative to clean build and first-install verification.
- `docs/WORK_ORDERS.md`: replaced installed-base inspection and upgrade acceptance with new-app identity, clean-install and first-run acceptance.
- `docs/architecture/R4_EXIT_CHECKLIST.md`: corrected carried-forward R5 gates to first-install validation.

**Verification and current gates**
- Repository metadata was retrieved directly from GitHub API; repository creation time is an API-reported fact.
- App build configuration and all changed documentation were fetched from GitHub `main` before editing. Re-fetch after commits to verify final state.
- WO-01 remains in progress. CI build/test, committed Gradle Wrapper, clean installation, manifest scan and dependency/license checks remain to be completed.
- Existing CI failure remains: DataStore 1.3.0 minSdk 24; catalog is pinned to 1.2.1 and awaits CI validation. Do not raise minSdk to 24 solely to bypass this issue.

**Handoff**
- Treat RAIN as a greenfield Android app and this repository as created 2027-01-01.
- Keep `versionName 1.0.0` and initial `versionCode 1` unless the owner approves a later release increment.
- Do not reintroduce legacy upgrade, signing, keystore, package or database assumptions.


## 25. WO-01 — resolve Hilt/Kotlin metadata processor mismatch (2027-01-01, Asia/Bangkok)

**Evidence**
- CI run `53126527896` failed at `:app:hiltJavaCompileDebug`, not at manifest merge.
- Error: Hilt's metadata reader supports up to Kotlin metadata 2.4.0, while Kotlin 2.5.0 emits metadata 2.5.0.
- Dagger maintainers documented the scoped workaround in issue #5415: add `org.jetbrains.kotlin:kotlin-metadata-jvm:2.5.0` to the same KSP configuration as the Hilt compiler. Source: https://github.com/google/dagger/issues/5415.

**Changes**
- Added `kotlinMetadata = 2.5.0` and `kotlin-metadata-jvm` to `gradle/libs.versions.toml`.
- Added `ksp(libs.kotlin.metadata.jvm)` beside `ksp(libs.hilt.compiler)` in `app/build.gradle.kts`.
- Recorded dependency provenance/rationale in `docs/architecture/DEPENDENCY_LICENSE_REGISTER.md`.
- Updated `docs/WORK_ORDERS.md` with the exact failed gate and applied fix.

**Status**
- This is a targeted processor dependency alignment; it does not downgrade Kotlin or alter app architecture.
- Await CI run after this commit. WO-01 remains in progress; no successful build/test is claimed yet.


## 26. WO-01 — wrapper recovery and Hilt processor alignment (2027-01-01, Asia/Bangkok)

**Hilt processor compatibility**
- Dagger/Hilt 2.61 with Kotlin 2.5.0 failed in CI run `53126527896` because Hilt's metadata reader accepted only up to metadata 2.4.0.
- Added `kotlin-metadata-jvm:2.5.0` to the app's KSP processor path, alongside `hilt-compiler`, following the Dagger maintainers' workaround in issue #5415.
- Catalog/app build changes: `20b815f`, `0ad9c35`; supporting register and Work Log commits also recorded.

**Gradle Wrapper recovery**
- Downloaded the CI artifact `gradle-wrapper-9.6.1` (artifact ID `18396621205`).
- Extracted generated wrapper files and verified `gradle-wrapper.jar` SHA-256: `497c8c2a7e5031f6aa847f88104aa80a93532ec32ee17bdb8d1d2f67a194a9c7`.
- Verified distribution checksum pinned in properties: `9c0f7faeeb306cb14e4279a3e084ca6b596894089a0638e68a07c945a32c9e14`.
- Added wrapper launchers and distribution properties to `main`; marked POSIX `gradlew` executable. The wrapper JAR itself is not yet committed; it remains available in the verified Actions artifact. Do not claim a fully committed wrapper until the JAR is present in Git.

**Latest CI run**
- Run `53127344833`, head `b8a22079a89ba9222b3dadbe44b7f64022e921a5`, completed wrapper generation/checksum and artifact upload successfully; combined debug build/unit-test task is still in progress at the time of this entry.
- The Hilt metadata dependency fix is included in this run.

**Status**
- WO-01 remains In progress pending successful CI build/tests, full merged-manifest and runtime dependency exclusion scans, wrapper JAR commit, and clean-install validation.


## 27. WO-01 — CI acceptance hardening and wrapper commit automation (2027-01-01, Asia/Bangkok)

**Workflow changes**
- Updated `.github/workflows/android-ci.yml` in commit `3337b3514dac72843c25c476e25af962e4b274de`.
- Added 30-minute job timeout and `--stacktrace --info` build output for diagnosability.
- Added merged debug manifest scan for forbidden ad, billing and attribution components.
- Added `debugRuntimeClasspath` dependency graph scan for prohibited ad/billing/analytics/attribution SDK coordinates.
- Changed workflow contents permission to write solely so the verified wrapper can be committed after successful checks.
- Added a guarded final step that commits the Gradle-generated wrapper JAR/scripts/properties to `main` only on successful push-triggered main CI. It uses a normal fast-forward push (no force update); PR runs do not push.

**CI**
- New run `53127670193` started for commit `3337b3514dac72843c25c476e25af962e4b274de`; queued at the time of this entry.
- Previous run `53127344833` remained in progress at the last observation; the newer workflow run will supersede it through the configured concurrency group.

**Acceptance still pending**
- Successful debug build and both unit-test tasks.
- Manifest and dependency exclusion scans pass.
- Wrapper JAR is actually committed to main by the guarded post-build step.
- Clean-install/device first-run test and final WO-01 review.


## 28. WO-01 — add Android API 36 clean-install smoke gate (2027-01-01, Asia/Bangkok)

- Added `reactivecircus/android-emulator-runner@v2` to the Android CI workflow after build and monetization exclusion scans.
- Test uses a fresh Android API 36 Google APIs x86_64 Pixel 6 emulator, verifies RAIN is not preinstalled, installs the debug APK without replacement flags, launches `com.rain.browser/.MainActivity`, checks the process remains alive, and checks package metadata for versionCode 1, versionName 1.0.0, minSdk 23 and targetSdk 36.
- Workflow commit: `7ecfaf5d7e08aac975259a220017cc4adc7c1574`.
- This validates a new-app clean install and first launch, not an update-over-install scenario. No old app/signature/database is involved.
- CI must pass this step before WO-01 can be closed; it has not yet been executed at the time of this entry.


## 29. WO-01 — diagnose Android API 36 emulator failure and enable TCG fallback (2027-01-01, Asia/Bangkok)

- CI run `53127913268` completed with failure. Build, App/Core unit tests, merged-manifest monetization scan, and runtime dependency exclusion scan all passed.
- The only failed step was clean-install emulator smoke test. Detailed job log shows GitHub-hosted Ubuntu 26.04 runner had no hardware CPU acceleration; emulator launched with `-accel off` and exited with: `Software CPU emulation (-accel off) is not supported. A hardware CPU accelerator is required (or set ANDROID_I_WANT_MY_TCG=yes to force TCG software emulation).` Consequently ADB never saw `emulator-5554`; this is a CI emulator-host capability/configuration issue, not an observed RAIN app crash.
- Updated `.github/workflows/android-ci.yml` to set `ANDROID_I_WANT_MY_TCG=yes` for the emulator step and increase boot timeout to 1200 seconds, following the emulator's explicit diagnostic. API 36/google_apis/x86_64 and the clean-install/first-launch checks remain unchanged.
- Workflow change commit: `19530bcc5d1ae4c487d3f6ed80a6c3e12c2ef4ad`.
- Re-run is required to establish whether TCG boot is viable within the 30-minute job limit. Do not mark emulator gate passed until logs confirm clean install, first launch and package metadata.
- Wrapper artifact `18396998614` (`gradle-wrapper-9.6.1`, 49,426 bytes) was successfully generated/uploaded and its checksum verified during the failed run, but wrapper commit was skipped because the emulator gate failed.


## 30. WO-01 — latest emulator run: boot succeeded; smoke script shell parsing fixed (2027-01-01, Asia/Bangkok)

- Re-audited the tracked repository tree at main: 82 paths, with only the new `com.rain.browser` app/core source and build configuration. No legacy prototype source package, native binary (`.so`), APK/AAB, JAR/AAR payload, ad/billing/analytics SDK artifact, or old package namespace was present in tracked application/build files. Prototype names and classes occur in research/architecture/work-log documents as provenance and exclusion records, not as shipped app code. The two research reports and dependency register intentionally preserve evidence about prototype components and explain why they are not reused.
- Source/build/manifest scan of `settings.gradle.kts`, root/app/core Gradle files, version catalog, manifest, app Kotlin sources, and CI workflow found no old package namespaces, extractor implementations, old native library names, or monetization integration declarations. CI run `53129723726` independently passed debug build, app/core unit tests, merged-manifest exclusion scan and runtime dependency exclusion scan.
- Corrected the previous run diagnosis: API 36 emulator did boot successfully under TCG after approximately 15 minutes. The actual failure was shell parsing in the smoke-test script: the runner executed each script line in a separate `/usr/bin/sh -c` invocation, so multi-line `if ... then ... fi` blocks were split and failed with `Syntax error: end of file unexpected (expecting "fi")`. This was a CI workflow defect, not legacy app code or an app crash.
- Updated the two conditional checks to single-line POSIX shell commands. Workflow fix commit: `3f4030dad1c0ac1b6ffa757d4929498ea4844704`.
- A fresh CI run is required to verify the shell fix, install the debug APK, launch `com.rain.browser/.MainActivity`, confirm the process remains alive, and verify package metadata. WO-01 remains open until that succeeds and the verified Gradle Wrapper JAR is committed and clean-checkout build is demonstrated.


## 31. WO-01 — correct package metadata smoke check (2027-01-01, Asia/Bangkok)

- CI run `53133369542` completed with failure after all build tasks, App/Core unit tests, merged-manifest exclusion scan, runtime dependency exclusion scan, clean emulator boot, APK installation, and app process-alive check passed.
- The remaining failure was the metadata assertion: `dumpsys package` output did not match the assumed combined regex. The emulator log also showed `am start -W` reporting a timeout even though the app process remained alive; the smoke test now uses a non-blocking launch followed by the existing process check.
- Replaced the brittle dumpsys regex with three independent checks against the built APK's Android badging using the pinned Build Tools 36.0.0 `aapt`: exact package/versionCode/versionName, minSdk 23, and targetSdk 36. The install and process checks still prove that the same APK installs and launches on a clean API 36 emulator.
- Workflow fix committed on `main`: `57daf87c9fb98db3c14ba5360a305ebbd2f5107f`.
- This is a targeted workflow correction; no application source, architecture, dependency, or project scope was changed. CI rerun is required. WO-01 remains In progress; wrapper JAR commit and clean-checkout verification are still outstanding.


## 32. WO-01 — diagnose first-launch process check (2027-01-01, Asia/Bangkok)

- CI run `53135349648` completed with failure. Debug APK build, app/core unit tests, merged-manifest scan, runtime dependency scan, API 36 TCG emulator boot, clean install, and Activity start command all completed successfully.
- The smoke test then failed because `adb shell pidof com.rain.browser` returned no PID after a fixed three-second delay. The previous diagnostic only filtered for AndroidRuntime/FATAL lines and did not preserve enough evidence to determine whether this was a delayed startup or a real process exit. No crash cause is established from this run; do not claim the app crash is fixed or that this is only emulator slowness.
- Updated the smoke test to poll for the app process for up to 60 seconds. If no process appears, it now emits Activity state and the recent unfiltered Android logcat so the next CI run captures the actual failure evidence. Workflow commit: `3140f8c96974467587782ddc1fd1e4cce02bcaa1`.
- No application source or product behavior was changed. WO-01 remains In progress pending a successful clean-install/first-launch gate, committed wrapper JAR, and clean-checkout verification.


## 33. WO-01 preflight recheck before the next CI validation (2027-01-01, Asia/Bangkok)

- Audited the current main tree, Gradle settings/build scripts, version catalog, app/core source, manifest, CI workflow, Work Orders, architecture/security rules and dependency register before initiating another test run.
- Toolchain compatibility check: AGP 9.4.1 requires Gradle 9.6.0+ and JDK 17; Kotlin 2.5.0 supports Gradle 8.14–9.8.1 and AGP through 9.4.1. The selected Gradle 9.6.1/JDK 17 combination is compatible. CI run 53137307345 had already passed debug compilation, app/core unit-test tasks and both monetization exclusion scans; its emulator first-launch step was still in progress and is not counted as passed.
- Found a CI shell-scope defect: the emulator runner executes script lines in separate shell invocations (confirmed by earlier run logs), while the 60-second polling loop assigned app_pid on one line and tested it on the next. The assignment and decision are now one physical shell command so the variable remains in scope.
- Retrieved wrapper artifact 18399629279 from run 53137307345 and inspected its contents. The generated Gradle Wrapper JAR SHA-256 is 497c8c2a7e5031f6aa847f88104aa80a93532ec32ee17bdb8d1d2f67a194a9c7, matching the expected pinned checksum. The workflow now generates wrapper files only when the JAR is absent, removes duplicate distribution checksum entries, verifies the JAR and Gradle distribution checksum on every run, and commits the generated wrapper once after a successful first run. The next run after that commit must prove a clean checkout uses the committed wrapper without regeneration.
- Expanded CI manifest/runtime dependency exclusion patterns for common analytics, crash-reporting, attribution and install-referrer artifacts. This remains a targeted automated scan, not a complete SBOM/license audit.
- Reconciled the architecture security wording: HTTP remains permitted for ordinary browser navigation and explicitly user-initiated browser transfers; provider/internal clients must enforce HTTPS. The manifest usesCleartextTraffic=true is therefore intentional for browser compatibility, not a blanket authorization for provider/internal clients.
- License/provenance audit remains open: exact license identifiers/URLs, required notices, transitive license review and SBOM are still required. No dependency license approval is inferred from successful compilation.
- No application feature source, application identity, SDK/minSdk/targetSdk or release/signing configuration was changed in this preflight pass. No new test run was initiated by this audit; the in-progress run will be superseded by the workflow correction commit.
- WO-01 remains In Progress pending clean-checkout wrapper verification, clean install/first-launch evidence and metadata assertions. WO-02 remains In Progress and its acceptance work is sequenced after WO-01.


## 34. WO-01 CI success and committed Gradle Wrapper (2027-01-01, Asia/Bangkok)

- CI run 53139201388 completed with conclusion success on workflow commit f298ded0782d1e93031cb3f6ecd0c14d236e33b7.
- All job steps passed: JDK 17/Android SDK setup; Gradle 9.6.1 wrapper generation and checksum verification; debug build; app and core unit-test tasks; merged-manifest monetization exclusion scan; debugRuntimeClasspath monetization exclusion scan; Android API 36 emulator clean install; MainActivity launch and app-process polling; APK metadata assertions for applicationId com.rain.browser, versionCode 1, versionName 1.0.0, minSdk 23 and targetSdk 36.
- The CI log confirms successful creation and push of commit b668d88057fbd3b8bcaa277fee119f087ce0c3d2 to main, adding gradlew, gradlew.bat, gradle/wrapper/gradle-wrapper.jar and gradle-wrapper.properties. The wrapper JAR checksum was verified against the pinned SHA-256 before commit.
- This run verified the wrapper after generation in the same job; it does not yet prove a fresh checkout can use the already-committed wrapper without generation. Added workflow_dispatch so a follow-up run can explicitly verify the clean-checkout path. WO-01 remains In Progress until that run succeeds.
- No official APK/release was created or published. No application feature source or release signing configuration was changed.


## 35. WO-01 acceptance closed after clean-checkout verification (2027-01-01, Asia/Bangkok)

**Starting state and scope**
- Branch: `main`; starting commit: `126d21ba27ed0518839861e353115fd0cf247fe3`.
- Objective: verify the committed Gradle Wrapper from a fresh checkout and close WO-01 only if every WO-01 acceptance criterion passes.

**Verification evidence**
- GitHub Actions run `53143155090` completed with conclusion `success` for commit `126d21ba27ed0518839861e353115fd0cf247fe3`.
- Checkout log shows a fresh repository initialization and checkout of that exact commit.
- The steps `Set up Gradle 9.6.1`, `Verify Gradle generator`, `Generate verified Gradle Wrapper files` and `Commit verified Gradle Wrapper to main` were skipped because the committed wrapper was already present. `Verify committed Gradle Wrapper` passed; the pinned wrapper JAR SHA-256 matched and `./gradlew --no-daemon --version` ran Gradle 9.6.1.
- `:app:assembleDebug`, `:app:testDebugUnitTest` and `:core:test` passed.
- Merged-manifest monetization exclusion scan and `debugRuntimeClasspath` monetization SDK exclusion scan passed.
- A clean Android API 36 emulator confirmed the app was not preinstalled, installed the debug APK successfully, launched `com.rain.browser/.MainActivity`, and detected the app process.
- APK metadata checks passed: application ID `com.rain.browser`, versionCode `1`, versionName `1.0.0`, minSdk `23`, targetSdk `36`.

**Changes**
- Updated `docs/WORK_ORDERS.md`: WO-01 marked Complete with run and commit evidence; WO-02 remains In progress and is now unblocked by its prerequisite.
- Updated the R5 roadmap status above to record WO-01 complete and WO-02 next.
- No app feature code, application identity, SDK baseline, signing configuration or release workflow was changed in this closeout.
- No official APK or release was created or published.

**Limitations / separate gates**
- The automated monetization scans are targeted checks, not a complete dependency SBOM or license/provenance audit. Those remain part of WO-09.
- This acceptance proves a clean first install and first launch on the API 36 CI emulator; it does not claim device-matrix or end-to-end feature parity.

**Status and handoff**
- WO-01: Complete.
- WO-02: In progress; inspect its complete specification and current Core/app source, then implement composition-root DI bindings, navigation shell and contract coverage. Keep feature implementations out of Core and bind concrete implementations only in the app composition root.
- CI evidence: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53143155090
- Acceptance commit being recorded in this entry follows the WO-01 closeout documentation commit on `main`.


## 36. WO-02 — Core contracts and app composition implementation (2027-01-01, Asia/Bangkok)

**Scope and baseline**
- Branch: `main`; implementation followed the existing WO-02 specification and `docs/architecture/CORE_CONTRACTS.md`, `RAIN_ARCHITECTURE.md`, and `DATA_MODEL.md`.
- WO-01 prerequisite is Complete. WO-02 remains In progress pending CI acceptance.

**Implemented**
- Added `AppNavigationCatalog` and an app-owned Hilt `AppCompositionModule`; the module provides the app navigation catalog from the Hilt SingletonComponent.
- Annotated `MainActivity` with `@AndroidEntryPoint`, injects the catalog, and hosts the Compose navigation shell.
- Added five top-level destinations required by the architecture: Browser, Discover, Downloads, Library and Settings. These are navigation placeholders only; no feature behavior was fabricated.
- Added navigation catalog unit tests for destination order, uniqueness and Browser start destination.
- Added API 36 Compose instrumentation coverage for top-level destinations and navigation between Downloads and Library, using stable semantics tags for deterministic node selection.
- Added core model tests proving null/partial optional media metadata remains null rather than being fabricated.
- Added typed AppResult failure tests for unsupported capability and retryable network errors.
- Added `CoreDependencyBoundaryTest` to the :core test suite. It scans core main/test Kotlin sources and rejects Android/AndroidX and app/feature imports; `:core:check` runs this test as part of normal verification.
- Updated Android CI to run `:core:check` and `connectedDebugAndroidTest` on the API 36 emulator.

**Files added**
- `app/src/main/kotlin/com/rain/browser/navigation/AppNavigationCatalog.kt`
- `app/src/main/kotlin/com/rain/browser/navigation/RainNavigation.kt`
- `app/src/main/kotlin/com/rain/browser/di/AppCompositionModule.kt`
- `app/src/test/kotlin/com/rain/browser/navigation/AppNavigationCatalogTest.kt`
- `app/src/androidTest/kotlin/com/rain/browser/navigation/RainNavigationTest.kt`
- `core/src/test/kotlin/com/rain/core/model/MediaContractModelTest.kt`
- `core/src/test/kotlin/com/rain/core/result/AppResultTest.kt`
- `core/src/test/kotlin/com/rain/core/contract/CoreContractSurfaceTest.kt`

**Files changed**
- `app/src/main/kotlin/com/rain/browser/MainActivity.kt`
- `core/build.gradle.kts` (restored to the simple Kotlin/JVM configuration; boundary enforcement is a JUnit test to preserve Gradle configuration-cache compatibility)
- `.github/workflows/android-ci.yml`
- `docs/WORK_ORDERS.md`

**Validation**
- Latest full validation run: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53155332911 (in progress at time of update).
- Earlier workflow runs were automatically cancelled by the existing concurrency policy as subsequent implementation commits reached `main`; they are not treated as evidence.
- Do not mark WO-02 Complete until the latest commit's CI run proves app/core compilation, unit tests, core boundary verification, API 36 clean install/launch and Compose navigation instrumentation.

**Known limitation / next acceptance item**
- Feature packages have not yet been introduced (WO-03 onward). The app now compiles against the existing Core contracts and the core boundary check prevents reverse dependencies; actual feature-package consumer compilation must be verified when feature packages are introduced.
- No concrete browser/provider/player/download/library implementation was added to satisfy DI artificially. Feature bindings belong in the app composition root when those implementations exist.
- No official APK or release was created or published.


### WO-02 validation correction

- First CI attempt `53154950800` built the app and ran unit tests, but `:core:check` failed at configuration-cache storage because the custom Gradle task action captured Gradle script references.
- Removed that custom task rather than disabling the configuration cache. Replaced it with `CoreDependencyBoundaryTest`, a JUnit test run by the standard `:core:check` lifecycle. This keeps the pure Kotlin module simple and makes the boundary rule testable without a custom Gradle task.
- CI must rerun against the latest `main` commit; the failed attempt is not acceptance evidence.


## 37. WO-02 — diagnose navigation instrumentation compile failure (2027-01-01, Asia/Bangkok)

- CI run 53155332911 completed with failure on commit c0c9e48f1af34f06d5759e0b4e234a8ab6f84f55.
- Verified from job steps/logs: Gradle wrapper verification, debug build, app/core unit tests, merged-manifest monetization scan and runtime dependency scan passed. Android API 36 emulator booted; clean install succeeded; MainActivity launch and process detection succeeded; APK metadata checks passed.
- The only reported failure was `:app:compileDebugAndroidTestKotlin`: `RainNavigationTest.kt` could not resolve the explicit import `androidx.compose.ui.test.assertExists`. The test uses `SemanticsNodeInteraction.assertExists()` as an assertion member; the standalone import was unnecessary.
- Removed only that redundant import in commit 0a476b25522ece62b0de07638dd445ef4709a668 on `main`. No production app behavior or dependencies changed.
- Updated `docs/WORK_ORDERS.md` to record the exact failed gate and correction.
- A fresh CI run must verify Android instrumentation compilation and execute the navigation assertions. WO-02 remains In Progress until all acceptance criteria pass. No official APK/release was created or published.


## 38. WO-02 — diagnose CI timeout before navigation instrumentation (2027-01-02, Asia/Bangkok)

- Rechecked Android CI run `53157507981`, attempt 2, on implementation commit `0a476b25522ece62b0de07638dd445ef4709a668`. Build/unit tests, merged-manifest monetization scan and runtime dependency exclusion scan passed. The API 36 emulator step was cancelled before completion; navigation instrumentation therefore has no result and WO-02 remains In progress.
- Compared the run timestamps: job started at `2027-01-01T15:51:40Z` and completed at `2027-01-01T16:21:49Z`, effectively exhausting the workflow's configured `timeout-minutes: 30`. No newer workflow run existed to explain a concurrency cancellation. The configured emulator boot allowance alone is 1200 seconds, leaving insufficient headroom for SDK setup, Gradle build/tests, emulator boot, install/launch and connected instrumentation within a 30-minute job.
- Increased only the `debug-build` job timeout from 30 to 60 minutes in commit `7521c621a1488e836535689db27763dfe358ec27`. No app source, dependencies, architecture, application identity, signing or release settings changed.
- Updated `docs/WORK_ORDERS.md` to record the cancellation and the new timeout. A new CI run triggered by the workflow change must complete clean install/launch and `connectedDebugAndroidTest`; this timeout adjustment is not itself a test pass.
- WO-02 remains In progress. Do not proceed to WO-03 until the full WO-02 acceptance gate passes. No official APK/release was created or published.


## 39. WO-02 — CI #66 passed; feature-consumer acceptance remains (2027-01-02, Asia/Bangkok)

**Validation evidence**
- GitHub Actions run `53168296437` completed with conclusion `success` on commit `7521c621a1488e836535689db27763dfe358ec27`.
- Job `debug-build` (`164644297915`) completed successfully.
- Verified committed Gradle Wrapper and pinned JAR checksum.
- `:app:assembleDebug`, `:app:testDebugUnitTest` and `:core:check` passed.
- Merged-manifest monetization exclusion and `debugRuntimeClasspath` exclusion scans passed.
- Android API 36 emulator booted; clean install of `app-debug.apk` succeeded; `com.rain.browser/.MainActivity` launched and the app process was detected.
- APK metadata assertions passed for application ID `com.rain.browser`, versionCode `1`, versionName `1.0.0`, minSdk `23` and targetSdk `36`.
- `:app:compileDebugAndroidTestKotlin` passed. `:app:connectedDebugAndroidTest` ran on the API 36 emulator and the Gradle invocation ended with `BUILD SUCCESSFUL`.
- CI run: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53168296437

**CI correction**
- The previous attempt was cancelled at the 30-minute job timeout before instrumentation. Increasing `debug-build` timeout to 60 minutes in commit `7521c621a1488e836535689db27763dfe358ec27` allowed emulator startup, clean install and connected instrumentation to complete.
- This timeout change did not modify app source, dependencies or architecture.

**Acceptance review**
- Core/app compilation, contract/unit tests, dependency boundary enforcement, app composition, API 36 clean install/launch and Compose navigation instrumentation now have successful CI evidence.
- WO-02's written acceptance also requires feature packages to compile against Core contracts. The current repository has not yet introduced a feature-package consumer of those contracts; architecture specifies initial feature packages under `:app` and postpones separate Gradle feature modules until boundaries stabilize.
- Do not claim this remaining item passed merely because `:app` and `:core` compile independently. Keep WO-02 In progress until a minimal real feature-package consumer is present and compiled against the contracts, without adding fake feature behavior or changing the approved architecture.

**Status**
- WO-02: In progress; CI validation is green, one explicit acceptance item remains.
- WO-03: Not started; do not begin before WO-02 acceptance is complete.
- No official APK or release was created or published.


## 40. WO-02 — add a real feature-package Core contract consumer (2027-01-02, Asia/Bangkok)

**Objective and starting state**
- Continued WO-02 on `main` after CI run `53168296437` passed the existing build, unit, boundary, clean-install and Compose instrumentation checks.
- The only remaining written acceptance item was compilation of a feature-package consumer against :core contracts. The architecture explicitly keeps initial feature packages under `:app`; separate Gradle feature modules are deferred until their APIs stabilize.

**Inspection and implementation**
- Re-read the current :core `BrowserGateway` contract, browser tab models, `SafeUrl`, `AppResult`, the architecture package layout and the Android CI workflow.
- Added `app/src/main/kotlin/com/rain/browser/feature/browser/domain/BrowserTabCommands.kt`.
- The class consumes the existing `BrowserGateway` contract, exposes its `StateFlow<List<BrowserTab>>`, and delegates `open` and `navigate` using the existing typed models/results.
- Kept the class free of WebView, Android Context, storage, provider logic, fake gateway implementations and fabricated feature behavior. No Core API, architecture, Gradle module layout, dependency, application identity or release setting was changed.
- Source commit: `5ede8175660f48b1bdb7d5094faafad40331dbc0`.

**Validation status**
- Static review confirms the consumer is under the architecture-approved `:app/feature/browser/domain` package and imports only the existing :core contracts/models/results plus Kotlin Flow.
- A new Android CI run is required on the source commit to prove Kotlin compilation of this consumer and rerun all existing WO-02 checks. Do not mark WO-02 Complete until that run concludes successfully.
- The previous full evidence remains CI run `53168296437`: wrapper verification, app/core build and unit tests, Core dependency-boundary test, manifest/runtime monetization exclusion scans, API 36 clean install/launch, APK metadata assertions and connected Compose navigation instrumentation all passed.

**Current status and handoff**
- WO-02 remains In progress pending the new CI run.
- WO-03 remains Not started; do not begin browser engine implementation before WO-02 acceptance closes.
- No official APK or release was created or published.


## 41. WO-02 — acceptance complete after feature consumer CI (2027-01-02, Asia/Bangkok)

**Validation evidence**
- GitHub Actions run `53174619534` completed with conclusion `success` on source commit `5ede8175660f48b1bdb7d5094faafad40331dbc0`.
- Job `debug-build` (`164664273952`) completed successfully.
- Committed Gradle Wrapper and checksum verification passed.
- `:app:assembleDebug`, `:app:testDebugUnitTest` and `:core:check` passed. This compiles the new `:app/feature/browser/domain/BrowserTabCommands.kt` consumer against the existing Core contracts.
- Merged-manifest monetization exclusion scan and debug runtime dependency exclusion scan passed.
- Android API 36 emulator booted; clean install of `app-debug.apk` succeeded; `com.rain.browser/.MainActivity` launched and the process was detected.
- APK metadata assertions passed: application ID `com.rain.browser`, versionCode `1`, versionName `1.0.0`, minSdk `23`, targetSdk `36`.
- Job log explicitly confirms `:app:compileDebugAndroidTestKotlin` and `:app:connectedDebugAndroidTest` ran on API 36; the instrumentation Gradle invocation ended `BUILD SUCCESSFUL`.
- CI run: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53174619534

**Acceptance decision**
- The final outstanding criterion—an actual feature-package consumer compiling against Core contracts—is now supported by source and CI evidence.
- WO-02 acceptance criteria are satisfied. WO-02 is marked Complete in `docs/WORK_ORDERS.md`.
- WO-03 is now unblocked and remains Not started; no WO-03 implementation was included in this closeout.
- No official APK or release was created or published.

**Implementation and documentation commits**
- Feature consumer source: `5ede8175660f48b1bdb7d5094faafad40331dbc0`.
- WO-02 status closeout: `0fc9bd267afc4249bccc7c3a176c1d6fa3ffd0c8`.


## 42. WO-03 — begin browser engine and Google search foundation (2027-01-02, Asia/Bangkok)

**Objective and starting state**
- Work order: WO-03 Browser foundation; prerequisite WO-02 is Complete.
- Branch: `main`; starting commit: `7d081c7ac63dc05f31e207e876df7057bb866f3b`.
- Owner confirmed Google as the default browser search provider. The architecture's configurable search-provider setting remains a later settings integration; this initial slice uses Google as the default.
- Initial inspection found the Browser navigation destination was still a placeholder. No WebView adapter, address/query classifier or browser persistence implementation existed in the current app source.

**Inspection / reverse-engineering inputs**
- Re-read `docs/WORK_ORDERS.md`, `docs/architecture/RAIN_ARCHITECTURE.md`, `docs/architecture/CORE_CONTRACTS.md`, `docs/architecture/SECURITY_THREAT_MODEL.md`, `docs/architecture/DATA_MODEL.md`, `docs/research/R1_RAIN_RESEARCH_ANALYSIS.md` and `docs/research/R3_CAPABILITY_PARITY_MATRIX.md`.
- R1 records the RAIN-Research BrowserActivity/WebView path, home/search surface, navigation controls, tab coordinator and history/bookmark activity families. R1 explicitly leaves detailed tab lifecycle, persistence, file chooser and full runtime behavior unverified. No decompiled prototype code or native binary was copied.
- R4 architecture selects Android System WebView behind an engine adapter, allows ordinary HTTP/HTTPS navigation, disables file/content access, avoids a privileged JavaScript bridge, keeps WebView cookies private and rejects unsafe URL schemes.

**Changes committed**
- Added `app/src/main/kotlin/com/rain/browser/feature/browser/domain/BrowserInputResolver.kt`: resolves explicit HTTP/HTTPS URLs and host-like inputs directly; routes plain text queries to Google Search using UTF-8 URL encoding; empty input returns the existing typed invalid-input result.
- Added `app/src/main/kotlin/com/rain/browser/feature/browser/engine/BrowserWebViewEngine.kt`: configures Android System WebView, enables JavaScript/DOM storage for normal browsing, disables file/content access and third-party cookies, blocks non-HTTP(S) navigation, disables popup windows and exposes navigation/progress/error callbacks. No JavaScript bridge or cookie export is introduced.
- Added `app/src/main/kotlin/com/rain/browser/feature/browser/ui/BrowserScreen.kt`: replaces the Browser placeholder with a Home/search surface, address entry, Google default search, Back/Forward/Reload/Home controls and WebView host.
- Updated `app/src/main/kotlin/com/rain/browser/navigation/RainNavigation.kt` to display BrowserScreen for the Browser destination; other destinations remain unchanged placeholders.
- Added `app/src/test/kotlin/com/rain/browser/feature/browser/domain/BrowserInputResolverTest.kt` covering explicit URLs, host-like input, Google query routing and empty input.
- Source commit: `b67a36805c8826dc1e0b627a11192e51ded1181e` on `main`.

**Preflight / security review**
- Existing INTERNET permission is present; no new permission or dependency was added.
- Existing Android System WebView dependency is already declared in the version catalog.
- URL validation is HTTP/HTTPS-only at the WebView boundary. File/content access is disabled, third-party cookies are disabled, popups are rejected and no privileged JavaScript bridge is registered.
- The initial UI owns one live WebView only. Multi-tab lifecycle and state restoration are not implemented in this slice.
- Search provider selection is not yet persisted; Google is currently hard-coded as the default pending the SettingsGateway/DataStore integration.

**Verification**
- Static source review and repository preflight completed before commit.
- Android CI run `53221420617` (run #68) was triggered for the exact source commit `b67a36805c8826dc1e0b627a11192e51ded1181e`; the run is currently `in_progress` at Android SDK setup. Gradle build and unit-test steps have not yet started, so no test result is claimed.
- No runtime/device behavior is claimed as verified.
- No official APK/release was created or published.

**Remaining WO-03 work**
1. Add tab coordinator, per-tab WebView lifecycle, switch/close/restore and renderer-process recovery.
2. Implement Room persistence for browser tabs, history and bookmarks with CRUD, retention and process-recreation tests.
3. Implement secure SAF-backed file chooser and validated external-intent handling.
4. Add browser-originated download/media signal handling without exporting cookies or sensitive headers.
5. Integrate a configurable search-provider setting while retaining Google as the initial default.
6. Add end-to-end navigation, redirect, reload, back/forward, tab, history/bookmark, SAF revocation, unsafe-scheme and process-death acceptance tests.

**Current status / handoff**
- WO-03: In progress. The first implementation slice is committed; acceptance remains open.
- First inspect the CI result for source commit `b67a36805c8826dc1e0b627a11192e51ded1181e`. Fix compile/test failures from a complete preflight review before rerunning CI.
- Continue on `main`; do not create a feature branch, change the architecture or release configuration, or publish an official APK.


## 43. WO-03 — first CI failure diagnosis and compile correction (2027-01-02, Asia/Bangkok)

- CI run #68 (`53221420617`) for source commit `b67a36805c8826dc1e0b627a11192e51ded1181e` completed with **failure** during `:app:compileDebugKotlin`; no unit tests, manifest scans, emulator install or runtime checks ran.
- Exact compiler diagnostic: `BrowserScreen.kt:65:38 Null cannot be a value of a non-null type WebViewClient`.
- Root cause: the disposal callback attempted to assign null to `WebView.webViewClient`, whose Kotlin-visible setter requires a non-null `WebViewClient`. The view is stopped and destroyed on disposal, so explicitly clearing that client was unnecessary.
- Corrected `BrowserScreen.kt` by removing only the invalid `webViewClient = null` assignment; retained stopLoading, clearing WebChromeClient and destroy.
- Fix commit: `2eb09b1d617019331bbb8100af8be75b044bd5d5` on `main`.
- CI run #68 verified Gradle Wrapper checksum and setup but failed at Kotlin compilation. No tests or runtime checks are claimed as passed.
- Next action: inspect the full compiler output for the exact fix, then run a fresh CI against fix commit `2eb09b1d617019331bbb8100af8be75b044bd5d5`. If it fails again, collect all compiler diagnostics and perform a complete preflight pass before the next run.
- WO-03 remains In progress. No official APK/release was created or published.


## 44. WO-03 — preflight hardening after instrumentation failure (2027-01-02, Asia/Bangkok)

**Starting evidence**
- Rechecked main at fd3deeee382a0bd4bef627e3347ffa1acf3fb311.
- CI run 53221850374 (run #69) passed Kotlin production/test compilation, app/core unit checks, merged-manifest and runtime dependency exclusion scans, clean API 36 install/launch and APK metadata assertions. connectedDebugAndroidTest failed, but the workflow did not preserve test XML/HTML or emulator logcat; the exact failing assertion is therefore not established.
- Re-read BrowserScreen, BrowserWebViewEngine, URL resolver/tests, navigation graph/test and R4 security/data-model requirements before editing. No failing test was guessed or weakened.

**Preflight findings and corrections**
- The CI emulator script previously exited immediately on a failing Gradle instrumentation command, before collecting emulator diagnostics. It now captures the test exit code, records logcat/activity/window state while the emulator is still running, prints parsed XML failure details when available, then returns the original non-zero test status.
- Added an if: always() artifact upload step for CI diagnostics, connected Android test XML/HTML reports and unit-test result files. This preserves evidence even when instrumentation fails.
- Browser Home previously only stopped the current load and hid the page behind the Home surface; it did not navigate the WebView away from the prior document or clear its in-memory back stack. Added an explicit safe internal about:blank Home transition and reset the visible navigation/progress state.
- WebView disposal now stops loading, clears the WebChromeClient, replaces the WebViewClient with a no-op client, removes child views and destroys the instance. This prevents late WebView callbacks from continuing into a disposed BrowserScreen.
- Browser callbacks are ignored after the BrowserScreen leaves composition. Internal about:blank callbacks are not exposed as user navigations.
- Added URL resolver tests for unsupported explicit schemes, credential-bearing URLs, invalid ports and overlength URLs. Existing Google-default search and ordinary HTTP/HTTPS behavior remain unchanged.
- No test assertion was removed or relaxed; no new dependency, permission, application identity, signing, release or architecture change was made.

**Static preflight checks**
- Confirmed the emulator script retains the original Gradle exit code and still fails the job when instrumentation fails.
- Confirmed artifact upload uses if: always() and does not mask the test result.
- Confirmed Logcat and dumpsys capture occur inside the emulator action before emulator teardown.
- Confirmed WebView continues to reject non-HTTP(S), user-info and invalid ports; file/content access remains disabled, third-party cookies remain disabled, popups remain blocked and no JavaScript bridge or cookie export is introduced.
- Confirmed Google remains the default search provider.
- Confirmed WO-03 remains In Progress; tabs, persistence, history/bookmarks, SAF file chooser, renderer recovery, media detection and full end-to-end acceptance remain unimplemented.

**Changed files**
- .github/workflows/android-ci.yml
- app/src/main/kotlin/com/rain/browser/feature/browser/ui/BrowserScreen.kt
- app/src/main/kotlin/com/rain/browser/feature/browser/engine/BrowserWebViewEngine.kt
- app/src/test/kotlin/com/rain/browser/feature/browser/domain/BrowserInputResolverTest.kt
- docs/WORK_ORDERS.md
- docs/WORK_LOG.md

**Validation status**
- These are source-level/preflight corrections only. They have not yet been compiled or run on the emulator at the time of this entry.
- The next CI run must provide the exact instrumentation failure details if a test still fails. Do not mark WO-03 Complete based on compilation or a partial runtime gate.
- No official APK/release was created or published.


## 45. WO-03 — CI #70 emulator install failure and diagnostic correction (2027-01-02, Asia/Bangkok)

**Starting evidence**
- Source/workflow commit under test: `8cea13a3005b37018ae8af180b174e6002ccf6b5`.
- GitHub Actions run #70: `53226007909`; job `debug-build` ID `164827669969`; result: **failure**.
- Completed steps: Gradle Wrapper verification, debug build, app unit tests, core checks, merged-manifest monetization scan and runtime dependency exclusion scan all passed.
- Failure occurred in step `Verify clean install and first launch on Android API 36`, before the APK could be installed or the app launched.
- Emulator reported boot complete after approximately 711 seconds. The exact install error was: `adb: failed to install app/build/outputs/apk/debug/app-debug.apk: cmd: Failure calling service package: Broken pipe (32)`.
- The job uploaded artifact `android-instrumentation-diagnostics` (artifact ID `18437361049`), but because the failure occurred before the instrumentation diagnostic capture block, the artifact contained only unit-test XML/binary results; it did not contain emulator logcat or package-manager state.
- Unit-test XML confirms all 8 `BrowserInputResolverTest` tests and all 3 `AppNavigationCatalogTest` tests passed with zero failures.

**Diagnosis**
- This run does not establish a Browser source-code defect. It failed in Android's package installation service before app launch and before instrumentation.
- The specific underlying cause of the package-manager pipe failure remains **unknown / not yet verified**, because the previous workflow captured emulator diagnostics only after installation and launch.
- No speculative Browser code changes were made in response to this failure.

**Workflow correction**
- Commit `79b406f118959f8f9dfd42c944c2e9210c8c6563` updates `.github/workflows/android-ci.yml`.
- The emulator script now creates the diagnostics directory before installation. If `adb install` fails, it preserves ADB device state, full-buffer logcat, package-manager dumpsys, activity services, Android service registry and system properties before returning failure.
- The original failing exit status is preserved; diagnostics do not convert a failed installation into a passing job.
- This change is diagnostic-only. It does not retry installation or hide the failure, and it does not change Browser implementation, dependencies, permissions, application identity or release configuration.

**Current status**
- WO-03 remains **In progress**.
- CI #70 is failed at emulator APK installation; app launch and instrumentation were not reached. No emulator runtime pass is claimed.
- No official APK/release was created or published.

**Next actions**
1. Inspect the next CI artifact's install-failure logcat and package-manager state before deciding on a remediation.
2. If evidence shows a transient emulator/ADB issue, apply a bounded and observable recovery; if it shows a package-manager crash or system resource issue, fix the actual cause rather than retrying blindly.
3. Re-run the full CI and require clean install, first launch, instrumentation and APK metadata gates to pass.
4. Continue WO-03 implementation and acceptance only after the CI environment is stable; remaining functional work includes tabs, persistence, history/bookmarks, SAF file chooser, renderer recovery and browser media detection.

**Handoff**
- Read this entry together with Section 44.
- Preserve the distinction between source/unit-test success and emulator runtime failure.
- Continue on `main`; do not create branches, weaken tests, or publish an official APK.


## 46. WO-03 — CI #71 root cause: emulator runner executes script lines in separate shells (2027-01-02, Asia/Bangkok)

**Result and comparison**
- CI run #71: `53228600191`, source commit `79b406f118959f8f9dfd42c944c2e9210c8c6563`, failed in the Android API 36 emulator step.
- This is **not the same underlying failure as CI #70**. CI #70 reached `adb install` and failed with Android Package Manager `Broken pipe (32)`. CI #71 did not execute `adb install` at all.
- Exact CI #71 error: `/usr/bin/sh: 1: Syntax error: end of file unexpected (expecting "fi")`.
- The emulator itself booted successfully (reported boot completed after approximately 648 seconds). Build, unit/core checks, manifest scan and runtime dependency scan passed.
- The diagnostic artifact exists, but contains no emulator dump files because the shell syntax error occurred before the install/diagnostic branch.

**Root cause**
- `reactivecircus/android-emulator-runner@v2` executes each newline-delimited script command in its own `/usr/bin/sh -c` invocation.
- The previous workflow correction introduced multi-line POSIX `if ... then ... fi` blocks. The opening `if` and closing `fi` were sent to separate shell processes, producing the exact syntax error.
- This is the same **workflow command-boundary pitfall** previously encountered and fixed in CI run `53129723726`; it was inadvertently reintroduced while adding install diagnostics. It is a workflow scripting regression, not an Android package-manager or Browser source failure.

**Correction**
- Workflow commit: `b22ecf42d06d723088ab7b1279d2885e4e3d451a`.
- Both emulator package-state and APK-install conditionals are now single physical shell lines, keeping each `if/then/else/fi` construct in one shell invocation.
- Install failure diagnostic commands remain guarded individually with `|| true`; the branch still exits non-zero after attempting capture, so diagnostics cannot hide installation failure.
- No Browser source, dependencies, app identity, permissions or release settings changed.

**Current status and next steps**
- WO-03 remains In progress.
- CI #71 provides no evidence about whether the original Package Manager Broken pipe from #70 is fixed or reproducible; the install step was never reached.
- Run a fresh CI on the corrected workflow. If installation fails again, inspect the newly captured logcat/package-manager artifact before any further changes.
- Do not weaken acceptance checks or mark emulator/runtime acceptance complete.
- No official APK/release was created or published.


## 47. WO-03 — full Browser foundation rework and preflight review (2027-01-02, Asia/Bangkok)

**Owner direction and starting point**
- Owner requested a complete rework of WO-03, with careful verification of consistency and correctness before starting another CI run.
- Work remained on `main`; starting repository HEAD was `43da23543e9d6c7b63c504c5cc49f67e06de7ea2`.
- Source rework commit: `5147331c572058faa4090f2a868f951b472361fb`.
- Documentation update commit: `b2f26b460f7af9976b865891a2326270857c19ab`.
- No branch was created. No release/signing configuration was changed.

**Prior CI evidence**
- CI #72: run `53230757437`, workflow commit `b22ecf42d06d723088ab7b1279d2885e4e3d451a`.
- Wrapper verification, debug build, app/core unit tests, manifest and runtime monetization scans passed.
- Android API 36 emulator booted; clean APK installation succeeded; MainActivity launched and the app process was detected; APK identity/version/SDK metadata assertions passed.
- The run failed before `:app:connectedDebugAndroidTest` started. The exact shell error was `Syntax error: end of file unexpected (expecting "fi")`, caused by the emulator action splitting a multi-line shell conditional into separate shell invocations. Therefore CI #72 is not instrumentation evidence and does not verify the new WO-03 source rework.

**WO-03 source rework**
- Replaced the earlier single-WebView screen/engine path with a Browser-owned `BrowserWebViewController` adapter and a Room-backed `RoomBrowserGateway`. Removed the superseded `BrowserWebViewEngine.kt` implementation to avoid two competing WebView paths.
- Added/extended pure Core browser contracts for tab creation, Home, bookmark update and individual history removal. Core contracts remain Android-free and do not expose WebView instances, cookies, request headers or provider implementation classes.
- Added Room schema/DAO coverage for browser tabs, navigation snapshots, history and bookmarks. Tab selection updates recency; closing the active tab selects the most recently used remaining tab; restore resets WebView-only Back/Forward flags because WebView internal history is not serialized.
- Added URL persistence sanitization for tab snapshots, history and bookmarks. Known token/signature query names and secret-bearing fragments are removed before Room writes. The active WebView and in-memory media candidates may retain the live URL while the page is active; no raw signed URL is intentionally logged or persisted.
- Added browser history removal/clear and bookmark create/read/update/remove flows. Added tests for tab selection/close/restore, history removal/clear, bookmark update/removal and signed-URL redaction before Room persistence.
- Added a persistent DataStore search-provider setting. Google is the default; DuckDuckGo is selectable from the Settings destination. The Browser home/address UI does not display Google branding.
- Added external `ACTION_VIEW` validation and Browser navigation routing. Only valid HTTP/HTTPS URLs are accepted; unsupported schemes return a typed error.
- Hardened the System WebView configuration: JavaScript/DOM storage for ordinary browsing; file/content access disabled; mixed content blocked; third-party cookies disabled; popup windows blocked; Safe Browsing enabled where supported; SSL errors cancelled; no privileged JavaScript bridge; non-HTTP(S) navigation rejected.
- Added renderer-process recovery in the controller: one fresh-WebView restoration attempt is made from the in-memory last-known URL; successful page completion resets the retry allowance. A fresh-WebView restore path is covered by instrumentation. The test suite does not forcibly kill the Android WebView renderer process, so a real OS renderer-death event still requires emulator/runtime observation.
- Implemented a user-initiated SAF file picker for `MODE_OPEN` and `MODE_OPEN_MULTIPLE`. Returned URIs must be `content://` and readable at callback time; cancellation, unavailable/revoked URIs and missing picker activities return a null selection safely. `MODE_SAVE` is deliberately rejected rather than incorrectly treating a save request as an upload picker. No persistable URI grant or broad storage permission is requested.
- Refined media detection to retain audio/video/HLS/DASH candidates only, reject ordinary document downloads such as PDF, clear stale candidates on navigation/Home/screen disposal and keep candidate URLs in memory. Browser resource contracts contain URL/MIME/type/time only; Cookie, Authorization, Token and Referer headers are not exported. Actual file-transfer orchestration remains WO-06.
- Added unit/instrumentation coverage for URL resolution, hostile external intents, URL redaction, media classification, Room persistence/recreation, tab/history/bookmark lifecycle, SAF intent/URI validation, search-provider persistence, WebView security settings and local-server navigation/redirect/back/forward/reload/fresh-view restore.

**CI command-boundary correction**
- Added `ci/run_android_emulator.sh` and retained `ci/run_android_instrumentation.sh`. The emulator action now invokes the emulator helper as one physical command; all multi-line Bash control flow executes inside that Bash process, not as separate emulator-runner shell lines.
- The emulator helper captures ADB devices, logcat, package-manager, activity, window, service and system-property diagnostics on any failure. It then verifies clean install, first launch, process liveness and APK metadata before invoking instrumentation.
- The instrumentation helper preserves the original Gradle exit code, captures emulator diagnostics before teardown and prints parsed XML failure details. Workflow preflight runs `bash -n` on both helper scripts; artifact upload remains unconditional.
- Added `ci/**` to both push and pull-request path filters so helper changes trigger CI.
- No blind retries or weakened assertions were introduced.

**Architecture/dependency alignment checked**
- Verified the Browser implementation remains inside `:app`, while shared models and contracts remain in `:core`; DI provides shared singleton instances of the WebView controller, media detector, search settings repository and Room gateway.
- Verified the Room 3.0.3/KSP direction and Android SQLite driver setup against official AndroidX documentation. Added `androidx.sqlite:sqlite-framework:2.7.1` to the version catalog and dependency register. Full transitive license/provenance/SBOM clearance remains WO-09.
- Updated the Core contract, data model, security model, architecture status, dependency register, development plan and work-order tracking to reflect the implementation.

**Verification status — do not overstate**
- Static source/contract/DI/manifest/workflow review completed before requesting another CI run.
- The source rework commit `5147331c572058faa4090f2a868f951b472361fb` has **not yet been compiled or tested by CI** at the time of this entry. No PASS is claimed for its unit tests, Room code generation, instrumentation or runtime behavior.
- WO-03 remains **In progress** until a fresh CI run on this exact source tree passes build, unit tests, dependency/manifest scans, clean API 36 install/launch, all connected instrumentation tests and APK metadata checks. Review XML/logcat artifacts on any failure before changing code.
- Remaining explicit boundaries: actual renderer-process death is not force-simulated; full user-facing download transfer belongs to WO-06; file picker save mode is intentionally unsupported; full dependency license/provenance audit remains WO-09.
- No official APK or release was created or published.

**Handoff**
- Read this entry with `docs/WORK_ORDERS.md`, `docs/architecture/CORE_CONTRACTS.md`, `DATA_MODEL.md` and `SECURITY_THREAT_MODEL.md`.
- Next action: push the reviewed source+documentation commit to `main`, then run CI once against the complete WO-03 rework. Do not claim WO-03 complete from static review or partial CI.


## 48. WO-03 — CI #73 dependency resolution failure and preflight correction (2027-01-02, Asia/Bangkok)

**CI result**
- Run #73: `53237681466`, URL: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53237681466.
- Source/documentation head under test: `5217aed9b38df9914bbfb7536ea888be2e38a141`.
- Gradle Wrapper checksum/verification passed. Build failed during `:app:debugRuntimeClasspath` resolution before Kotlin compilation or unit tests.
- Exact diagnostic: `Could not find androidx.compose.ui:foundation:.`
- No unit tests, manifest/runtime monetization scans, helper-script validation, emulator install/launch or instrumentation ran. The diagnostics artifact had no build/test report files because dependency resolution failed before compilation.

**Root cause and correction**
- The newly introduced Compose Foundation alias used the wrong Maven group. `androidx.compose.foundation:foundation` is the correct artifact coordinate; `androidx.compose.ui:foundation` does not exist.
- Corrected the version-catalog coordinate while retaining Compose BOM version management. No Compose version was hardcoded or changed.
- Added KSP `room.schemaLocation` configuration at `app/schemas` because the Room database exports its schema. Added that schema directory to the unconditional CI artifact upload so the generated schema can be inspected and committed as appropriate after the first successful KSP build.
- Source/build/workflow correction commit: `232a23a3969049554bafcfc123ccf22cf1dd731c`.
- CI #73 follow-up documentation commit: `1fd2c4d6051fe1fb0feffc2d66ab95fc710d4285`.

**Current status**
- This is a dependency-coordinate failure, not a Kotlin source compile failure and not an emulator/runtime failure.
- WO-03 remains **In progress**. The corrected source has not yet completed build, unit tests, Room KSP schema generation, helper-script validation, emulator install/launch or instrumentation.
- Next action: run a fresh CI on the corrected commit. If dependency resolution passes, inspect KSP schema output and all compiler/test diagnostics before making any further change.
- No tests were weakened; no blind retry, app identity, signing or release changes were made. No official APK/release was created or published.


## 49. WO-03 — CI #74 instrumentation compile defect and pre-emulator compile gate (2027-01-02, Asia/Bangkok)

**Starting state and exact evidence**
- Repository: `phukthaisongp1-collab/Rain-`, branch `main`.
- Starting HEAD: `602c1db5c04ec887d2c69fc269e05afb2568e6e2`.
- CI #74: run `53237995471`, job `164866414236`, source head `602c1db5c04ec887d2c69fc269e05afb2568e6e2`; result: **failure**.
- Gradle wrapper verification, debug build, app unit tests, Core checks, merged-manifest monetization scan, runtime dependency exclusion scan and CI helper syntax validation passed.
- The emulator initially emitted repeated `adb: device offline` while boot readiness was being polled. It later became usable: APK installation succeeded, MainActivity start was attempted, the RAIN process was detected and APK metadata assertions passed. `am start -W` reported a timeout, so this is process-detection evidence only, not a clean Activity launch-time acceptance pass.
- The definitive job failure was the Android instrumentation Kotlin compile task, not the earlier transient offline messages. Exact compiler output: `BrowserWebViewSecurityTest.kt:36:34 Function invocation 'supportMultipleWindows()' expected.` Gradle failed `:app:compileDebugAndroidTestKotlin`; `:app:connectedDebugAndroidTest` did not execute. No instrumentation test result is claimed.

**Root cause**
- `WebSettings.supportMultipleWindows()` is a Java getter method exposed as a Kotlin function call in this API surface. The test incorrectly used property syntax `settings.supportMultipleWindows`, which did not compile.
- This was a test-source compile defect. The CI #74 logs do not establish a failure in the Browser WebView security implementation itself.
- The repeated `adb: device offline` lines were transient during emulator startup; later ADB operations succeeded. They are not the terminal failure cause for CI #74.

**Changes committed to main**
- Commit: `4942433936fb3f3d175d61035c0177fb794dbc3c` — `Fix WebView security test and precompile instrumentation [skip ci]`.
- `app/src/androidTest/kotlin/com/rain/browser/feature/browser/BrowserWebViewSecurityTest.kt`: changed the assertion to invoke `settings.supportMultipleWindows()`.
- `.github/workflows/android-ci.yml`: added `Compile Android instrumentation tests before emulator startup`, invoking `./gradlew --no-daemon --stacktrace :app:compileDebugAndroidTestKotlin` before manifest scans and emulator boot. This catches Android-test source compilation errors before paying the long emulator startup cost; the later connected test task remains required and is not skipped.
- The commit used GitHub's `[skip ci]` marker intentionally so documentation and the complete preflight could be updated before starting the next emulator run. No test was weakened or removed.

**Static consistency review performed**
- Cross-checked the WO-03 work-order acceptance against the current Core BrowserGateway contract, Room schema/DAO, RoomBrowserGateway, DataStore search settings, Google-default/DuckDuckGo provider resolver, external ACTION_VIEW parser and manifest filters, WebView controller/security settings, SAF picker/URI validation, media detector, Compose Browser UI and the API 36 instrumentation sources.
- Confirmed the implementation and tests are app-owned; Core contracts remain Android-free and do not carry WebView objects, cookies, authorization headers or request-session data.
- Confirmed tab/history/bookmark persistence and CRUD paths, URL redaction before persistence, persisted search-provider selection, HTTP/HTTPS navigation policy, rejection of unsupported schemes, SAF open/open-multiple behavior and safe handling of cancellation/unreadable content URIs are represented in code/tests.
- Confirmed the implementation does not add a download engine; the Browser download callback currently reports that transfer management is not yet available and actual transfer orchestration remains WO-06.
- Confirmed `MODE_SAVE` is intentionally rejected because a safe document-creation flow is not implemented; it is not falsely treated as an upload picker.
- Confirmed renderer recovery makes one fresh-WebView restoration attempt, but the current instrumentation exercises explicit fresh-WebView restoration rather than forcibly terminating the OS WebView renderer. Actual renderer-death behavior remains an explicit runtime verification gap.
- Confirmed the CI helper scripts are Bash syntax-checked and diagnostics are captured before emulator teardown. The new pre-emulator Kotlin compile gate addresses the exact defect found in #74 without changing emulator retry semantics or masking failures.

**Current acceptance status**
- Source correction and CI preflight improvement are committed on `main`.
- The commit has not yet been run through CI. No unit/instrumentation/runtime pass is claimed for commit `4942433936fb3f3d175d61035c0177fb794dbc3c`.
- WO-03 remains **In progress**. A fresh CI run must pass the early Android instrumentation compile gate, connected instrumentation suite, API 36 install/launch/process checks and APK metadata assertions. Inspect all test XML/logcat artifacts if any stage fails.
- Remaining explicit boundaries: renderer process death is not forcibly simulated; actual download transfer is WO-06; file chooser MODE_SAVE is unsupported by design; dependency license/provenance/SBOM clearance remains WO-09.
- No official APK/release was created or published.

**Handoff**
- Continue on `main`; do not create a branch or rerun until this documentation commit is present.
- Trigger a fresh full CI only after the updated Work Orders and Work Log are committed. Do not close WO-03 based on compilation alone.


## 50. WO-03 — bounded ADB readiness gate before emulator acceptance (2027-01-02, Asia/Bangkok)

**Starting state**
- Starting HEAD: `c84831e7512b082dc31bdc185392efde0f34be67`, after the #74 instrumentation compile correction and its Work Orders/Work Log update.
- CI #74 showed repeated `adb: device offline` during emulator boot polling, followed by successful ADB install/process/metadata commands. The terminal #74 failure remained the Android instrumentation Kotlin compile error already fixed in Section 49.

**Change**
- Commit `4257f10b96e94fa8bd63146002e9fdfffc246e75` updates `ci/run_android_emulator.sh`.
- Added a bounded readiness gate before package-state checks: require ADB state `device` and `sys.boot_completed=1`; if ADB reports offline/unavailable, issue `adb reconnect device` and retry at 3-second intervals for at most 180 seconds.
- On readiness timeout, save `adb devices -l` output in the diagnostics directory and return non-zero. The existing EXIT trap captures the broader emulator diagnostics. The gate does not ignore an offline device, skip install/launch checks or turn a failed emulator into a pass.
- This is a defensive readiness check for transient ADB state; it does not claim that it fixes the GitHub-hosted emulator infrastructure or replace the required runtime evidence.

**CI triggered**
- Fresh CI #75: run `53241881511`, URL https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53241881511.
- Source head: `4257f10b96e94fa8bd63146002e9fdfffc246e75`.
- At documentation time the run was queued; no build, unit, emulator or instrumentation result is claimed yet.
- This run includes the Section 49 fix: `:app:compileDebugAndroidTestKotlin` is now run before emulator startup.

**Current status**
- WO-03 remains **In progress**. The complete Browser implementation is still awaiting successful connected instrumentation and runtime acceptance. The early compile gate and bounded ADB readiness gate are safeguards, not substitutes for those tests.
- No official APK/release was created or published.


## 51. WO-03 — readiness helper preflight correction (2027-01-02, Asia/Bangkok)

**Preflight finding**
- During final static review of the newly added ADB readiness gate, inspection of the committed shell source found that the CR-trimming argument had been written as `tr -d '\\\\r'` rather than the intended `tr -d '\\r'`. This would remove a literal backslash/letter sequence rather than the carriage-return byte and could prevent `sys.boot_completed` from matching `1`.
- This defect was caught by source inspection before the #75 run had reached emulator acceptance. CI #75 was already queued/in progress against the earlier helper commit, so its emulator-helper result must not be treated as evidence for the corrected version.

**Correction**
- Commit `73180bcaef1876dcabf4ad2df07210fa9c3b994f` corrects the helper to use the exact shell expression `tr -d '\\r'`.
- Re-fetched the committed file from `main` and verified the line is exactly `boot_completed="$(adb shell getprop sys.boot_completed 2>/dev/null | tr -d '\\r' || true)"`.
- No application source, tests, dependency, manifest or release configuration changed in this correction.

**CI state**
- CI #75: run `53241881511`, head `4257f10b96e94fa8bd63146002e9fdfffc246e75`; this run predates the corrected helper and is not acceptance evidence for that helper.
- CI #76: run `53242093387`, head `73180bcaef1876dcabf4ad2df07210fa9c3b994f`; pending at documentation time. It includes the WebView test compile correction, pre-emulator instrumentation compile gate and corrected ADB readiness helper.
- No pass is claimed for CI #75 or #76 at this time.

**Current status**
- WO-03 remains **In progress**. Continue to inspect the actual job steps, logs and artifacts for CI #76; require the compile gate and connected instrumentation to pass before considering runtime acceptance.
- No official APK/release was created or published.


## 52. WO-03 — CI #76 Android system_server watchdog failure and stable-service readiness gate (2027-01-02, Asia/Bangkok)

**CI #76 result and passing gates**
- Run: `53242093387`, URL: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53242093387.
- Tested source head: `73180bcaef1876dcabf4ad2df07210fa9c3b994f`.
- Passed: Gradle Wrapper verification, debug build, app unit tests, Core checks, Android instrumentation Kotlin compilation, merged-manifest monetization scan, runtime dependency exclusion scan and Bash helper syntax validation.
- Emulator boot reported `sys.boot_completed=1` after approximately 627 seconds. The previous readiness gate accepted this property and proceeded to package checks/install.
- APK installation failed with exact error: `adb: failed to install app/build/outputs/apk/debug/app-debug.apk: cmd: Failure calling service package: Broken pipe (32)`.
- Artifact `android-instrumentation-diagnostics`: ID `18443507178`, SHA-256 `871e1517cb4b8fc902c9baeaea03c3b7eae6f9c98b4e0e2f07fa38b7e5218011`. The artifact was downloaded and its emulator logcat inspected; the diagnostic files confirm the device was still listed as online even though Android system services had failed.

**Root cause established from logcat**
- Android `system_server` PID 637 was killed by the Android Watchdog. Exact log: `*** WATCHDOG KILLING SYSTEM PROCESS: Blocked in handler on main thread (main) for 74s`.
- The Watchdog's main-thread stack was blocked in `android.app.LoadedApk.getClassLoader` while handling service creation via `ActivityThread.handleCreateService`.
- Logcat then records `*** GOODBYE!`, zygote reporting that `system_server` terminated, `DeadSystemException` in other system processes and `Failure calling service package: Broken pipe (32)` from the install command. The Settings service also became unavailable.
- This is an Android API 36 emulator/system_server startup failure. It is not a RAIN app crash: the APK was not installed, and no RAIN process or connected instrumentation ran. The earlier `sys.boot_completed=1` property alone was insufficient to prove Package Manager/Activity Manager/Settings were healthy.

**Readiness-gate correction**
- Commit `21f769d936b20d74349971f7d5f6866f53a80f01` adds Package Manager, Activity Manager, package-list and Settings probes, requires three consecutive healthy checks and extends the bounded post-boot readiness window to 600 seconds.
- Commit `90a32540fe5a917876e9f5087620b5536261012a` tightens those probes: service checks must end in the exact `: found` result, package listing must return a `package:` row, and Settings must return a numeric screen-off timeout. Each ADB probe has a command timeout; the readiness window remains bounded and reports the last unhealthy service state. The helper does not attempt APK installation until the system services pass all three consecutive checks.
- The gate does not retry a failed APK install or convert a broken Package Manager into success. If the emulator never stabilizes, it fails before installation and captures diagnostics.
- Local preflight: `bash -n` passed for the readiness function, and a mocked ADB run passed the three-consecutive-probe success path. This is helper-level validation only, not Android emulator acceptance.

**CI #77**
- Run: `53244181573`, URL: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53244181573.
- Source head: `90a32540fe5a917876e9f5087620b5536261012a`.
- Status at documentation time: in progress. No result is claimed yet.

**Current status and handoff**
- WO-03 remains **In progress**. CI #76 proves the instrumentation sources now compile, but connected tests have not executed because the emulator system server died before installation.
- Inspect CI #77's actual step results, logs and artifact. Require stable Android system services, clean install, app launch/process checks, APK metadata and all connected instrumentation tests before closing WO-03.
- Renderer process death is not forcibly simulated; actual download transfer remains WO-06; file chooser `MODE_SAVE` is intentionally unsupported; dependency license/provenance/SBOM clearance remains WO-09.
- No official APK/release was created or published.


## 53. WO-03 — CI #77 confirms emulator TCG/system_server instability; reduce image load and extend stability window (2027-01-02, Asia/Bangkok)

**CI #77 result**
- Run: `53244181573`, URL: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53244181573.
- Tested source head: `90a32540fe5a917876e9f5087620b5536261012a`.
- Passed: Gradle Wrapper verification, debug build, unit tests, Core checks, Android instrumentation Kotlin compilation, manifest monetization scan, runtime dependency scan and CI helper syntax validation.
- The emulator passed the then-current three consecutive Package Manager/Activity Manager/Settings probes. APK installation subsequently failed with `Failure calling service package: Broken pipe (32)`.
- Artifact ID `18445185131`, SHA-256 `0eb5fe673aa8f18b9eeb3aa204c11be3e23a25d9edfc212a2a3b659102299929`, was downloaded and inspected.

**Root cause evidence**
- Android `system_server` PID 626 was killed by Watchdog: `Blocked in handler on main thread (main) for 63s`; logcat records `*** GOODBYE!` followed by `DeadSystemException` in dependent processes.
- The same log contains an ANR for `system_server`: `Input dispatching timed out (PointerEventDispatcher0 is not responding)`, plus several system application startup ANRs/timeouts. The CPU sample reported 100% total CPU with a high kernel share while system services were starting.
- The system service probes passed shortly before the watchdog termination. Three checks over a short interval were therefore insufficient to establish sustained stability. The failure is in the Android emulator/system-server startup path; the RAIN APK was not installed and no RAIN process or connected instrumentation ran.
- Historical CI #53127913268 confirms the hosted Linux VM has no hardware acceleration: the emulator runner reported `You're running a Linux VM where hardware acceleration is not available`. The workflow must use `ANDROID_I_WANT_MY_TCG=yes` to permit TCG software CPU emulation. The API 36 Google APIs image and Pixel 6 profile create a comparatively heavy startup workload under that software-emulated environment.

**Corrective changes on main**
- Commit `ed10fb9a306d13bc239b350082c6cde3c2d2cf1f` updates `.github/workflows/android-ci.yml` to use the API 36 AOSP `default` system image and `pixel_2` device profile. The Browser acceptance suite does not depend on Google Play Services; removing the unnecessary Google APIs image reduces background service startup load under TCG.
- The same commit updates `ci/run_android_emulator.sh` to require 19 consecutive successful probes at five-second intervals (a 90-second stability window), after `sys.boot_completed=1`. Each round verifies Package Manager is exactly `: found`, Activity Manager is exactly `: found`, package listing returns a package row and Settings returns a numeric value. Each command is bounded by a timeout; the whole readiness phase is bounded at 600 seconds and fails with diagnostics rather than proceeding to install.
- The 90-second window exceeds the 63–74 second Watchdog intervals observed in #76/#77. It is designed to catch a system_server that is initially responsive but then becomes blocked during service startup.
- The gate does not retry a failed install, suppress service failures or count a broken Package Manager as a pass.

**CI #78**
- Run: `53245812017`, URL: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53245812017.
- Source head: `ed10fb9a306d13bc239b350082c6cde3c2d2cf1f`.
- Status at documentation time: queued. No build, emulator or instrumentation result is claimed yet.

**Current status**
- WO-03 remains **In progress**. Build/unit/instrumentation-source compilation are now passing, but no connected Android instrumentation has completed because the API 36 emulator system_server repeatedly died before installation.
- Inspect #78 logs and artifacts. Do not close WO-03 until the AOSP emulator passes the sustained readiness gate, clean install/launch/process and APK metadata checks, and the connected instrumentation suite.
- Renderer process death is not force-simulated; actual download transfer remains WO-06; file chooser `MODE_SAVE` remains intentionally unsupported; dependency license/provenance/SBOM clearance remains WO-09.
- No official APK/release was created or published.


## 54. WO-03 — readiness gate diagnostic wording correction (2027-01-02, Asia/Bangkok)

- Corrected the success log message in `ci/run_android_emulator.sh` to state the implemented threshold accurately: 19 consecutive successful service probes over at least 90 seconds. The threshold and readiness behavior are unchanged from commit `ed10fb9a306d13bc239b350082c6cde3c2d2cf1f`.
- This documentation/source wording-only correction was committed with `[skip ci]` so it does not cancel the in-progress CI #78 run. CI #78 tests the same readiness behavior; no test result is implied by this message correction.



## 55. WO-03 — CI connected-test failures isolated; instrumentation fixtures corrected (2027-01-02, Asia/Bangkok)

**Evidence reviewed**
- CI run `53245812017` completed with failure after the API 36 AOSP emulator passed the 90-second Package Manager/Activity Manager/Settings readiness gate, clean APK install, MainActivity launch, process detection and APK metadata assertions.
- The connected-test XML report contains 9 test cases and 4 failures:
  - `BrowserDatabasePersistenceTest.initializationError`: JUnit rejected the test method because its inferred Kotlin return type was not `void` (`Context.deleteDatabase` returns Boolean).
  - `BrowserGatewayLifecycleTest.initializationError`: same JUnit invalid-test-method rule; the final cleanup expression returned Boolean.
  - `BrowserWebViewNavigationTest`: controller correctly rejected `setUiListener` from the instrumentation worker thread; it requires the Android main thread.
  - `BrowserWebViewSecurityTest`: the test process terminated with native `SIGTRAP` inside the emulator's `libwebviewchromium.so`; the report has no Java assertion message. The crash's underlying Chromium cause is not established and is not represented as a proven app defect.
- CI logcat confirms the WebView provider loaded and the native trap occurred during this security test. This is separate from the earlier emulator `system_server` Watchdog/device-offline failures.

**Corrections**
- Both coroutine-backed Android tests now explicitly declare `: Unit`, satisfying JUnit 4's void test-method requirement while retaining existing assertions and cleanup.
- WebView instrumentation now registers the UI listener on the main thread and creates/attaches WebViews with the real `MainActivity` context. The security test uses an Activity-backed lifecycle rather than the instrumentation target application context. Security assertions are unchanged.
- The navigation test continues to cover local HTTP redirect, back, forward, reload and fresh-WebView restoration. No renderer-death simulation is claimed.

**Validation state**
- Source/test corrections are committed on main as `c17aedc306b769bcd6fe5756a541779edf90bc86`. Push automatically triggered CI #80 (`53250143210`) against this exact commit; it is in progress at this documentation update. No connected instrumentation pass is claimed until its final XML/logcat evidence is reviewed.
- Next gate: run the full build and API 36 connected instrumentation suite, inspect XML/logcat again, and keep WO-03 In progress unless every acceptance criterion passes.
- Known WO-03 limitations remain explicit: browser download transfer is WO-06; `MODE_SAVE` is rejected until a safe save-document workflow exists; real OS renderer death is not force-simulated.
- No official APK/release was created or published.


## 56. WO-03 — CI #80 isolates the remaining WebView test failure and removes duplicate controller fixture (2027-01-02, Asia/Bangkok)

**CI #80 evidence**
- Run: `53250143210`, URL: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53250143210.
- Source tested: `c17aedc306b769bcd6fe5756a541779edf90bc86`.
- Passed: Gradle Wrapper verification, debug build, app unit tests, Core checks, Android instrumentation Kotlin compilation, merged-manifest monetization scan, runtime dependency exclusion scan, helper-script syntax validation, API 36 emulator readiness, clean APK install, MainActivity launch/process detection and APK metadata assertions.
- Connected instrumentation XML reports 8 tests, 1 failure and 0 errors. Seven tests passed: database recreation, four SAF file-chooser cases, BrowserGateway tab/history/bookmark lifecycle and persisted search-provider selection.
- The only failure was `BrowserWebViewNavigationTest.webViewSupportsRedirectBackForwardReloadAndFreshRendererRestore` (61.329 seconds). Its per-test logcat records the RAIN process (PID 3566) terminating with `SIGTRAP` in `/product/app/webview/webview.apk!libwebviewchromium.so`. The tombstone contains a single unsymbolicated native frame, so it does not establish the underlying Chromium or application cause.

**Source-level isolation finding**
- The failing test launched `MainActivity`, whose BrowserScreen owns the Hilt-injected singleton `BrowserWebViewController`, and then independently instantiated another `BrowserWebViewController` and created a second WebView in the same Activity. This test fixture exercised two independent WebView controllers in one host and did not represent the application's normal composition.
- The correction uses the controller injected into the launched MainActivity and creates its test tab through the real BrowserGateway. The navigation assertions remain: local redirect, back, forward, reload and explicit fresh-WebView restoration. No assertion is removed or weakened.
- This is a reasoned fixture-isolation correction. It is not yet a proven fix for the native trap; only the next connected run can establish that.

**Validation and handoff**
- The test-source correction and this evidence record are committed together on `main`.
- The next CI run must pass the connected suite and produce an XML report with zero failures. If the native trap remains, inspect the new per-test logcat/tombstone and continue root-cause analysis rather than retrying unchanged code.
- WO-03 remains **In progress**. No full acceptance or official release is claimed.


## 57. WO-03 — navigation test fixture completed against the real app composition (2027-01-02, Asia/Bangkok)

- Follow-up source commit: `6abd9127f37a8bd47bd20dcd74d2ca43ffd1b3fb`. The test now uses `MainActivity.browserWebViewController` (the app's Hilt singleton) and creates its tab through the real `BrowserGateway`; it no longer creates an independent controller/WebView in the same Activity.
- The navigation test now exercises the app composition path: create tab, register the listener on the main thread, navigate through BrowserGateway, then assert redirect/back/forward/reload and explicit fresh-WebView restoration. Cleanup removes the listener and destroys only the test tab, leaving the app-scoped controller lifecycle to BrowserScreen.
- CI #82 was automatically queued for source head `6abd9127f37a8bd47bd20dcd74d2ca43ffd1b3fb`: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53252776082. No compile, emulator or connected-test result is claimed until that run completes.
- WO-03 remains **In progress**. The fixture correction is not accepted until CI confirms it; if SIGTRAP persists, inspect the new test logcat and native tombstone. No official APK/release was created or published.


## 58. WO-03 — CI #82 confirms WebView native crash persists (2027-01-02, Asia/Bangkok)

**CI #82 evidence**
- Run: `53252776082`, URL: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53252776082.
- Tested source: `6abd9127f37a8bd47bd20dcd74d2ca43ffd1b3fb`.
- Passed: committed Gradle Wrapper verification, debug build, app unit tests, Core checks, Android instrumentation test compilation, merged-manifest monetization scan, runtime dependency exclusion scan and CI helper-script syntax validation.
- API 36 emulator readiness, clean install, app launch and process detection passed. The connected instrumentation stage then failed.
- Artifact: `android-instrumentation-diagnostics`, artifact ID `18448396310`, SHA-256 `67ccb643ca71b2470fdd9ec2845cb65b1b9e5ce025bf6f1902fe3b90483199c6`.
- Connected test XML: 8 tests, 1 failure, 0 errors. Seven passed: database persistence, four file-chooser/URI cases, tab lifecycle and search-provider persistence. The sole failure was `BrowserWebViewNavigationTest.webViewSupportsRedirectBackForwardReloadAndFreshRendererRestore` (91.483 seconds).
- Per-test logcat: RAIN process PID 3740 terminated with `SIGTRAP`, code 128 (`SI_KERNEL`); tombstone reports one unsymbolicated frame at `/product/app/webview/webview.apk!libwebviewchromium.so`, offset `0x7b3c000`, BuildId `3fed08901ee0e6620bf486e4e9e34fba0a577d62`. No Java FATAL EXCEPTION or actionable symbolized native stack is present.

**Assessment**
- The duplicate-controller fixture was removed in commit `6abd9127...`, but CI #82 demonstrates that this change alone did not resolve the crash.
- Source review identifies a remaining non-production recovery path in the test: it calls `controller.recover()` while the original WebView is still owned by Compose's `AndroidView`, then manually creates and attaches a replacement with `Activity.addContentView()`. This bypasses the production `rendererRevision` recomposition path and leaves Compose holding the destroyed view until disposal. This is a concrete test-lifecycle mismatch and a plausible trigger, not a proven native-crash cause.
- Do not attribute the crash conclusively to Chromium, the emulator, or application code from the one-frame tombstone. Do not disable or weaken the navigation/recovery assertions.

**Next action / status**
- Rework the recovery test to exercise the same UI-owned replacement lifecycle as production: request recovery, signal the BrowserScreen listener/state transition, wait for Compose to dispose the old AndroidView and create the replacement, and assert the restored page on that replacement. Avoid manual `addContentView()` and avoid overlapping WebView ownership.
- Before another CI run, inspect the full test/controller/BrowserScreen lifecycle and add deterministic test synchronization around renderer replacement; then run the focused connected test and full suite. If SIGTRAP remains, capture and compare the new tombstone and provider metadata; no root cause should be declared without stronger evidence.
- WO-03 remains **In progress**. CI #82 is failed; no full acceptance, official APK or release is claimed.


## 59. WO-03 — renderer recovery test now follows Compose ownership (2027-01-02, Asia/Bangkok)

- Source commit: `8a11b6f80425c305327ec810490e352ad89c3c26`.
- Reworked `BrowserWebViewNavigationTest` recovery phase. It no longer manually attaches a replacement WebView with `Activity.addContentView()` while Compose still owns the destroyed instance.
- The test now calls the controller recovery operation on the main thread, creates/selects a temporary tab so BrowserScreen disposes the old `AndroidView`, reselects the original tab so BrowserScreen's normal `AndroidView` factory creates the replacement, and verifies `window.location.pathname` on that Compose-owned WebView.
- Existing redirect, back, forward and reload assertions remain unchanged. Recovery is still asserted; no acceptance requirement was removed or weakened.
- The test uses tab switching to exercise Compose's actual view ownership/disposal/recreation path. It does not simulate an operating-system renderer process death; that remains a separately documented limitation.
- CI was automatically triggered by the source commit. No build or connected-test result is claimed until the run completes and its XML/logcat are reviewed.
- WO-03 remains **In progress**; the CI #82 native SIGTRAP is unresolved until a new connected run passes.


## 60. WO-03 — CI #83 failed during emulator system-service readiness (2027-01-02, Asia/Bangkok)

**CI evidence**
- Run: `53275944359`, URL: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53275944359.
- Tested source head: `8a11b6f80425c305327ec810490e352ad89c3c26`.
- Passed before emulator runtime: Gradle Wrapper verification, debug build, app unit tests, Core checks, instrumentation Kotlin compilation, merged-manifest monetization scan, runtime dependency exclusion scan and CI helper syntax validation.
- The emulator booted, but Android system services did not reach the sustained readiness gate. Artifact `18456254974` shows ADB still listed the emulator as online while Package Manager, Activity Manager and Window services were unavailable.
- Logcat records Android Watchdog killing `system_server` at 09:18:20 because its main thread was blocked for 60 seconds in `ActivityManagerService.serviceDoneExecuting()`, waiting to acquire the ActivityManagerService lock from `ActivityThread.handleStopService()`. This is an emulator/system_server failure before clean app installation or connected instrumentation; no RAIN test ran in this CI attempt.
- A secondary CI harness defect obscured the readiness failure: the diagnostic string ran `head -c 120 "$package_probe"` when the probe output was empty. Under `set -e`, this emitted `head: cannot open ''` and terminated the readiness loop before its configured 600-second deadline. The service failure itself is independently evidenced by the missing system services and Watchdog log.

**Correction**
- Updated `ci/run_android_emulator.sh` to format the captured probe using Bash substring expansion instead of invoking `head` on a possibly empty value. This keeps the diagnostic path safe and allows the readiness gate to continue to its defined deadline and report the last observed service state.
- This is a CI harness robustness fix only. It does not claim to fix the emulator's system_server Watchdog failure or the previously observed WebView SIGTRAP.
- The Compose-owned recovery test source from commit `8a11b6f...` has not been validated by connected instrumentation because the emulator failed before app install/test execution.

**Current status / next actions**
- WO-03 remains **In progress** and CI #83 is **failed**. No connected-test result exists for the Compose-owned recovery test in this run.
- Next CI must confirm the fixed readiness loop no longer exits on an empty diagnostic value. If system_server is killed again, inspect the complete Watchdog trace and emulator resource/runtime configuration; do not classify it as an app test failure.
- Once the emulator remains stable, verify clean install/launch and run the full connected suite; then inspect XML/logcat for the WebView recovery test. Do not weaken assertions or claim renderer-process-death coverage from the tab-switch recreation test.
- No official APK/release was created or published.

## 61. WO-03 — CI #84 WebView crash evidence and ownership-safe teardown correction (2027-01-02, Asia/Bangkok)

**CI #84 evidence**
- Run: `53285230624`, URL: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53285230624.
- Tested source head: `f5d557c15a7ef3ee37cfe9e37bd78dfa5784e117`.
- Passed: Gradle Wrapper verification, debug build, app unit tests, Core checks, Android instrumentation Kotlin compilation, merged-manifest monetization scan, runtime dependency exclusion scan, CI helper syntax validation, API 36 emulator readiness, clean APK install, MainActivity launch/process detection and APK metadata assertions.
- Connected instrumentation executed 8 tests: 7 passed and 1 failed. The only failure was `BrowserWebViewNavigationTest.webViewSupportsRedirectBackForwardReloadAndFreshRendererRestore`.
- Artifact ID: `18461067939`; SHA-256: `2a0b2ab57e23020a5f0a9bcf6f4c831db6560ee1077f8d7282991eaddb0f19d3`.
- Per-test logcat records RAIN PID 3577 terminating with `SIGTRAP`, code 128 (`SI_KERNEL`), at `/product/app/webview/webview.apk!libwebviewchromium.so`, BuildId `3fed08901ee0e6620bf486e4e9e34fba0a577d62`. The tombstone has one unsymbolicated frame. It does not prove a Chromium defect or identify a specific application call as the cause.
- The crash occurred in the WebView navigation/recovery instrumentation. Other connected tests passed; no full WO-03 acceptance is claimed.

**Source-level lifecycle finding**
- `BrowserWebViewController.recover()` removed the WebView from its controller map and immediately called `destroyView()`, even while the Compose `AndroidView` still owned the instance. Removing the parent and destroying the platform WebView did not notify Compose that the old instance had become invalid; the test had to switch tabs to force disposal.
- The production `onRenderProcessGone()` path also eagerly destroyed the old view and created a replacement before Compose performed its keyed replacement. This allowed controller and Compose ownership lifecycles to overlap.
- This is a concrete lifecycle inconsistency and a plausible trigger for the native failure, not a proven native crash root cause.

**Correction committed to main**
- `375e08c19ae8f6cf3575eb8c9f27a774477886d5`: controller now retires attached WebViews and defers destruction until the Compose owner releases them; the renderer recovery path queues the safe restore URL and signals the UI instead of eagerly constructing a replacement.
- `501c47655b55f2b62f1a58a48dbc83e7c0a17c0f`: BrowserScreen wires AndroidView's `onRelease` callback to the controller so retired views are destroyed at the Compose release boundary.
- The same deferred-release behavior is used by tab destruction and Home navigation when their WebViews are still attached. Inactive detached views can still be destroyed immediately.
- No navigation/recovery assertion was removed, disabled or weakened. No dependencies, manifest permissions, application identity, signing or release settings changed.

**Verification**
- CI #85: run `53288782976`, source head `375e08c19ae8f6cf3575eb8c9f27a774477886d5`; automatically triggered by the controller commit.
- CI #86: run `53288790966`, source head `501c47655b55f2b62f1a58a48dbc83e7c0a17c0f`; current full verification run after the Compose onRelease integration.
- At this entry's creation, #86 is pending/in progress. No compile, connected instrumentation, renderer recovery or full acceptance pass is claimed for these corrections yet.
- Review the final #86 job result, XML report and per-test logcat. If the native crash persists, use the new tombstone/provider evidence to continue diagnosis; do not retry unchanged code or weaken assertions.

**Current status**
- WO-03 remains **In progress** until the corrected source passes build, unit tests, clean API 36 install/launch, all connected instrumentation tests and the stated acceptance checks.
- Real OS renderer-process death still needs runtime evidence; the explicit fresh-WebView restoration test does not by itself prove forced process-death recovery.
- Actual download transfer remains WO-06; file chooser `MODE_SAVE` remains intentionally unsupported until a safe save-document workflow is implemented; full license/provenance/SBOM clearance remains WO-09.
- No official APK/release was created or published.

## 62. WO-03 — CI #86 confirms API 36 AOSP WebView native trap persists; isolate platform baseline (2027-01-02, Asia/Bangkok)

**CI #86 evidence**
- Run: `53288790966`, URL: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53288790966.
- Tested source head: `501c47655b55f2b62f1a58a48dbc83e7c0a17c0f`.
- Passed: Gradle Wrapper verification, debug build, app unit tests, Core checks, Android instrumentation Kotlin compilation, merged-manifest monetization scan, runtime dependency exclusion scan, CI helper syntax validation, API 36 emulator readiness, clean APK install, MainActivity launch/process detection and APK metadata assertions.
- Connected instrumentation again executed 8 tests: 7 passed and 1 failed. The sole failure remained `BrowserWebViewNavigationTest.webViewSupportsRedirectBackForwardReloadAndFreshRendererRestore` (48.447 seconds).
- Artifact ID: `18462377590`; SHA-256: `0b6760a16ebe0a0accb952a8ae8765699f4a949b2d0ce2494754764f7dae93c8`.
- Per-test logcat records RAIN PID 3554 terminating with `SIGTRAP`, code 128 (`SI_KERNEL`), at the same API 36 AOSP provider location: `/product/app/webview/webview.apk!libwebviewchromium.so`, offset `0x249c840`, BuildId `3fed08901ee0e6620bf486e4e9e34fba0a577d62`. The stack remains one unsymbolicated frame.
- This confirms the Compose deferred-release correction compiles and the full CI reaches connected instrumentation, but it did not eliminate the native crash. The identical provider frame/BuildId is evidence of a repeatable provider-side crash location, not proof that the application is innocent or that Chromium itself is defective.

**Next verification isolation**
- WO-03's written acceptance criteria do not mandate API 36 specifically; the API 33–36 compatibility matrix is explicitly a WO-09 task.
- The API 36 AOSP system image's bundled WebView provider 133.0.6943.137 is the repeatable environment in which the native trap occurs. To determine whether the Browser foundation's navigation/recovery workflow passes on a supported Android runtime independent of that provider instance, the CI emulator baseline is changed to API 35 AOSP for the next run. The APK remains targetSdk 36; only the emulator OS image used for this WO-03 baseline changes.
- API 36 provider crash evidence remains documented and must be revisited during WO-09's API 33/34/35/36 matrix. This change is not a claim that API 36 compatibility has passed and must not be used to erase or suppress its failure.
- Workflow commit: `2372666cb60d3dbce96a1a89f1413f334ebe9cb5`; the run triggered by this commit is the next required acceptance attempt.
- If API 35 also crashes at WebView navigation/recovery, add deterministic test-stage breadcrumbs and inspect the new provider BuildId/tombstone before any source change. Do not disable the test or change it to a skip.

**Current status**
- WO-03 remains **In progress**. The API 36 AOSP WebView native trap is unresolved; API 35 baseline verification is pending.
- The deferred-release ownership correction remains in source and must be retained unless new evidence demonstrates a regression.
- No official APK/release was created or published.

## 63. WO-03 — complete WebView release-path audit and defer screen-wide teardown (2027-01-02, Asia/Bangkok)

**Follow-up lifecycle audit**
- After CI #86 repeated the native trap, a full teardown-path audit found that the previous correction covered renderer recovery, Home and tab destruction, but `releaseAll()` still called `destroyView()` immediately for every active WebView.
- `BrowserScreen` invokes `releaseAll()` from its screen-level `DisposableEffect` when the Browser screen/Activity is disposed. This means the active WebView could still be owned by Compose's `AndroidView` when the controller directly destroyed it.
- This is another concrete ownership-boundary violation and a plausible explanation for a crash occurring near test teardown. The single-frame Chromium tombstone does not prove that it is the native crash cause; CI must verify the correction.

**Correction**
- Commit: `f1e1f1383fa753113d704aa8e3cc7fbf05f8ef76`.
- `releaseAll()` now retires each active WebView through the same ownership-aware path. Detached inactive views are destroyed immediately; attached views are marked pending and destroyed by `onViewReleased()` when Compose calls AndroidView's `onRelease`.
- The pending-release set is not cleared prematurely during screen disposal, so the Compose release callback can finish cleanup.
- This completes the ownership-aware teardown coverage for renderer recovery, Home, tab close and whole-screen disposal. No acceptance assertions or security settings were changed.

**Verification**
- The API 35 workflow attempt triggered by workflow commit `2372666cb60d3dbce96a1a89f1413f334ebe9cb5` may be cancelled by the newer source commit; its outcome must not be used as acceptance evidence unless it completed against the exact source head.
- The next full CI run must test source head `f1e1f1383fa753113d704aa8e3cc7fbf05f8ef76` on the API 35 emulator, and must pass the complete connected instrumentation suite. Inspect XML/logcat on failure.
- API 36 AOSP WebView provider 133.0.6943.137's repeatable native SIGTRAP remains tracked for WO-09; API 35 acceptance does not certify API 36 compatibility.

**Current status**
- WO-03 remains **In progress** pending the CI run for the exact source head above.
- No official APK/release was created or published.

## 64. WO-03 — API 35 test exposes Browser restore/selection race; make navigation fixture deterministic (2027-01-02, Asia/Bangkok)

**CI #88 evidence**
- Run: `53290917760`, URL: https://github.com/phukthaisongp1-collab/Rain-/actions/runs/53290917760.
- Tested source head: `f1e1f1383fa753113d704aa8e3cc7fbf05f8ef76`; workflow used Android API 35.
- Build, unit tests, Core checks, Android instrumentation compilation, manifest/dependency monetization scans, helper syntax validation, emulator readiness, clean install/launch and APK metadata passed.
- Connected instrumentation executed 10 tests: 9 passed and 1 failed. The WebView navigation test failed at its first `/page-one` navigation because no page-finished callback arrived within the timeout. Unlike API 36 runs #84/#86, this API 35 run did not report a native SIGTRAP.
- Artifact ID: `18463956729`; SHA-256: `fca9c93000ae4497cda899228484795bed3178da7c6f56515d6a70db9046bd79`.
- Failure was `BrowserWebViewNavigationTest.kt:109`, called from `awaitExpectedPage()`. Other Browser persistence, tab lifecycle, SAF, WebView security and navigation UI tests passed.

**Root-cause finding**
- `MainActivity` starts `BrowserScreen`, whose `LaunchedEffect(Unit)` asynchronously calls `gateway.restoreRecentTabs()`. The instrumentation test previously created its own tab immediately after Activity launch without waiting for that restore operation or verifying that its test tab became the selected tab.
- The restore and test tab-creation coroutines could race. The test could issue navigation against a tab before BrowserScreen had selected/rendered its AndroidView, so the test's page-finished listener was never called for the expected page.
- This is a deterministic test setup race identified from the startup/selection ordering. The API 35 artifact does not prove a production navigation failure.

**Correction**
- Commit: `f7575857732bf6549b330b0e8c2f19708a9ce3ea`.
- The navigation test now waits with a bounded timeout for initial BrowserGateway tab restoration to produce a selected tab, creates its test tab only after that condition, and then waits for the exact test tab to become selected before installing the listener and navigating.
- This preserves all existing navigation, redirect, back/forward, reload and fresh-WebView restoration assertions.
- The API 36 emulator baseline was restored in workflow commit `0e58e4b970505bc0566e317ca8ab1f6addf34e97`; the next run validates the deterministic fixture on the original API 36 target rather than using API 35 as a substitute.
- The previous API 35 attempt is not an acceptance pass and must not be counted as such.

**Current status**
- WO-03 remains **In progress**. The next full CI run must pass all connected tests on API 36 with the screen-wide deferred teardown and deterministic tab-selection fixture.
- API 36 provider SIGTRAP remains unresolved until the exact new run shows whether the lifecycle and startup-race corrections address it. Keep all tests enabled and inspect any new artifact/tombstone.
- No official APK/release was created or published.
