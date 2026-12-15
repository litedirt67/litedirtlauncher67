package com.litedirt.launcher

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun HomeScreen(
    playerName: String,
    selectedVersion: String,
    renderer: String,
    onVersionClick: () -> Unit,
    onLaunchClick: () -> Unit,
    onVersionsClick: () -> Unit,
    onLibraryClick: () -> Unit,
    onRendererChange: (String) -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 13.dp),
        verticalArrangement = Arrangement.spacedBy(17.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("MINECRAFT · JAVA EDITION", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                Spacer(Modifier.height(4.dp))
                Text("Your world,\nyour way.", color = TextPrimary, fontSize = 30.sp, lineHeight = 35.sp, fontWeight = FontWeight.Bold)
            }
            Surface(shape = CircleShape, color = Mint.copy(alpha = 0.1f), border = androidx.compose.foundation.BorderStroke(1.dp, Mint.copy(alpha = 0.3f))) {
                Row(Modifier.padding(horizontal = 10.dp, vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
                    WindGlyphIcon(WindGlyph.Spark, Modifier.size(14.dp), Mint)
                    Spacer(Modifier.width(5.dp))
                    Text("READY", color = Mint, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.7.sp)
                }
            }
        }

        GlassPanel(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(28.dp)) {
            Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(15.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    BrandMark(Modifier.size(25.dp))
                    Text("WELCOME BACK, ${playerName.uppercase()}", color = Aqua, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.8.sp)
                }
                Text("Pick up where\nthe adventure begins.", color = TextPrimary, fontSize = 23.sp, lineHeight = 28.sp, fontWeight = FontWeight.SemiBold)
                Text(
                    "A pocket-sized home for your Minecraft Java profiles, worlds, and mods.",
                    color = Muted,
                    fontSize = 13.sp,
                    lineHeight = 19.sp,
                )
                Surface(
                    onClick = onVersionClick,
                    shape = RoundedCornerShape(18.dp),
                    color = PanelRaised,
                    border = androidx.compose.foundation.BorderStroke(1.dp, GlassLine),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(Modifier.padding(horizontal = 14.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                        WindGlyphIcon(WindGlyph.Cube, Modifier.size(25.dp), Mint)
                        Spacer(Modifier.width(11.dp))
                        Column(Modifier.weight(1f)) {
                            Text("ACTIVE PROFILE", color = Muted, fontSize = 9.sp, letterSpacing = 1.1.sp)
                            Spacer(Modifier.height(3.dp))
                            Text("Minecraft $selectedVersion", color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        }
                        WindGlyphIcon(WindGlyph.Chevron, Modifier.size(20.dp), Aqua, "Choose profile")
                    }
                }
                Button(
                    onClick = onLaunchClick,
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    shape = RoundedCornerShape(17.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Aqua, contentColor = Ink),
                ) {
                    WindGlyphIcon(WindGlyph.Play, Modifier.size(21.dp), Ink)
                    Spacer(Modifier.width(8.dp))
                    Text("PLAY", fontWeight = FontWeight.ExtraBold, letterSpacing = 1.8.sp)
                }
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("ZALITH CORE  ×  MOJO RENDERERS", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.1.sp, modifier = Modifier.weight(1f))
            GlassChip(label = { Text("PREVIEW", fontSize = 9.sp, fontWeight = FontWeight.Bold) }, color = Violet, horizontalPadding = 8.dp)
        }
        GlassPanel(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                RendererOption(
                    title = "Mojo · LTW",
                    detail = "Shader-friendly renderer · compatibility profile",
                    selected = renderer == "Mojo · LTW",
                    accent = Aqua,
                    onClick = { onRendererChange("Mojo · LTW") },
                )
                RendererOption(
                    title = "Turnip · Vulkan",
                    detail = "Recommended for supported Qualcomm Adreno GPUs",
                    selected = renderer == "Turnip · Vulkan",
                    accent = Mint,
                    onClick = { onRendererChange("Turnip · Vulkan") },
                )
                Text(
                    "Renderer selection is a design preview and is not yet linked to the game runtime.",
                    color = Muted,
                    fontSize = 11.sp,
                    lineHeight = 16.sp,
                    modifier = Modifier.padding(horizontal = 3.dp, vertical = 2.dp),
                )
            }
        }

        Text("YOUR SHORTCUTS", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(11.dp)) {
            ShortcutCard(
                title = "Versions",
                detail = "Profiles & loaders",
                glyph = WindGlyph.Versions,
                modifier = Modifier.weight(1f),
                onClick = onVersionsClick,
            )
            ShortcutCard(
                title = "Library",
                detail = "Mods & worlds",
                glyph = WindGlyph.Library,
                modifier = Modifier.weight(1f),
                onClick = onLibraryClick,
            )
        }

        Text(
            "WINDUI FLUID GLASS  ·  ENGINE LINK IN PROGRESS",
            color = Muted.copy(alpha = 0.8f),
            fontSize = 9.sp,
            letterSpacing = 0.8.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally).padding(bottom = 3.dp),
        )
    }
}

