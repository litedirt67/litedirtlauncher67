# litedirtLauncher

An Android launcher for Minecraft: Java Edition, built from the open-source Zalith Launcher 1.4.1.4 project and branded with the `litedirtLauncher` app name.

## Direct APK download

Run the **Android builds** workflow manually to build the ARM64 (`arm64-v8a`) APK. CI publishes a direct `.apk` asset in a GitHub Release only when the actual APK is between 100,000,000 and 300,000,000 bytes. It does not pad or otherwise alter the file to meet the limits. The release asset is the APK itself, not an Actions ZIP.

This is a debug-signed build for direct installation/testing, not a Play Store release. Its application ID retains Zalith's upstream ID with a `.debug` suffix. The app includes Zalith's launcher/runtime features; the separate litedirt UI workflow is still a visual prototype and is not the engine-backed release.

## Source and licenses

The ARM64 build uses Zalith Launcher source commit [`6550846`](https://github.com/ZalithLauncher/ZalithLauncher/tree/6550846bb8e9496d8c83ed8b3b8d924a1e7b3e1d), licensed under GPL-3.0. The CI workflow applies the two app-name changes and builds the APK. The complete upstream source and license are available at that commit; this repository contains the corresponding build workflow.

The repository also contains the original litedirtLauncher UI scaffold under the MIT License ([LICENSE](LICENSE)), PojavLauncher engine build workflow, and Mojolauncher source under its upstream license. Those are separate from the direct Zalith-based APK build.

## GPU renderer

Zalith supports renderer plugins and Vulkan-based renderer options. Turnip is commonly recommended for Qualcomm Adreno devices; actual compatibility depends on device, driver, and Minecraft version.
