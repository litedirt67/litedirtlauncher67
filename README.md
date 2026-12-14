# litedirtLauncher

A custom Android Minecraft Java launcher project combining the litedirtLauncher/Zalith-inspired interface with Pojav-compatible runtime source and Mojolauncher's Mesa/LTW renderer stack.

## APK downloads

The litedirtLauncher UI and Pojav engine builds remain available as GitHub Actions artifacts (download ZIP, then extract the APK). For Mojolauncher, manually run the **Android builds** workflow: when its APK is at least 100,000,000 bytes, CI publishes a GitHub Release with a direct `.apk` asset, avoiding the Actions artifact ZIP wrapper. CI refuses to publish a smaller file; it does not pad APKs to meet the size threshold. GitHub Releases can be downloaded directly as APK files.

## Engine and renderer tracks

- **PojavLauncher engine** builds the upstream PojavLauncher `v3_openjdk` source.
- **Mojolauncher renderer** builds Mojolauncher's `v3_openjdk` source with Mesa 26.3, LTW shader improvements, NeoForge startup fixes, and 26.4 support.
- **litedirtLauncher UI** provides the dark green launcher interface, profiles, version navigation, library views, and settings.

The Mojolauncher APK must be at least 100,000,000 bytes for a direct release. Its exact build size can vary. CI APKs are unsigned/debug variants unless a project-owned keystore is configured.

## Renderer recommendation

- **Recommended: Turnip + Vulkan** for Qualcomm Adreno GPUs.
- Mojolauncher's Mesa/LTW renderer stack remains available for compatibility.

## Mods and resource packs

The screenshots-inspired UI has entry points for mods, modpacks, resource packs, worlds, and shader packs. Marketplace cards are currently preview data; engine-backed downloads and instance file management are not integrated yet.

## Upstream projects

- [PojavLauncher](https://github.com/PojavLauncherTeam/PojavLauncher)
- [MojoLauncher](https://github.com/MojoLauncher/MojoLauncher)
- [Zalith Launcher](https://github.com/ZalithLauncher/ZalithLauncher)

The original litedirtLauncher UI scaffold is under the MIT License; see [LICENSE](LICENSE). Integrated engine code remains subject to upstream LGPL/GPL licenses and notices.

## justice-h2 Mojolauncher engine source

The `engine/` directory contains the Mojolauncher justicia-h2 Android source archive supplied for this project, including native submodule sources for GLFW, Mojo exec, SDL, and NoBlocklist. Build it from:

```sh
cd engine
./gradlew :app_mojo:assembleFullRelease
```

This source retains Mojolauncher's upstream LGPL-3.0 license and build identity until a separately authorized rebrand/signing integration is added.
