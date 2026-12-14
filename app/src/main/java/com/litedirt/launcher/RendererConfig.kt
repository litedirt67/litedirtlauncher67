package com.litedirt.launcher

object RendererConfig {
    const val RECOMMENDED_RENDERER = "Turnip"
    const val RECOMMENDED_DRIVER = "Vulkan"

    val recommendedDevices = listOf("Qualino Adreno", "Adreno 5xx", "Adreno 6xx", "Adreno 7xx")

    fun defaultDescription(): String =
        "Turnip is recommended for Adreno devices. Mojolauncher Mesa/LTW remains the compatibility fallback."
}
