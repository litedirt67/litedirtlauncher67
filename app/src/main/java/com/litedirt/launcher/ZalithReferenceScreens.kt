package com.litedirt.launcher

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ZalithVersionScreen(
    selectedVersion: String,
    onInstallClick: (String) -> Unit,
) {
    var selectedTab by rememberSaveable { mutableStateOf("RELEASE") }
    var search by rememberSaveable { mutableStateOf("") }
    val versions = listOf("1.21.4", "1.21.1", "1.20.4", "1.20.1", "1.19.4", "1.18.2", "1.16.5", "26.4")
    val tabs = listOf("RELEASE", "SNAPSHOT", "MODDED")

    Column(
        Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 13.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        ScreenHeading("Versions & instances", "Choose a sample game installation for your profile.")
        GlassPanel(Modifier.fillMaxWidth(), RoundedCornerShape(17.dp)) {
            Row(Modifier.fillMaxWidth().padding(5.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                tabs.forEach { tab ->
                    Surface(
                        onClick = { selectedTab = tab },
                        shape = RoundedCornerShape(13.dp),
                        color = if (selectedTab == tab) Aqua.copy(alpha = 0.13f) else androidx.compose.ui.graphics.Color.Transparent,
                        modifier = Modifier.weight(1f),
                    ) {
                        Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                            Text(
                                text = tab,
                                color = if (selectedTab == tab) Aqua else Muted,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.5.sp,
                                modifier = Modifier.padding(vertical = 11.dp),
                            )
                        }
                    }
                }
            }
        }
        GlassPanel(Modifier.fillMaxWidth(), RoundedCornerShape(16.dp)) {
            Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 13.dp), verticalAlignment = Alignment.CenterVertically) {
                WindGlyphIcon(WindGlyph.Search, Modifier.size(19.dp), Muted)
                Spacer(Modifier.width(10.dp))
                BasicTextField(
                    value = search,
                    onValueChange = { search = it },
                    singleLine = true,
                    textStyle = TextStyle(color = TextPrimary, fontSize = 14.sp),
                    cursorBrush = SolidColor(Aqua),
                    modifier = Modifier.fillMaxWidth(),
                    decorationBox = { inner ->
                        if (search.isEmpty()) Text("Search versions", color = Muted, fontSize = 14.sp)
                        inner()
                    },
                )
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("$selectedTab INSTANCES", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp, modifier = Modifier.weight(1f))
            GlassChip(label = { Text("SAMPLE LIST", fontSize = 9.sp, fontWeight = FontWeight.Bold) }, color = Violet, horizontalPadding = 8.dp)
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(9.dp), modifier = Modifier.weight(1f)) {
            items(versions.filter { it.contains(search, ignoreCase = true) }) { version ->
                val isSelected = version == selectedVersion
                Surface(
                    onClick = { onInstallClick(version) },
                    shape = RoundedCornerShape(17.dp),
                    color = if (isSelected) Aqua.copy(alpha = 0.1f) else Panel,
                    border = androidx.compose.foundation.BorderStroke(1.dp, if (isSelected) Aqua.copy(alpha = 0.3f) else GlassLine),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(Modifier.padding(horizontal = 14.dp, vertical = 13.dp), verticalAlignment = Alignment.CenterVertically) {
                        WindGlyphIcon(WindGlyph.Cube, Modifier.size(24.dp), if (isSelected) Aqua else Muted)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(
                                when (version) {
                                    "1.21.4" -> "$version · NeoForge"
                                    "1.20.1" -> "$version · Fabric"
                                    "1.16.5" -> "$version · OptiFine"
                                    else -> "$version · Vanilla Release"
                                },
                                color = TextPrimary,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp,
                            )
                            Text(if (isSelected) "Active · sample instance" else "Tap to select · preview data", color = Muted, fontSize = 10.sp)
                        }
                        if (isSelected) WindGlyphIcon(WindGlyph.Check, Modifier.size(19.dp), Aqua, "Selected")
                        else WindGlyphIcon(WindGlyph.Chevron, Modifier.size(19.dp), Muted)
                    }
                }
            }
        }
    }
}

@Composable
fun ZalithModInstallScreen(onBack: () -> Unit) {
    val loaders = listOf("Fabric", "Forge", "NeoForge", "Quilt", "OptiFine")
    Column(
        Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 15.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Surface(onClick = onBack, color = androidx.compose.ui.graphics.Color.Transparent) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                WindGlyphIcon(WindGlyph.Back, Modifier.size(24.dp), Aqua, "Back")
                Spacer(Modifier.width(7.dp))
                Text("Back to versions", color = Aqua, fontSize = 13.sp)
            }
        }
        ScreenHeading("Mod loaders", "Choose a loader for the selected game profile.")
        Text("PREVIEW · INSTALL IS NOT CONNECTED", color = Violet, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        loaders.forEach { loader ->
            GlassPanel(Modifier.fillMaxWidth(), RoundedCornerShape(17.dp)) {
                Row(Modifier.fillMaxWidth().padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                    WindGlyphIcon(WindGlyph.Mods, Modifier.size(24.dp), Mint)
                    Spacer(Modifier.width(12.dp))
                    Text(loader, color = TextPrimary, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                    WindGlyphIcon(WindGlyph.Chevron, Modifier.size(19.dp), Muted)
                }
            }
        }
    }
}
