# litedirtLauncher

An Android launcher for Minecraft: Java Edition, built from the open-source Zalith Launcher 1.4.1.4 project and branded with the `litedirtLauncher` app name.

## Direct APK download

Run the **Android builds** workflow manually to build ARM64, ARMv7, x86, x86_64, and universal APKs. CI publishes each as a direct `.apk` asset in a GitHub Release only when that actual APK is between 100,000,000 and 300,000,000 bytes. It does not pad or otherwise alter the files to meet the limits. The release assets are the APKs themselves, not Actions ZIPs.

This is a debug-signed build for direct installation/testing, not a Play Store release. Its application ID retains Zalith's upstream ID with a `.debug` suffix. The app includes Zalith's launcher/runtime features; the separate litedirt UI workflow is still a visual prototype and is not the engine-backed release.

The Compose dashboard uses an original dark-glass, wide-screen style based on the provided mockup, with custom-drawn voxel scenery, launcher mark, and navigation glyphs; it does not bundle third-party icon packs or UI kits. Mojo LTW and Turnip/Vulkan choices are visual previews, not live renderer settings.

The wide-screen dashboard preview is built and released separately from the Zalith runtime. The `LiteDirtLauncher UI release` workflow creates the tagged `litedirtlauncher-windui-v1.0.0` release with a direct debug APK. The dashboard's sample profiles, game launch, account, renderer, and device-status controls are clearly marked preview-only.

## Source and licenses

The ARM64 build uses Zalith Launcher source commit [`6550846`](https://github.com/ZalithLauncher/ZalithLauncher/tree/6550846bb8e9496d8c83ed8b3b8d924a1e7b3e1d), licensed under GPL-3.0. The CI workflow applies the two app-name changes and builds the APK. The complete upstream source and license are available at that commit; this repository contains the corresponding build workflow.

The repository also contains the original litedirtLauncher UI scaffold under the MIT License ([LICENSE](LICENSE)), PojavLauncher engine build workflow, and Mojolauncher source under its upstream license. Those are separate from the direct Zalith-based APK build.

## GPU renderer

Zalith supports renderer plugins and Vulkan-based renderer options. Turnip is commonly recommended for Qualcomm Adreno devices; actual compatibility depends on device, driver, and Minecraft version.
