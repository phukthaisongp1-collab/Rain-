# R1 — RAIN-Research Reverse-Engineering Analysis

**Status:** In progress  
**Started:** 2027-01-01 (Asia/Bangkok)  
**Source archive:** `RAIN-Research-Full.zip` (Library asset; read-only)  
**Repository:** `phukthaisongp1-collab/Rain-` / `main`

## 1. Objective and evidence policy

Establish an evidence-backed inventory of the RAIN-Research prototype's structure, components, dependencies, permissions, and user workflows. This is an initial archive/static-source pass, not a completed behavioral analysis. Decompiled names and manifest declarations identify candidates; they do not prove runtime behavior. Runtime traces and deeper call-path analysis remain outstanding.

The source archive was not modified. No prototype source has been copied into the RAIN repository.

## 2. Archive inventory — verified

The archive was retrieved from the user's Library and inspected as a ZIP file.

| Item | Observed |
|---|---:|
| ZIP entries, including directories | 69,944 |
| File entries | 65,745 |
| Total uncompressed bytes | 340,473,509 |
| Compressed archive size | 113,644,054 bytes |
| APK artifacts | 3 |
| Java source files across included decompilation trees | 61,278 |
| Java files under app package `videoplayer.videodownloader.downloader` in the primary decompilation tree | 74 |
| Java files under obfuscated `defpackage` in the primary decompilation tree | 9,629 |

The archive contains, among other things:

- `RAIN-Research/base.apk`
- `RAIN-Research/split_config.arm64_v8a.apk`
- `RAIN-Research/split_config.xxhdpi.apk`
- `RAIN-Research/Decompiled/sources/` and `Decompiled/resources/`
- `RAIN-Research/Browser-Report/sources/` and `Browser-Report/resources/`
- `RAIN-Research/Native/lib/arm64-v8a/libdtcore.so`
- `RAIN-Research/Research-Reports/`
- Browser and class inventory text reports.

The archive contains two large decompilation/report trees. Their contents appear to overlap substantially; exact identity/deduplication has not yet been established. Do not count both trees as independent implementations.

No original Gradle project/build scripts were identified in the inspected top-level inventory. The available material is primarily APKs plus decompiled sources/resources and reports. This must be confirmed by a full path audit before concluding that no build project exists.

## 3. Application identity and platform metadata — verified from decoded manifest

Source: `RAIN-Research/Decompiled/resources/AndroidManifest.xml`

- Package: `videoplayer.videodownloader.downloader`
- Version name: `2.0.1`
- Version code: `101`
- Minimum SDK: `32`
- Target SDK: `36`
- Compile SDK metadata: `37`
- Application class: `videoplayer.videodownloader.downloader.app.DownloaderApp`
- Launcher activity: `twelve.activity.SplashActivity`
- Main activity: `activity.MainActivity`, which directly extends `BrowserActivity` in the decompiled source.
- Main activity is declared as an exported, singleTask activity and has browsable VIEW intent filters.

These values describe the supplied prototype APK, not the future RAIN app's SDK or package requirements.

## 4. First-party component inventory — initial source evidence

The primary decompiled application package contains 74 Java files. Important named classes found include:

### Browser and navigation

- `activity.MainActivity` — extends `BrowserActivity`.
- `activity.BrowserActivity` — 111,689-byte decompiled class; extends `ThemableBrowserActivity`; implements `View.OnClickListener`.
- `activity.ThemableBrowserActivity` — abstract base extending `BaseRequestPermissionActivity`.
- `activity.WebViewFailedActivity`.
- `old.activity.HistoryActivity`.
- `old.activity.BookmarkActivity`.
- `old.activity.WebsiteHelpActivity` and `WebsiteHelpActivity2`.
- `old.activity.SecurityActivity` / `activity.SecurityActivity` and `SecurityAddActivity`.

The BrowserActivity report records extensive lifecycle, menu, event-handler, activity-result, configuration, key-event, and custom full-screen view methods. It imports Android WebView APIs including `WebChromeClient`. The source also references a WebView failure screen. Exact tab model, navigation policy, history persistence, download interception, and popup behavior still need call-path tracing.

### Downloads and file handling

- `old.activity.DownloadActivity`.
- `old.activity.WebDownloadActivity`.
- `old.activity.ChooseFolderActivity`.
- `old.activity.SelectLocationActivity`.
- `twelve.activity.ParseDownloadActivity`.
- `twelve.activity.AllVideosActivity`.
- `twelve.activity.GalleryActivity`.
- `twelve.activity.PlayerFolderActivity`.
- `service.NotifyService`.
- `service.NotificationWorker`.

