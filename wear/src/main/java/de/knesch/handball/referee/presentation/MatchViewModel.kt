package de.knesch.handball.referee.presentation

import android.app.Application
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Color as AndroidColor
import android.content.SharedPreferences
import android.os.VibrationEffect
import android.os.Vibrator
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.core.content.edit
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.wear.tiles.TileService
import androidx.wear.watchface.complications.datasource.ComplicationDataSourceUpdateRequester
import com.google.android.gms.tasks.Tasks
import com.google.android.gms.wearable.DataMapItem
import com.google.android.gms.wearable.Wearable
import de.knesch.handball.referee.service.MainComplicationService
import de.knesch.handball.referee.service.MainTileService
import de.knesch.handball.referee.service.MatchRepository
import de.knesch.handball.referee.service.MatchService
import de.knesch.handball.referee.service.MatchState
import de.knesch.handball.referee.service.TimeComplicationService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

class MatchViewModel(application: Application) : AndroidViewModel(application) {
    private val spiel = MatchRepository.spiel
    private val prefs = application.getSharedPreferences("handball_prefs", Context.MODE_PRIVATE)

    var toreHeim by mutableIntStateOf(spiel.goalsHomeTeam)
        private set
    var toreGast by mutableIntStateOf(spiel.goalsGuestTeam)
        private set
    var matchState by mutableStateOf(spiel.matchState)
        private set
    var elapsedMillis by mutableLongStateOf(spiel.stopWatch.getTimeElapsed())
        private set
    var isRunning by mutableStateOf(spiel.stopWatch.isRunning)
        private set

    var colorHeim by mutableStateOf(Color(prefs.getInt("color_heim", AndroidColor.WHITE)))
    var colorGast by mutableStateOf(Color(prefs.getInt("color_gast", AndroidColor.BLACK)))

    var useOngoingActivity by mutableStateOf(
        prefs.getBoolean("use_ongoing_activity", false),
    )

    var halfMinutes by mutableIntStateOf(prefs.getInt("half_minutes", 30))
        private set
    var halftimeMinutes by mutableIntStateOf(prefs.getInt("halftime_minutes", 10))
        private set
    var secondHalfDisplayMode by mutableStateOf(prefs.getString("second_half_display_mode", "30_TO_60") ?: "30_TO_60")
        private set
    var last30SecWarningEnabled by mutableStateOf(prefs.getBoolean("last_30_sec_warning_enabled", true))
        private set

    var hasTriggered30SecWarning = false
        private set

