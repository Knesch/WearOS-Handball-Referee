package de.knesch.handball.referee.mobile

import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.graphics.Color as AndroidColor
import android.os.Bundle
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.edit
import androidx.core.net.toUri
import androidx.core.os.LocaleListCompat
import androidx.wear.remote.interactions.RemoteActivityHelper
import com.google.android.gms.tasks.Tasks
import com.google.android.gms.wearable.CapabilityClient
import com.google.android.gms.wearable.PutDataMapRequest
import com.google.android.gms.wearable.Wearable
import de.knesch.handball.referee.R
import de.knesch.handball.referee.mobile.ui.theme.HandballSchiedsrichterTheme
import de.knesch.handball.referee.shared.WatchDevice
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.util.Locale
import java.util.concurrent.Executors

class MainActivity : AppCompatActivity() {
    override fun attachBaseContext(newBase: Context) {
        val prefs = newBase.getSharedPreferences("settings", MODE_PRIVATE)
        val lang = prefs.getString("language", null)
        if (lang != null) {
            val locale = Locale.forLanguageTag(lang)
            Locale.setDefault(locale)
            val config = Configuration(newBase.resources.configuration)
            config.setLocale(locale)
            super.attachBaseContext(newBase.createConfigurationContext(config))
        } else {
            super.attachBaseContext(newBase)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val prefs = getSharedPreferences("settings", MODE_PRIVATE)
        val supportedLanguages = listOf("de", "en", "da", "es", "fr", "hr", "nb", "pl", "pt", "sv")
        val systemLang = Locale.getDefault().language

        if (prefs.getString("language", null) == null && supportedLanguages.contains(systemLang)) {
            prefs.edit { putString("language", systemLang) }
            val appLocale: LocaleListCompat = LocaleListCompat.forLanguageTags(systemLang)
            AppCompatDelegate.setApplicationLocales(appLocale)
        }

        setContent {
            HandballSchiedsrichterTheme {
                var showLanguageDialog by remember {
                    mutableStateOf(prefs.getString("language", null) == null && !supportedLanguages.contains(systemLang))
                }

                if (showLanguageDialog) {
                    LanguageSelectionDialog(
                        onLanguageSelected = { languageCode ->
                            prefs.edit { putString("language", languageCode) }
                            val appLocale: LocaleListCompat = LocaleListCompat.forLanguageTags(languageCode)
                            AppCompatDelegate.setApplicationLocales(appLocale)
                            recreate()
                        }
                    )
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    MainMobileScreen()
                }
            }
        }
    }
}

@Composable
fun LanguageSelectionDialog(onLanguageSelected: (String) -> Unit) {
    AlertDialog(
        onDismissRequest = { },
        title = { Text(text = stringResource(id = R.string.choose_language)) },
        text = {
            LazyColumn(
                modifier = Modifier.size(width = 280.dp, height = 300.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                val languages = listOf(
                    "de" to "🇩🇪 Deutsch",
                    "en" to "🇬🇧 English",
                    "da" to "🇩🇰 Dansk",
                    "es" to "🇪🇸 Español",
                    "fr" to "🇫🇷 Français",
                    "hr" to "🇭🇷 Hrvatski",
                    "nb" to "🇳🇴 Norsk",
                    "pl" to "🇵🇱 Polski",
                    "pt" to "🇧🇷 Português",
                    "sv" to "🇸🇪 Svenska"
                )
                items(languages) { (code, label) ->
                    TextButton(
                        onClick = { onLanguageSelected(code) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(text = label)
                    }
                }
            }
        },
        confirmButton = { }
    )
}

@Composable
fun MainMobileScreen() {
    Scaffold { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            WatchStatusScreen()
        }
    }
}

@Composable
fun WatchStatusScreen() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var devices by remember { mutableStateOf<List<WatchDevice>>(emptyList()) }
    var isLoading by remember { mutableStateOf(value = true) }
    var configuringDevice by remember { mutableStateOf<WatchDevice?>(null) }

    val remoteActivityHelper = remember {
        RemoteActivityHelper(context, Executors.newSingleThreadExecutor())
    }

    if (configuringDevice != null) {
        WatchConfigDialog(
            device = configuringDevice!!,
            onDismiss = { configuringDevice = null }
        )
    }

    DisposableEffect(context) {
        val messageClient = Wearable.getMessageClient(context)
        val listener =
            com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener { event ->
                if (event.path == "/verify_install_response") {
                    devices = devices.map { device ->
                        if (device.id == event.sourceNodeId) device.copy(isAppInstalled = true) else device
                    }
                }
            }
        messageClient.addListener(listener)
        onDispose { messageClient.removeListener(listener) }
    }

    fun refreshDevices() {
        scope.launch {
            isLoading = true
            devices = getWatchDevices(context)
            isLoading = false

            val messageClient = Wearable.getMessageClient(context)
            devices.forEach { device ->
                messageClient.sendMessage(device.id, "/verify_install", byteArrayOf(1))
            }
        }
    }

    LaunchedEffect(Unit) {
        refreshDevices()
    }

    DisposableEffect(context) {
        val capabilityClient = Wearable.getCapabilityClient(context)
        val listener = CapabilityClient.OnCapabilityChangedListener { _ ->
            refreshDevices()
        }

        capabilityClient.addListener(listener, "handball_referee_app")

        onDispose {
            capabilityClient.removeListener(listener)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(id = de.knesch.handball.referee.shared.R.string.app_name),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Image(
            painter = painterResource(id = de.knesch.handball.referee.shared.R.drawable.app_preview),
            contentDescription = "Tile Preview",
            modifier = Modifier
                .size(160.dp)
                .padding(bottom = 16.dp)
        )

        if (isLoading) {
            CircularProgressIndicator()
        } else if (devices.isEmpty()) {
            Text(text = stringResource(id = R.string.no_watches_found))
            Button(onClick = { refreshDevices() }, modifier = Modifier.padding(top = 16.dp)) {
                Text(text = stringResource(id = R.string.search_again))
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(items = devices) { device ->
                    DeviceItem(
                        device = device,
                        onInstallClick = {
                            val intent = Intent(Intent.ACTION_VIEW)
                                .addCategory(Intent.CATEGORY_BROWSABLE)
                                .setData("market://details?id=de.knesch.handball.referee".toUri())

                            remoteActivityHelper.startRemoteActivity(intent, device.id)
                        },
                        onConfigureClick = {
                            configuringDevice = device
                        }
                    )
                }
            }

            Button(
                onClick = { refreshDevices() },
                modifier = Modifier.padding(top = 16.dp)
            ) {
                Text(stringResource(id = R.string.refresh_list))
            }
        }
    }
}

@Composable
fun DeviceItem(device: WatchDevice, onInstallClick: () -> Unit, onConfigureClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        content = {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = device.displayName, style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = if (device.isAppInstalled) stringResource(id = R.string.app_installed) else stringResource(
                                id = R.string.app_not_installed
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = if (device.isAppInstalled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                        )
                    }

                    if (!device.isAppInstalled) {
                        Button(onClick = onInstallClick) {
                            Text(stringResource(id = R.string.install_on_watch))
                        }
                    } else {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            Button(onClick = onConfigureClick) {
                                Text(stringResource(id = R.string.configure))
                            }
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = stringResource(id = R.string.installed_desc),
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    )
}

@Composable
fun WatchConfigDialog(device: WatchDevice, onDismiss: () -> Unit) {
    val context = LocalContext.current.applicationContext
    val scope = rememberCoroutineScope()
    val prefs = context.getSharedPreferences("handball_prefs", Context.MODE_PRIVATE)

    var halfMinutes by remember { mutableIntStateOf(prefs.getInt("half_minutes", 30)) }
    var halftimeMinutes by remember { mutableIntStateOf(prefs.getInt("halftime_minutes", 10)) }
    var displayMode by remember { mutableStateOf(prefs.getString("second_half_display_mode", "30_TO_60") ?: "30_TO_60") }
    var warningEnabled by remember { mutableStateOf(prefs.getBoolean("last_30_sec_warning_enabled", true)) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = "${stringResource(id = R.string.config_tab)}: ${device.displayName}") },
        text = {
            LazyColumn(
                modifier = Modifier.size(width = 300.dp, height = 360.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Half duration
                item {
                    Column {
                        Text("${stringResource(id = R.string.config_half_duration)}: $halfMinutes ${stringResource(id = R.string.minutes_unit)}")
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.padding(top = 4.dp)) {
                            listOf(20, 25, 30).forEach { m ->
                                Button(
                                    onClick = {
                                        halfMinutes = m
                                        prefs.edit { putInt("half_minutes", m) }
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (halfMinutes == m) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant
                                    )
                                ) {
                                    Text("$m")
                                }
                            }
                        }
                    }
                }

                // Halftime break
                item {
                    Column(modifier = Modifier.padding(top = 4.dp)) {
                        val htLabel = if (halftimeMinutes == 0) stringResource(id = R.string.setting_off) else "$halftimeMinutes ${stringResource(id = R.string.minutes_unit)}"
                        Text("${stringResource(id = R.string.config_halftime)}: $htLabel")
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.padding(top = 4.dp)) {
                            listOf(0, 5, 10, 15).forEach { m ->
                                val btnText = if (m == 0) stringResource(id = R.string.setting_off) else "$m"
                                Button(
                                    onClick = {
                                        halftimeMinutes = m
                                        prefs.edit { putInt("halftime_minutes", m) }
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (halftimeMinutes == m) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant
                                    )
                                ) {
                                    Text(btnText)
                                }
                            }
                        }
                    }
                }

                // Display mode 2nd half
                item {
                    Column(modifier = Modifier.padding(top = 4.dp)) {
                        Text(stringResource(id = R.string.config_second_half_display))
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.padding(top = 4.dp)) {
                            Button(
                                onClick = {
                                    displayMode = "30_TO_60"
                                    prefs.edit { putString("second_half_display_mode", "30_TO_60") }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (displayMode == "30_TO_60") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant
                                )
                            ) {
                                Text("$halfMinutes-${halfMinutes * 2}")
                            }
                            Button(
                                onClick = {
                                    displayMode = "0_TO_30"
                                    prefs.edit { putString("second_half_display_mode", "0_TO_30") }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (displayMode == "0_TO_30") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant
                                )
                            ) {
                                Text("0-$halfMinutes")
                            }
                        }
                    }
                }

                // 30 sec warning
                item {
                    Column(modifier = Modifier.padding(top = 4.dp)) {
                        Text(stringResource(id = R.string.config_last_30_sec_warning))
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.padding(top = 4.dp)) {
                            Button(
                                onClick = {
                                    warningEnabled = true
                                    prefs.edit { putBoolean("last_30_sec_warning_enabled", true) }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (warningEnabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant
                                )
                            ) {
                                Text(stringResource(id = R.string.setting_on))
                            }
                            Button(
                                onClick = {
                                    warningEnabled = false
                                    prefs.edit { putBoolean("last_30_sec_warning_enabled", false) }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (!warningEnabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant
                                )
                            ) {
                                Text(stringResource(id = R.string.setting_off))
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    syncConfigToWatch(context, device.id, scope) { success ->
                        val msg = if (success) context.getString(R.string.sync_success) else context.getString(R.string.sync_failed)
                        Toast.makeText(context, msg, Toast.LENGTH_LONG).show()
                        if (success) onDismiss()
                    }
                }
            ) {
                Text(stringResource(id = R.string.sync_to_watch))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(id = R.string.action_back))
            }
        }
    )
}

private fun syncConfigToWatch(context: Context, targetNodeId: String, scope: CoroutineScope, onResult: (Boolean) -> Unit) {
    scope.launch(Dispatchers.IO) {
        try {
            val prefs = context.getSharedPreferences("handball_prefs", Context.MODE_PRIVATE)
            val halfMinutes = prefs.getInt("half_minutes", 30)
            val halftimeMinutes = prefs.getInt("halftime_minutes", 10)
            val secondHalfDisplayMode = prefs.getString("second_half_display_mode", "30_TO_60") ?: "30_TO_60"
            val last30SecWarningEnabled = prefs.getBoolean("last_30_sec_warning_enabled", true)
            val useOngoingActivity = prefs.getBoolean("use_ongoing_activity", false)
            val colorHeim = prefs.getInt("color_heim", AndroidColor.WHITE)
            val colorGast = prefs.getInt("color_gast", AndroidColor.BLACK)

            val putDataReq = PutDataMapRequest.create("/sync_config_${targetNodeId}").run {
                dataMap.putInt("half_minutes", halfMinutes)
                dataMap.putInt("halftime_minutes", halftimeMinutes)
                dataMap.putString("second_half_display_mode", secondHalfDisplayMode)
                dataMap.putBoolean("last_30_sec_warning_enabled", last30SecWarningEnabled)
                dataMap.putBoolean("use_ongoing_activity", useOngoingActivity)
                dataMap.putInt("color_heim", colorHeim)
                dataMap.putInt("color_gast", colorGast)
                dataMap.putLong("timestamp", System.currentTimeMillis())
                asPutDataRequest()
            }
            Tasks.await(Wearable.getDataClient(context).putDataItem(putDataReq))

            val messageClient = Wearable.getMessageClient(context)
            val json = JSONObject().apply {
                put("half_minutes", halfMinutes)
                put("halftime_minutes", halftimeMinutes)
                put("second_half_display_mode", secondHalfDisplayMode)
                put("last_30_sec_warning_enabled", last30SecWarningEnabled)
                put("use_ongoing_activity", useOngoingActivity)
                put("color_heim", colorHeim)
                put("color_gast", colorGast)
            }
            val payload = json.toString().toByteArray(Charsets.UTF_8)
            Tasks.await(messageClient.sendMessage(targetNodeId, "/sync_config", payload))

            withContext(Dispatchers.Main) {
                onResult(true)
            }
        } catch (_: Exception) {
            withContext(Dispatchers.Main) {
                onResult(false)
            }
        }
    }
}

private suspend fun getWatchDevices(context: Context): List<WatchDevice> =
    withContext(Dispatchers.IO) {
        val nodeClient = Wearable.getNodeClient(context)
        val capabilityClient = Wearable.getCapabilityClient(context)

        val nodes = try {
            Tasks.await(nodeClient.connectedNodes)
        } catch (_: Exception) {
            emptyList()
        }

        val nodesWithApp = try {
            val capabilityInfo = Tasks.await(
                capabilityClient.getCapability("handball_referee_app", CapabilityClient.FILTER_ALL)
            )
            capabilityInfo.nodes.asSequence().map { it.id }.toSet()
        } catch (_: Exception) {
            emptySet()
        }

        nodes.map { node ->
            WatchDevice(
                id = node.id,
                displayName = node.displayName,
                isAppInstalled = nodesWithApp.contains(node.id)
            )
        }
    }
