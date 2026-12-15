package com.litedirt.launcher

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private const val GAME_RUNTIME_PACKAGE = "com.movtery.zalithlauncher.debug"
private const val RUNTIME_RELEASE_URL =
    "https://github.com/litedirt67/litedirtlauncher67/releases/tag/litedirtlauncher-v1.0.3"
private const val PROFILE_PREFS = "litedirt_profile"

private val SurfaceBase = Color(0xFF111720)
private val SurfaceCard = Color(0xFF1A2430)
private val SurfaceRaised = Color(0xFF222F3D)
private val AccentIce = Color(0xFFC6DDF2)
private val AccentBlue = Color(0xFF91BCE0)
private val CopyMuted = Color(0xFFA8B5C2)
private val CopyPrimary = Color(0xFFF2F6FA)

private enum class HubPage(val title: String, val glyph: WindGlyph) {
    Home("Home", WindGlyph.Home),
    Anarchy("Anarchy", WindGlyph.Globe),
    Install("Install", WindGlyph.Download),
}

class MainActivity : ComponentActivity() {
    var runtimeInstalled by mutableStateOf(false)
        private set

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
        window.statusBarColor = android.graphics.Color.rgb(17, 23, 32)
        window.navigationBarColor = android.graphics.Color.rgb(17, 23, 32)
        setContent { LiteDirtHub(this) }
    }

    override fun onResume() {
        super.onResume()
        runtimeInstalled = packageManager.getLaunchIntentForPackage(GAME_RUNTIME_PACKAGE) != null
    }

    fun openRuntime() {
        val launchIntent = packageManager.getLaunchIntentForPackage(GAME_RUNTIME_PACKAGE)
        if (launchIntent == null) {
            Toast.makeText(this, "Install the LiteDirt game runtime first.", Toast.LENGTH_LONG).show()
            openReleasePage()
            return
        }
        startActivity(launchIntent)
    }

    fun openReleasePage() {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(RUNTIME_RELEASE_URL)))
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(this, "No browser is available to open the release page.", Toast.LENGTH_LONG).show()
        }
    }
}

