package com.litedirt.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

internal val Versions = listOf("1.21.4", "1.20.1", "1.16.5")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(13, 19, 28)
        window.navigationBarColor = android.graphics.Color.rgb(13, 19, 28)
        setContent { LauncherApp() }
    }
}

private enum class Destination(val label: String, val glyph: WindGlyph) {
    Home("Home", WindGlyph.Home),
    Versions("Versions", WindGlyph.Versions),
    Mods("Mods & Shaders", WindGlyph.Mods),
    Accounts("Accounts", WindGlyph.Account),
    Renderer("Renderer & Java", WindGlyph.Java),
    Settings("Settings", WindGlyph.Settings),
}

@Composable
private fun LauncherApp() {
    var destination by rememberSaveable { mutableStateOf(Destination.Home) }
    var selectedVersion by rememberSaveable { mutableStateOf(Versions.first()) }
    var playerName by rememberSaveable { mutableStateOf("litedirt") }
    var showProfile by remember { mutableStateOf(false) }
    var showLaunchInfo by remember { mutableStateOf(false) }
    var showTouchInfo by remember { mutableStateOf(false) }
    var renderer by rememberSaveable { mutableStateOf("LTW / Vulkan") }
    var keepSignedIn by rememberSaveable { mutableStateOf(true) }
    var notifications by rememberSaveable { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFFB7E2FF),
            onPrimary = Color(0xFF101722),
            secondary = Color(0xFFA8D3E5),
            background = Night,
            surface = PanelRaised,
            onSurface = TextPrimary,
            onSurfaceVariant = Muted,
        ),
    ) {
        androidx.compose.foundation.layout.BoxWithConstraints(Modifier.fillMaxSize()) {
            val wideLayout = maxWidth >= 820.dp && maxWidth > maxHeight
            Box(Modifier.fillMaxSize()) {
                WindBackground()
                Row(Modifier.fillMaxSize()) {
                    if (wideLayout) {
                        Sidebar(
                            selected = destination,
                            playerName = playerName,
                            onSelect = { destination = it },
                            onProfileClick = { showProfile = true },
                        )
                    }
                    Scaffold(
                        modifier = Modifier.weight(1f),
                        containerColor = Color.Transparent,
                        topBar = {
                            ModelTopBar(
                                wide = wideLayout,
                                renderer = renderer,
                                onRendererClick = { destination = Destination.Renderer },
                            )
                        },
                        bottomBar = {
                            if (!wideLayout) {
                                CompactNavigation(destination) { destination = it }
                            }
                        },
                    ) { padding ->
                        Box(Modifier.fillMaxSize().padding(padding)) {
                            when (destination) {
                                Destination.Home -> DashboardScreen(
                                    playerName = playerName,
                                    selectedVersion = selectedVersion,
                                    wide = wideLayout,
                                    onVersionChange = { selectedVersion = it },
                                    onPlay = { showLaunchInfo = true },
                                    onAccounts = { destination = Destination.Accounts },
                                    onMods = { destination = Destination.Mods },
                                    onTouchControls = { showTouchInfo = true },
                                )
                                Destination.Versions -> ZalithVersionScreen(
                                    selectedVersion = selectedVersion,
                                    onInstallClick = { selectedVersion = it },
                                )
                                Destination.Mods -> ZalithDownloadScreen()
                                Destination.Accounts -> AccountsScreen(playerName) { showProfile = true }
                                Destination.Renderer -> SettingsScreen(
                                    renderer = renderer,
                                    onRendererChange = { renderer = it },
                                    keepSignedIn = keepSignedIn,
                                    onKeepSignedInChange = { keepSignedIn = it },
                                    notifications = notifications,
                                    onNotificationsChange = { notifications = it },
                                )
                                Destination.Settings -> SettingsScreen(
                                    renderer = renderer,
                                    onRendererChange = { renderer = it },
                                    keepSignedIn = keepSignedIn,
                                    onKeepSignedInChange = { keepSignedIn = it },
                                    notifications = notifications,
                                    onNotificationsChange = { notifications = it },
                                )
                            }
                        }
                    }
                }
            }
        }

        if (showProfile) {
            ProfileDialog(
                currentName = playerName,
                onDismiss = { showProfile = false },
                onSave = {
                    playerName = it.trim().ifBlank { "Player" }
                    showProfile = false
                },
            )
        }
        if (showLaunchInfo) {
            AlertDialog(
                onDismissRequest = { showLaunchInfo = false },
                title = { Text("Game runtime not connected") },
                text = {
                    Text(
                        "This is the LiteDirtLauncher dashboard preview. The current v1 game runtime is released separately; this preview's profile and renderer controls do not launch or configure it.",
                        color = Muted,
                    )
                },
                confirmButton = {
                    TextButton(onClick = { showLaunchInfo = false }) { Text("Understood") }
                },
                containerColor = PanelRaised,
                titleContentColor = TextPrimary,
            )
        }
        if (showTouchInfo) {
            AlertDialog(
                onDismissRequest = { showTouchInfo = false },
                title = { Text("Touch controls preview") },
                text = {
                    Text(
                        "Custom on-screen control editing is not connected in this preview yet.",
                        color = Muted,
                    )
                },
                confirmButton = {
                    TextButton(onClick = { showTouchInfo = false }) { Text("Understood") }
                },
                containerColor = PanelRaised,
                titleContentColor = TextPrimary,
            )
        }
    }
}

