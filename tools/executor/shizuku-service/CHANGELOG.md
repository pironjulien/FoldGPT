# Changelog

## 2026-12-22

- Android Gradle Plugin 9.5.3, Gradle 9.9.4, compile-only `androidx.annotation` 1.11.0
  and raised floors in `../dependency-floors.gradle`; `gradle/verification-metadata.xml`
  regenerated and checked against Google Maven and Maven Central. The Unified Test
  Platform, gRPC and Netty entries are gone: these builds no longer resolve them.
- Replace calls that need Android 13 or newer (`Path.of`, `Files.readString`,
  `InputStream.readNBytes`/`readAllBytes`, `ByteArrayOutputStream.toString(Charset)`)
  with equivalents available from the declared `minSdk` 30, in the transport and
  qualification modules. `PortableIo` holds the shared ones; JVM tests compare it
  with the JDK methods. `:transport:lintDebug` passes without a suppression.

## 2026-11-03

- Build-tool dependency security floors applied from `../dependency-floors.gradle`;
  `gradle/verification-metadata.xml` regenerated without the vulnerable Netty,
  Bouncy Castle, Kotlin Gradle plugin, Guava, jose4j, jdom2, commons-lang3 and
  httpclient versions. Builds pass with strict verification.

## 2026-09-08

- Preserve a bounded `cleanup_failed` cause for each native cleanup stage in
  the authenticated Java session status, separately from `setupError`. Admit
  ready/setup, cleanup failure and quarantine as at most three private frames;
  a failed cleanup cannot become a clean close or release ownership. Diagnostic
  pipe failure also retains the unresolved native owner. PC tests cover the
  resource failure sequence, exact encoder bounds and Java state transitions.

- Verify the actual Shizuku/run-as/Bionic identity and four pipe channels on the
  Fold, including real app UID, waitpid and complete cleanup. Preserve the
  independent evidence. A subsequent broker trial exposed its frozen worker's
  old UID2000 expectation before its mechanism probes; keep that failed trial
  and run a fresh V2 with the actual installed target identity. All twelve
  broker probes pass under UID10412, with real waitpid and independently
  confirmed cleanup and unchanged boot/APKs. Preserve both one-shot attempts.

- Prepare separate `app.foldgpt.runasbrokerqualification.v1` with the preserved
  qKM94iHA Bionic supervisor/worker, the new private-prefix Python CLI and exact
  authenticated runtime inventory. A small APK-owned C launcher verifies the
  private data before interpreter imports; Python owns the fixed broker trial
  and real cancellation/cleanup. Native cleanup evidence is required in
  addition to Java waitpid. Build/signature and frozen ELF hashes verify on PC;
  Android broker execution remains a separate qualification.

- Add independent `app.foldgpt.runasqualification.v1` APK for a fresh fixed
  UserService→run-as app.foldgpt→Bionic identity/fd0..3 trial. Reuse the frozen
  production NativeSpawn JNI, attest installed package/signing/native inputs,
  exchange bounded nonce challenges over all four real pipes, record actual
  credentials/context and waitpid, and retain one-shot markers and failures.
  The APK signature and real identity/pipe trial pass. Broker access and shared
  paths remain separate qualifications.

## 2026-09-07

- Add explicit runtime V2 alongside preserved V1. Its separate package/base,
  report/attempt/service identities and output directory select a fixed
  APK-owned factory wrapper. The reviewed CLI carries the actual V2 Python
  dependency directory in DT_RUNPATH; request payload and protections stay
  unchanged. PC packaging, operator identity and independent collection reject
  crossed versions and retain V1 packages/evidence. Seven JVM parser tests,
  eight packaging, six staging and nineteen collector tests pass on the PC.

- Prepare independent runtime qualification V1 with its own package, native
  home, service/attempt identities, fixed Bash/Python request and runtime-only
  parser. Receive real RPC stdin, create/edit/test/build the small Python
  project and read its material result over the authenticated file RPC. Pin
  the reviewed native inputs, verify the complete separate APK on the PC and
  independently collect native/RPC/material evidence without retrying work.
  Five direct JVM parser tests, five packaging checks and seventeen synthetic
  collector checks pass; the Activity compiles against API 37. These PC checks
  are not Android execution evidence.

