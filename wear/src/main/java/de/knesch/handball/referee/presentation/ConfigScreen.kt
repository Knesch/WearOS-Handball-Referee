package de.knesch.handball.referee.presentation

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.foundation.lazy.ScalingLazyListState
import androidx.wear.compose.foundation.lazy.rememberScalingLazyListState
import androidx.wear.compose.material3.Button
import androidx.wear.compose.material3.ButtonDefaults
import androidx.wear.compose.material3.Dialog
import androidx.wear.compose.material3.Icon
import androidx.wear.compose.material3.ListHeader
import androidx.wear.compose.material3.MaterialTheme
import androidx.wear.compose.material3.Picker
import androidx.wear.compose.material3.Text
import androidx.wear.compose.material3.rememberPickerState
import de.knesch.handball.referee.R
import de.knesch.handball.referee.presentation.theme.GreenRunning
import de.knesch.handball.referee.presentation.theme.RedStop

@Composable
fun ConfigScreen(
    viewModel: MatchViewModel,
    onBackClick: () -> Unit,
    listState: ScalingLazyListState = rememberScalingLazyListState()
) {
    val context = LocalContext.current

    val colors = listOf(
        Color.White, Color.Black, Color.Red, Color.Blue,
        Color.Yellow, Color.Green, Color(0xFFFFA500), // Orange
        Color(0xFF800080) // Purple
    )

    var activeDialog by remember { mutableStateOf<String?>(null) }

    if (activeDialog != null) {
        val title = when (activeDialog) {
            "half" -> stringResource(R.string.config_half_duration)
            "halftime" -> stringResource(R.string.config_halftime)
            else -> ""
        }
        val currentVal = when (activeDialog) {
            "half" -> viewModel.halfMinutes
            "halftime" -> viewModel.halftimeMinutes
            else -> 30
        }
        val options = when (activeDialog) {
            "halftime" -> listOf(0, 5, 10, 15)
            else -> listOf(20, 25, 30)
        }

        DurationSelectionDialog(
            title = title,
            currentMinutes = currentVal,
            presetOptions = options,
            isHalftime = activeDialog == "halftime",
            onDismiss = { activeDialog = null },
            onConfirm = { minutes ->
                when (activeDialog) {
                    "half" -> viewModel.updateHalfMinutes(minutes)
                    "halftime" -> viewModel.updateHalftimeMinutes(minutes)
                }
                activeDialog = null
            }
        )
    }

    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize(),
        state = listState,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            ListHeader {
                Text(stringResource(R.string.start_config))
            }
        }

        item {
            ColorSelector(
                label = stringResource(R.string.team_home),
                currentColor = viewModel.colorHeim,
                onColorChange = { viewModel.colorHeim = it },
                availableColors = colors
            )
        }

        item {
            ColorSelector(
                label = stringResource(R.string.team_guest),
                currentColor = viewModel.colorGast,
                onColorChange = { viewModel.colorGast = it },
                availableColors = colors
            )
        }

        item {
            ListHeader {
                Text(stringResource(R.string.config_half_duration), modifier = Modifier.padding(top = 8.dp))
            }
        }

        item {
            Button(
                onClick = { activeDialog = "half" },
                modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)
            ) {
                Text("${stringResource(R.string.config_half_duration)}: ${viewModel.halfMinutes} ${stringResource(R.string.minutes_unit)}")
            }
        }

        item {
            Button(
                onClick = { activeDialog = "halftime" },
                modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)
            ) {
                val halftimeText = if (viewModel.halftimeMinutes == 0) {
                    stringResource(R.string.setting_off)
                } else {
                    "${viewModel.halftimeMinutes} ${stringResource(R.string.minutes_unit)}"
                }
                Text("${stringResource(R.string.config_halftime)}: $halftimeText")
            }
        }

        item {
            ListHeader {
                Text(stringResource(R.string.config_second_half_display), modifier = Modifier.padding(top = 8.dp))
            }
        }

        item {
            Button(
                onClick = {
                    val newMode = if (viewModel.secondHalfDisplayMode == "30_TO_60") "0_TO_30" else "30_TO_60"
                    viewModel.updateSecondHalfDisplayMode(newMode)
                },
                modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Text(
                    if (viewModel.secondHalfDisplayMode == "30_TO_60") "${viewModel.halfMinutes} bis ${viewModel.halfMinutes * 2} ${stringResource(R.string.minutes_unit)}"
                    else "0 bis ${viewModel.halfMinutes} ${stringResource(R.string.minutes_unit)}"
                )
            }
        }

        item {
            Button(
                onClick = {
                    viewModel.updateLast30SecWarningEnabled(!viewModel.last30SecWarningEnabled)
                },
                modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (viewModel.last30SecWarningEnabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainer
                )
            ) {
                Text("${stringResource(R.string.config_last_30_sec_warning)}: ${if (viewModel.last30SecWarningEnabled) stringResource(R.string.setting_on) else stringResource(R.string.setting_off)}")
            }
        }

        item {
            ListHeader {
                Text(stringResource(R.string.display_mode), modifier = Modifier.padding(top = 8.dp))
            }
        }

        item {
            Button(
                onClick = {
                    viewModel.updateOngoingActivity(!viewModel.useOngoingActivity)
                    (context as? Activity)?.recreate()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (viewModel.useOngoingActivity) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    if (viewModel.useOngoingActivity) stringResource(R.string.display_mode_ongoing)
                    else stringResource(R.string.display_mode_always_on)
                )
            }
        }

        item {
            Button(
                onClick = onBackClick,
                modifier = Modifier
                    .padding(top = 8.dp)
                    .fillMaxWidth()
            ) {
                Text(stringResource(R.string.action_back))
            }
        }
    }
}

