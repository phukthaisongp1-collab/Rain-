# RAIN — Initial Development Plan

## 1. Project Goal

RAIN is a new Android web browser application that will study and combine suitable capabilities from two research prototypes:

- `RAIN-Research-Full.zip`
- `GreenTuber-Research-Full.zip`

The primary product goal, set by the owner, is for RAIN to combine the capabilities of both prototypes into one Android application and achieve functional capability parity with both:

- `RAIN-Research-Full.zip`
- `GreenTuber-Research-Full.zip`

Parity means identifying and delivering the relevant user-facing capabilities and workflows found in both prototypes, except for advertising, paid membership, monetization, or other explicitly excluded systems. RAIN does not need to reproduce the prototypes' branding, proprietary visual assets, or internal implementation if a different implementation delivers equivalent or better functionality.

The research phases establish an evidence-based feature inventory and behavior baseline. Missing, inaccessible, legally restricted, or technically infeasible capabilities must be documented with their impact and a practical alternative rather than silently omitted.

## 2. Non-Negotiable Product Rules

The following systems are out of scope and must not be included in RAIN:

- Advertising of any kind, including banner, interstitial, and video ads.
- VIP, Premium, paid membership, or subscription tiers.
- In-app purchases, payment, credit, or top-up systems.
- Feature locks or access restrictions based on a paid membership level.
- Advertising, monetization, or membership SDKs, services, APIs, and related code.

All product features included in RAIN are intended to be available without paid membership. Removing these systems must not accidentally remove unrelated functionality.

## 3. Development Approach

Use a reverse-engineering-first workflow:

1. Inspect the supplied research archives and identify their actual contents.
2. Trace code paths and runtime behavior instead of relying only on class or file names.
3. Record evidence, dependencies, inputs, outputs, and limitations.
4. Compare overlapping components and identify integration risks.
5. Select an architecture and integration strategy based on verified findings, maintainability, compatibility, security, and the parity goal.
6. Record significant technical decisions and their evidence, then proceed with implementation within the owner's stated product constraints.

Do not assume that decompiled code is equivalent to an original, complete Android source project. Record missing source, build configuration, resources, native libraries, or unavailable runtime behavior as explicit limitations.

## 4. Work Phases

### R1 — RAIN-Research Analysis

Study `RAIN-Research-Full.zip`.

Inspect and document, where present:

- Project and package structure.
- Activities, fragments, services, receivers, and providers.
- Browser and WebView behavior.
- Tab and navigation handling.
- Download flow and file handling.
- Media playback flow and lifecycle.
- Local storage, preferences, and persistence.
- Third-party libraries, SDKs, permissions, and network calls.
- Advertising and membership-related code to exclude.

**Deliverable:** RAIN-Research source inventory, component map, behavior traces, dependency inventory, and open questions.

**Completion gate:** Findings are supported by inspected files or reproducible behavior. Unknowns are explicitly marked; no assumptions are reported as verified facts.

### R2 — GreenTuber-Research Analysis

Study `GreenTuber-Research-Full.zip`.

Inspect and document, where present:

- Project and package structure.
- Search and content discovery flow.
- Extractor and stream selection behavior.
- Player, playback service, and queue behavior.
- Download manager and file handling.
- Background work and lifecycle handling.
- Local storage, preferences, and persistence.
- Third-party libraries, SDKs, permissions, and network calls.
- Advertising, VIP, subscription, and monetization code to exclude.

**Deliverable:** GreenTuber source inventory, component map, behavior traces, dependency inventory, and open questions.

**Completion gate:** Findings are supported by inspected files or reproducible behavior. Unknowns are explicitly marked; no assumptions are reported as verified facts.

### R3 — Cross-Prototype Comparison

Compare the R1 and R2 findings.

Classify each relevant capability as:

- Candidate to reuse or adapt from RAIN-Research.
- Candidate to reuse or adapt from GreenTuber-Research.
- Overlapping capability requiring one chosen implementation.
- Integration adapter or interface that may be required.
- Not suitable for RAIN.
- Unverified and requiring further investigation.

Check API compatibility, Android lifecycle, background execution, storage ownership, network behavior, permissions, dependency and license provenance.

**Deliverable:** Integration mapping, capability parity matrix, dependency conflict report, risk register, and unresolved decisions.

**Completion gate:** Every discovered capability is classified and accounted for. Each integration decision has a documented reason, dependencies, and verification plan.

### R4 — RAIN Architecture and Specification

Prepare the proposed RAIN architecture using the verified R1–R3 findings.

Define and document:

- Application structure and module/package boundaries.
- Browser, discovery/extraction, player, and download responsibilities.
- Communication and data-flow contracts between components.
- Lifecycle, background work, and error handling.
- Storage and persistence boundaries.
- Permissions, network security, and privacy expectations.
- Build configuration and supported Android versions.
- Test strategy and acceptance criteria.
- Explicit exclusion checks for advertising, VIP, subscriptions, payments, and monetization.

**Deliverable:** RAIN architecture document and implementation work orders.

**Completion gate:** The architecture, feature mapping, exclusions, and acceptance criteria are documented. The developer may make routine technical decisions under the delegated authority; seek the owner's decision only where a product-level choice, a conflict with an explicit constraint, or a separately reserved approval is involved.

### R5 — Implementation and Verification

Implement only the approved work orders.

For each component:

1. Implement the approved scope.
2. Add or update relevant automated tests.
3. Verify build and runtime behavior.
4. Check integration with the other approved components.
5. Scan dependencies and code for excluded advertising and monetization systems.
6. Report test evidence, known limitations, and remaining work.