- Prepare independent qualification V12 with package/base/report/service
  identities separate from V10 and V11. Pin the reviewed PHREPY0u supervisor
  and newly compiled Python CLI for the v4 home. Shared staging and APK
  verification select only reviewed versions; V12 Gradle outputs use a new
  directory, and the historical V11 verifier remains an explicit wrapper.
  Thirteen PC identity/packaging checks pass; all 2,557 staged file hashes
  verify. This preparation builds no APK and executes no phone code.

- Split persistent session ownership from Unix socket transport after the real
  Shizuku bootstrap failed at bind. Authenticated stdio retains the shared
  flock, pinned directory, persistent marker and stale-socket refusal; the
  existing Unix listener still authenticates actual peer credentials. Twelve
  nonroot process/filesystem tests and the real bootstrap lifecycle pass.
  Native policy and cleanup requirements are unchanged. Diagnostic staging
  includes the current reviewed owner while keeping native implementation
  inputs frozen; source hashes identify that exact composition.

- Preserve bounded actual admission causes/stages in authenticated service
  status, including pre-session failures; add a read-only preflight that runs
  identical installed-input checks in the real UserService without loading JNI
  or creating native ownership. The fixed diagnostic captures service status
  when open fails and can inspect the previous tag using SDK NO_CREATE. No
  admission observation changes the existing cleanup/wait ownership gate.

- Add a canonical private setup_failed frame with bounded stage, exception,
  errno, basename/line and ASCII message. The parser accepts it only before ready,
  rejects duplicates/late success, and retains the existing actual wait/cleanup
  ownership gate. Real host setup failures and20 JVM tests pass. Lab v7 uses a
  new kernel-v3 report/attempt directory while retaining the fixed native basev2.

- Reuse the single fixed diagnostic Activity source in laboratory v6, with
  KERNEL_* actions and a canonical private kernel-v2 report subdirectory.
- Add explicit hash-checked frozen JNI inputs for the additive lab build so
  its transport and shim retain the previously reviewed APK bytes exactly.

- Added a separate fixed-kernel diagnostic APK using the actual authenticated
  UserService transport, with one attempt and independent native/JNI evidence.
- Resolve attested helper, runner and worker markers from PackageManager and
  the real interpreter ELF; verify all native hashes and staged Python data
  before shell-side fork. The diagnostic never selects general model commands.

- Added an independently built Shizuku transport library with caller-UID
  authentication, session ownership and once-only RPC pipe transfers.
- Added an APK-owned fixed Python bootstrap and async-signal-safe JNI launcher
  with a separate cancellation channel and private lifecycle reports.
- Preserve backend/persistent-marker ownership until explicit cleanup and real
  waitpid agree; reject missing deployment or unknown cleanup without retry.
- Added ten ownership tests and real host JNI process/stream/EOF/cancellation
  qualification. The main application and phone remain untouched by this work.
- Added the app-side private AF_UNIX/Binder adapter for the existing native
  stdio bridge, plus real pipe-copy tests and the concrete APK integration path.
- Qualified the actual bootstrap/ExecServer with preserved nested policy and
  explicit test refusal, real diagnostic cleanup, and retained failure markers.
- Wired the library into the main APK and added the `:runtime` owner, protected
  multi-process Binder delivery, explicit preparation action and qualified-asset
  admission. The default launcher remains unchanged; no deployment is enabled.
- Replaced unconditional runtime-process destruction with confirmed cleanup and
  a process-wide generation/ownership gate, verified by four actual JVM tests.
- Main signed debug APK builds and passes content/certificate checks. The
  existing HTTPS test cannot compile in the Android Gradle unit-test task;
  independent JVM exit-gate tests and library tests pass. No phone access occurred.
- Package the native cwd compatibility library and admit its exact installed
  nativeLibraryDir basename/SHA before fork. Resolve the fixed marker against
  the actual running interpreter before backend construction, with four Java
  tests and real process-path PC checks. No deployment is enabled by bundling it.
