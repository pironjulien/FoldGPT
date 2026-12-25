# Changelog

## 2026-12-25 — Project paused

- The README, roadmap and FAQ say that the experiment is complete and the project paused, which limits remain and what
  would restart it. No code change.

## 2026-12-22 — Build tools and dependencies updated

- Android Gradle Plugin 9.3.1 → 9.5.3 (main host, Shizuku lab and service) and Gradle 9.7.1 → 9.9.4 in the
  build documentation. The vendored Termux:X11 build files keep the versions of their upstream base.
- `tools/executor/dependency-floors.gradle`: Netty 4.1.142, Bouncy Castle 1.87, Kotlin 2.5.0,
  commons-lang3 3.22.0; both `gradle/verification-metadata.xml` files regenerated.
- Shizuku lab/service: compile-only `androidx.annotation` 1.3.0 → 1.11.0.
- Host test dependency `websockets` 15.0.1 → 17.4 (memory-exhaustion fix), hashes regenerated; needs Python 3.11+.
- Test-only `org.json` 20260719 → 20261213.
- Android host: `androidx.appcompat` 1.7.1 → 1.8.0 and `androidx.window` 1.5.0 → 1.5.1.
- Calls newer than the declared `minSdk` 30 (Java file and stream helpers, `CompletableFuture.failedFuture`)
  replaced with equivalents available on Android 11, in the host, the Shizuku modules and the app-context probe.
- Restored the 25 Termux:X11 launcher icons that `.gitignore` had dropped from the vendored tree: the Android
  host resources now build from a fresh clone.
- Restored `Xfuncproto.h` of the vendored xorgproto, dropped by that tree's own `.gitignore`: building X11 from source needs it.

## 2026-11-03 — Vulnerable build-tool dependencies removed

- Shizuku lab/service Gradle builds: security floors in `tools/executor/dependency-floors.gradle`
  lift AGP's transitive build-tool dependencies before resolution (Netty 4.1.140, Bouncy Castle 1.86,
  Kotlin Gradle plugin 2.4.21, Guava 33.8.0, jose4j 0.9.7, jdom2 2.0.6.1, commons-lang3 3.21.0,
  httpclient 4.5.14); both `gradle/verification-metadata.xml` files regenerated. OSV-Scanner: 0 known
  vulnerabilities (was 51 advisories).
- PTY prototype lock: tokio 1.53.1 → 1.53.3 (RUSTSEC-2026-0386); upstream provenance at codex
  rust-v0.153.4 unchanged, owned-driver tests and Android ARM64 check pass with `--locked`.

## 2026-10-31 — Scorecard and CodeQL restored

- The same evening, OpenSSF Scorecard (workflow and README badge) and GitHub CodeQL analysis (default setup) are back and stay on.

## 2026-10-31 — Scorecard and CodeQL removed

- OpenSSF Scorecard (workflow and README badge) and GitHub CodeQL analysis removed; the CI checks and Dependabot remain.

## 2026-10-28 — CI dependency pinning

- Host test dependency `websockets` pinned by SHA-256 hashes; CI and docs install with `pip --require-hashes`.

## 2026-10-20 — Supply-chain hardening

- Checkout without persisted credentials; GitHub Actions stay pinned by commit SHA; zizmor clean
  (vendored upstream workflows, which never run here, are ignored in `.github/zizmor.yml`).
- Dependabot for GitHub Actions with a 7-day cooldown; OpenSSF Scorecard workflow and README badge.

## 2026-10-14 — OpenAI Codex upstream alignment & documentation badges

- Add OpenAI Codex Desktop and repository stargazer badges to primary documentation.
- Establish active Q4 2026 engineering track focusing on upstream OpenAI runtime compatibility and automated ARM64 PRoot verification.
- Open public issue tracker roadmap items for upstream client synchronization and Android 15/16 test automation.

## 2026-09-11 — Recovery after Android terminates the native owner

- Fix an indefinite “Reprise de ChatGPT” state after Android kills the native
  owner while its Java service survives. Persist recovery intent, retire that
  Android runtime process and require complete quiescence before the next owner.
- Qualify r48/versionCode38 on the Fold with an owner-only SIGKILL: automatic
  recovery observed within 45 seconds, original marker and project/history bytes
  preserved, and real Android keyboard input verified after recovery.
- Add nine lifecycle regressions; 67 JVM lifecycle tests pass. Android's global
  process limit is unchanged, and peak process use remains a release requirement.

## Unreleased — Daily-use stabilization

- Retire Java executor workers after native cleanup and bind conversation/connector
  activations to their workspace generation, waiting for actual child exits.
- Refuse unknown official-client bytes and forged adapter receipts; recover
  interrupted ASAR publication. Deliver the admission-first guest launcher with
  the adapter in the APK.
- Build versionCode37 qualification candidates from explicit, inventoried native
  and toolchain inputs with APK content, source-closure and signing checks.
- Add concurrency and failure regressions to CI, an identity-bound read-only
  device baseline, and measurable daily-use/system-preservation gates.
