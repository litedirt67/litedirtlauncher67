# litedirtLauncher

A custom Android launcher project inspired by the visual direction of Zalith Launcher, with PojavLauncher engine source building tracked separately.

## APK builds

GitHub Actions provides two build tracks:

- **litedirtLauncher** — the current Kotlin/Jetpack Compose UI preview.
- **PojavLauncher engine** — builds PojavLauncher's public `v3_openjdk` source using Android SDK 34 and NDK 25. The resulting APK is debug-signed and uploaded as a CI artifact. PojavLauncher is open source under LGPL-3.0.

Pojav's upstream README notes that PojavLauncher is discontinued and recommends the Amethyst successor. This project does not bundle or claim Mojolauncher's keystore or branded release identity.

## Build locally

For the litedirtLauncher UI:

```sh
gradle assembleDebug assembleRelease
```

For PojavLauncher:

```sh
git clone --recursive --branch v3_openjdk https://github.com/PojavLauncherTeam/PojavLauncher.git
cd PojavLauncher
./gradlew :app_pojavlauncher:assembleDebug
```

## Upstream projects

- [PojavLauncher](https://github.com/PojavLauncherTeam/PojavLauncher)
- [Zalith Launcher](https://github.com/ZalithLauncher/ZalithLauncher)
- [MojoLauncher](https://github.com/MojoLauncher/MojoLauncher)

The original litedirtLauncher UI scaffold is released under the MIT License; see [LICENSE](LICENSE). Future runtime integration must retain upstream source licenses and notices.
