# DeepLinkTestApp - Developer Guide

This project is a specialized Android utility designed to test and debug Deep Link behavior, specifically focused on consecutive triggers, repetition logic, and activity launch modes.

## Project Overview

*   **Goal**: Provide a controlled environment to trigger Deep Links multiple times with configurable delays.
*   **Target Platforms**: Android (minSDK 24, targetSDK 35).
*   **Key Features**:
    *   **Multi-target Support**: Preset tabs for specific apps (Reeleasy, Palmbox) and a custom tab for arbitrary links.
    *   **Configurable Triggers**: Set repetition count and delay (ms) between triggers.
    *   **Dual Trigger Methods**:
        *   `ACTION_VIEW`: Standard system-resolved Intent (simulates browser/external links).
        *   Direct Intent: Explicitly target a package and activity.
    *   **In-app Logging**: Real-time feedback on trigger success/failure.

## Architecture

*   **View Layer**: Uses traditional XML layouts with `ViewBinding`.
    *   `MainActivity`: Manages the `ViewPager2` and hosts the shared log output.
    *   `PresetFragment`: Abstract base class for pre-configured targets.
    *   `CustomFragment`: Allows full manual configuration of Deep Links.
*   **Contract**: `DeepLinkTrigger` interface facilitates communication (logging) between Fragments and the Activity.
*   **Concurrency**: Kotlin Coroutines are used to handle delayed repetitions without blocking the UI thread.

## Tech Stack

*   **Language**: Kotlin (v2.1.0)
*   **Build System**: Gradle (Kotlin DSL)
*   **Key Libraries**:
    *   `androidx.viewpager2`: UI navigation.
    *   `com.google.android.material`: UI components.
    *   `kotlinx-coroutines-android`: Delayed trigger logic.

## Building and Running

### Build via CLI
```bash
./gradlew assembleDebug
```

### Install via ADB
```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

### Run Tests
```bash
./gradlew test        # Local unit tests
./gradlew connectedAndroidTest # Instrumentation tests
```

## Development Conventions

*   **UI Patterns**: Follow Material Design guidelines. Use `PresetFragment` as a base for any new pre-defined app targets.
*   **Logging**: Always use the `DeepLinkTrigger.log()` interface for user-facing feedback in fragments.
*   **Intents**:
    *   When using `ACTION_VIEW`, ensure `CATEGORY_BROWSABLE` is added.
    *   When using Direct Intent, `FLAG_ACTIVITY_SINGLE_TOP` is often used to test existing instance behavior.
*   **Coding Style**: Standard Kotlin idioms. Prefer `lifecycleScope` for coroutines launched within Fragments.

## Important Files

*   `app/src/main/java/com/deeplinktest/contract/DeepLinkTrigger.kt`: Core communication interface.
*   `app/src/main/java/com/deeplinktest/ui/fragment/PresetFragment.kt`: Base logic for preset triggers.
*   `app/src/main/java/com/deeplinktest/ui/fragment/CustomFragment.kt`: Implementation of the custom trigger logic.
*   `app/build.gradle.kts`: Application configuration and dependencies.
