# RAIN Persistence and Data Model Specification

**Status:** R4 specification with WO-03 implementation notes (2027-01-02)  
**Database:** Room, schema version 1 for the new RAIN data model  
**Preferences:** DataStore  
**Migration status:** New RAIN installation; no prior RAIN database exists. Create schema version 1 on first launch; no legacy migration is required.

## 1. Ownership

- Room owns relational user data, browser history, media history, playlists, subscriptions and download task state.
- DataStore owns typed user preferences.
- WebView owns browser cookies. RAIN does not copy WebView cookies into Room.
- Android Keystore-backed storage is reserved for approved source credentials or encrypted ephemeral download resume material.
- Cache files live in app-private storage and are not treated as user-owned downloads.

## 2. Room entities

| Entity/table | Primary key | Required fields and indexes | Data rules |
|---|---|---|---|
| browser_tabs | tab_id | url, title, position, selected, can_go_back, can_go_forward, last_accessed_at | Persist a sanitized HTTP/HTTPS navigation snapshot only; reset WebView-only Back/Forward flags on restore; never serialize WebView internal objects |
| browser_history | visit_id | url, title, visited_at; index on visited_at and normalized_url | Persist sanitized URL only; clearable; user setting controls retention |
| bookmarks | bookmark_id | url, title, folder_id, created_at; unique normalized_url+folder_id | Persist sanitized URL only; user-owned; create/read/update/remove; delete only on request |
| media_items | media_id | provider_id, source_url, title, creator, duration_ms, thumbnail_url, cached_at | Metadata cache; clearable; do not store source auth headers |
| search_history | search_id | provider_id, query, searched_at | Clearable and optionally disabled |
| playback_history | media_id | position_ms, duration_ms, updated_at, completed | Resume state; user-clearable |
| playlists | playlist_id | name, created_at, updated_at, is_remote, provider_id, remote_url | Local and remote playlists remain distinguishable |
| playlist_entries | entry_id | playlist_id, media_id, position, added_at; index on playlist_id+position | Ordered local membership |
| subscriptions | subscription_id | provider_id, source_id, title, avatar_url, enabled, created_at | Free content follows only; no paid membership semantics |
| feed_groups | group_id | name, position, created_at | User-managed content groups |
| feed_group_subscriptions | group_id+subscription_id | group_id, subscription_id | Join table |
| feed_refresh_state | subscription_id | last_attempt_at, last_success_at, next_refresh_at, last_error_code | No background polling without opt-in |
| download_tasks | task_id | origin, display_name, status, bytes_downloaded, expected_bytes, destination_uri, temp_file_ref, created_at, updated_at, error_code | No raw Cookie/Auth/Token/Referer or plaintext credential fields |
| cache_entries | cache_key | file_path, size_bytes, last_access_at, expires_at | Temporary cache only; default 24-hour expiry |

## 2.1 Browser URL and tab persistence rules

- Before writing tab snapshots, history entries or bookmarks to Room, pass HTTP/HTTPS URLs through the Browser URL sanitizer.
- Remove known token, authorization, signature, credential, session, expiry and provider-signature query parameters, plus secret-bearing fragments. Fail closed if sanitization cannot produce a valid SafeUrl.
- The active WebView may retain the live URL in memory while navigating. Browser media candidates may also retain a live source URL in memory; they are not persisted as media history or task metadata by this Browser layer.
- Never log raw browser URLs, signed query strings, Cookie, Authorization or Referer values.
- WebView owns its cookie store and internal navigation stack. Room stores only the sanitized current URL/title/tab metadata. Back/Forward flags are reset when a Browser screen is restored because the WebView history stack is not serialized.
- DataStore preference `browser.search_provider` defaults to `GOOGLE`; `DUCKDUCKGO` is the configurable alternative exposed in Browser Settings.

## 3. Indexes and constraints

- All tables use stable string UUID identifiers except join tables.
- Browser history indexed by visit time and normalized URL.
- Download tasks indexed by status and updated time.
- Playlist entries indexed by playlist ID and position.
- Subscriptions indexed by provider ID and enabled state.
- Feed refresh state indexed by next refresh time.
- Foreign keys use explicit delete behavior. Removing a provider cache record must not delete a user playlist entry unless the user confirms.
- Do not cascade-delete completed user download files when deleting task history.

## 4. Download persistence rules

Persist:
- Download ID, origin kind, display name, state, progress, expected size, destination URI, staging-file reference, retry count, timestamps and sanitized error code.
- Provider/media/stream identifiers where needed to re-resolve a short-lived stream.
- HTTP validators (ETag/Last-Modified) only when they are not credentials and are required for safe resume.

Do not persist:
- Cookies, Authorization headers, bearer tokens, passwords, session IDs or source credentials in ordinary task rows.
- Raw signed URLs in plaintext if query parameters contain access tokens. If resume requires such a URL, encrypt it using an app-private key and delete it when task completes/cancels/expires.
- Unredacted URLs in logs or notifications.

If an extractor URL expires, re-resolve the source and validate that the selected stream format is still compatible before resuming. If the source cannot be re-resolved, mark the task as retryable/failed with a typed error; do not silently switch to a different format.

## 5. Cache and retention

- Temporary segment and offline metadata cache defaults to 24 hours and is cleaned opportunistically.
- Explicit user downloads remain until user deletion.
- Browser history and media history have separate retention controls.
- Search history can be disabled or cleared independently.
- Feed cache is refreshable and does not imply offline permanence.
- Cleanup must be transactional for metadata and must never delete a user-selected file outside the app's cache directory.

## 6. DataStore preference groups

- Browser: home page, search provider, tab behavior, privacy controls.
- Discovery: default provider, content filters and feed refresh opt-in.
- Player: playback speed, audio/background behavior, subtitle preference.
- Downloads: concurrency, Wi-Fi-only option, default destination, collision policy.
- Storage: cache retention and cleanup policy.
- History: browser/media history retention and clear controls.
- Notifications: playback/download/source notification toggles.
- Appearance: theme, accent and language.

## 7. Initial database and future migration policy

1. RAIN is a greenfield application. No prior RAIN installation, Room database, SharedPreferences, files directory or signing identity exists to inspect or migrate.
2. Create Room schema version 1 for a clean first installation and test initial database creation, persistence and process-restart recovery.
3. Use explicit, additive Room migrations for future RAIN updates. No destructive fallback is allowed for user data.
4. If a future schema change cannot map existing RAIN data safely, preserve the original data and provide an explicit recovery/import path; never silently clear it.
5. Test future migrations against generated copies of RAIN-created datasets before any release candidate.
