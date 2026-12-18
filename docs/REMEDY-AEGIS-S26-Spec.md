# REMEDY-AEGIS OS  ·  S26 Ultra + NEXUS
**01 SPECIFY / 02 CLARIFY**  ·  America/New_York  
*Technology that teaches you to live beyond the screen.*

Review edition. All file paths below identify proposed contracts. No app, migration, deployment, scheduled job or device test has run. PLAN → TASKS → IMPLEMENT remain gated.

## 1 · Mobile blueprint

**Primary outcome** = independently completed physical tasks with a correct explanation per hour of active screen time. Report raw counts too. Compare matched 7-day blocks on the same handset, counterbalance order across participants, hold workload, brightness, network and accessibility settings constant. Proposed pass requires ≥20% less active display time with equal or better completion and next-day unaided recall, zero missed emergency alerts, zero offline network attempts by AEGIS and no worse battery consumption per completed task. Record comfort ratings, bedtime interruptions and withdrawals separately. No medical or superiority claims from these proxies.

| Boundary | Contract | Missing capability |
|---|---|---|
| Android host | Retain signed One UI, verified boot, updates and Samsung camera. Separate offline launcher without Internet permission from optional paired sync client via signature-protected IPC. No broad accessibility control. | AOSP is a separate research target pending exact SKU unlock, signed recovery, modem, emergency calling, camera, pen and display parity. |
| Linux workspace | Probe Terminal availability, AVF guest boot, Debian release, storage growth/reclamation, explicit file exchange and GUI separately. Rust/Slint via Wayland inside guest, Qt/QML optional. DeX presents a supported window. No shared secrets. | Run same lessons and Wayland UI on donated HP ProDesk Linux in parallel. Phone lessons never depend on VM or PC. |
| Paper + Natural Light | Render monochrome page once, invalidate on input, no animated transitions. Ambient lux with hysteresis, manual contrast/warmth override. Test USB-C display negotiation with reflective LCD, E-Ink and projector. Single-page redraw on external displays. | Frame-rate preference only. Privileged compositor target requests lowest supported static mode, restores interactive rate on touch. Verify actual 1 Hz panel behavior separately from app FPS. Measure modulation across brightness levels with photodiode. No universal PWM-safe setting. |
| Privacy + attention | Configure Samsung Privacy Display for selected lesson, approval and private apps. Exams require instructor supervision. Static catalog, explicit Next, manual media start, no badges or ranking. Batch routine cues at 09:00 and 17:00. | No third-party feed semantics inferred from pixels. Managed-device allowlisting required for broader enforcement. Privacy Display cannot protect cast output. Suppress private casting. |
| Pen + camera | Keep vector strokes, recognize locally with handwriting/math model, use Tesseract for print. Show transcription for correction. OpenCV uses known ruler in same plane, perspective correction and uncertainty bounds. | Query depth stream before use, assume no ToF. Preserve stock Horizontal Lock and visually lossless APV via camera handoff. Test account-free USB webcam enumeration separately. |
| Voice + calls | User starts microphone foreground session while visible, then screen may sleep. Push-to-talk → whisper.cpp → local intent or llama.cpp → Piper/Kokoro. Release stops capture. Local call-screening role uses downloaded lists and available caller metadata. | No S Pen Bluetooth Air Actions. Test foreground volume keys, headset and side-key shortcut. Pen contact resumes in foreground. Offer system privacy controls, no physical kill-switch claim. No live call audio dependency. Airplane mode tests use simulated calls. |
| Connection + sovereignty | Co-present family quests, printable PDFs, QR challenge codes and opt-in paired local transfer with fingerprint confirmation. USB host grants per board, allowlisted serial readings from Arduino, ESP32 or RP2040. | With radios off use paper, QR or USB. Require confirmation for actuator changes. Offline ZIM and Kolibri content preloaded and license-checked. |

### Four governors

