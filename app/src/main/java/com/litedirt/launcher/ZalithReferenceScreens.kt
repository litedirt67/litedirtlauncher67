package com.litedirt.launcher

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ZalithBlue = Color(0xFF0CA2C9)
private val ZalithPage = Color(0xFFEAF4F7)
private val ZalithCard = Color(0xFFFFFFFF)
private val ZalithText = Color(0xFF20272A)
private val ZalithMuted = Color(0xFF6F7A7E)
private val ZalithDivider = Color(0xFFDDE7EA)

@Composable
fun ZalithTopBar(title: String) {
    Row(
        modifier = Modifier.fillMaxWidth().height(64.dp).background(ZalithBlue).padding(horizontal = 18.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(title, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
        Icon(Icons.Filled.Download, contentDescription = "Downloads", tint = Color.White)
        Spacer(Modifier.width(18.dp))
        Icon(Icons.Filled.Home, contentDescription = "Home", tint = Color.White)
    }
}

@Composable
fun ZalithVersionScreen(onInstallClick: (String) -> Unit) {
    var selectedTab by remember { mutableStateOf("RELEASE") }
    var search by remember { mutableStateOf("") }
    val versions = listOf("26.4", "26.3", "26.2", "26.1.2", "26.1.1", "26.1", "1.21.11", "1.21.10")

    Row(modifier = Modifier.fillMaxSize().background(ZalithPage).padding(20.dp), horizontalArrangement = Arrangement.spacedBy(18.dp)) {
        Column(modifier = Modifier.weight(2.2f)) {
            Card(colors = CardDefaults.cardColors(containerColor = ZalithCard), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxSize()) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                        listOf("RELEASE", "SNAPSHOT", "BETA", "ALPHA").forEach { tab ->
                            Column(modifier = Modifier.weight(1f).clickable { selectedTab = tab }, horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(tab, color = ZalithText, fontSize = 14.sp, modifier = Modifier.padding(vertical = 12.dp))
                                Box(modifier = Modifier.fillMaxWidth().height(3.dp).background(if (selectedTab == tab) ZalithBlue else Color.Transparent))
                            }
                        }
                    }
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(versions.filter { it.contains(search, ignoreCase = true) }) { version ->
                            VersionRow(version) { onInstallClick(version) }
                        }
                    }
                }
            }
        }
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Card(colors = CardDefaults.cardColors(containerColor = ZalithCard), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth().weight(1f)) {
                BasicTextField(
                    value = search,
                    onValueChange = { search = it },
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    textStyle = TextStyle(color = ZalithText),
                    cursorBrush = SolidColor(ZalithBlue),
                    decorationBox = { inner ->
                        if (search.isEmpty()) Text("Search", color = ZalithMuted)
                        inner()
                    },
                )
            }
            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = ZalithCard, contentColor = ZalithText),
            ) { Text("Return") }
        }
    }
}

@Composable
private fun VersionRow(version: String, onInstall: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().height(70.dp).clickable(onClick = onInstall).border(0.dp, Color.Transparent),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(modifier = Modifier.size(36.dp).background(Color(0xFF4B5B30), RoundedCornerShape(7.dp)), contentAlignment = Alignment.Center) {
            Text("M", color = Color.White, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(version, color = ZalithText, fontSize = 16.sp)
            Text("2026-${if (version.startsWith("26")) "12" else "04"}-08", color = ZalithMuted, fontSize = 11.sp)
        }
    }
}

@Composable
fun ZalithModInstallScreen(onBack: () -> Unit) {
    var name by remember { mutableStateOf("") }
    val loaders = listOf("OptiFine", "Forge", "NeoForge", "Fabric", "Fabric API", "Quilt", "QSL")

    Column(modifier = Modifier.fillMaxSize().background(ZalithPage).padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Card(colors = CardDefaults.cardColors(containerColor = ZalithCard), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("‹", color = ZalithText, fontSize = 28.sp, modifier = Modifier.clickable(onClick = onBack).padding(end = 14.dp))
                BasicTextField(
                    value = name,
                    onValueChange = { name = it },
                    modifier = Modifier.weight(1f),
                    textStyle = TextStyle(color = ZalithText),
                    cursorBrush = SolidColor(ZalithBlue),
                    decorationBox = { inner ->
                        if (name.isEmpty()) Text("Name", color = ZalithMuted)
                        inner()
                    },
                )
                Text("Required", color = ZalithBlue, fontSize = 13.sp, modifier = Modifier.padding(horizontal = 8.dp))
                Icon(Icons.Filled.Download, contentDescription = "Download")
            }
        }
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            var index = 0
            while (index < loaders.size) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                    LoaderRow(loaders[index], Modifier.weight(1f))
                    if (index + 1 < loaders.size) LoaderRow(loaders[index + 1], Modifier.weight(1f))
                    else Spacer(Modifier.weight(1f))
                }
                index += 2
            }
        }
    }
}

@Composable
private fun LoaderRow(name: String, modifier: Modifier) {
    Card(colors = CardDefaults.cardColors(containerColor = ZalithCard), shape = RoundedCornerShape(12.dp), modifier = modifier.clickable { }) {
        Row(modifier = Modifier.fillMaxWidth().height(74.dp).padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(38.dp).background(Color(0xFF8C755A), RoundedCornerShape(8.dp)), contentAlignment = Alignment.Center) {
                Text(name.first().toString(), color = Color.White, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(12.dp))
            Text(name, color = ZalithText, modifier = Modifier.weight(1f))
            Text("Do not install", color = ZalithMuted, fontSize = 13.sp)
            Spacer(Modifier.width(8.dp))
            Icon(Icons.Filled.KeyboardArrowRight, contentDescription = null)
        }
    }
}
