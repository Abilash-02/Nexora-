# Nexora

Nexora is an Android assistant app built with Kotlin, Jetpack Compose, and an MVVM-style UI state layer. This initial phase provides the native app shell and a dark chat interface. It does not yet include an AI model, API integration, or persistent chat storage.

The Android application ID and Kotlin package are currently `com.jarvis.ai`.

## Project structure

```text
app/
  src/main/
    java/com/jarvis/ai/
      MainActivity.kt
      ui/
        ChatUiState.kt
        ChatViewModel.kt
        NexoraApp.kt
        theme/
    res/values/
    AndroidManifest.xml
gradle/
  libs.versions.toml
.github/workflows/android.yml
```

`ChatViewModel` owns the in-memory conversation state. The Compose UI observes that state, renders the empty conversation or sent messages, and provides New Chat and message-composer controls. Sent messages remain in memory only and are cleared when the app process ends or New Chat is selected.

## Build a debug APK

Install JDK 17 and Android SDK Platform 35, then run from the repository root:

```sh
./gradlew assembleDebug
```

The APK is written to:

```text
app/build/outputs/apk/debug/app-debug.apk
```

The `Android debug APK` GitHub Actions workflow builds this same variant on pushes to `main` or `master`, pull requests, and manual dispatch. Successful runs upload the APK as the `nexora-debug-apk` artifact.