- Prioritize dependable sessions, reproducible installation and safe client
  updates. Fresh installation and extended device qualification remain pending.

## 2026-09-11 — Showcase graphics recovery

- Preserve the static capture and disable unavailable 3D controls after graphics initialization or restoration failures.
- Clean up partial GPU resources, ignore stale texture callbacks and restore controls after successful recovery.
- Add seven scene lifecycle regression tests to public CI.

## 2026-09-11 — Fold8 handset and Remote cover display

- Correct the showcase model to Samsung's standard Galaxy Z Fold8 rear layout, with two cameras behind the right half of the inner display and the cover display behind the other half.
- Fix outward surface orientation and centered folding; add solid sidewalls to the camera island and lens rings.
- Show OpenAI's official Remote preview on the cover display, with readable text and preserved image proportions; document its provenance separately from the authentic Fold captures.

## 2026-09-11 — Repository maintenance

- Remove superseded Termux/QEMU launchers, one-off live-CDP experiments, the old launcher app and outdated publication drafts.
- Group maintained guest sources under `runtime/guest/` with byte-identical generated bundles; retain the compatibility shim and diagnostics under `compat/desktop-sandbox/`.
- Separate historical audits and release records from the root documentation; retain meaningful regression tests and document their prerequisites.
- Repair native PRoot regression runners for source-only checkouts and include additional existing host regression suites in the standard runner.
- Refresh the showcase screenshot in the README, ignore disposable test caches and document the source layout.

Notable changes to FoldGPT are recorded here. Source preview versions describe the published implementation and its documentation; they do not certify a consumer installation or every device workflow.

## [Unreleased]

### Showcase and documentation

- Record the maintainer’s confirmation that Samsung Pay works on the development Fold in the showcase and compatibility documentation.

- Focus showcase copy on Codex, local projects, workspace tools and Android input; remove visible animation narration and capture-production notes while preserving image credits, accessible controls and alpha limitations.

- Restore the authentic Codex composer and session controls in the gallery and 3D screen; anonymize only the account name as `you@gmail.com` and its avatar. Document the two direct pixel edits and unchanged original interface.

- Select the showcase language automatically from the browser's preferred language: French for French preferences, English otherwise, with no visible selector.

- Move the showcase into the Julien Piron portfolio at `https://julienpiron.fr/foldgpt/` and publish its static source under `site/`.
- Use the application's exact vector icon and graphite/gold identity in the website and repository artwork.
- Replace simulated demonstrations with historical device captures and explicit media provenance. The interactive handset remains clearly identified as a WebGL visualization.
- Introduce a particle handset with rotation, fold controls, dispersion and reassembly, plus accessible controls and reduced-motion support.
- Link the README and product documentation to the canonical portfolio page and its authentic capture gallery.
- Align public credits with the julienpiron.fr brand and add the faithful banner export used for Open Graph and X link previews, with localized alternative text.

## [0.2.0-alpha.1] — 2026-09-11

The first named source preview opens FoldGPT to contributors: an Android host for the Linux ARM64 ChatGPT desktop client, with desktop Codex and local project tools on a Galaxy Z Fold.

### Experience and implementation

- Android host, embedded Termux:X11 display, touch and keyboard integration, and a separate runtime service with recovery and explicit-stop handling.
- Debian/PRoot compatibility environment and a native execution layer for local commands, project files, Git, Python, and Node workflows.
- ARM64 workspace integration for document creation and rendering, including demonstrated DOCX, PPTX, XLSX, and PDF workflows.
- Version-specific desktop workspace adaptation and source recovery records for the open-source Codex execution engine.
- Android bridge plugin and supporting source for permission-based device integrations.

### Source distribution

- Restore Android application, installer, shell-loader configuration, native execution helpers, and build inputs omitted from the earlier public snapshot.
- Record vendored Termux:X11 and PRoot source provenance and explain dependency licenses and proprietary-client acquisition.
- Require a complete, explicitly selected native executor package for production-candidate builds; verify its assets and JNI inventory before assembling the final APK.

### Fixes

- Repair the native workspace admission path whose fallback to a guest path produced `EACCES` during local command execution.

### Documentation and collaboration

- Add a product overview, architecture diagram, compatibility matrix, FAQ, roadmap, and a documentation entry point.
- Add contribution and security-reporting guidance, structured issue forms, and a pull-request template.
- Separate product support statements from dated development evidence and publication drafts.

### Release boundaries

- Source only: no consumer APK, preconfigured Linux image, proprietary client package, or account data is included.
- The demonstrated target is the development Galaxy Z Fold 8. Clean-device installation, updates, Remote, and sustained simultaneous/background sessions remain under qualification.
- Android's shared phantom-process budget still applies. Multiple ordinary APKs do not create separate budgets; reducing process pressure must preserve independent conversations.
- Desktop runtime, files, and tools run locally. Model inference uses OpenAI's online services.

[0.2.0-alpha.1]: https://github.com/pironjulien/FoldGPT/releases/tag/v0.2.0-alpha.1
