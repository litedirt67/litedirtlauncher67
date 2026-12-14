# litedirtLauncher

A custom Android Minecraft Java launcher project combining the litedirtLauncher/Zalith-inspired interface with Pojav-compatible runtime source and Mojolauncher's Mesa/LTW renderer stack.

## Engine and renderer tracks

- **PojavLauncher engine** builds the upstream PojavLauncher `v3_openjdk` source and provides the base Minecraft Java runtime implementation.
- **Mojolauncher renderer** builds Mojolauncher's `v3_openjdk` source with its 26.3 Mesa, LTW shader improvements, NeoForge startup fixes, and 26.4 support. Mojolauncher is used as the source for the high-compatibility renderer stack.
- **litedirtLauncher UI** provides the dark green launcher interface, version/profile navigation, library views, settings, mods, texture/resource pack entry points, and local profile state.

## APK builds

GitHub Actions builds all three tracks. Mojolauncher artifacts are normally 70–100 MiB. The CI APKs are debug/unsigned variants unless a valid project-owned keystore is configured.

## Mods and resource packs

The upstream launcher engines retain their existing Minecraft instance directories and mod/resource-pack management. The next UI integration step adds first-party file browsing and direct download/import controls mapped to those directories.

## Build locally

```sh
gradle assembleDebug assembleRelease
```

Pojav:

```sh
git clone --recursive --branch v3_openjdk https://github.com/PojavLauncherTeam/PojavLauncher.git
cd PojavLauncher
./gradlew :app_pojavlauncher:assembleDebug
```

Mojolauncher:

```sh
git clone --recursive --branch v3_openjdk https://github.com/MojoLauncher/MojoLauncher.git
cd MojoLauncher
./gradlew :app_mojo:assembleFullRelease
```

## Upstream projects

- [PojavLauncher](https://github.com/PojavLauncherTeam/PojavLauncher)
- [MojoLauncher](https://github.com/MojoLauncher/MojoLauncher)
- [Zalith Launcher](https://github.com/ZalithLauncher/ZalithLauncher)

The original litedirtLauncher UI scaffold is under the MIT License; see [LICENSE](LICENSE). All integrated engine code remains subject to upstream LGPL/GPL licenses and notices.
