package com.litedirt.launcher

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.horizontalScroll
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class LibraryItem(
    val name: String,
    val kind: String,
    val category: String,
    val detail: String,
    val glyph: WindGlyph,
)

@Composable
fun ZalithDownloadScreen() {
    var search by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf("Installed Mods") }
    val categories = listOf("Installed Mods", "Resource Packs", "Shaderpacks")
    var enabledItems by remember { mutableStateOf(setOf("Sodium-NeoForge.jar", "IrisShaders.jar", "Lithium.jar", "FerriteCore.jar")) }
    val entries = listOf(
        LibraryItem("Sodium-NeoForge.jar", "MOD · CLIENT", "Installed Mods", "Rendering optimization · sample entry", WindGlyph.Spark),
        LibraryItem("IrisShaders.jar", "MOD · SHADERS", "Installed Mods", "Shader support · sample entry", WindGlyph.Shader),
        LibraryItem("Lithium.jar", "MOD · PERFORMANCE", "Installed Mods", "Game logic optimization · sample entry", WindGlyph.Cube),
        LibraryItem("FerriteCore.jar", "MOD · MEMORY", "Installed Mods", "Memory optimization · sample entry", WindGlyph.Mods),
        LibraryItem("Faithful", "RESOURCE PACK", "Resource Packs", "Classic textures · sample entry", WindGlyph.Folder),
        LibraryItem("Complementary Reimagined", "SHADERPACK", "Shaderpacks", "Shader profile · sample entry", WindGlyph.Shader),
    )

    Column(
        Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 13.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        ScreenHeading("Mods & Shaders", "Manage sample mods, resource packs, and shader profiles.")
        Row(
            Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            categories.forEach { item ->
                Surface(
                    onClick = { category = item },
                    shape = RoundedCornerShape(100.dp),
                    color = if (category == item) Aqua.copy(alpha = 0.13f) else Panel,
                    border = androidx.compose.foundation.BorderStroke(1.dp, if (category == item) Aqua.copy(alpha = 0.34f) else GlassLine),
                ) {
                    Text(
                        item,
                        color = if (category == item) Aqua else Muted,
                        fontSize = 12.sp,
                        fontWeight = if (category == item) FontWeight.SemiBold else FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
                    )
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
                        if (search.isEmpty()) Text("Search ${category.lowercase()}", color = Muted, fontSize = 14.sp)
                        inner()
                    },
                )
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("INSTALLED CONTENT", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.3.sp, modifier = Modifier.weight(1f))
            GlassChip(label = { Text("SAMPLE DATA", fontSize = 9.sp, fontWeight = FontWeight.Bold) }, color = Violet, horizontalPadding = 8.dp)
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.weight(1f)) {
            items(entries.filter { item ->
                item.category == category && (
                    item.name.contains(search, ignoreCase = true) ||
                        item.kind.contains(search, ignoreCase = true) ||
                        item.detail.contains(search, ignoreCase = true)
                    )
            }) { item ->
                GlassPanel(Modifier.fillMaxWidth(), RoundedCornerShape(19.dp)) {
                    Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = Aqua.copy(alpha = 0.1f),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Aqua.copy(alpha = 0.2f)),
                        ) {
                            WindGlyphIcon(item.glyph, Modifier.padding(11.dp).size(23.dp), Aqua)
                        }
                        Spacer(Modifier.width(13.dp))
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(item.name, color = TextPrimary, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                            Text(item.kind, color = Aqua, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.8.sp)
                            Text(item.detail, color = Muted, fontSize = 10.sp, lineHeight = 15.sp)
                        }
                        Switch(
                            checked = item.name in enabledItems,
                            onCheckedChange = { enabled ->
                                enabledItems = if (enabled) enabledItems + item.name else enabledItems - item.name
                            },
                        )
                    }
                }
            }
        }
        GlassPanel(Modifier.fillMaxWidth(), RoundedCornerShape(15.dp)) {
            Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                WindGlyphIcon(WindGlyph.Spark, Modifier.size(17.dp), Violet)
                Spacer(Modifier.width(8.dp))
                Text("These sample toggles change preview state only; no files are installed or loaded.", color = Muted, fontSize = 10.sp, lineHeight = 15.sp)
            }
        }
    }
}
