# Dara Helper — Project Brief

This README is the single source of truth for the project overview, current settings, reusable implementation prompt, and prioritized to-do list. Android, backend, and workflow source files remain separate so each component can be built and maintained normally.

## What the repository contains

Dara Helper is currently an Android utility prototype, not yet a Kankor study app. The Android screen has a dark theme, starts a local shell session, shows a hard-coded list of sample packages, and combines each package's local `.ba` and `.lm` files into a `.tar.gz` before extracting it.

The repository also contains:

- `admin_panel/`: a standalone Flask dashboard. Its device registry is in memory; it is not connected to the Android app now.
- `backend_tools/split_payload.py`: splits a `.gz`/`.tar.gz` file into two byte ranges named `.ba` and `.lm` and writes a manifest with a SHA-256 checksum. Splitting and a checksum are not encryption or a signature.
- `.github/workflows/build-apk.yml`: builds Android debug APKs on GitHub Actions using JDK 17.
- `.github/workflows/Universal-extractor.yml`: extracts archive files on pushes to `main` and attempts to commit and push the results.

## Product editions

Android product flavors are configured in `android_app/app/build.gradle.kts`:

| Edition | Display name | Application ID | Current state |
| --- | --- | --- | --- |
| `normal` | Dara Helper | `com.dara.helper` | No Kankor content or Kankor-specific screens yet |
| `pro` | Dara Helper Pro | `com.dara.helper.pro` | Separate branded build only; no Pro-only admin screen yet |

Both flavors currently use the same app source and features. Do not describe the editions as functionally separated until their features are implemented.

## Current Android settings

The Android project is in `android_app/`.

| Setting | Value |
| --- | --- |
| Android Gradle Plugin | `8.2.2` |
| Gradle wrapper | `8.2` |
| Kotlin Gradle plugin | `1.9.22` |
| Kotlin compiler extension | `1.5.8` |
| Compile SDK | `34` |
| Minimum SDK | `26` |
| Target SDK | `34` |
| Java/Kotlin target | `17` |
| App version | `1.0.0` (`versionCode` 1) |
| UI | Jetpack Compose and Material 3 |

The Android manifest currently requests no network or storage permissions. Firebase and Google Drive are not configured. The former app-to-admin HTTP telemetry call has been removed; the app no longer sends device details to the dashboard.

## Build commands

Run commands from `android_app/`:

```sh
./gradlew :app:assembleNormalDebug
./gradlew :app:assembleProDebug
```

GitHub Actions uses JDK 17. A local build previously failed in this environment because its installed JDK reports version `27.0.1.1`, which the repository's current Gradle/Kotlin toolchain cannot parse; this is an environment limitation, not a confirmed source compilation failure.

The GitHub Actions build uploads the normal and Pro APKs as separate artifacts from their flavor-specific paths under `android_app/app/build/outputs/apk/`. The Compose compiler is set to `1.5.8` to match Kotlin `1.9.22`; an earlier CI run failed with an incompatible Compose compiler version.

## Security and permissions

- Keep the normal app offline unless an explicitly approved feature requires network access.
- Do not add silent remote package delivery, automatic decryption, or remote shell/app control. These can turn the app into an untrusted code-delivery mechanism.
- If package import is added, make it user-initiated, validate the package and its contents, and verify a publisher signature before installation or extraction. A checksum alone only detects accidental changes when the expected checksum is trusted.
- If a feature needs file access, prefer Android's system file picker (Storage Access Framework) so the user chooses the file; request no broad storage permission by default.
- The standalone Flask dashboard currently has no authentication and stores devices only in process memory. Do not expose it to the public internet; add proper authentication, authorization, transport security, and persistent storage before any production use.
- Replace the placeholder vulnerability-reporting instructions in `SECURITY.md` before publishing a supported production release.
- Review the archive-extractor workflow before relying on it: it has repository write permission and automatically processes archives from the repository.

## Reusable implementation prompt

> Work in the Dara Helper repository. Read this README and inspect the relevant source before changing behavior. Keep the normal edition focused on Kankor study features and reserve any approved administration UI for Pro. Preserve the current offline-by-default behavior: do not add Firebase, Google Drive, silent downloads, automatic decryption, remote shell execution, or remote app control. Do not request Android permissions unless a user-facing feature truly needs one; prefer the system file picker for file selection. Validate imported files and use verifiable signatures for trusted packages. Keep normal and Pro behavior genuinely separated rather than only changing their labels. Update this README when settings, architecture, prompts, or priorities change, and run the narrowest relevant build or test.

## Prioritized to-do

1. **Define the product split:** specify Kankor subjects, learning flows, and what Pro adds; make normal and Pro genuinely feature-distinct.
2. **Build the Kankor experience:** replace the hard-coded sample package list with the agreed learning content and user-facing navigation.
3. **Make local package handling safe:** replace shell-string command construction with validated, user-selected inputs; validate archives and reject unsafe paths before extraction.
4. **Decide whether the admin dashboard is still needed:** if retained, add authentication and authorization, protect transport, and define a trusted update workflow before connecting any client.
5. **Verify APK artifact publishing:** confirm the GitHub Actions run builds and uploads both flavor-specific APKs successfully.
6. **Harden automation and release documentation:** review the write-enabled archive-extractor workflow, replace the `SECURITY.md` placeholder, and document supported versions and vulnerability reporting.
7. **Verify both variants:** build `:app:assembleNormalDebug` and `:app:assembleProDebug` with the configured JDK 17 CI environment.

## Repository map

```text
android_app/       Android app, build configuration, and Gradle wrapper
admin_panel/       Standalone Flask dashboard
backend_tools/     Package splitting utility
.github/workflows/ GitHub Actions build and archive-extraction workflows
README.md          Project brief, settings, prompt, and to-do list
SECURITY.md        Security reporting policy (currently a template)
```
