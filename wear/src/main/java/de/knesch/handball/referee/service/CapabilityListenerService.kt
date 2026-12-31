package de.knesch.handball.referee.service

import android.util.Log
import androidx.core.content.edit
import com.google.android.gms.tasks.Tasks
import com.google.android.gms.wearable.MessageEvent
import com.google.android.gms.wearable.Wearable
import com.google.android.gms.wearable.WearableListenerService
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import org.json.JSONObject

class CapabilityListenerService : WearableListenerService() {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onMessageReceived(messageEvent: MessageEvent) {
        if (messageEvent.path == "/verify_install") {
            val nodeId = messageEvent.sourceNodeId
            scope.launch {
                try {
                    Tasks.await(
                        Wearable.getMessageClient(this@CapabilityListenerService)
                            .sendMessage(nodeId, "/verify_install_response", byteArrayOf(1))
                    )
                } catch (_: Exception) {
                }
            }
        } else if (messageEvent.path == "/sync_config") {
            val payload = String(messageEvent.data, Charsets.UTF_8)
            scope.launch {
                try {
                    val json = JSONObject(payload)
                    val halfMinutes = json.optInt("half_minutes", 30)
                    val halftimeMinutes = json.optInt("halftime_minutes", 10)
                    val secondHalfDisplayMode = json.optString("second_half_display_mode", "30_TO_60")
                    val last30SecWarningEnabled = json.optBoolean("last_30_sec_warning_enabled", true)
                    val useOngoingActivity = json.optBoolean("use_ongoing_activity", false)
                    val colorHeim = json.optInt("color_heim", android.graphics.Color.WHITE)
                    val colorGast = json.optInt("color_gast", android.graphics.Color.BLACK)

                    val prefs = getSharedPreferences("handball_prefs", MODE_PRIVATE)
                    prefs.edit {
                        putInt("half_minutes", halfMinutes)
                        putInt("halftime_minutes", halftimeMinutes)
                        putString("second_half_display_mode", secondHalfDisplayMode)
                        putBoolean("last_30_sec_warning_enabled", last30SecWarningEnabled)
                        putBoolean("use_ongoing_activity", useOngoingActivity)
                        putInt("color_heim", colorHeim)
                        putInt("color_gast", colorGast)
                    }
                    Log.i("CapabilityListenerService", "Config synced from phone successfully: halfMinutes=$halfMinutes")
                } catch (e: Exception) {
                    Log.e("CapabilityListenerService", "Failed to parse synced config", e)
                }
            }
        }
    }
}
