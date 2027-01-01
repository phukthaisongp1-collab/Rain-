# RAIN

RAIN is an on-device Android browser and media hub combining the user-facing capabilities identified in the RAIN-Research and GreenTuber-Research prototypes.

## Project status

- R1 — Prototype research: complete at static-source analysis level.
- R2 — GreenTuber research: complete at static-source analysis level.
- R3 — Capability parity and integration mapping: complete at static-source comparison level.
- R4 — Architecture and specification: complete.
- R5 — Implementation and verification: in progress; initial build scaffold only.

See:
- [Development Plan](docs/DEVELOPMENT_PLAN.md)
- [R3 Capability Parity Matrix](docs/research/R3_CAPABILITY_PARITY_MATRIX.md)
- [RAIN Architecture](docs/architecture/RAIN_ARCHITECTURE.md)
- [Core Contracts](docs/architecture/CORE_CONTRACTS.md)
- [R5 Work Orders](docs/WORK_ORDERS.md)
- [Work Log](docs/WORK_LOG.md)

## Initial build baseline

- Application ID: com.rain.browser
- Version: 1.0.0 (initial versionCode 1)
- minSdk: 23
- compileSdk / targetSdk: 36
- Kotlin: 2.5.0
- Android Gradle Plugin: 9.4.1
- Gradle: 9.6.1
- JDK: 17

RAIN is a new application and repository created on 2027-01-01. There is no prior RAIN APK, installed base, signing certificate or database to inherit. The first install uses versionCode 1. RAIN will use its own signing identity for a future explicitly approved release.

## Build and test

Install JDK 17, Android SDK platform 36 and Gradle 9.6.1, then run:

```sh
gradle :app:assembleDebug
gradle :app:testDebugUnitTest
```

GitHub Actions runs the same debug-only build and unit-test tasks. No official/release APK is produced or published by this workflow.

Gradle Wrapper launchers and checksum-pinned properties are committed. CI generates the official 9.6.1 wrapper, verifies its JAR SHA-256 (`497c8c2a7e5031f6aa847f88104aa80a93532ec32ee17bdb8d1d2f67a194a9c7`), and commits it to `main` after successful build, unit tests and monetization exclusion scans.

## Product constraints

All RAIN features are free. Do not add advertising, ad attribution, analytics for monetization, VIP/Premium, paid memberships, paid subscriptions, billing, in-app purchases, payments, credits, top-ups or paid feature locks.

Do not reuse decompiled prototype code or native binaries without exact provenance and license clearance. Preserve third-party content restrictions; RAIN must not bypass private, paid, age-restricted or geographically restricted content.