The BrowserActivity report contains download/media-related references and a download floating-action-button/count UI reference. This suggests browser-integrated download discovery/management, but the exact detection and transfer flow has not yet been fully traced.

### Playback and media

- `activity.BasePlayerActivity`.
- `activity.AcePlayerActivity`.
- `activity.WebsitePlayerFolderActivity`.
- `twelve.activity.VideoPlayerActivity`.
- `old.activity.PreviewAudioActivity`.
- `old.activity.PreviewImageActivity`.
- `twelve.activity.SingleImageActivity`.
- `twelve.activity.MultiImageActivity`.

The source imports/reference indexes include ExoPlayer-derived classes. The exact playback engine, supported formats, queue behavior, background audio behavior, and player-to-download handoff remain under investigation.

### Application and settings

- `app.DownloaderApp`.
- `activity.SettingsActivity`.
- `activity.LanguageActivity`.
- `activity.FeedbackActivity`.
- `activity.SecurityActivity`.

Additional social/status saver classes exist under `twelve.whatsapp`, `twelve.facebook`, and `twelve.instagram`. Their product relevance, authentication/network dependencies, and actual supported workflows have not yet been validated.

### Obfuscated code

The primary tree contains 9,629 Java files in `defpackage`. This large obfuscated/decompiler-generated area prevents reliable component classification by filename alone. It requires targeted reference tracing from known entry points and resources.

## 5. Manifest permissions and platform integration — initial findings

The decoded manifest includes permissions for:

- Internet and network state.
- Legacy external storage read/write.
- Video media access.
- Notifications.
- Wake lock and vibration.
- Foreground service and special-use foreground service.
- Battery-optimization exemption request.
- Advertising identifier and advertising attribution topics/services.
- Install-referrer and app attribution integrations.

The manifest also declares numerous providers, receivers, and services. Some are clearly from third-party advertising, analytics, attribution, messaging, or SDK initialization libraries. The exact first-party versus transitive SDK component boundaries still need a normalized manifest inventory.

Storage behavior must be re-evaluated for modern scoped storage. Prototype permission usage must not be copied blindly into RAIN.

## 6. Monetization and excluded systems — confirmed presence in prototype package

The prototype archive contains clear advertising/monetization artifacts, including:

- Advertising identifier and ad-services permissions in the manifest.
- Google Mobile Ads declarations.
- AppLovin, InMobi, Chartboost, Fyber, Mintegral/MBridge, Vungle, Bigo, Moloco, Unity Ads, and related ad SDK package/resource references.
- Advertising viewer assets and OM SDK / MRAID JavaScript resources.
- Ad-related resource names and third-party notice files.
- Attribution and install-referrer integrations.

These are prototype findings only. **None of these advertising or monetization systems are approved for inclusion in RAIN.** They must be excluded from RAIN's dependency graph, manifest, source, resources, and runtime behavior. Removing ad systems must not remove independent browser, download, or playback functionality.

No conclusion has yet been reached about whether any paid membership or purchase flow exists elsewhere in the archive; that requires targeted source/resource scanning.

## 7. Native and packaged artifacts

- One native library was found at `Native/lib/arm64-v8a/libdtcore.so`.
- Three APK artifacts are included (base, ARM64 split, and xxhdpi density split).
- The native library's purpose, exported symbols, license/provenance, and runtime linkage have not yet been determined.
- The APK signing certificate, split compatibility, and exact runtime install behavior have not yet been investigated.

## 8. Existing research reports

The archive includes `Research-Reports/README.md`, `Class-Inventory.txt`, `Core-Class-List.txt`, `Media-Class-Candidates.txt`, and resource/reference reports. The README labels these as static analysis indexes and explicitly warns that they are not proof of runtime behavior. They are useful navigation aids, not acceptance evidence.

A `BrowserActivity-Report.txt` lists the BrowserActivity declaration, methods, WebView references, and media/download references. `ThemableBrowserActivity-Report.txt` identifies its abstract base class. These reports are treated as indexes; source inspection remains authoritative.

## 9. Current capability inventory (provisional)

