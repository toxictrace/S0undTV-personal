# S0undTV Personal Reconstruction

Private personal research workspace for analyzing the S0undTV Android TV beta_147 APK.

## Current state

**This repository currently contains project documentation only. The reconstructed Android source bundle has not yet been uploaded here.** The archive is available in the current ChatGPT conversation as `S0undTV_beta147_source_bundle.zip`.

The source bundle contains the reconstructed candidate project, Android resources, assets, native libraries, Gradle candidate files, and reverse-engineering reports. It deliberately excludes the original APK and JADX mapping file.

## Baseline

- Package: `com.s0und.s0undtv`
- Version: `beta_147` (versionCode 147)
- minSdk: 23
- compileSdk / targetSdk: 37
- Candidate toolchain: AGP 9.1.1, Gradle 9.3.1, JDK 17

## Important limitations

- This is a decompiled Java reconstruction, not the original Kotlin source project.
- A successful Gradle build has **not** been demonstrated.
- The candidate still has unresolved compile-time dependencies and JADX decompilation gaps.
- No behavior changes or optimization work has started.
- Keep this repository private. Before sharing or distributing reconstructed code, verify the original project's license and applicable rights.

## Workflow

1. Upload and inspect the reconstructed source bundle.
2. Resolve only evidence-backed dependencies.
3. Run the first GitHub Actions build.
4. Fix compiler/decompiler issues in small, reviewable batches.
5. Verify a baseline APK before any refactoring.

See `reverse-engineering/RECONSTRUCTION_STATUS_RU.md` and `reverse-engineering/DEPENDENCY_GAPS_RU.md`.