@Composable
private fun RendererOption(
    title: String,
    detail: String,
    selected: Boolean,
    accent: Color,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = if (selected) accent.copy(alpha = 0.1f) else PanelRaised.copy(alpha = 0.7f),
        border = androidx.compose.foundation.BorderStroke(1.dp, if (selected) accent.copy(alpha = 0.36f) else GlassLine),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(Modifier.padding(horizontal = 12.dp, vertical = 11.dp), verticalAlignment = Alignment.CenterVertically) {
            WindGlyphIcon(WindGlyph.Shader, Modifier.size(23.dp), accent)
            Spacer(Modifier.width(11.dp))
            Column(Modifier.weight(1f)) {
                Text(title, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(3.dp))
                Text(detail, color = Muted, fontSize = 10.sp, lineHeight = 14.sp)
            }
            if (selected) WindGlyphIcon(WindGlyph.Check, Modifier.size(19.dp), accent, "Selected renderer")
        }
    }
}

@Composable
private fun ShortcutCard(
    title: String,
    detail: String,
    glyph: WindGlyph,
    modifier: Modifier,
    onClick: () -> Unit,
) {
    GlassPanel(modifier = modifier.clickable(onClick = onClick), shape = RoundedCornerShape(21.dp)) {
        Column(Modifier.fillMaxWidth().padding(15.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            WindGlyphIcon(glyph, Modifier.size(23.dp), Aqua)
            Text(title, color = TextPrimary, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Text(detail, color = Muted, fontSize = 11.sp)
        }
    }
}

@Composable
internal fun SettingsScreen(
    renderer: String,
    onRendererChange: (String) -> Unit,
    keepSignedIn: Boolean,
    onKeepSignedInChange: (Boolean) -> Unit,
    notifications: Boolean,
    onNotificationsChange: (Boolean) -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 17.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        ScreenHeading("Settings & Java Runtime", "Runtime options are visual previews and are not connected to the game engine.")
        Text("JAVA RUNTIME", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
        GlassPanel(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.fillMaxWidth().padding(horizontal = 15.dp, vertical = 5.dp)) {
                RuntimePreviewRow("Java Runtime", "Java 21 · runtime pending")
                RuntimePreviewRow("RAM Allocation", "Profile default · not configured")
                RuntimePreviewRow("Game Resolution", "85% · mobile optimized preview")
                RuntimePreviewRow("Game Directory", "/storage/emulated/0/LiteDirtLauncher/.minecraft · sample")
                RuntimePreviewRow("On-Screen Controls", "Custom layout · editor not connected")
            }
        }
        Text("RENDERER SELECTION", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
        GlassPanel(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.fillMaxWidth().padding(15.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                RendererOption("Mojo · LTW", "Mojolauncher renderer · shaders and compatibility", renderer == "Mojo · LTW", Aqua) { onRendererChange("Mojo · LTW") }
                RendererOption("Turnip · Vulkan", "For compatible Adreno devices and drivers", renderer == "Turnip · Vulkan", Mint) { onRendererChange("Turnip · Vulkan") }
                Text("These controls are a UI preview; runtime switching is not connected.", color = Muted, fontSize = 11.sp, lineHeight = 16.sp)
            }
        }
        Text("APP", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
        GlassPanel(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.fillMaxWidth()) {
                SettingToggle("Remember profile", "Keep this local preview profile selected.", keepSignedIn, onKeepSignedInChange)
                SettingToggle("Launcher notices", "Show update and download notices.", notifications, onNotificationsChange)
            }
        }
        GlassPanel(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp)) {
            Row(Modifier.fillMaxWidth().padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                BrandMark(Modifier.size(32.dp))
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("litedirtLauncher", color = TextPrimary, fontWeight = FontWeight.SemiBold)
                    Text("WindUI preview · Zalith + Mojo inspired", color = Muted, fontSize = 11.sp)
                }
            }
        }
    }
}

@Composable
private fun RuntimePreviewRow(title: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text(title, color = TextPrimary, fontWeight = FontWeight.Medium, fontSize = 13.sp)
            Spacer(Modifier.height(3.dp))
            Text(value, color = Muted, fontSize = 10.sp, lineHeight = 14.sp)
        }
        WindGlyphIcon(WindGlyph.Chevron, Modifier.size(18.dp), Muted)
    }
}

@Composable
internal fun ScreenHeading(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Text(title, color = TextPrimary, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Muted, fontSize = 13.sp, lineHeight = 19.sp)
    }
}

@Composable
private fun SettingToggle(title: String, description: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 15.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 14.dp)) {
            Text(title, color = TextPrimary, fontWeight = FontWeight.Medium)
            Spacer(Modifier.height(4.dp))
            Text(description, color = Muted, fontSize = 11.sp, lineHeight = 16.sp)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