@Composable
private fun LiteDirtHub(activity: MainActivity) {
    var page by rememberSaveable { mutableStateOf(HubPage.Home) }
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences(PROFILE_PREFS, android.content.Context.MODE_PRIVATE) }
    var serverName by rememberSaveable { mutableStateOf(prefs.getString("server_name", "") ?: "") }
    var serverHost by rememberSaveable { mutableStateOf(prefs.getString("server_host", "") ?: "") }
    var serverPort by rememberSaveable { mutableStateOf(prefs.getString("server_port", "25565") ?: "25565") }
    val runtimeInstalled = activity.runtimeInstalled

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = AccentIce,
            onPrimary = SurfaceBase,
            background = SurfaceBase,
            surface = SurfaceCard,
            onSurface = CopyPrimary,
            onSurfaceVariant = CopyMuted,
        ),
    ) {
        BoxWithConstraints(Modifier.fillMaxSize().background(SurfaceBase)) {
            val wide = maxWidth >= 820.dp
            Row(Modifier.fillMaxSize()) {
                if (wide) {
                    HubRail(page, onPageChange = { page = it }, modifier = Modifier.width(205.dp).fillMaxHeight())
                }
                Column(Modifier.weight(1f).fillMaxHeight()) {
                    HubHeader(runtimeInstalled, page, onPageChange = { page = it }, wide)
                    Box(Modifier.weight(1f).fillMaxWidth()) {
                        when (page) {
                            HubPage.Home -> HomePage(
                                runtimeInstalled = runtimeInstalled,
                                onOpenRuntime = activity::openRuntime,
                                onInstall = activity::openReleasePage,
                                onAnarchy = { page = HubPage.Anarchy },
                            )
                            HubPage.Anarchy -> AnarchyPage(
                                serverName = serverName,
                                onServerNameChange = { serverName = it },
                                serverHost = serverHost,
                                onServerHostChange = { serverHost = it },
                                serverPort = serverPort,
                                onServerPortChange = { serverPort = it.filter { char -> char.isDigit() }.take(5) },
                                onSave = {
                                    if (serverHost.isBlank()) {
                                        Toast.makeText(context, "Enter a server address first.", Toast.LENGTH_SHORT).show()
                                    } else if (serverHost.any { it.isWhitespace() } || serverPort.toIntOrNull()?.let { it in 1..65535 } != true) {
                                        Toast.makeText(context, "Check the address and port (1–65535).", Toast.LENGTH_SHORT).show()
                                    } else {
                                        prefs.edit()
                                            .putString("server_name", serverName.trim())
                                            .putString("server_host", serverHost.trim())
                                            .putString("server_port", serverPort)
                                            .apply()
                                        Toast.makeText(context, "Anarchy server profile saved on this device.", Toast.LENGTH_SHORT).show()
                                    }
                                },
                                onOpenRuntime = activity::openRuntime,
                                onInstall = activity::openReleasePage,
                            )
                            HubPage.Install -> InstallPage(
                                runtimeInstalled = runtimeInstalled,
                                onInstall = activity::openReleasePage,
                                onOpenRuntime = activity::openRuntime,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HubRail(page: HubPage, onPageChange: (HubPage) -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier.background(Color(0xFF151D27)).padding(horizontal = 13.dp, vertical = 17.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 5.dp, vertical = 9.dp)) {
            BrandMark(Modifier.size(35.dp))
            Spacer(Modifier.width(9.dp))
            Column {
                Text("LITEDIRT", color = CopyPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
                Text("GAME HUB", color = CopyMuted, fontSize = 9.sp, letterSpacing = 1.4.sp)
            }
        }
        Spacer(Modifier.height(6.dp))
        HubPage.entries.forEach { destination ->
            val selected = destination == page
            Surface(
                onClick = { onPageChange(destination) },
                shape = RoundedCornerShape(15.dp),
                color = if (selected) Color(0xFF2A3A4B) else Color.Transparent,
                border = if (selected) BorderStroke(1.dp, Color(0x557E9EB8)) else null,
            ) {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    WindGlyphIcon(destination.glyph, Modifier.size(19.dp), if (selected) AccentIce else CopyMuted, destination.title)
                    Spacer(Modifier.width(10.dp))
                    Text(destination.title, color = if (selected) CopyPrimary else CopyMuted, fontSize = 13.sp, fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium)
                }
            }
        }
        Spacer(Modifier.weight(1f))
        Text("A QUIET PLACE TO PLAY", color = CopyMuted, fontSize = 9.sp, letterSpacing = 1.1.sp, modifier = Modifier.padding(horizontal = 7.dp))
    }
}

@Composable
private fun HubHeader(
    runtimeInstalled: Boolean,
    page: HubPage,
    onPageChange: (HubPage) -> Unit,
    wide: Boolean,
) {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 22.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text(page.title, color = CopyPrimary, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
            Text("LiteDirt · Minecraft Java", color = CopyMuted, fontSize = 10.sp)
        }
        StatusPill(if (runtimeInstalled) "CORE READY" else "CORE NOT INSTALLED")
        if (!wide) {
            Spacer(Modifier.width(11.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                HubPage.entries.forEach { destination ->
                    TextButton(onClick = { onPageChange(destination) }) {
                        Text(destination.title, color = if (page == destination) AccentIce else CopyMuted, fontSize = 11.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun HomePage(
    runtimeInstalled: Boolean,
    onOpenRuntime: () -> Unit,
    onInstall: () -> Unit,
    onAnarchy: () -> Unit,
) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        HubCard(Modifier.fillMaxWidth(), RoundedCornerShape(25.dp)) {
            Row(
                Modifier.fillMaxWidth().padding(23.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                    Text("YOUR GAME,\nYOUR SPACE.", color = CopyPrimary, fontSize = 27.sp, lineHeight = 32.sp, fontWeight = FontWeight.Bold)
                    Text(
                        if (runtimeInstalled) "The LiteDirt game runtime is installed and ready to open."
                        else "Install the game runtime to manage versions, import mods, and play.",
                        color = CopyMuted,
                        fontSize = 13.sp,
                        lineHeight = 19.sp,
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                        PrimaryAction(
                            label = if (runtimeInstalled) "OPEN LITEDIRT" else "INSTALL GAME CORE",
                            onClick = if (runtimeInstalled) onOpenRuntime else onInstall,
                        )
                        SecondaryAction("ANARCHY PROFILE", onAnarchy)
                    }
                }
                Spacer(Modifier.width(20.dp))
                BrandMark(Modifier.size(94.dp))
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            InfoCard(
                title = "Installations",
                body = "Choose a Minecraft version and loader inside the game runtime.",
                badge = "REAL GAME DATA",
                modifier = Modifier.weight(1f),
            )
            InfoCard(
                title = "Mods & files",
                body = "Import your own compatible mod files into the selected profile.",
                badge = "LOCAL FILES",
                modifier = Modifier.weight(1f),
            )
            InfoCard(
                title = "No promotions",
                body = "No sponsored tiles, sample servers, or fake renderer controls.",
                badge = "LITEDIRT",
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun AnarchyPage(
    serverName: String,
    onServerNameChange: (String) -> Unit,
    serverHost: String,
    onServerHostChange: (String) -> Unit,
    serverPort: String,
    onServerPortChange: (String) -> Unit,
    onSave: () -> Unit,
    onOpenRuntime: () -> Unit,
    onInstall: () -> Unit,
) {
    val clipboard = LocalClipboardManager.current
    val context = LocalContext.current
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(13.dp)) {
            HubCard(Modifier.weight(1.1f), RoundedCornerShape(22.dp)) {
                Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("ANARCHY PROFILE", color = CopyPrimary, fontWeight = FontWeight.Bold, fontSize = 19.sp)
                    Text(
                        "Save a server destination, copy it for the in-game multiplayer list, then open the real game runtime. This profile does not install cheats or bypass server rules.",
                        color = CopyMuted,
                        fontSize = 12.sp,
                        lineHeight = 17.sp,
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                        PrimaryAction("OPEN GAME", onOpenRuntime)
                        SecondaryAction("INSTALL CORE", onInstall)
                    }
                }
            }
            HubCard(Modifier.weight(1f), RoundedCornerShape(22.dp)) {
                Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("SERVER SHORTCUT", color = AccentIce, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
                    OutlinedTextField(
                        value = serverName,
                        onValueChange = { onServerNameChange(it.take(32)) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        label = { Text("Profile name") },
                        colors = hubFieldColors(),
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = serverHost,
                            onValueChange = { onServerHostChange(it.take(253)) },
                            modifier = Modifier.weight(1f),
                            singleLine = true,
                            label = { Text("Server address") },
                            colors = hubFieldColors(),
                        )
                        OutlinedTextField(
                            value = serverPort,
                            onValueChange = onServerPortChange,
                            modifier = Modifier.width(100.dp),
                            singleLine = true,
                            label = { Text("Port") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            colors = hubFieldColors(),
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        PrimaryAction("SAVE PROFILE", onSave)
                        SecondaryAction("COPY ADDRESS") {
                            val endpoint = serverHost.trim().let { host ->
                                if (host.isBlank()) "" else "$host:${serverPort.ifBlank { "25565" }}"
                            }
                            if (endpoint.isBlank()) {
                                Toast.makeText(context, "Enter a server address first.", Toast.LENGTH_SHORT).show()
                            } else {
                                clipboard.setText(AnnotatedString(endpoint))
                                Toast.makeText(context, "Address copied. Add it in Multiplayer.", Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            InfoCard(
                title = "1 · Choose a version",
                body = "In LiteDirt, install a game version and the loader required by your own client mods.",
                badge = "INSTALLATION",
                modifier = Modifier.weight(1f),
            )
            InfoCard(
                title = "2 · Add your mods",
                body = "Open Mods in LiteDirt and import files you have permission to use.",
                badge = "USER CONTROLLED",
                modifier = Modifier.weight(1f),
            )
            InfoCard(
                title = "3 · Join manually",
                body = "Copy the saved address, launch the game, and add it through Multiplayer.",
                badge = "NO AUTOMATION",
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun InstallPage(runtimeInstalled: Boolean, onInstall: () -> Unit, onOpenRuntime: () -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        HubCard(Modifier.fillMaxWidth(), RoundedCornerShape(22.dp)) {
            Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                Text("INSTALL LITEDIRT", color = CopyPrimary, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                Text(
                    "The game runtime is a separate APK. Install it once, then use this small hub to open it and keep an Anarchy server address.",
                    color = CopyMuted,
                    fontSize = 13.sp,
                    lineHeight = 19.sp,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                    PrimaryAction(if (runtimeInstalled) "OPEN GAME RUNTIME" else "GET GAME APK", if (runtimeInstalled) onOpenRuntime else onInstall)
                    if (runtimeInstalled) SecondaryAction("REINSTALL / UPDATE", onInstall)
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            InstallStep(Modifier.weight(1f), "01", "Download", "Install the separate LiteDirtLauncher v1.0.3 game runtime from the official release page. Universal works across supported ABIs.")
            InstallStep(Modifier.weight(1f), "02", "Allow install", "If Android asks, allow your browser or file manager to install unknown apps, then open the downloaded APK.")
            InstallStep(Modifier.weight(1f), "03", "Play", "Open LiteDirtLauncher, sign in with your account, install a game version, and press Play.")
        }
        Text(
            "The hub never downloads silently. The release page is opened in your browser so Android can show the normal install confirmation.",
            color = CopyMuted,
            fontSize = 11.sp,
            lineHeight = 16.sp,
            modifier = Modifier.padding(horizontal = 3.dp),
        )
    }
}

@Composable
private fun InstallStep(modifier: Modifier, number: String, title: String, description: String) {
    HubCard(modifier.height(155.dp), RoundedCornerShape(20.dp)) {
        Column(Modifier.fillMaxSize().padding(15.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text(number, color = AccentBlue, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.3.sp)
            Text(title, color = CopyPrimary, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            Text(description, color = CopyMuted, fontSize = 11.sp, lineHeight = 16.sp)
        }
    }
}

@Composable
private fun InfoCard(title: String, body: String, badge: String, modifier: Modifier = Modifier) {
    HubCard(modifier.height(122.dp), RoundedCornerShape(19.dp)) {
        Column(Modifier.fillMaxSize().padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(badge, color = AccentBlue, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            Text(title, color = CopyPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            Text(body, color = CopyMuted, fontSize = 10.sp, lineHeight = 14.sp)
        }
    }
}

@Composable
private fun HubCard(modifier: Modifier = Modifier, shape: RoundedCornerShape, content: @Composable () -> Unit) {
    Surface(
        modifier = modifier,
        shape = shape,
        color = SurfaceCard,
        border = BorderStroke(1.dp, Color(0xFF344454)),
        shadowElevation = 2.dp,
    ) { content() }
}

@Composable
private fun PrimaryAction(label: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(13.dp),
        colors = ButtonDefaults.buttonColors(containerColor = AccentIce, contentColor = SurfaceBase),
    ) {
        Text(label, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.6.sp)
    }
}

@Composable
private fun SecondaryAction(label: String, onClick: () -> Unit) {
    TextButton(onClick = onClick) {
        Text(label, color = AccentIce, fontSize = 10.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.4.sp)
    }
}

@Composable
private fun StatusPill(label: String) {
    Surface(shape = CircleShape, color = SurfaceRaised, border = BorderStroke(1.dp, Color(0xFF405466))) {
        Text(label, color = AccentIce, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.8.sp, modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp))
    }
}

@Composable
private fun hubFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = CopyPrimary,
    unfocusedTextColor = CopyPrimary,
    focusedBorderColor = AccentBlue,
    unfocusedBorderColor = Color(0xFF405466),
    focusedLabelColor = AccentIce,
    unfocusedLabelColor = CopyMuted,
    cursorColor = AccentIce,
)