| Capability area | Evidence found | Current status | Remaining verification |
|---|---|---|---|
| Browser / WebView | BrowserActivity, MainActivity, WebView APIs, browser report | Candidate confirmed | Trace tab lifecycle, URL/search input, navigation, history, bookmarks, permissions, downloads, fullscreen, errors |
| Download discovery | BrowserActivity references and download UI; ParseDownloadActivity | Candidate confirmed | Trace media detection, supported sites/formats, parser/extractor, transfer, retries, notifications |
| Download management | DownloadActivity, WebDownloadActivity, NotifyService, NotificationWorker | Candidate confirmed | Trace queue, pause/resume/cancel, persistence, storage, background execution |
| Video playback | BasePlayerActivity, AcePlayerActivity, VideoPlayerActivity | Candidate confirmed | Trace engine, formats, controls, queue, lifecycle, background playback |
| Image/audio viewing | PreviewImageActivity, PreviewAudioActivity, image activities | Candidate confirmed | Trace supported formats, file ownership, UI and lifecycle |
| History/bookmarks | HistoryActivity, BookmarkActivity | Candidate confirmed | Trace persistence, CRUD, browser integration |
| Folder/gallery management | ChooseFolderActivity, GalleryActivity, PlayerFolderActivity | Candidate confirmed | Trace storage model, SAF integration, sorting and deletion |
| Settings/security/language | SettingsActivity, SecurityActivity, LanguageActivity | Candidate confirmed | Trace settings schema, privacy behavior, lock/security semantics |
| Social/status saver | WhatsApp/Facebook/Instagram class groups | Unverified | Establish actual supported workflows and constraints |
| Native helper | libdtcore.so | Unverified | Identify symbols, callers, ABI and license |

“Candidate confirmed” means source-level classes/references exist; it does not mean the capability has passed runtime verification or is fully understood.

## 10. License, provenance, and reuse gate

The archive contains third-party SDK code/resources and some license/notice files, including AndroidX license files and an SDK third-party notice. This is not a complete license audit.

Before reuse:
1. Identify the origin and license of each candidate dependency and native library.
2. Separate first-party app logic from third-party SDK/decompiled code.
3. Check redistribution, modification, attribution, and reverse-engineering terms.
4. Do not copy obfuscated/decompiled application code into RAIN merely because it is present in the archive.
5. Prefer clean reimplementation or officially licensed dependencies where provenance is uncertain.

No code has been reused from the prototype in this R1 pass.

## 11. Known limitations and open questions

1. The archive appears to contain decompiled APK material rather than a complete original Gradle project; full path audit pending.
2. Decompiled source quality and symbol names may be lossy or obfuscated.
3. The two decompilation trees may be duplicates; exact comparison pending.
4. No runtime execution or interaction recording has been performed.
5. Browser tab model, search engine handling, permissions, popups, downloads, persistence, and navigation behavior are not yet mapped.
6. Download parser/extractor internals and supported media sources are not yet established.
7. Player engine and queue/background behavior are not yet established.
8. Native library purpose and provenance are unknown.
9. Full third-party dependency and license audit is incomplete.
10. Paid membership/purchase systems have not yet been exhaustively checked.
11. The app's network endpoints, telemetry, and data collection require source tracing.

## 12. Next R1 actions

1. Compare `Decompiled` and `Browser-Report` trees to identify duplicate or report-only content.
2. Extract a normalized component list from the manifest, separating app-owned and SDK-owned components.
3. Trace BrowserActivity source in detail: initialization, tabs, navigation, WebView clients, menus, events, download handling, history/bookmarks, lifecycle and state restore.
4. Trace download entry points through parser, services, storage, and notification components.
5. Trace player entry points through engine, controls, queue, lifecycle, and media-session/background behavior.
6. Scan source, resources, strings, and manifest for purchase, VIP, premium, subscription, and payment terms.
7. Inventory dependencies and license notices; investigate `libdtcore.so`.
8. Produce workflow diagrams and testable acceptance scenarios from source evidence.
9. Update this report and `docs/WORK_LOG.md` at each meaningful checkpoint. Mark R1 complete only when the phase completion gate in `DEVELOPMENT_PLAN.md` is met.

## 13. Verification performed in this pass

- Retrieved the Library asset `RAIN-Research-Full.zip`.
- Enumerated ZIP entries and file types.
- Inspected archive paths and included APK/decompilation/report/native artifact structure.
- Read the decoded Android manifest.
- Inspected class declarations and method indexes for the named first-party entry-point classes.
- Read the bundled BrowserActivity and ThemableBrowserActivity report summaries.
- No Android build, app installation, runtime test, network trace, or interactive behavior test was run.


## 14. Additional source-path tracing and refined findings

### Browser composition and interaction surface

Direct inspection of `activity/BrowserActivity.java` and `defpackage/qg3.java` shows:

