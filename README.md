# Horizon Player

An Android music player project inspired by the interaction design of Windows Mobile and Windows Phone, with a focus on expressive motion and carefully designed transitions.

## Project identity

- Application ID: `com.dummy135.horizonplayer`
- Initial version: `0.1.0` (version code `1`)
- Minimum Android version: Android 8.0 (API 26)
- Build system: Gradle
- Language: Java
- Build environment: GitHub Actions

## Build and release

The repository uses GitHub Actions to build the app on GitHub-hosted runners. No local Android SDK or terminal is required.

- Push to `main`: builds a debug APK and stores it as a workflow artifact.
- Actions > Android Build > Run workflow: manually starts a build.
- After a successful build, the workflow reads `versionName` from `app/build.gradle.kts`, creates the matching `v<versionName>` tag, creates a GitHub Release, and attaches the debug APK.
- If that version tag already exists, the workflow keeps the build artifact but skips creating another Release. Increase `versionName` before publishing the next release.

The initial Release workflow publishes a debug-signed APK for testing. A separately signed production APK will require a release signing configuration before public distribution.

## Status

This is the initial Android project scaffold. The playback engine, media library, and final interface are not implemented yet. The visual design will be developed from the project's Windows Mobile-inspired direction rather than assuming a preset UI.
