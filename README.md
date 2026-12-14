# litedirtLauncher

An Android launcher UI recraft for **litedirtLauncher**, with a dark, green-accented interface inspired by the clean launcher experience of [Zalith Launcher](https://github.com/ZalithLauncher/ZalithLauncher). The app scaffold is written in Kotlin and Jetpack Compose.

## Current status

This first iteration is a functional UI preview: home, version selection, library, local display profile, and settings navigation work. The sample versions are placeholders. **The Pojav-compatible game runtime, downloads, Microsoft authentication, and actual game launch are not integrated yet.** The Play button explains this instead of reporting a false success.

## Build

Open this project in Android Studio (JDK 17, Android SDK 35), or with Gradle 8.9:

```sh
gradle assembleDebug assembleRelease
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`. The release variant is written as `app/build/outputs/apk/release/app-release-unsigned.apk`; the CI workflow renames it to `litedirtLauncher-releasearm-universal-unsigned.apk` and uploads it as an artifact. Because this app has no native libraries, the APK is universal and ARM-compatible. The release APK is unsigned until a project-owned signing keystore is configured; the debug APK is signed for testing only.

## Upstream projects

- [PojavLauncher](https://github.com/PojavLauncherTeam/PojavLauncher) is the intended open-source Android Java launcher/runtime reference (LGPL-3.0). Its upstream README notes that the project is discontinued and points to [Amethyst](https://github.com/AngelAuraMC/Amethyst-Android) as its successor. No Pojav source is bundled in this UI-only scaffold.
- [Zalith Launcher](https://github.com/ZalithLauncher/ZalithLauncher) is the visual reference (GPL-3.0). This project uses its general design direction as inspiration; it does not include Zalith code or assets.

The original UI scaffold is released under the MIT License; see [LICENSE](LICENSE). Any future runtime integration must retain the upstream license and notices that apply to the code being incorporated.