**Deliverable:** Working RAIN application, test evidence, and implementation report.

**Completion gate:** Acceptance criteria for the relevant work order pass with recorded evidence. Do not claim a feature is complete without verification.

## 5. Working Rules

- Treat this plan as the initial project roadmap; detailed architecture and implementation specifications are produced after research.
- Do not modify the two research archives as part of analysis.
- Do not copy or reuse code without checking its origin, license, and applicable terms.
- Preserve attribution and license notices where required.
- The owner has delegated discretion to the developer to choose development approaches, architecture, implementation details, and technical problem-solving methods in pursuit of the stated capability-parity goal.
- Exercise that discretion with evidence, maintainability, security, compatibility, and the non-negotiable product rules in mind; record material technical decisions.
- Do not change the product goal or override explicit owner constraints.
- Ask for clarification only when a requirement is materially ambiguous, conflicts with an explicit constraint, or requires a product-level decision outside the delegated technical authority.
- Keep research findings separate from assumptions and recommendations.
- Do not create release APKs, change signing configuration, or publish releases without explicit approval.

## 6. Current Status

| Phase | Status |
|---|---|
| R1 — RAIN-Research Analysis | Not started |
| R2 — GreenTuber-Research Analysis | Not started |
| R3 — Cross-Prototype Comparison | Not started |
| R4 — RAIN Architecture and Specification | Not started |
| R5 — Implementation and Verification | Not started |

**Next action:** Begin R1 by inventorying the RAIN-Research archive and tracing its main application flows.

## 7. Owner Mandate: Capability Parity and Delegated Technical Authority

The owner explicitly sets the following project mandate:

**RAIN must provide capabilities equivalent to the combined capabilities of both research prototype applications in one unified Android app.** This is the primary success criterion for the project. A basic browser or a partial feature port is not sufficient.

The developer is authorized to use independent technical judgment to:

- Choose the development approach, architecture, libraries, and implementation techniques that best achieve the mandate.
- Decide whether a capability should be reused, adapted, replaced, or reimplemented after examining its code, behavior, compatibility, and license.
- Design integration boundaries and resolve technical conflicts between the prototypes.
- Investigate, diagnose, and fix implementation, build, runtime, compatibility, and integration problems.
- Determine implementation order and testing methods, provided the capability-parity goal and explicit project constraints are preserved.

Routine technical decisions do not require repeated owner approval. The developer must document material decisions and their rationale, and must ask the owner only when a matter changes the product goal, conflicts with an explicit owner constraint, requires a product-level preference not already specified, or falls under a separately reserved approval.

### Capability-Parity Verification

Maintain a capability inventory and parity matrix derived from inspected evidence in both prototypes. For every discovered user-facing capability or workflow, record:

- The prototype and evidence where it was found.
- Expected user-visible behavior and relevant inputs/outputs.
- Whether RAIN implements an equivalent capability.
- Dependencies, integration points, and applicable limitations.
- Verification method and test result.
- Any justified exclusion or alternative, with its impact documented.

A capability is not considered complete merely because a similarly named screen, class, or button exists. It must perform the corresponding user workflow and pass its defined verification. Unknown or inaccessible behavior must remain marked as unverified until investigated.

### Fixed Boundaries

Delegated technical authority does not authorize the developer to:

- Reintroduce advertising, VIP/Premium membership, subscriptions, in-app purchases, payments, credits, or paid feature restrictions.
- Ignore applicable licenses, attribution requirements, security, or privacy obligations.
- Change the owner's product goal or silently drop prototype capabilities.
- Change signing credentials or release configuration, create official release APKs, or publish releases without the owner's explicit approval.

## 8. Progress Recording and Cross-Agent Handoff

Every meaningful research, implementation, debugging, testing, or decision-making session must be documented in `docs/WORK_LOG.md` before the session is considered handed off.

The work log is the durable continuity source for future AI agents and developers. Keep it synchronized with the actual repository state. Each entry must capture the objective, starting commit and branch, files and code paths inspected, evidence, exact changes, technical decisions and rationale, tests/builds and their actual results, limitations/blockers, current phase status, next concrete actions, and relevant commit/file links.

Never record an unrun test as passed, infer unseen archive contents, fabricate paths or command output, or mark a phase complete before its completion gate is met. Explicitly label unknown or unverified information. Update the work log in the same session as the work; update this plan too when phase status, scope, dependencies, or acceptance criteria change.

A handoff to another AI/developer must be possible using repository documentation alone, without depending on prior chat history. The next agent must read `docs/WORK_LOG.md` and this plan before continuing.

## 8. Progress Recording and AI Handoff

Detailed continuity records are mandatory. Maintain `docs/WORK_LOG.md` as the chronological source of truth for work performed, current state, evidence, decisions, issues, verification, and next steps.

At every meaningful checkpoint, update the work log with:
- Date/time, task scope, branch, and starting commit.
- Exact files, archive paths, classes, functions, and resources inspected.
- Exact files changed and a concise description of each change.
- Technical decisions, alternatives, and rationale.
- Tests/builds/runtime checks actually run, environment, commands, and results.
- Errors, attempted fixes, unresolved blockers, risks, and limitations.
- Current phase/task status and the next concrete action for a successor.
- Commit SHA and links where available.

Keep verified facts separate from inferences and unknowns. Never fabricate evidence or report a test as passed if it was not run. Preserve prior history by appending entries; correct inaccurate history with an explicit correction entry. Any AI/developer taking over must read both this plan and `docs/WORK_LOG.md` before making changes.

