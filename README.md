# Lyra AI — Android starter project

Lyra AI is a voice-first personal assistant starter for Android. This milestone provides a working Compose chat interface, speech recognition input, text-to-speech replies, and safe offline commands.

## Included
- Kotlin + Jetpack Compose
- Android `SpeechRecognizer` input
- Android `TextToSpeech` responses
- Offline commands for time, date, Settings, and help
- GitHub Actions debug APK build
- No API keys or secrets

## Requirements
- Android Studio with Android SDK 35
- JDK 17
- Android 7.0/API 24 or newer

## Run
1. Open the `Lyra-AI` folder in Android Studio.
2. Sync Gradle and install missing SDK components.
3. Run on a connected device or emulator.

## Build

```bash
./gradlew assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Privacy
Microphone permission is requested only when the microphone button is tapped. Speech recognition behavior depends on the device's configured speech service and may require internet access. Lyra AI does not request SMS, contacts, call, location, or background monitoring permissions.
