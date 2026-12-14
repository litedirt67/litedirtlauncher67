# litedirtLauncher

A custom Android Minecraft Java launcher project combining the litedirtLauncher/Zalith-inspired interface with Pojav-compatible runtime source and Mojolauncher's Mesa/LTW renderer stack.

## Renderer recommendation

- **Recommended: Turnip + Vulkan** for Qualcomm Adreno GPUs.
- Mojolauncher's Mesa 26.3 and LTW renderer stack remains available as a compatibility fallback for shader-heavy and modded clients.
- NeoForge, Fabric, Forge, resource packs, shaders, worlds, and mods are managed by the upstream instance engine once full runtime integration is connected.

## Engine and renderer tracks

- **PojavLauncher engine** builds the upstream PojavLauncher `v3_openjdk` source.
- **Mojolauncher renderer** builds Mojolauncher's `v3_openjdk` source with Mesa 26.3, LTW shader improvements, NeoForge startup fixes, and 26.4 support.
- **litedirtLauncher UI** provides the dark green launcher interface, profiles, version navigation, library views, and settings.

## APK builds

GitHub Actions builds all three tracks. Mojolauncher artifacts are normally 70–100 MiB. CI APKs are debug/unsigned variants unless a project-owned keystore is configured.

Native source builds usually take more than 5 minutes on GitHub Actions; 10–20 minutes is typical for a cold first build.

## Upstream projects

- [PojavLauncher](https://github.com/PojavLauncherTeam/PojavLauncher)
- [MojoLauncher](https://github.com/MojoLauncher/MojoLauncher)
- [Zalith Launcher](https://github.com/ZalithLauncher/ZalithLauncher)

The original litedirtLauncher UI scaffold is under the MIT License; see [LICENSE](LICENSE). Integrated engine code remains subject to upstream LGPL/GPL licenses and notices.
