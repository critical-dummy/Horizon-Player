# Horizon Player

An Android music player project inspired by the interaction design of Windows Mobile and Windows Phone, with a focus on expressive motion and carefully designed transitions.

## Project identity

- Application ID: `com.dummy135.horizonplayer`
- Initial version: `0.1.0` (version code `1`)
- Minimum Android version: Android 8.0 (API 26)
- Build system: Gradle
- Language: Java
- Build environment: GitHub Actions

## Build

The repository uses GitHub Actions to build the app on GitHub-hosted runners. No local Android SDK or terminal is required.

- Push to `main`: builds a debug APK and stores it as a workflow artifact.
- Actions > Android Build > Run workflow: manually starts a build.
- Push a version tag such as `v0.1.0`: builds the app and attaches the debug APK to a GitHub Release.

The initial Release workflow publishes a debug-signed APK for testing. A separately signed production APK will require a release signing configuration before public distribution.

## Status

This is the initial Android project scaffold. The playback engine, media library, and final interface are not implemented yet. The visual design will be developed from the project's Windows Mobile-inspired direction rather than assuming a preset UI.