@Composable
private fun Sidebar(
    selected: Destination,
    playerName: String,
    onSelect: (Destination) -> Unit,
    onProfileClick: () -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxHeight().width(248.dp).padding(start = 12.dp, top = 12.dp, bottom = 12.dp),
        shape = RoundedCornerShape(22.dp),
        color = Color(0xCC202B38),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x5599ACBE)),
    ) {
        Column(Modifier.fillMaxSize().padding(13.dp)) {
            Column(Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 13.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                BrandMark(Modifier.size(62.dp))
                Spacer(Modifier.height(9.dp))
                Text("LiteDirtLauncher", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Spacer(Modifier.height(15.dp))
                Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0x447F90A0)))
            }
            Destination.entries.forEach { item ->
                val active = item == selected
                Surface(
                    onClick = { onSelect(item) },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp),
                    shape = RoundedCornerShape(14.dp),
                    color = if (active) Color(0x664A6880) else Color.Transparent,
                    border = if (active) androidx.compose.foundation.BorderStroke(1.dp, Color(0x778FC7E4)) else null,
                ) {
                    Row(
                        Modifier.padding(horizontal = 12.dp, vertical = 11.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        WindGlyphIcon(item.glyph, Modifier.size(21.dp), if (active) Color(0xFFBCE4FA) else Color(0xFFACBAC8), item.label)
                        Spacer(Modifier.width(11.dp))
                        Text(item.label, color = if (active) Color.White else Color(0xFFD4DCE4), fontSize = 14.sp, fontWeight = if (active) FontWeight.SemiBold else FontWeight.Normal)
                    }
                }
            }
            Spacer(Modifier.weight(1f))
            Surface(
                onClick = onProfileClick,
                shape = RoundedCornerShape(15.dp),
                color = Color(0x66465669),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x338FA6B9)),
            ) {
                Row(Modifier.fillMaxWidth().padding(11.dp), verticalAlignment = Alignment.CenterVertically) {
                    PlayerHead(Modifier.size(39.dp))
                    Spacer(Modifier.width(9.dp))
                    Column(Modifier.weight(1f)) {
                        Text(playerName, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                        Text("Local profile", color = Color(0xFFACBAC8), fontSize = 10.sp)
                    }
                    WindGlyphIcon(WindGlyph.Chevron, Modifier.size(16.dp), Muted)
                }
            }
        }
    }
}