1. **Circadian** · 22:00–07:00 local, including DST. Warm paper, silent routine queue, optional screen break. Preserve alarms, emergency access and designated family calls. Health Connect sleep and HRV read separately by consent. Optional pulsr-bridge only after provenance review. A user-defined signal can suggest a break, never infer a diagnosis or force lockout. Missing or stale data uses schedule only.
2. **Effort** · Default Socratic. Plain English gives one concrete step with teach-back. Execution requires verified operator, scoped action and approval. Emergency guidance bypasses tutoring.
3. **Longevity** · Offer OEM 80% protection where available. Log charge, thermal status and exposed battery/storage indicators. Moderate heat halves inference budget, severe stops inference until below moderate for five minutes. Field suppresses background sync. Test 48 h scripted duty cycle. Ten years is a repair, replacement, export and security-support objective.
4. **Acoustic** · Optional local noise suppression, ephemeral PCM, adjustable haptics, no automatic playback. Driving suspends demonstrations, grading and approvals. No unsolicited microphone wake.

## 2 · Socratic and Reality Mode

```mermaid
flowchart TD
 A[Request] --> B{Effort}
 B -->|Socratic| C[Ask and assign]
 B -->|Plain English| D[Speak one step]
 D -->|Practice| C
 D -->|Done| Z[End]
 B -->|Execution| E[Preview exact action]
 E --> F{Valid approval}
 F -->|No| Z
 F -->|Yes| G[Dispatch once and audit]
 C --> H[Save checkpoint and go dark]
 H -->|User returns| I[Capture evidence locally]
 I --> J{Evidence and reasoning}
 J -->|Unclear| K[Recapture or human review]
 K --> I
 J -->|Incomplete| L[One targeted hint]
 L --> H
 J -->|Pass| M[Commit mastery locally]
 M --> N{Sync consent}
 N -->|No| Z
 N -->|Yes| O[Encrypted outbox]
 O -->|Paired and online| P[Merge and acknowledge]
```

**Transition rules** · Persist state, UUID, revision, rubric and elapsed active interval before sleep. Rootless dark mode releases keep-awake and allows normal timeout. Count confirmed screen-off intervals only. Timer never proves work or reopens the display. Resume after reboot paused. Cancel, emergency or permission loss from any state stops capture and pending dispatch, preserves an ungraded checkpoint. After two hints offer a smaller task, review or exit. Human review may approve, request retry or leave ungraded. No mastery from OCR confidence alone.

**Worked acceptance case** · Ask how a string around a can relates to its width. Measure two cans, label units and explain the ratio. Compare C/D with π within 5% for both after transcription confirmation. Require a consistent explanation of scaling and measurement error. Score 40 measurement + 40 reasoning + 20 transfer to a third object. Pass ≥80 with both measurements and reasoning accepted. Ambiguous geometry or disputed reasoning goes to review. Keep answer key hidden until mastery.

| Profile | Practice → evidence |
|---|---|
| Home | Partners alternate measuring and explaining → individual teach-back |
| Academy | Printed worksheet → pen/photo rubric and instructor adjudication |
| Senior | Large text and spoken steps → oral teach-back or assisted demonstration |
| Field | Offline manual → physical checklist and optional USB readings, skip unsafe tasks |
| Creator | CAD dimension → calibrated part measurement and tolerance explanation |

**Approval invariant** · APPROVAL_MODE=true. Outreach, publication, money, property, heavy render, quota-sensitive runs and external execution require a fresh local confirmation bound to actor, destination, exact payload digest, provider set, cost ceiling $0, expiry ≤5 min and single-use nonce. Verify at hub immediately before effect, consume atomically, retain signed receipt. Changed scope or expiry returns to preview. Unknown outcome requires reconciliation, never blind replay.
## 3 · Edge and cloud data contract

**Edge authority** · SQLCipher SQLite with random database key wrapped by Android Keystore. Separate per-profile keys, encrypted attachments and journal, no plaintext backups. Pair by scanning public-key fingerprints in person. Encrypted recovery export under user-held recovery key. Losing both keys loses data.

| SQLite relation | Fields beyond UUID primary key |
|---|---|
| profiles | mode, consent_epoch, sync_enabled default false, timezone |
| lessons | profile_id, rubric_json, content_id, version |
| learning_sessions | lesson_id, state, revision, evidence_ref, score, screen_off_ms, checkpoint, completed_at |
| content_catalog | engine (Kiwix ZIM or Kolibri channel), local_uri, version, sha256, license, verified_at |
| artifacts | session_id, encrypted_path, sha256, retention_until |
| sync_outbox | op_id unique, entity, row_id, base_revision, sealed_payload, attempts, next_try, consent_epoch |
| sync_cursor | peer_id, entity, last_verified_revision, receipt_hash |
| approvals | nonce unique, actor, digest, expiry, consumed_at, receipt |

