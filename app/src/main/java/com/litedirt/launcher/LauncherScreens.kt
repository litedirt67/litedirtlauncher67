package com.litedirt.launcher

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun Header(playerName: String, onProfileClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 16.dp, top = 14.dp, bottom = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier.size(42.dp).clip(RoundedCornerShape(14.dp)).background(Lime),
            contentAlignment = Alignment.Center,
        ) {
            Icon(Icons.Filled.PlayArrow, contentDescription = null, tint = Ink, modifier = Modifier.size(27.dp))
        }
        Spacer(Modifier.width(11.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text("LITEDIRT", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Lime, letterSpacing = 2.sp)
            Text("Launcher", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        }
        Surface(onClick = onProfileClick, shape = CircleShape, color = PanelRaised) {
            Box(modifier = Modifier.size(42.dp), contentAlignment = Alignment.Center) {
                Text(playerName.take(1).uppercase(), color = Lime, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
internal fun HomeScreen(
    playerName: String,
    selectedVersion: String,
    onVersionClick: () -> Unit,
    onLaunchClick: () -> Unit,
    onVersionsClick: () -> Unit,
    onLibraryClick: () -> Unit,
) {
    Column(
        modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth()
            .verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        Text("YOUR NEXT ADVENTURE", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.7.sp)
        Card(shape = RoundedCornerShape(26.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
            Column(modifier = Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(17.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(Modifier.size(8.dp).clip(CircleShape).background(Lime))
                    Text("READY WHEN YOU ARE", color = Lime, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
                }
                Text("Hey, $playerName.\nMake it yours.", fontSize = 29.sp, lineHeight = 34.sp, fontWeight = FontWeight.Bold)
                Text(
                    "Your Minecraft Java setup, made for the pocket-sized screen.",
                    color = Muted,
                    fontSize = 14.sp,
                    lineHeight = 21.sp,
                )
                Surface(onClick = onVersionClick, shape = RoundedCornerShape(16.dp), color = PanelRaised, modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(horizontal = 15.dp, vertical = 13.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("SELECTED PROFILE", color = Muted, fontSize = 10.sp, letterSpacing = 1.sp)
                            Spacer(Modifier.height(3.dp))
                            Text("Minecraft $selectedVersion", fontWeight = FontWeight.SemiBold)
                        }
                        Icon(Icons.Filled.ArrowDropDown, contentDescription = "Choose version", tint = Lime)
                    }
                }
                Button(
                    onClick = onLaunchClick,
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Lime, contentColor = Ink),
                ) {
                    Icon(Icons.Filled.PlayArrow, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("PLAY", fontWeight = FontWeight.ExtraBold, letterSpacing = 1.5.sp)
                }
            }
        }
        Text("QUICK ACCESS", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.7.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            QuickAction("Versions", "Manage profiles", Icons.Filled.ViewList, Modifier.weight(1f), onVersionsClick)
            QuickAction("Library", "Game content", Icons.Filled.FolderOpen, Modifier.weight(1f), onLibraryClick)
        }
        Text(
            "UI PREVIEW · ENGINE NOT CONNECTED",
            color = Muted,
            fontSize = 10.sp,
            letterSpacing = 1.1.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally).padding(bottom = 4.dp),
        )
    }
}

@Composable
private fun QuickAction(title: String, detail: String, icon: ImageVector, modifier: Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Panel),
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Icon(icon, contentDescription = null, tint = Lime)
            Text(title, fontWeight = FontWeight.SemiBold)
            Text(detail, color = Muted, fontSize = 12.sp)
        }
    }
}

@Composable
internal fun VersionsScreen(selectedVersion: String, onSelectVersion: (String) -> Unit) {
    Column(
        modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth()
            .verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text("Versions", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("Choose the profile you want to use. These are sample entries for the UI preview.", color = Muted, lineHeight = 21.sp)
        Versions.forEachIndexed { index, version ->
            Card(
                modifier = Modifier.fillMaxWidth().clickable { onSelectVersion(version) },
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = if (version == selectedVersion) PanelRaised else Panel),
            ) {
                Row(modifier = Modifier.fillMaxWidth().padding(17.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier.size(42.dp).clip(RoundedCornerShape(13.dp)).background(if (version == selectedVersion) Lime else PanelRaised),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text("${index + 1}", color = if (version == selectedVersion) Ink else Lime, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Minecraft $version", fontWeight = FontWeight.SemiBold)
                        Text(if (version == selectedVersion) "Selected preview profile" else "Preview profile", color = Muted, fontSize = 12.sp)
                    }
                    if (version == selectedVersion) Icon(Icons.Filled.Check, contentDescription = "Selected", tint = Lime)
                }
            }
        }
    }
}

@Composable
internal fun LibraryScreen(onBrowseVersions: () -> Unit) {
    Column(
        modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("Library", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Icon(Icons.Filled.FolderOpen, contentDescription = null, tint = Lime, modifier = Modifier.size(38.dp))
                Text("Your library starts here", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                Text("Worlds, mods, and resource packs will appear here after the game runtime is connected.", color = Muted, lineHeight = 21.sp)
                TextButton(onClick = onBrowseVersions) { Text("Browse version profiles") }
            }
        }
    }
}

@Composable
internal fun SettingsScreen(
    keepSignedIn: Boolean,
    onKeepSignedInChange: (Boolean) -> Unit,
    notifications: Boolean,
    onNotificationsChange: (Boolean) -> Unit,
) {
    Column(
        modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth()
            .verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text("Settings", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("Make litedirtLauncher feel like yours.", color = Muted)
        Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
            Column {
                SettingToggle("Keep profile signed in", "Remember this local preview profile.", keepSignedIn, onKeepSignedInChange)
                SettingToggle("Launcher notifications", "Show update and download notices.", notifications, onNotificationsChange)
            }
        }
        Text("Launcher version 0.1.0 · UI preview", color = Muted, fontSize = 12.sp)
    }
}

@Composable
private fun SettingToggle(title: String, description: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 17.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 14.dp)) {
            Text(title, fontWeight = FontWeight.Medium)
            Spacer(Modifier.height(4.dp))
            Text(description, color = Muted, fontSize = 12.sp, lineHeight = 17.sp)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
internal fun ProfileDialog(currentName: String, onDismiss: () -> Unit, onSave: (String) -> Unit) {
    var name by remember(currentName) { mutableStateOf(currentName) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Local profile") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Set a display name for this preview. Microsoft sign-in is not connected yet.", color = Muted)
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Player name") }, singleLine = true)
            }
        },
        confirmButton = { TextButton(onClick = { onSave(name) }) { Text("Save") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
        containerColor = PanelRaised,
    )
}
