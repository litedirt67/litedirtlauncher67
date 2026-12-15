# litedirtLauncher

An Android launcher for Minecraft: Java Edition, built from the open-source Zalith Launcher 1.4.1.4 project and branded with the `litedirtLauncher` app name.

## Direct APK download

The latest original-runtime release is **LiteDirtLauncher v1.0.2**, following v1.0.1. It adds Mojo's native OpenLTW renderer as an optional renderer on GLES 3 devices; GL4ES remains the default. Download the ARM64, ARMv7, x86, x86_64, or universal APK from the [v1.0.2 release page](https://github.com/litedirt67/litedirtlauncher67/releases/tag/litedirtlauncher-v1.0.2). The **Android builds** workflow builds the five direct `.apk` assets and publishes each only when it is between 100,000,000 and 300,000,000 bytes. It does not pad or otherwise alter files to meet the limits; the release assets are APKs, not Actions ZIPs.

This is a debug-signed build for direct installation/testing, not a Play Store release. Its application ID retains Zalith's upstream ID with a `.debug` suffix. The original runtime build includes Zalith's working game launcher, account management, versions, mods, shaders, and Java/runtime settings. The separate litedirt UI workflow remains a standalone dashboard preview and is not the game runtime.

The original runtime uses an independent LiteDirtLauncher landscape design: a glass-style Home dashboard with the active account, selected game version, launch action, and working quick tools, plus **Versions**, **Mods & Shaders**, **Accounts**, and **Settings** navigation. The navigation icons are original vector artwork, and opening Mods supplies the selected version's mods-folder path (or creates the default folder when no version is selected). The runtime bundles Mojo OpenLTW as a selectable native renderer only on devices reporting GLES 3 support; it does not change the default renderer. The standalone Compose preview uses a separate original dark-glass dashboard, custom-drawn voxel scenery, launcher mark, and navigation glyphs; it does not bundle third-party icon packs or UI kits, and its renderer choices remain visual previews.

The landscape-only dashboard preview is built and released separately from the Zalith runtime. The `LiteDirtLauncher UI release` workflow creates tagged preview releases with a direct debug APK. Version instances and mod/shader entries are sample data; local toggles only affect the preview. Game launch, account authentication, downloads/installs, renderer changes, and Java/RAM configuration are not connected to the runtime.

## Source and licenses

The runtime builds use Zalith Launcher source commit [`6550846`](https://github.com/ZalithLauncher/ZalithLauncher/tree/6550846bb8e9496d8c83ed8b3b8d924a1e7b3e1d), licensed under GPL-3.0. CI builds Mojo OpenLTW from source commit [`b8503f8`](https://github.com/MojoLauncher/LTW/tree/b8503f8509cc8dafb6ec2b909cd4b533bc941062), licensed under LGPL-3.0, then applies the LiteDirt navigation, renderer registration, icon, and release-branding overlay from `.github/scripts/apply-runtime-overlay.py`. Upstream source and licenses are available at those commits; this repository contains the overlay and reproducible build workflow.

The repository also contains the original litedirtLauncher UI scaffold under the MIT License ([LICENSE](LICENSE)), PojavLauncher engine build workflow, and Mojolauncher source under its upstream license. Those are separate from the direct Zalith-based APK build.

## GPU renderer

OpenLTW is an OpenGL core-to-OpenGL ES wrapper and requires a device that reports GLES 3 support. It is an optional engine renderer, not a UI mode; compatibility and performance depend on the Android graphics driver and game/mod configuration. Other Vulkan/Turnip choices depend on the runtime's available drivers and device support.