- `MainActivity` is a thin subclass of `BrowserActivity`.
- `BrowserActivity.onCreate()` inflates `R.layout.activity_main`, installs the app toolbar and bottom navigation, initializes the content frame and browser UI, and creates a `y70` browser/tab coordinator.
- The browser screen exposes back, forward, new-tab, copy-link, home, settings, help, tab-count, search/address, and download-fab controls.
- The bottom navigation contains download-related menu destinations (progress and finished indicators are present in the view setup).
- `qg3` inflates `R.layout.lightning_view`, hosts a `te5` WebView inside `home_root`, and provides a home-page/search-entry surface with website shortcut grid and help/feedback entry points.
- `te5` extends Android `WebView`; its scroll/touch callbacks invoke URL-based processing routines. It reads several preference/configuration values and may load configured URLs when current URL matches internal predicates. Those routines need careful security review; their exact intent is not assumed from obfuscated names.
- `BrowserActivity` handles custom fullscreen content through `WebChromeClient.CustomViewCallback` and maintains a `ValueCallback` field, indicating browser fullscreen/file-selection integration points. The exact file chooser path was not confirmed in this pass.
- The BrowserActivity source contains cookie access via `CookieManager`, including passing cookies into a worker/event flow. This is relevant to media extraction but requires privacy/security review before any design reuse.

### Download and media-discovery path

- BrowserActivity contains a download floating action button, a “no found” state, a parsing indicator, and a video-count label. It also handles multiple EventBus event types and has a method that receives a URL plus a list of candidate media records.
- `twelve.activity.ParseDownloadActivity` is a dedicated parsing/download-result UI and listens for multiple EventBus events.
- `old.activity.DownloadActivity` is a separate download-management screen with tabs/fragments and lifecycle/event handling.
- `old.activity.WebDownloadActivity` handles a web download detail/progress view.
- `service.NotifyService` builds and updates Android notifications and exposes actions leading back into Browser/Download and social-saver activities.
- `service.NotificationWorker` is a WorkManager CoroutineWorker. The exact scheduling and transfer implementation still requires tracing into referenced obfuscated classes.
- The manifest declares a first-party `industries.deepthought.core.service.DownloadService` and a separate FileDownloader service family. This suggests multiple transfer mechanisms/dependencies; ownership and actual usage need targeted call tracing.

### Playback path

- `BasePlayerActivity` is a shared AppCompat player activity with lifecycle, configuration, key, activity-result, and state-save handling.
- `VideoPlayerActivity` extends `BasePlayerActivity`, handles click/event callbacks, and is a dedicated video-player screen.
- `AcePlayerActivity` extends a third-party player activity (`com.inshot.xplayer.activities.PlayerActivity`) and imports FFmpegKit configuration. This is a separate playback implementation candidate.
- `BasePlayerActivity` imports custom `XVideoView` and playlist bean types. The archive therefore contains more than one player stack; RAIN should consolidate behavior rather than blindly port both.
- The archive also includes image/audio preview activities and player-folder/gallery screens.

### Manifest/component footprint

The decoded manifest contains 113 activity declarations, 20 service declarations, 9 receiver declarations, 11 provider declarations, and 15 metadata declarations. Many are third-party SDK components. First-party activities include the browser, settings, history/bookmarks, download screens, player screens, image/audio previews, folder selection, and social/status-saver screens. A normalized first-party/third-party manifest table is still required before implementation.

### Search for paid-tier and purchase flows

A static keyword scan across text files in the decompiled archive found occurrences of `premium`, `vip`, `subscription`, `purchase`, `payment`, `billingclient`, and `paywall`, but inspection of paths shows most hits are in third-party/obfuscated SDK material. No matching `premium`, `vip`, `subscription`, `purchase`, `billingclient`, or `paywall` strings were found in the app-owned Java package `videoplayer.videodownloader.downloader`; one generic `payment` occurrence is in generated `R.java`. This is a static-source result, not proof that no runtime or remotely-configured paid flow exists. Advertising/attribution integrations are definitely present and excluded from RAIN.

## 15. R1 completion assessment

R1's archive/static-source analysis deliverable is complete to the extent supported by the supplied decompilation. The archive structure, app identity, key first-party component families, browser composition, download/player entry points, manifest footprint, ad SDK presence, and provisional capability inventory have been documented. Unresolved areas are explicitly listed rather than treated as verified.

**Important boundary:** No emulator/device runtime session, network capture, or original Gradle project was available/performed in this analysis. Therefore R1 does not certify runtime behavior, successful builds, exact extractor compatibility, or all site-specific support. Those are follow-up validation requirements for RAIN's implementation and integration acceptance, not claims made by this static reverse-engineering report.
