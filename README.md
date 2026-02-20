# Offline Chat (Android MVP Scaffold)

Installable Android app scaffold for an offline P2P chat built with Jetpack Compose.

## What is implemented

- Android app module with Compose UI and Material 3.
- Room schema and DAOs for:
  - `Peer`
  - `Message`
  - `SessionKey`
- DataStore preference wrapper for the requested keys.
- Nearby transport abstraction with a fake implementation (`FakeNearbyService`).
- Crypto abstraction with a fake implementation (`FakeCryptoEngine`).
- Basic repository + use case for sending text messages.
- App screen with peer list and active chat panel.

## Current status

This is a runnable MVP scaffold that compiles into an APK once Android SDK/Gradle dependencies are available in your local environment.

Real Nearby Connections and production-grade E2EE are intentionally represented as interfaces/fakes in this commit so we can iterate safely.

## Build and install

1. Open project in Android Studio (Hedgehog+ recommended).
2. Let Gradle sync and install missing SDK components (API 34).
3. Build debug APK:
   - `./gradlew :app:assembleDebug`
4. Install on device/emulator:
   - `./gradlew :app:installDebug`

APK output path:

- `app/build/outputs/apk/debug/app-debug.apk`

## Next priority tasks

- Replace `FakeNearbyService` with Nearby Connections implementation.
- Replace `FakeCryptoEngine` with X25519 + HKDF + AES-GCM.
- Add pairing flow UI and approval dialog.
- Add message ACK/DELIVERED/READ protocol frames.
- Add instrumentation tests for Room and chat state transitions.
