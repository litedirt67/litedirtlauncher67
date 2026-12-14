# litedirtLauncher

A custom Android launcher project inspired by the visual direction of Zalith Launcher, with Mojolauncher/Pojav-compatible runtime worktracked separately.

## APK builds

GitHub Actions provides two build tracks:

- **litedirtLauncher** — the current Kotlin/Jetpack Compose UI preview.
- **Mojolauncher justicia-h2** — builds Mojolauncher's public `v3_openjdk` source from the upstream repository and includes the 26.4/Mesa 26.3-era runtime fixes listed in the upstream release. The resulting APK is normally 70–100 MiB and is uploaded as an unsigned/CI release artifact.

The Mojolauncher build uses Mojolauncher's upstream LGPL-3.0 source and does not claim Mojolauncher's keystore or public branded release identity. Add a project-owned signing keystore only if you control and are authorized to distribute that launcher identity.

## Build locally

For the litedirtLauncher UI:

```sh
gradle assembleDebug assembleRelease
```

For Mojolauncher source:

```sh
git clone --recursive --branch v3_openjdk https://github.com/MojoLauncher/MojoLauncher.git
cd MojoLauncher
./gradlew :app_mojo:assembleFullRelease
```

## Upstream projects

- [MojoLauncher](https://github.com/MojoLauncher/MojoLauncher)
- [Zalith Launcher](https://github.com/ZalithLauncher/ZalithLauncher)
- [PojavLauncher](https://github.com/PojavLauncherTeam/PojavLauncher)

The original litedirtLauncher UI scaffold is released under the MIT License; see [LICENSE](LICENSE). Future runtime integration must retain the upstream source licenses and notices.