Foreign keys on, index sessions by lesson and outbox by next_try. Content engines retain their own formats. Preflight offline search and lesson playback before Field use.

**Merge** · No consent means no upload queue. With consent, commit record and outbox together. Paired phone → authenticated hub → HTTPS provider API. Seal payload with authenticated encryption, fresh nonce and owner/table/id/revision as associated data. Device signs operation. Hub checks signature and consent epoch. Insert once by UUID or compare-and-swap revision. Same digest acknowledges duplicates. Divergence creates a local review copy. Preserve tombstones until all peers acknowledge. Reconcile via paginated ID/revision snapshots after reconnect. Revocation clears unsent items and rotates future keys. Existing cloud deletion is a separate confirmed action. Cloud is canonical only for acknowledged replicas. Raw health, child evidence, call details and voice stay local. Clear routing columns reveal metadata. Embeddings are searchable only for explicitly public material.

### supabase/schema.sql · proposed fresh-project DDL

Requires Supabase auth and pgvector with halfvec support in extensions. One owner per row. Private business fields, content, rules, evidence summaries and URIs live in sealed envelopes. Hub-only operational writes use a separately provisioned restricted writer, never a phone service key. Cloud records cannot authorize execution.

```sql
begin;
create extension if not exists vector with schema extensions;
set local search_path = public, extensions;
create table memory_facts (
 taxonomy text not null check(taxonomy in ('world','experience','observation')),
 namespace text not null default 'global', public_index boolean not null default false,
 embedding halfvec(384), check(public_index or embedding is null));
create index facts_cos on memory_facts using hnsw(embedding halfvec_cosine_ops);
create table reflexio_rules (domain text not null, active boolean not null default true);
create table agent_tasks (
 department smallint not null check(department between 1 and 8),
 status text not null default 'backlog' check(status in
 ('backlog','queued','in_progress','awaiting_approval','done','failed','cancelled')),
 requires_approval boolean not null default true,
 retry_count smallint not null default 0 check(retry_count between 0 and 3));
create table quota_ledger (
 provider text not null, metric text not null, window_start timestamptz not null,
 used bigint not null default 0, reserved bigint not null default 0,
 cap bigint not null, last_429_at timestamptz,
 check(used>=0 and reserved>=0 and used+reserved<=cap));
create table learning_sessions (
 profile text not null check(profile in ('home','academy','senior','field','creator')),
 verification_method text check(verification_method in
 ('camera_opencv','s_pen_ocr','voice_reasoning','sensor_io','human')),
 mastery_score numeric(5,2) check(mastery_score between 0 and 100),
 off_screen_seconds integer check(off_screen_seconds>=0), completed_at timestamptz);
create table leads_crm (category text not null, status text not null default 'draft');
create table real_estate_deals (lead_id uuid, stage text not null default 'draft');
create table media_assets (bucket_prefix text not null check(bucket_prefix in
 ('raw','renders','streetwear','3d-assets','products-pdf','analog-classroom')), object_id uuid not null);
create table aeo_datasets (brand text not null, version integer not null check(version>0));
create table venture_ideas (idea_type text not null, status text not null default 'indexed');
create table finance_ops (record_type text not null, due_on date, alert_sent boolean default false);
create table app_events (app_name text not null, event_name text not null);
create table action_receipts (nonce uuid not null, consumed_at timestamptz not null);
do $ddl$
declare t text;
begin
 foreach t in array array['memory_facts','reflexio_rules','agent_tasks','quota_ledger',
 'learning_sessions','leads_crm','real_estate_deals','media_assets','aeo_datasets',
 'venture_ideas','finance_ops','app_events','action_receipts'] loop
 execute format('alter table public.%I
 add id uuid not null default gen_random_uuid(),
 add owner_id uuid not null default auth.uid() references auth.users(id),
 add revision bigint not null default 1 check(revision>0),
 add sealed bytea not null, add deleted boolean not null default false,
 add created_at timestamptz not null default now(),
 add updated_at timestamptz not null default now(),
 add primary key(owner_id,id)',t);
 execute format('create index on public.%I(owner_id,updated_at,id)',t);
 execute format('alter table public.%I enable row level security',t);
 execute format('revoke all on public.%I from public,anon,authenticated',t);
 execute format('grant select on public.%I to authenticated',t);
 execute format('create policy own_read on public.%I for select to authenticated
 using (owner_id=(select auth.uid()))',t);
 if t not in ('quota_ledger','action_receipts','agent_tasks') then
 execute format('grant insert,update on public.%I to authenticated',t);
 execute format('create policy own_insert on public.%I for insert to authenticated
 with check(owner_id=(select auth.uid()))',t);
 execute format('create policy own_update on public.%I for update to authenticated
 using(owner_id=(select auth.uid())) with check(owner_id=(select auth.uid()))',t);
 end if;
 end loop;
end $ddl$;
alter table real_estate_deals add foreign key(owner_id,lead_id) references leads_crm(owner_id,id);
create unique index quota_window on quota_ledger(owner_id,provider,metric,window_start);
create unique index receipt_once on action_receipts(owner_id,nonce);
create unique index object_once on media_assets(owner_id,object_id);
create index task_queue on agent_tasks(owner_id,status,department);
create index lesson_history on learning_sessions(owner_id,completed_at);
create index due_dates on finance_ops(owner_id,due_on);
commit;
```

