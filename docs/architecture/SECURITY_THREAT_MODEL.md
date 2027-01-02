# RAIN Security and Privacy Threat Model

**Status:** R4 security baseline with WO-03 implementation controls (2027-01-02)  
**Scope:** Android client only; no RAIN backend/server  
**Default posture:** Minimize data collection, avoid credential sharing across features, use platform storage and permissions.

## 1. Assets to protect

- WebView cookies and authenticated browser sessions.
- Optional source-specific credentials.
- Signed/expiring media stream URLs.
- User-selected SAF destinations and local media.
- Browser history, bookmarks, media history and playlists.
- Download task state and temporary files.
- App update identity and user data continuity.

## 2. Trust boundaries

| Boundary | Untrusted input | Required controls |
|---|---|---|
| Web content -> WebView | HTML, scripts, redirects, downloads, file chooser requests | Safe Browsing, safe schemes, no privileged bridge, origin checks, no unrestricted file access |
| External intent -> app router | URL, shared text, media URI, malformed extras | Validate scheme/host/size; reject unsafe payloads; never trust serialized objects from another app |
| Provider adapter -> domain | Remote metadata, scripts, stream URLs, error payloads | Parse/validate, timeouts, size limits, capability flags, typed errors, no privileged JS bridge |
| Browser -> media detector | Resource URLs and MIME hints | Candidate-only metadata; no cookie/header export |
| Provider -> player/download | Expiring URLs and format metadata | Re-resolve on expiry; validate MIME/codec; no source secret in logs or generic events |
| Download -> filesystem | Remote bytes, filenames, SAF URI | Sanitize filenames, staging directory, size limits, MIME checks, no auto-open/install, explicit destination |
| App -> notifications | Titles, filenames, progress | Redact signed URLs and personal data; user controls notification visibility |

## 3. Threat register

| ID | Threat | Impact | Required mitigation | Acceptance evidence |
|---|---|---|---|---|
| SEC-01 | Malicious web page abuses JavaScript bridge | App data/privilege exposure | No bridge by default; strict origin allowlist and minimal API if later required | Instrumented hostile-origin tests |
| SEC-02 | URL scheme/deep-link injection | External app launch, local file access or unsafe navigation | HTTP/HTTPS validation; typed internal routes; reject javascript/file/untrusted intent schemes | URL classifier and intent fuzz tests |
| SEC-03 | WebView cookie leaks into extractor/download | Account takeover or unauthorized access | Keep WebView cookie store private; no generic cookie transfer; no raw headers in core | Contract/source scan and runtime instrumentation |
| SEC-04 | Provider JavaScript runs with app privileges | Arbitrary file/network/UI access | Isolated provider adapter, no Android bridge, bounded execution/timeouts and output validation | Provider sandbox tests and code review |
| SEC-05 | Signed URL/token appears in logs/database | Unauthorized access to private media | Redact query secrets; encrypted ephemeral resume material only; delete on completion | Log scan and database inspection |
| SEC-06 | Malicious filename/path or overwrite | File overwrite/path traversal | Sanitize names, app-private staging, explicit SAF destination, collision policy | Filename fuzz and SAF integration tests |
| SEC-07 | Downloaded file auto-executes or opens unsafe handler | Malware execution | Never auto-install or auto-open; user action required; MIME/content validation | Download completion UI tests |
| SEC-08 | SAF permission revoked or provider unavailable | Data loss/corrupt task state | Revalidate grants; preserve staged file; typed recovery path | Revocation/process-death tests |
| SEC-09 | Ad/analytics SDK collects identifiers or data | Privacy and product-rule violation | No ad/attribution/analytics SDKs; merged-manifest/dependency/runtime scans | Dependency and network audit |
| SEC-10 | Social saver copies logged-in session cookies | Account compromise/platform-policy violation | Do not port prototype cookie scraping; public/authorized content only unless separately reviewed | Source scan and social workflow tests |
| SEC-11 | Background work exceeds OS limits | Interrupted downloads, playback or battery drain | UIDT for eligible user transfers; WorkManager for deferrable work; mediaPlayback service only for playback | Android API 33–36 lifecycle tests |
| SEC-12 | Future update migration destroys user data | Loss of history/downloads/settings | Stable RAIN application identity; additive migrations; migration tests using RAIN-created datasets | Fresh-install persistence tests now; migration evidence before future updates |

## 4. Privacy requirements

- No RAIN account or cloud synchronization is required.
- No analytics, ad attribution, ad identifiers or marketing push.
- Ordinary browser navigation supports HTTP and HTTPS. Provider/internal service clients enforce HTTPS unless a documented provider exception is approved; browser-originated HTTP downloads require explicit user action.
- Source authentication is optional and isolated per provider.
- Users can clear browser history, media history, search history, feed cache and temporary offline cache independently.
- Explicit downloads and playlists are not removed by cache cleanup.
- Notification content must not expose signed URLs, credentials or private browsing details.
- No sensitive data is placed in crash reports by default.


## 5. WO-03 Browser implementation controls

- Android System WebView is isolated behind the Browser feature controller. Only HTTP/HTTPS navigation is accepted; unsafe schemes and credential-bearing/malformed URLs are rejected. External `ACTION_VIEW` intents are parsed into validated HTTP/HTTPS URLs before navigation.
- JavaScript and DOM storage are enabled for normal website compatibility, but no privileged JavaScript bridge is registered. File access and content access remain disabled, mixed content is blocked, third-party cookies are disabled, popup windows are blocked, Safe Browsing is enabled where supported, and SSL errors are cancelled.
- WebView cookies remain inside the WebView cookie store. Browser resource/media signals contain only a URL, MIME hint, resource kind and observation time. No Cookie, Authorization, Token or Referer header is exported to Core contracts or the future download/extractor pipeline.
- Browser tab snapshots, history and bookmarks pass through a persistence sanitizer before Room writes. Known secret-bearing query names and fragments are removed. The live URL may remain in the active WebView and transient in-memory media candidates, but it is not intentionally written to Room or logs.
- Browser tabs persist only the sanitized current URL/title and tab metadata. WebView objects and internal history stacks are never serialized; Back/Forward state is reset when the Browser screen is restored.
- File uploads use user-initiated Storage Access Framework `ACTION_OPEN_DOCUMENT` for `MODE_OPEN` and `MODE_OPEN_MULTIPLE` only. The returned URI must use `content://` and pass a read-descriptor check immediately before being returned to WebView. Cancellation, unavailable/revoked grants and missing picker activities return a null selection safely. No broad storage permission or persistable URI grant is requested. `MODE_SAVE` is explicitly rejected until a separate safe save workflow is implemented.
- Browser-originated download transfer is not implemented by WO-03; the unified transfer pipeline belongs to WO-06. Detection must not export request headers or persist live signed URLs.
