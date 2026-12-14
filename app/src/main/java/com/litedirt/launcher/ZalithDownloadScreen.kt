package com.litedirt.launcher

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Page = Color(0xFFEAF4F7)
private val Card = Color(0xFFFFFFFF)
private val TextDark = Color(0xFF20272A)
private val MutedText = Color(0xFF748087)
private val Cyan = Color(0xFF0CA2C9)

private data class ModItem(
    val name: String,
    val categories: List<String>,
    val description: String,
    val downloads: String,
    val author: String,
    val platform: String,
    val compatibility: String,
)

@Composable
fun ZalithDownloadScreen() {
    var search by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Download Mod") }
    val mods = listOf(
        ModItem("Let It Walk!", listOf("Technology", "Redstone"), "Sable addon: Build Your Own Mechas!", "85.28 Ten Thousand", "qwxon", "CurseForge", "NeoForge"),
        ModItem("Dungeons Takeover", listOf("Biomes", "Structures", "Adventure", "Mods"), "Dungeons Takeover aims to expand upon the game using reimagined Dungeons content.", "9575", "RatRod", "CurseForge", "Forge, NeoForge"),
        ModItem("Souldercraft Tamished Legacy", listOf("Adventure", "Equipment"), "Bringing Elden Ring weapons and Armor to life in Minecraft!", "3.58 Ten Thousand", "Bandit_Bytes", "CurseForge", "Forge, Fabric, NeoForge"),
        ModItem("Wishlist", listOf("Utility"), "A simple, featureful client-side wishlist mod with JEI/EMI compatibility.", "1.41 Ten Thousand", "Ochico", "CurseForge", "Forge, Fabric, NeoForge"),
        ModItem("GeckoLib", listOf("Library"), "GeckoLib provides 3D animations and rendering helpers.", "3.12 Million", "GeckoLib", "CurseForge", "Forge, Fabric, NeoForge"),
    )

    Row(modifier = Modifier.fillMaxSize().background(Page)) {
        Column(modifier = Modifier.width(160.dp).fillMaxHeight().background(Color.White).padding(horizontal = 12.dp, vertical = 20.dp)) {
            listOf(
                "Download Mod" to Icons.Filled.Settings,
                "Download Modpack" to Icons.Filled.Inventory,
                "Download Resource Pack" to Icons.Filled.GridView,
                "Download World" to Icons.Filled.Public,
                "Download Shader Pack" to Icons.Filled.Lightbulb,
            ).forEach { (label, icon) -> DownloadCategory(label, icon, category == label) { category = label } }
        }

        Column(modifier = Modifier.weight(2.25f).fillMaxHeight().padding(start = 18.dp, end = 18.dp, top = 18.dp)) {
            BasicTextField(
                value = search,
                onValueChange = { search = it },
                modifier = Modifier.fillMaxWidth().height(46.dp),
                textStyle = TextStyle(color = TextDark),
                cursorBrush = SolidColor(Cyan),
                decorationBox = { inner ->
                    Surface(color = Card, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxSize()) {
                        Box(Modifier.fillMaxSize().padding(horizontal = 14.dp), contentAlignment = Alignment.CenterStart) {
                            if (search.isEmpty()) Text("Search Name", color = MutedText)
                            inner()
                        }
                    }
                },
            )
            Spacer(Modifier.height(12.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(mods.filter { it.name.contains(search, ignoreCase = true) }) { ModCard(it) }
            }
        }

        Column(modifier = Modifier.weight(1f).fillMaxHeight().padding(top = 18.dp, end = 18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            SearchField("Search Name", search, { search = it })
            Spacer(Modifier.height(2.dp))
            Icon(Icons.Filled.Search, contentDescription = null, tint = TextDark, modifier = Modifier.align(Alignment.End).size(34.dp).padding(end = 4.dp))
            CardFilterLabel("Install from local", Cyan)
            CardFilterLabel("MC Version", Card)
            CardFilterLabel("Select version (Long press to reset)", Card)
            CardFilterLabel("Search Platform", Card)
            CardFilterLabel("CurseForge", Card)
            CardFilterLabel("Sort By", Card)
            CardFilterLabel("Relevance", Card)
            CardFilterLabel("Category Filter", Card)
            CardFilterLabel("All", Card)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = {}, modifier = Modifier.weight(1f).height(52.dp), shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(containerColor = Card, contentColor = TextDark)) { Text("Reset") }
                Button(onClick = {}, modifier = Modifier.weight(1f).height(52.dp), shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(containerColor = Card, contentColor = TextDark)) { Text("Return") }
            }
        }
    }
}

@Composable
private fun DownloadCategory(label: String, icon: ImageVector, selected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().height(74.dp).clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, contentDescription = null, tint = if (selected) Cyan else TextDark, modifier = Modifier.size(28.dp))
        Spacer(Modifier.width(12.dp))
        Text(label, color = TextDark, fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium, lineHeight = 18.sp)
    }
}

@Composable
private fun ModCard(mod: ModItem) {
    Card(colors = CardDefaults.cardColors(containerColor = Card), shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.Top) {
            Box(modifier = Modifier.size(74.dp).background(Color(0xFF4B4F54), RoundedCornerShape(8.dp)), contentAlignment = Alignment.Center) {
                Text(mod.name.take(2).uppercase(), color = Color.White, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(mod.name, color = TextDark, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(Modifier.height(5.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    mod.categories.take(3).forEach { category ->
                        Surface(color = Color(0xFFE9ECEF), shape = RoundedCornerShape(4.dp)) { Text(category, color = MutedText, fontSize = 11.sp, modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)) }
                    }
                }
                Spacer(Modifier.height(5.dp))
                Text(mod.description, color = TextDark, fontSize = 12.sp, maxLines = 2)
                Spacer(Modifier.height(4.dp))
                Text("Downloads: ${mod.downloads}  Author: ${mod.author}  Compatible With: ${mod.compatibility}", color = MutedText, fontSize = 11.sp)
            }
            Spacer(Modifier.width(8.dp))
            Surface(color = Color(0xFFE9ECEF), shape = RoundedCornerShape(7.dp)) { Text(mod.platform, color = MutedText, fontSize = 10.sp, modifier = Modifier.padding(horizontal = 7.dp, vertical = 4.dp)) }
        }
    }
}

@Composable
private fun SearchField(label: String, value: String, onValueChange: (String) -> Unit) {
    Surface(color = Card, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth().height(70.dp)) {
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp, vertical = 18.dp),
            textStyle = TextStyle(color = TextDark),
            cursorBrush = SolidColor(Cyan),
            decorationBox = { inner -> if (value.isEmpty()) Text(label, color = MutedText) else inner() },
        )
    }
}

@Composable
private fun CardFilterLabel(label: String, container: Color) {
    Surface(color = container, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth().height(58.dp)) {
        Row(modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(label, color = if (container == Cyan) TextDark else MutedText, modifier = Modifier.weight(1f))
            if (label !in listOf("MC Version", "Category Filter", "Search Platform", "Sort By")) {
                Icon(Icons.Filled.KeyboardArrowDown, contentDescription = null)
            }
        }
    }
}
