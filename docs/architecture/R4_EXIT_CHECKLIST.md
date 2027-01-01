# R4 Architecture Exit Checklist

**Status:** Complete — architecture/specification baseline  
**Date:** 2027-01-01 (Asia/Bangkok)  
**Scope:** R4 documentation and design gate only; no application implementation or build has been performed.

## Exit criteria

| Criterion | Status | Evidence |
|---|---|---|
| Application layers, composition root, contract authority and dependency direction | Complete | RAIN_ARCHITECTURE.md Sections 2–3 |
| Package boundaries and initial Gradle module strategy | Complete | RAIN_ARCHITECTURE.md Section 2 |
| Browser, media detection, discovery/extractor, player, download, library, social and notification responsibilities | Complete | RAIN_ARCHITECTURE.md Section 4 |
| Exact core contract signatures and shared model definitions | Complete | CORE_CONTRACTS.md |
| Persistence entities, indexes, retention and migration rules | Complete | DATA_MODEL.md |
| Permissions, WebView safety, credentials, storage and threat mitigations | Complete | RAIN_ARCHITECTURE.md Section 7; SECURITY_THREAT_MODEL.md |
| Background execution policy for Android 14–16 | Complete | RAIN_ARCHITECTURE.md Sections 4.5 and 12 |
| Build identity, SDK and first-install constraints | Documented; device verification remains WO-01 acceptance | RAIN_ARCHITECTURE.md Section 6; WORK_ORDERS.md WO-01 |
| Dependency provenance and license gate | Complete as a decision register; exact artifact versions deferred until WO-01 | DEPENDENCY_LICENSE_REGISTER.md |
| R5 implementation work orders with dependencies and acceptance tests | Complete | WORK_ORDERS.md |
| R3 capability groups mapped to implementation work orders | Complete | WORK_ORDERS.md capability traceability |

## R4 decisions

- Start with :app as composition root and a thin :core contract module; keep feature packages separated before creating more Gradle modules.
- Use Android System WebView behind a BrowserEngine adapter.
- Keep browser media detection independent from provider extraction.
- Use one RAIN-owned persistent download engine.
- Use AndroidX Media3 for player/session, subject to exact version/license audit.
- Use Room, DataStore, SAF/scoped storage and user-initiated transfer jobs where supported.
- Do not reuse decompiled Kju/Giga/XPlayer/FFmpeg code or native binaries without exact provenance and license clearance.
- Exclude all ads, attribution, marketing push, VIP/Premium, billing, payments and paid feature locks.

## Carried into R5

These are implementation/verification gates, not reasons to leave the architecture unspecified:

1. Validate clean installation of the new RAIN app, initial database creation and first-run persistence on supported devices. No legacy RAIN APK, signing certificate or database exists.
2. Pin exact Gradle/AGP/Kotlin/dependency versions and generate a dependency/license inventory.
3. Verify all selected provider adapters against live endpoints and current provider restrictions.
4. Verify Android 13–16 UIDT, WorkManager, playback service and notification behavior on emulators/devices.
5. Run clean-install, first-run persistence and fresh-database tests before any release candidate.
6. Do not create or publish an official APK or change signing/release configuration without owner approval.

**R4 gate result:** Complete. R5 work orders are ready for execution; runtime and compatibility claims remain unverified until tests are run.
