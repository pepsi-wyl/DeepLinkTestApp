# Repository Guidelines

## Project Structure & Module Organization
This is a single-module Android app (`:app`) using Kotlin + ViewBinding.

- `app/src/main/java/com/deeplinktest/`
- `ui/` for screens (`MainActivity`, fragments, pager adapter)
- `model/` for data holders such as `TargetConfig`
- `contract/` for cross-component interfaces such as `DeepLinkTrigger`
- `app/src/main/res/layout/` for XML layouts
- `app/src/main/res/values/` for strings, colors, and themes
- `app/src/main/AndroidManifest.xml` for app/deep link declarations
- `app/src/test/` and `app/src/androidTest/` for unit/instrumented tests

## Build, Test, and Development Commands
Run commands from repository root:

- `./gradlew assembleDebug` builds a debug APK.
- `./gradlew installDebug` installs debug APK to a connected device/emulator.
- `./gradlew testDebugUnitTest` runs local JVM unit tests (JUnit4).
- `./gradlew connectedDebugAndroidTest` runs instrumentation tests (Espresso).
- `./gradlew lint` runs Android lint checks.

For quick manual validation, install and trigger deep links while monitoring:
`adb logcat | grep "DeepLinkTest"`.

## Coding Style & Naming Conventions
- Follow Kotlin official style, 4-space indentation, no tabs.
- Class/file names: `PascalCase` (`PresetFragment.kt`).
- Methods/properties/variables: `camelCase`.
- Keep package names lowercase under `com.deeplinktest.*`.
- Name Fragments by role (`ReeleasyFragment`, `CustomFragment`), and keep UI logic in `ui/`.
- Use Android Studio “Reformat Code” and optimize imports before submitting.

## Testing Guidelines
- Unit test framework: `junit:junit:4.13.2`.
- UI test stack: AndroidX JUnit + Espresso.
- Test files should mirror production package structure.
- Naming: `*Test` for unit tests, `*InstrumentedTest` for device tests.
- Add tests for deep link parsing/trigger behavior when changing launch logic.

## Commit & Pull Request Guidelines
Current history uses Conventional Commit prefixes (for example `feat:`, `docs:`). Continue this format:
- `feat: add configurable trigger delay validation`
- `fix: prevent empty deep link submission`

PRs should include:
- concise problem/solution summary
- linked issue/task (if available)
- test evidence (`testDebugUnitTest`, lint, or manual steps)
- screenshots/GIFs for UI changes (tabs, logs, form behavior)