    private val preferenceChangeListener = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
        when (key) {
            "half_minutes" -> halfMinutes = prefs.getInt("half_minutes", 30)
            "halftime_minutes" -> halftimeMinutes = prefs.getInt("halftime_minutes", 10)
            "second_half_display_mode" -> secondHalfDisplayMode = prefs.getString("second_half_display_mode", "30_TO_60") ?: "30_TO_60"
            "last_30_sec_warning_enabled" -> last30SecWarningEnabled = prefs.getBoolean("last_30_sec_warning_enabled", true)
            "use_ongoing_activity" -> useOngoingActivity = prefs.getBoolean("use_ongoing_activity", false)
            "color_heim" -> colorHeim = Color(prefs.getInt("color_heim", AndroidColor.WHITE))
            "color_gast" -> colorGast = Color(prefs.getInt("color_gast", AndroidColor.BLACK))
        }
    }

    fun updateHalfMinutes(minutes: Int) {
        halfMinutes = minutes.coerceIn(1, 90)
        prefs.edit { putInt("half_minutes", halfMinutes) }
    }

    fun updateHalftimeMinutes(minutes: Int) {
        halftimeMinutes = minutes.coerceIn(0, 60)
        prefs.edit { putInt("halftime_minutes", halftimeMinutes) }
    }

    fun updateSecondHalfDisplayMode(mode: String) {
        secondHalfDisplayMode = mode
        prefs.edit { putString("second_half_display_mode", mode) }
    }

    fun updateLast30SecWarningEnabled(enabled: Boolean) {
        last30SecWarningEnabled = enabled
        prefs.edit { putBoolean("last_30_sec_warning_enabled", enabled) }
    }

    fun updateOngoingActivity(enabled: Boolean) {
        useOngoingActivity = enabled
        prefs.edit { putBoolean("use_ongoing_activity", enabled) }
    }

    private fun startMatchService() {
        Log.i("MatchViewModel", "startMatchService called, useOngoingActivity=$useOngoingActivity")
        val intent = Intent(getApplication(), MatchService::class.java).apply {
            action = "START"
        }
        getApplication<Application>().startForegroundService(intent)
    }

    private fun stopMatchService() {
        Log.i("MatchViewModel", "stopMatchService called")
        val intent = Intent(getApplication(), MatchService::class.java)
        getApplication<Application>().stopService(intent)
    }

    private fun updateMatchService() {
        if (isRunning && useOngoingActivity && matchState != MatchState.HALF_TIME) {
            val intent = Intent(getApplication(), MatchService::class.java).apply {
                action = "UPDATE"
            }
            getApplication<Application>().startForegroundService(intent)
        }
        updateTileAndComplication()
    }

    private fun updateTileAndComplication() {
        TileService.getUpdater(getApplication())
            .requestUpdate(MainTileService::class.java)

        val componentName = ComponentName(getApplication(), MainComplicationService::class.java)
        ComplicationDataSourceUpdateRequester.create(getApplication(), componentName)
            .requestUpdateAll()

        val timeComponentName = ComponentName(getApplication(), TimeComplicationService::class.java)
        ComplicationDataSourceUpdateRequester.create(getApplication(), timeComponentName)
            .requestUpdateAll()
    }

    init {
        prefs.registerOnSharedPreferenceChangeListener(preferenceChangeListener)

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val dataClient = Wearable.getDataClient(getApplication())
                val dataItems = Tasks.await(dataClient.getDataItems())
                for (item in dataItems) {
                    if (item.uri.path?.startsWith("/sync_config") == true) {
                        val dataMapItem = DataMapItem.fromDataItem(item)
                        val dataMap = dataMapItem.dataMap
                        val hm = dataMap.getInt("half_minutes", -1)
                        if (hm > 0) {
                            halfMinutes = hm
                            halftimeMinutes = dataMap.getInt("halftime_minutes", 10)
                            secondHalfDisplayMode = dataMap.getString("second_half_display_mode") ?: "30_TO_60"
                            last30SecWarningEnabled = dataMap.getBoolean("last_30_sec_warning_enabled", true)
                            useOngoingActivity = dataMap.getBoolean("use_ongoing_activity", false)
                            colorHeim = Color(dataMap.getInt("color_heim", AndroidColor.WHITE))
                            colorGast = Color(dataMap.getInt("color_gast", AndroidColor.BLACK))

                            val p = getApplication<Application>().getSharedPreferences("handball_prefs", Context.MODE_PRIVATE)
                            p.edit {
                                putInt("half_minutes", hm)
                                putInt("halftime_minutes", halftimeMinutes)
                                putString("second_half_display_mode", secondHalfDisplayMode)
                                putBoolean("last_30_sec_warning_enabled", last30SecWarningEnabled)
                                putBoolean("use_ongoing_activity", useOngoingActivity)
                                putInt("color_heim", dataMap.getInt("color_heim", AndroidColor.WHITE))
                                putInt("color_gast", dataMap.getInt("color_gast", AndroidColor.BLACK))
                            }
                        }
                    }
                }
            } catch (_: Exception) {}
        }

        viewModelScope.launch {
            while (isActive) {
                if (matchState == MatchState.HALF_TIME) {
                    if (spiel.breakStopWatch.isRunning) {
                        elapsedMillis = spiel.breakStopWatch.getTimeElapsed()
                        isRunning = true
                    } else {
                        elapsedMillis = spiel.breakStopWatch.getTimeElapsed()
                        isRunning = false
                    }
                } else {
                    if (spiel.stopWatch.isRunning) {
                        elapsedMillis = spiel.stopWatch.getTimeElapsed()
                        isRunning = true
                    } else {
                        elapsedMillis = spiel.stopWatch.getTimeElapsed()
                        isRunning = false
                    }

                    // Check for last 30 seconds warning in second half
                    if (matchState == MatchState.SECOND_HALF && last30SecWarningEnabled && !hasTriggered30SecWarning && isRunning) {
                        val targetTriggerMillis = if (secondHalfDisplayMode == "30_TO_60") {
                            (halfMinutes * 2 * 60 * 1000L) - 30_000L
                        } else {
                            (halfMinutes * 60 * 1000L) - 30_000L
                        }
                        if (elapsedMillis >= targetTriggerMillis) {
                            triggerDistinctVibration()
                            hasTriggered30SecWarning = true
                        }
                    }
                }
                delay(100.milliseconds)
            }
        }
    }

    override fun onCleared() {
        prefs.unregisterOnSharedPreferenceChangeListener(preferenceChangeListener)
    }

    private fun triggerDistinctVibration() {
        val vibrator = getApplication<Application>().getSystemService(Vibrator::class.java)
        val effect = VibrationEffect.createWaveform(longArrayOf(0, 150, 100, 150, 100, 300), -1)
        vibrator?.vibrate(effect)
    }

    fun addTorHeim() {
        toreHeim = spiel.increaseGoalsHomeTeam()
        updateMatchService()
    }

    fun removeTorHeim() {
        toreHeim = spiel.decreaseGoalsHomeTeam()
        updateMatchService()
    }

    fun addTorGast() {
        toreGast = spiel.increaseGoalsGuestTeam()
        updateMatchService()
    }

    fun removeTorGast() {
        toreGast = spiel.decreaseGoalsGuestTeam()
        updateMatchService()
    }

    fun toggleStopWatch() {
        if (matchState == MatchState.HALF_TIME) {
            if (spiel.breakStopWatch.isRunning) {
                spiel.breakStopWatch.stop()
                isRunning = false
            } else {
                spiel.breakStopWatch.start()
                isRunning = true
            }
            elapsedMillis = spiel.breakStopWatch.getTimeElapsed()
        } else {
            if (spiel.stopWatch.isRunning) {
                spiel.stopWatch.stop()
                isRunning = false
                if (useOngoingActivity) {
                    stopMatchService()
                }
            } else {
                spiel.stopWatch.start()
                isRunning = true
                if (useOngoingActivity) {
                    startMatchService()
                }
            }
            elapsedMillis = spiel.stopWatch.getTimeElapsed()
        }
        updateTileAndComplication()
    }

    fun reset() {
        spiel.reset()
        matchState = spiel.matchState
        hasTriggered30SecWarning = false
        toreHeim = 0
        toreGast = 0
        elapsedMillis = 0
        isRunning = false
        if (useOngoingActivity) {
            stopMatchService()
        }
        updateTileAndComplication()
    }

    fun startHalftime() {
        if (halftimeMinutes == 0) {
            startSecondHalf()
        } else {
            spiel.startHalftime(halfMinutes * 60 * 1000L)
            matchState = spiel.matchState
            hasTriggered30SecWarning = false
            isRunning = spiel.breakStopWatch.isRunning
            elapsedMillis = spiel.breakStopWatch.getTimeElapsed()
            if (useOngoingActivity) {
                stopMatchService()
            }
            updateTileAndComplication()
        }
    }

    fun updateMatchState(newState: MatchState) {
        spiel.matchState = newState
        matchState = newState
        if (newState == MatchState.HALF_TIME) {
            spiel.stopWatch.stop()
            spiel.breakStopWatch.start()
            isRunning = spiel.breakStopWatch.isRunning
            elapsedMillis = spiel.breakStopWatch.getTimeElapsed()
        } else {
            spiel.breakStopWatch.stop()
            if (newState == MatchState.SECOND_HALF && spiel.stopWatch.getTimeElapsed() < halfMinutes * 60 * 1000L) {
                if (secondHalfDisplayMode == "30_TO_60") {
                    spiel.stopWatch.setElapsedMillis(halfMinutes * 60 * 1000L)
                }
            } else if (newState == MatchState.FIRST_HALF && spiel.stopWatch.getTimeElapsed() >= halfMinutes * 60 * 1000L) {
                spiel.stopWatch.setElapsedMillis(0L)
            }
            isRunning = spiel.stopWatch.isRunning
            elapsedMillis = spiel.stopWatch.getTimeElapsed()
        }
        updateTileAndComplication()
    }

    fun startSecondHalf() {
        spiel.startSecondHalf(secondHalfDisplayMode, halfMinutes * 60 * 1000L)
        matchState = spiel.matchState
        hasTriggered30SecWarning = false
        isRunning = spiel.stopWatch.isRunning
        elapsedMillis = spiel.stopWatch.getTimeElapsed()
        if (useOngoingActivity) {
            stopMatchService()
        }
        updateTileAndComplication()
    }

    fun halftime() {
        startHalftime()
    }

    fun updateElapsedMillis(newMillis: Long) {
        if (matchState == MatchState.HALF_TIME) {
            spiel.breakStopWatch.setElapsedMillis(newMillis)
            elapsedMillis = spiel.breakStopWatch.getTimeElapsed()
        } else {
            spiel.stopWatch.setElapsedMillis(newMillis)
            elapsedMillis = spiel.stopWatch.getTimeElapsed()
            val targetTriggerMillis = if (secondHalfDisplayMode == "30_TO_60") {
                (halfMinutes * 2 * 60 * 1000L) - 30_000L
            } else {
                (halfMinutes * 60 * 1000L) - 30_000L
            }
            if (elapsedMillis < targetTriggerMillis) {
                hasTriggered30SecWarning = false
            }
        }
        updateMatchService()
    }
}