Writer must explicitly advance revision and updated_at. RLS isolates accounts, not devices within one account. Require signed changes before applying locally. Keep operational writer disabled until grant and cross-owner tests pass. Compute deal spread locally only if both values exist. Mirror reviewed rules to rules/reflexio.md.

**Redis** · queue:{owner}:dept:{1..8}, events:{owner}, rate:{provider}:{window}, breaker:{provider}:{model}, lock:local_heavy_worker. Only opaque IDs. Acquire SET NX PX 90000 with random token, renew every 30 s and release by atomic token comparison. Require host file lock too. Stop worker on lease loss, wait for process exit before releasing host lock. In mesh mode Redis outage blocks heavy work. Explicit standalone mode uses host lock only. Event-driven wakes, durable task reconciliation on reconnect, idle commands <5% of verified allowance.

**R2** · Private bucket nexus-private, each of the six DDL prefixes followed by /ownerUUID/objectUUID/version. Encrypt before upload, verify digest before registry commit. No public list or automatic publishing.

**Budget** · Treat 500 MB SQL, 250 MB Redis, 500k monthly commands and 10 GB R2 as proposed upper bounds. Use the lower of these and verified account allowances. Reserve storage, requests, operations, compute and transfer before work. Stop at 80% or unknown usage. Disable metered services without enforceable zero spend. No guarantee of permanent free plans. Existing hardware, power and connectivity excluded.

**.github/workflows/supabase-health.yml** · Proposed opt-in schedule fragment only. Daily UTC trigger checks elapsed time since last successful read. Run at ≥120 h with approved maintenance scope and free allowance. Read public project health only, no privileged key, log status and timestamp. No promise of pause prevention. Accept pause if provider rules disallow synthetic traffic.

```yaml
on:
  schedule:
    - cron: '0 6 * * *'
  workflow_dispatch: {}
permissions:
  contents: read
```

## 4 · Windows 11 home node

i5-10400F / 32 GB / GTX 1660 6 GB → WSL2 Ubuntu 24.04. Use Docker Desktop only where license permits free use, otherwise Linux Docker Engine. Keep all workloads and volumes on Linux filesystem. No /mnt/c heavy I/O.

**%UserProfile%\\.wslconfig**
```ini
[wsl2]
memory=20GB
swap=8GB
processors=8
networkingMode=mirrored
[experimental]
autoMemoryReclaim=gradual
sparseVhd=true
```