@Composable
private fun ModelTopBar(
    wide: Boolean,
    renderer: String,
    onRendererClick: () -> Unit,
) {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = if (wide) 24.dp else 15.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (!wide) {
            BrandMark(Modifier.size(37.dp))
            Spacer(Modifier.width(9.dp))
        }
        Column(Modifier.weight(1f)) {
            if (wide) {
                Text("LiteDirtLauncher", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text("Mobile Java Edition · UI preview", color = Color(0xFFABB9C6), fontSize = 11.sp)
            } else {
                Text("LiteDirtLauncher", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            }
        }
        Row(
            Modifier.padding(start = 8.dp).then(if (wide) Modifier else Modifier),
            horizontalArrangement = Arrangement.spacedBy(7.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            StatusChip(WindGlyph.Java, if (wide) "Java: runtime pending" else "Java")
            if (wide) StatusChip(WindGlyph.Memory, "RAM: profile default")
            Surface(
                onClick = onRendererClick,
                shape = RoundedCornerShape(11.dp),
                color = Color(0x662C3947),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x55899AA9)),
            ) {
                Row(Modifier.padding(horizontal = 9.dp, vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
                    WindGlyphIcon(WindGlyph.Shader, Modifier.size(16.dp), Color(0xFFD0E4F1))
                    if (wide) {
                        Spacer(Modifier.width(6.dp))
                        Text("Renderer: $renderer · preview", color = Color(0xFFE0E7EE), fontSize = 11.sp, maxLines = 1)
                    }
                }
            }
        }
    }
}

@Composable
private fun StatusChip(glyph: WindGlyph, text: String) {
    Surface(
        shape = RoundedCornerShape(11.dp),
        color = Color(0x662C3947),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x55899AA9)),
    ) {
        Row(Modifier.padding(horizontal = 9.dp, vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
            WindGlyphIcon(glyph, Modifier.size(16.dp), Color(0xFFD0E4F1))
            Spacer(Modifier.width(5.dp))
            Text(text, color = Color(0xFFE0E7EE), fontSize = 11.sp, maxLines = 1)
        }
    }
}

@Composable
private fun CompactNavigation(selected: Destination, onSelect: (Destination) -> Unit) {
    Surface(
        Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
        shape = RoundedCornerShape(20.dp),
        color = Color(0xE51A2633),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x558D9EAD)),
    ) {
        Row(Modifier.fillMaxWidth().padding(4.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
            listOf(Destination.Home, Destination.Versions, Destination.Mods, Destination.Accounts, Destination.Settings).forEach { item ->
                val active = selected == item
                Surface(
                    onClick = { onSelect(item) },
                    shape = RoundedCornerShape(14.dp),
                    color = if (active) Color(0x664A6880) else Color.Transparent,
                    modifier = Modifier.weight(1f),
                ) {
                    Column(Modifier.padding(vertical = 7.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        WindGlyphIcon(item.glyph, Modifier.size(20.dp), if (active) Color(0xFFBCE4FA) else Color(0xFFACBAC8), item.label)
                        Text(item.label.substringBefore(' '), color = if (active) Color.White else Muted, fontSize = 9.sp, maxLines = 1)
                    }
                }
            }
        }
    }
}

@Composable
private fun PlayerHead(modifier: Modifier = Modifier) {
    androidx.compose.foundation.Canvas(
        modifier.clip(RoundedCornerShape(7.dp)).background(Color(0xFF775C4D)),
    ) {
        val block = size.width / 8f
        val face = Color(0xFFD7A579)
        drawRect(face, Offset(block, block), Size(block * 6, block * 6))
        drawRect(Color(0xFF74503F), Offset(block, block), Size(block * 6, block * 1.25f))
        drawRect(Color(0xFF443830), Offset(block * 2, block * 3), Size(block, block))
        drawRect(Color(0xFF443830), Offset(block * 5, block * 3), Size(block, block))
        drawRect(Color(0xFF9C5C50), Offset(block * 3, block * 5), Size(block * 2, block))
        drawRect(Color(0xFF5C81A0), Offset(block, block * 7), Size(block * 6, block))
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
                Text("This preview stores a display name only. Account sign-in is not connected.", color = Muted)
                androidx.compose.material3.OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Player name") },
                    singleLine = true,
                )
            }
        },
        confirmButton = { TextButton(onClick = { onSave(name) }) { Text("Save") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
        containerColor = PanelRaised,
        titleContentColor = TextPrimary,
    )
}