@Composable
fun ColorSelector(
    label: String,
    currentColor: Color,
    onColorChange: (Color) -> Unit,
    availableColors: List<Color>
) {
    val currentIndex = availableColors.indexOf(currentColor).coerceAtLeast(0)

    Button(
        onClick = {
            val nextIndex = (currentIndex + 1) % availableColors.size
            onColorChange(availableColors[nextIndex])
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = currentColor,
            contentColor = if (isDark(currentColor)) Color.White else Color.Black
        )
    ) {
        Text("$label Trikot")
    }
}

@Composable
fun DurationSelectionDialog(
    title: String,
    currentMinutes: Int,
    presetOptions: List<Int>,
    isHalftime: Boolean,
    onDismiss: () -> Unit,
    onConfirm: (Int) -> Unit
) {
    var showCustomPicker by remember { mutableStateOf(false) }

    if (showCustomPicker) {
        val minuteState = rememberPickerState(
            initialNumberOfOptions = 91,
            initiallySelectedIndex = currentMinutes.coerceIn(0, 90)
        )
        Dialog(visible = true, onDismissRequest = onDismiss) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(vertical = 12.dp, horizontal = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "$title (${stringResource(R.string.custom_input)})",
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.White,
                    modifier = Modifier.padding(top = 4.dp)
                )

                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Picker(
                        state = minuteState,
                        contentDescription = { "Minutes" },
                        modifier = Modifier
                            .width(80.dp)
                            .fillMaxHeight()
                    ) { optionIndex ->
                        val isSelected = optionIndex == selectedOptionIndex
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(vertical = 4.dp, horizontal = 8.dp)
                                .background(
                                    color = if (isSelected) MaterialTheme.colorScheme.primary else Color.DarkGray,
                                    shape = MaterialTheme.shapes.small
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "%02d".format(optionIndex),
                                style = MaterialTheme.typography.displaySmall,
                                color = Color.White,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                    Text(
                        text = " ${stringResource(R.string.minutes_unit)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = { showCustomPicker = false },
                        colors = ButtonDefaults.buttonColors(containerColor = RedStop, contentColor = Color.White)
                    ) {
                        Icon(imageVector = Icons.Default.Close, contentDescription = "Back")
                    }
                    Button(
                        onClick = { onConfirm(minuteState.selectedOptionIndex) },
                        colors = ButtonDefaults.buttonColors(containerColor = GreenRunning, contentColor = Color.White)
                    ) {
                        Icon(imageVector = Icons.Default.Check, contentDescription = "Confirm")
                    }
                }
            }
        }
    } else {
        Dialog(visible = true, onDismissRequest = onDismiss) {
            ScalingLazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                item {
                    ListHeader {
                        Text(title, style = MaterialTheme.typography.titleSmall, color = Color.White)
                    }
                }
                items(presetOptions.size) { index ->
                    val opt = presetOptions[index]
                    val label = if (isHalftime && opt == 0) {
                        stringResource(R.string.setting_off)
                    } else {
                        "$opt ${stringResource(R.string.minutes_unit)}"
                    }
                    Button(
                        onClick = { onConfirm(opt) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (opt == currentMinutes) MaterialTheme.colorScheme.primary else Color.DarkGray,
                            contentColor = Color.White
                        )
                    ) {
                        Text(label, fontWeight = if (opt == currentMinutes) FontWeight.Bold else FontWeight.Normal)
                    }
                }
                item {
                    Button(
                        onClick = { showCustomPicker = true },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary, contentColor = Color.White)
                    ) {
                        Text(stringResource(R.string.custom_input))
                    }
                }
            }
        }
    }
}
