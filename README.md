# LiteDirtLauncher

LiteDirtLauncher is an original landscape launcher hub and a separate Minecraft: Java Edition runtime. The hub uses a custom iOS-inspired layout; the runtime keeps the engine-backed version, account, launch, file, and mod-management features.

## Direct APK download

The latest game runtime is **LiteDirtLauncher v1.0.4**. Download the ARM64, ARMv7, x86, x86_64, or universal APK from the [v1.0.4 release page](https://github.com/litedirt67/litedirtlauncher67/releases/tag/litedirtlauncher-v1.0.4). The **Android builds** workflow publishes direct `.apk` assets, not Actions ZIPs, after verifying each APK's size.

The separate original landscape **LiteDirtLauncher Hub v1.0.5** is available from its [hub release page](https://github.com/litedirt67/litedirtlauncher67/releases/tag/litedirtlauncher-hub-v1.0.5). Install both apps: the hub guides installation and opens the game runtime. Runtime v1.0.4 replaces the app shell and Home, Anarchy, Versions, Mods, Accounts, and Settings layouts with LiteDirt-owned layouts and a distinct visual system. Engine-backed game actions remain intact. The Anarchy shortcut saves and copies a server address; add it to Minecraft Multiplayer yourself. It does not automatically edit the game's server list or bundle an Anarchy modpack, cheats, or rule-bypass features.

Both downloads are debug-signed builds for direct installation/testing, not Play Store releases. The runtime's Android application ID retains the upstream ID with a `.debug` suffix. The Mods destination always receives its required profile path, including when no version has been selected. OpenLTW is an optional renderer on GLES 3 devices; GL4ES remains the default.

## Source and licenses

The runtime builds use Zalith Launcher source commit [`6550846`](https://github.com/ZalithLauncher/ZalithLauncher/tree/6550846bb8e9496d8c83ed8b3b8d924a1e7b3e1d), licensed under GPL-3.0. CI builds Mojo OpenLTW from source commit [`b8503f8`](https://github.com/MojoLauncher/LTW/tree/b8503f8509cc8dafb6ec2b909cd4b533bc941062), licensed under LGPL-3.0, then applies the LiteDirt navigation, renderer registration, icon, and release-branding overlay from `.github/scripts/apply-runtime-overlay.py`. Upstream source and licenses are available at those commits; this repository contains the overlay and reproducible build workflow.

The repository also contains the LiteDirtLauncher hub source under the MIT License ([LICENSE](LICENSE)), PojavLauncher engine build workflow, and MojoLauncher source under its upstream license. These components remain separate from the runtime APK build.

## GPU renderer

OpenLTW is an OpenGL core-to-OpenGL ES wrapper and requires a device that reports GLES 3 support. It is an optional engine renderer, not a UI mode; compatibility and performance depend on the Android graphics driver and game/mod configuration. Other Vulkan/Turnip choices depend on the runtime's available drivers and device support.