**~/nexus-os/** · .gitattributes contains `* text=auto eol=lf`. Gitignore secrets/ and all scratch data. Store API keys only in secrets/api-keys.json (0600, directory 0700), broker only the required credential per operation. No shared env file.

| Relative paths | Responsibility |
|---|---|
| config/models.json, supabase/schema.sql, scripts/verify_compatibility.py | Routing, migration proposal and future verifier |
| protocols/{SOUL,AGENTS,USER,HEARTBEAT,ALERTS}.md, rules/reflexio.md | Operator scope, incident and correction records |
| mcp-hub/, openclaw/, aegis-mobile/, analog-desktop/ | Authenticated tools, gateway, Android and Linux clients |
| departments/dept1…dept8/ | 1 lead/realty drafts · 2 AEO datasets · 3 graphics/CAD · 4 cinema/audio · 5 venture research · 6 finance/operations · 7 distribution · 8 sensor I/O |

**docker-compose.yml** · Review template. Build contexts and verified image digests pending. Resolve JOB_DIR to a newly created /tmp/nexus-scratch/<job_uuid> only. Reject symlinks. Never mount parent or Docker socket.

```yaml
x-job: &job
  restart: "no"
  read_only: true
  network_mode: none
  cap_drop: [ALL]
  security_opt: ["no-new-privileges:true"]
  user: "10001:10001"
  volumes: ["${JOB_DIR:-/tmp/nexus-scratch/disabled}:/workspace"]
  tmpfs: ["/tmp:size=64m"]
services:
  hub:
    build: ./mcp-hub
    mem_limit: 768m
    ports: ["127.0.0.1:8765:8765"]
    restart: unless-stopped
  gateway:
    build: ./openclaw
    mem_limit: 1024m
    depends_on: [hub]
    volumes: ["./protocols:/app/protocols:ro","./rules:/app/rules:ro"]
    restart: unless-stopped
  freehand:
    <<: *job
    build: ./workers/freehand
    profiles: [sandbox]
    mem_limit: 2048m
  media:
    <<: *job
    build: ./departments/dept4
    profiles: [media]
    mem_limit: 4096m
  libredesk:
    <<: *job
    build: ./workers/libredesk
    profiles: [ops]
    mem_limit: 512m
  firecrawl:
    <<: *job
    build: ./workers/firecrawl
    profiles: [ops]
    mem_limit: 1536m
```

Core caps total 1,792 MiB excluding VM and engine. Gateway exec default deny, allow named typed tools only. Host supervisor starts one approved job at a time, terminates after 300 s idle and removes container. Ops entries are disabled placeholders pending DB and brokered network dependencies. Validate FreeHand, sculta-mcp and pulsr-bridge identities before installation.

**Pairing** · Personal phone → Tailscale device grant → tailnet-only HTTPS reverse proxy on host → loopback hub → scoped MCP tools. Verify loopback forwarding across WSL first. No Funnel, public port, unauthenticated SQL, ADB or scrcpy by default. For business use an existing private LAN with mutual TLS or self-hosted WireGuard where reachable at zero cost. Otherwise stay offline. Cloud APIs are separate HTTPS hops. Sign task ID, input digest, worker identity, model/version and output digest. Reject altered or replayed receipts.

## 5 · Routing and verification

**config/models.json** · Candidate IDs only, resolve against current free catalogs and license terms before enabling.

```json
{
  "APPROVAL_MODE": true, "mesh": false, "cloud": false, "monthly_usd": 0,
  "tiers": {
    "0": {"runtime":"llama.cpp CPU", "optional":["Vulkan","validated NPU backend"],
          "models":["Qwen2.5-3B-Instruct-Q4_K_M","Llama-3.2-3B-Instruct-Q4_K_M"],
          "asr":"whisper.cpp base-q5", "tts":"Piper en_US-lessac-medium",
          "vision":["OpenCV","Tesseract","handwriting model"]},
    "1": ["Google AI Studio/Gemini Flash","GitHub Models/gpt-4o-mini"],
    "2": ["NVIDIA NIM","OpenRouter/:free","Groq Free"],
    "3": {"runtime":"Ollama","models":["qwen2.5:7b","llama3.2:3b"],
          "max_vram_gb":4.5,"lock":"lock:local_heavy_worker"}
  },
  "breaker":{"consecutive_429":2,"cooldown_s":300,"half_open_probes":1},
  "max_retries":3, "unknown_quota":"deny", "paid_fallback":false
}
```

1. Offline, Field, raw voice, health, minors, PII and private lesson evidence stay Tier 0. On local failure use cached guides, manual verification or defer. Private PC-eligible work follows 0 → 3 only with pairing and consent.
2. Approved sanitized planning/vision follows 0 → 1 → capable 2 → 3. Coding follows 0 → 2 → 3. Filter by modality, approved recipients, terms and hard free limits. Skip unavailable models. No unapproved provider substitution. Cloud media disabled pending free entitlement.
3. Reserve quota atomically. First 429 blocks provider/model for Retry-After or 60 s, whichever is longer. Second consecutive 429 opens for max(300 s, Retry-After). Then admit one probe. Success resets, failure reopens. A 429 consumes a retry opportunity on failover. Maximum four attempts total per task, including initial attempt. Timeout/5xx retries for idempotent reads use 2/4/8 s plus 0–1 s jitter. Deny auth errors, ambiguous side effects and exhausted budgets. Never rotate accounts to bypass limits.
4. Tier 3 requires mutex and measured model + context + cache ≤4.5 GB VRAM. Use smaller model or defer. Serialize Blender, FFmpeg, DuckDB, Playwright and local inference.

### scripts/verify_compatibility.py · interface only

Future targets phone, prodesk, host, cloud and all. Import signed device self-test report. Emit JSON lines with check, build, timestamp, expected, observed, unit, status and evidence hash. GREEN requires observed pass, RED means failed or missing required evidence. SKIP is allowed only for disabled optional features. Exit 0 for required passes, 1 for failure, 2 for incomplete run. **Current status UNTESTED across all targets.**

| Test | Required observable evidence |
|---|---|
| Phone self-test | Build/SKU, airplane-mode cold start, offline speech round trip with screen asleep, known pen sample, ruler fixture, ZIM search, Kolibri lesson, 0 AEGIS network attempts. Reject blurred evidence. |
| Display + wellness | Static draw count, independent panel trace for 1 Hz claim, modulation measurements, privacy setting observation, external screen test, 21:59/22:00/06:59/07:00 and DST fixtures, emergency bypass and revoked permissions. |
| Creator + Field | APV encode/decode metadata, Horizontal Lock output, USB webcam enumeration, USB board fixture, thermal stop log, 48 h battery trace. Report unsupported features individually. |
| Linux parity | Guest boot, disk growth and reclaim, Wayland window, shared-file checksum. Same offline lesson rubric and result on ProDesk and handset. |
| Host | WSL resource report, Linux mount, two default containers, measured core peak <2 GB, VRAM ≤4.5 GB, two competing jobs yield one active worker, lease loss stops work, idle container disappears. |
| Data + mesh | Disposable migration, halfvec index, anon denial, two-owner isolation, cross-owner FK refusal, replay/expired approval rejection, disconnected edit and conflict recovery, lost-device revocation. |
| Cloud | Approved read-only checks per provider, entitlement and quota evidence, private R2 object denial, Redis lock expiry. Mock 429 twice, half-open race, zero budget and malformed receipts. No paid probe. |

**Reference checks** · [Samsung pen support](https://www.samsung.com/us/support/answer/ANS10003226/) · [Privacy Display](https://www.samsung.com/us/support/answer/ANS10010349/) · [APV](https://developer.samsung.com/mobile/apv.html) · [Android frame rate](https://developer.android.com/media/optimize/performance/frame-rate) · [WSL settings](https://learn.microsoft.com/en-us/windows/wsl/wsl-config) · [Tailscale terms](https://tailscale.com/pricing)

## 6 · Decisions before PLAN

1. Rootless One UI plus optional VM, or separate custom-ROM feasibility study? Confirm exact model number and build if available.
2. Which first profile and two departments? Suggested Home + 8 sensor I/O + 5 research and printable lessons.
3. Local only, personal Tailscale, or private LAN/WireGuard for business? List existing free services by name only. Never paste keys.

**Approval gate** · Explicit approval for Stage 3 authorizes planning only. No implementation authorized.
