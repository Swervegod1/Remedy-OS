# REMEDY-AEGIS OS · Stage 3 engineering plan
S26 Ultra / AEGIS Home / Departments 8 and 5 · 18 December 2026  
Baseline [Stages 1–2](REMEDY-AEGIS-S26-Spec.md) · PLAN only

## First release decision

Ship a reversible Android launcher with a complete offline lesson. Prove that a family can put the phone down, measure three objects and explain the relationship the following day. A fresh install with preloaded content must complete this flow without a login, internet, VM, home node or electronics kit. Optional capabilities earn separate test results.

**Reference journey** · Pick a partner → hear a question → take a printed measuring guide → let the display sleep → measure two cans → return by touch → confirm recognized measurements → explain the pattern → predict a third circumference → save locally → revisit tomorrow without hints. Department 5 supplies the cited offline lesson and PDF. Department 8 accepts a calibrated sensor reading alongside the ruler. Neither a timer nor a sensor reading awards mastery.

## Architecture decisions

| Component | Planned boundary | Failure behavior |
|---|---|---|
| Android host | Kotlin/Compose HOME activity, system camera handoff, pen input and user-started microphone service. Keep One UI available as alternate Home. | Restore stock Home without erasing records. No bootloader changes. |
| Shared domain | Rust library behind narrow JNI bindings on Android and native Slint on Debian/Wayland. Deterministic state transitions, rubric, permissions and event validation. | Fall back to printed guide and checkpoint. A model cannot change its own grading rules. |
| Offline content | Versioned manifest for lessons, licensed Kiwix/Kolibri extracts or references, model files, language and hashes. Use local import with manifest validation. | Reject damaged packs, retain last verified version and ship one bundled lesson. |
| Evidence | Separate handwriting and print recognition. OpenCV checks planar calibration. Whisper.cpp, llama.cpp and Piper load on demand. | Typed input, local recorded prompts and deterministic hints remain available. Flag degraded voice or OCR separately. |
| Device vault | SQLCipher per profile, Android Keystore wrapping, encrypted files, no raw audio retention. Owner selects exports. | No plaintext downgrade. Recovery drill before real family data. |
| Optional bridge | Separate Android network client, paired hub, scoped MCP tools and signed receipts. Default off. | Any missing identity, entitlement or approval leaves the request local. |

## Sequence and exit gates

| Gate | Prerequisite | Evidence required to advance |
|---|---|---|
| G0 · Baseline | Exact phone build and donated ProDesk inventory | Record stock lesson time, display time, recall and battery. Capture Terminal/AVF, pen, camera, USB, RAM and thermal capabilities. Mark each unavailable or untested explicitly. |
| G1 · Shared lesson | G0 inventory for each target | Same versioned fixtures on Android and ProDesk return identical pass, hint, disputed, cancel and resume results. A failed VM probe redirects desktop testing to ProDesk. |
| G2 · Home pilot | G1 | Complete the reference journey in airplane mode. Verify encrypted restart, no AEGIS network attempts, no duplicate mastery and no blocked emergency access. |
| G3 · Departments 5 + 8 | G1, then integrate with G2 | Open a locally generated worksheet with correct units and source. Accept calibrated USB evidence, reject malformed or stale samples, unplug mid-task and finish manually. |
| G4 · Offline evaluation | G2 + G3 | Meet the comparative trial below. Publish separate pass/fail results for voice, handwriting, physical sensor and display capabilities. |
| G5 · Optional NEXUS | Stable local event contract and separate pairing consent | Pass isolation, resource, quota, approval and recovery tests below. G5 does not block offline release. |

**Parallel development** · After agreeing on the fixture format, exercise the same tutor on ProDesk Linux and Android independently. Test the phone VM for Debian boot, disk growth/reclaim, checksummed exchange and GUI presentation individually. A native ProDesk pass cannot certify the phone VM.

## Contracts for Stage 4

- **Lesson v1** carries ID, locale, content hash, sources, materials, ordered prompts, printable layout, rubric version and accessible alternative. Department 5 drafts from curated local references. Require adult review before adding generated lessons to the shared catalog.
- **Observation v1** carries lesson and attempt IDs, method, value, unit, calibration ID, uncertainty, timestamp and confirmation. Department 8 starts with a simulated serial fixture followed by one available USB board. Reject duplicate sequence numbers, invalid units and unknown devices. Read-only in Home.
- **Session v1** carries owner, session ID, revision, state, rubric hash, confirmed screen-off seconds, evidence references and decision. Commit state and consented outbox entry atomically. On reboot resume paused. With sync off create no transfer record.
- **Assessment** uses 40 points for measurement, 40 for reasoning and 20 for transfer. Require ≥80 plus accepted reasoning and both C/D ratios within 5% of π. Route uncertain or disputed evidence to human review. A passing score alone cannot override a failed prerequisite.
- **Action v1** binds actor, destination, digest, provider scope, $0 limit, single-use nonce and five-minute expiry. APPROVAL_MODE=true. Reconfirm changed scope. Never replay ambiguous effects.

## Release evidence

Compare two matched seven-day blocks, stock One UI and AEGIS Home, using different equivalent lessons. Counterbalance order across participants. Record participant count, withdrawals, raw task counts, active minutes, confirmed screen-off intervals, next-day independent correct explanations and battery per completion. A zero denominator is unscored. Do not count abandoned tasks as wins.

**Target** · At least 20% less active display time, no decrease in completion rate or unaided recall, no increase in battery per completion, zero missed emergency test alerts. Track comfort and bedtime disruptions separately. Small pilots inform design only. No claim of medical benefit, ten-year life or panel behavior without corresponding evidence.

**Governor checks** · Test New York quiet-hour boundaries and DST, revoked health access, manual override, optional haptics, thermal throttling and stop, emergency bypass and no unsolicited microphone restart. Assess measured panel refresh, PWM, Privacy Display, external screens and camera features independently. No forced 1 Hz requirement for the launcher.

**Evidence format** · Future scripts/verify_compatibility.py consumes signed phone self-test and host reports. Record build, fixture hash, expected and observed values, units, timestamp and evidence digest. Missing required results block release. Optional skipped checks cannot support feature claims. All device and service checks remain unrun.

## Optional mesh and rollback

1. Keep business traffic on private LAN with mutual TLS or existing self-hosted WireGuard. Personal Tailscale only for eligible private use. No API keys needed for G0–G4.
2. On Windows 11 use WSL2 native Linux storage, 20 GB RAM and 8 GB swap. Measure default two-container peak below 2 GB. Serialize heavy work with host lock and Redis lease in mesh mode. Stop on lease loss. Enforce 4.5 GB VRAM cap including context.
3. Before cloud use, validate the proposed DDL in a disposable project. Require cross-owner denial, scoped writer grants, revision conflict handling, tombstone recovery and replay rejection. No raw child evidence, voice or health exports.
4. Test routing with simulated quota exhaustion, two 429 responses, one half-open probe and four total attempts. Unknown cost blocks dispatch. No paid fallback, automatic keep-alive or live cloud probes enabled by this plan.
5. On failure disable pairing, revoke the peer, cancel pending effects and retain encrypted local records. Restore the last verified content pack. Test export and restore on a disposable profile before migrating real records.

**Deferred scope** · Academy, Senior, Field and Creator follow the Home evaluation. Departments 1–4 and 6–7 follow the approval and isolation gates. Custom ROM feasibility requires a separate decision.

**Next authorization** · Stage 4 TASKS will translate these gates into dependency-ordered work items. Stage 5 IMPLEMENT requires separate approval.
