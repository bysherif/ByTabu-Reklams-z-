package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.EndConditionType
import com.example.model.GameSettings
import com.example.ui.components.NeonBackdrop
import com.example.ui.components.NeonTopBar
import com.example.ui.theme.DarkInkText
import com.example.ui.theme.ElevatedCardSurface
import com.example.ui.theme.MidnightSurface
import com.example.ui.theme.MonoFontFamily
import com.example.ui.theme.NeonAmber
import com.example.ui.theme.NeonCrimson
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.NeonOutline
import com.example.ui.theme.PureIceText
import com.example.ui.theme.SecondaryIceText

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SettingsScreen(
    settings: GameSettings,
    onUpdateSettings: ((GameSettings) -> GameSettings) -> Unit,
    onResetSettings: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    NeonBackdrop(accentColor = NeonAmber, secondaryAccent = NeonCyan) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            NeonTopBar(
                title = stringResource(R.string.settings_title),
                onBack = onBack,
                trailing = {
                    TextButton(
                        onClick = onResetSettings,
                        modifier = Modifier.testTag("settings_reset_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.RestartAlt,
                            contentDescription = null,
                            tint = NeonAmber,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Sıfırla",
                            color = NeonAmber,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 660.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Round Duration: Fine Stepper (15-300s) + Rich Presets
                SettingSectionCard(
                    title = stringResource(R.string.settings_round_duration),
                    subtitle = "15 sn ile 300 sn arasında serbestçe veya hızlı seçeneklerden ayarlayın"
                ) {
                    ValueStepperRow(
                        label = "${settings.roundDurationSeconds} Saniye",
                        accent = NeonCyan,
                        canDecrease = settings.roundDurationSeconds > 15,
                        canIncrease = settings.roundDurationSeconds < 300,
                        decreaseTag = "setting_duration_minus5",
                        increaseTag = "setting_duration_plus5",
                        onDecrease = {
                            onUpdateSettings {
                                it.copy(roundDurationSeconds = (it.roundDurationSeconds - 5).coerceAtLeast(15))
                            }
                        },
                        onIncrease = {
                            onUpdateSettings {
                                it.copy(roundDurationSeconds = (it.roundDurationSeconds + 5).coerceAtMost(300))
                            }
                        }
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(20, 30, 45, 60, 75, 90, 120, 150, 180).forEach { seconds ->
                            NeonChoiceChip(
                                label = "$seconds sn",
                                selected = settings.roundDurationSeconds == seconds,
                                accent = NeonCyan,
                                testTag = "setting_duration_$seconds",
                                onClick = {
                                    onUpdateSettings { it.copy(roundDurationSeconds = seconds) }
                                }
                            )
                        }
                    }
                }

                // Pass Penalty (0, -1, -2, -3)
                SettingSectionCard(
                    title = stringResource(R.string.settings_pass_penalty),
                    subtitle = "Pas geçildiğinde takım puanına yansıyacak değişim"
                ) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(
                            0 to "0 (Cezasız)",
                            -1 to "-1 Puan",
                            -2 to "-2 Puan",
                            -3 to "-3 Puan"
                        ).forEach { (penalty, label) ->
                            NeonChoiceChip(
                                label = label,
                                selected = settings.passPenalty == penalty,
                                accent = if (penalty == 0) NeonEmerald else NeonAmber,
                                testTag = "setting_pass_penalty_$penalty",
                                onClick = { onUpdateSettings { it.copy(passPenalty = penalty) } }
                            )
                        }
                    }
                }

                // Pass Limit (Unlimited, 1, 2, 3, 4, 5, 7, 10)
                SettingSectionCard(
                    title = stringResource(R.string.settings_pass_limit),
                    subtitle = "Bir tur içinde maksimum pas geçme hakkı"
                ) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(
                            0 to "Sınırsız",
                            1 to "1 Pas",
                            2 to "2 Pas",
                            3 to "3 Pas",
                            4 to "4 Pas",
                            5 to "5 Pas",
                            7 to "7 Pas",
                            10 to "10 Pas"
                        ).forEach { (limit, label) ->
                            NeonChoiceChip(
                                label = label,
                                selected = settings.passLimitPerTurn == limit,
                                accent = NeonAmber,
                                testTag = "setting_pass_limit_$limit",
                                onClick = { onUpdateSettings { it.copy(passLimitPerTurn = limit) } }
                            )
                        }
                    }
                }

                // Taboo Penalty (0, -1, -2, -3, -5)
                SettingSectionCard(
                    title = stringResource(R.string.settings_taboo_penalty),
                    subtitle = "Yasaklı kelime kullanıldığında düşülecek puan"
                ) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(
                            0 to "0 Puan",
                            -1 to "-1 Puan",
                            -2 to "-2 Puan",
                            -3 to "-3 Puan",
                            -5 to "-5 Puan"
                        ).forEach { (penalty, label) ->
                            NeonChoiceChip(
                                label = label,
                                selected = settings.tabooPenalty == penalty,
                                accent = NeonCrimson,
                                testTag = "setting_taboo_penalty_$penalty",
                                onClick = { onUpdateSettings { it.copy(tabooPenalty = penalty) } }
                            )
                        }
                    }
                }

                // Match End Condition (Rounds 1..20 or Target Score 5..200)
                SettingSectionCard(
                    title = stringResource(R.string.settings_end_condition),
                    subtitle = "Oyunun tur sayısına veya hedef puana göre bitmesini seçin"
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        NeonChoiceChip(
                            label = "Tur Sayısı",
                            selected = settings.endConditionType == EndConditionType.ROUNDS,
                            accent = NeonMagenta,
                            testTag = "setting_end_rounds",
                            onClick = {
                                onUpdateSettings { it.copy(endConditionType = EndConditionType.ROUNDS) }
                            },
                            modifier = Modifier.weight(1f)
                        )
                        NeonChoiceChip(
                            label = "Hedef Puan",
                            selected = settings.endConditionType == EndConditionType.TARGET_SCORE,
                            accent = NeonMagenta,
                            testTag = "setting_end_target_score",
                            onClick = {
                                onUpdateSettings { it.copy(endConditionType = EndConditionType.TARGET_SCORE) }
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    if (settings.endConditionType == EndConditionType.ROUNDS) {
                        ValueStepperRow(
                            label = "${settings.totalRoundsPerTeam} Tur",
                            accent = NeonMagenta,
                            canDecrease = settings.totalRoundsPerTeam > 1,
                            canIncrease = settings.totalRoundsPerTeam < 20,
                            decreaseTag = "setting_rounds_dec",
                            increaseTag = "setting_rounds_inc",
                            onDecrease = {
                                onUpdateSettings {
                                    it.copy(totalRoundsPerTeam = (it.totalRoundsPerTeam - 1).coerceAtLeast(1))
                                }
                            },
                            onIncrease = {
                                onUpdateSettings {
                                    it.copy(totalRoundsPerTeam = (it.totalRoundsPerTeam + 1).coerceAtMost(20))
                                }
                            }
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(1, 2, 3, 4, 5, 6, 8, 10).forEach { rounds ->
                                NeonChoiceChip(
                                    label = "$rounds Tur",
                                    selected = settings.totalRoundsPerTeam == rounds,
                                    accent = NeonMagenta,
                                    testTag = "setting_rounds_$rounds",
                                    onClick = {
                                        onUpdateSettings { it.copy(totalRoundsPerTeam = rounds) }
                                    }
                                )
                            }
                        }
                    } else {
                        ValueStepperRow(
                            label = "${settings.targetScore} Puan",
                            accent = NeonMagenta,
                            canDecrease = settings.targetScore > 5,
                            canIncrease = settings.targetScore < 200,
                            decreaseTag = "setting_target_dec",
                            increaseTag = "setting_target_inc",
                            onDecrease = {
                                onUpdateSettings {
                                    it.copy(targetScore = (it.targetScore - 5).coerceAtLeast(5))
                                }
                            },
                            onIncrease = {
                                onUpdateSettings {
                                    it.copy(targetScore = (it.targetScore + 5).coerceAtMost(200))
                                }
                            }
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(10, 15, 20, 25, 30, 40, 50, 75, 100).forEach { target ->
                                NeonChoiceChip(
                                    label = "$target Puan",
                                    selected = settings.targetScore == target,
                                    accent = NeonMagenta,
                                    testTag = "setting_target_score_$target",
                                    onClick = {
                                        onUpdateSettings { it.copy(targetScore = target) }
                                    }
                                )
                            }
                        }
                    }
                }

                // SFX & Haptic Feedback (No background music — crisp SFX only)
                SettingSectionCard(
                    title = "Efekt ve Geri Bildirim",
                    subtitle = "Doğru, Tabu, Pas ve ekran geçiş ses efektleri ile titreşim"
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.VolumeUp,
                                contentDescription = null,
                                tint = NeonCyan
                            )
                            Text(
                                text = stringResource(R.string.settings_sound_effects),
                                style = MaterialTheme.typography.bodyLarge,
                                color = PureIceText
                            )
                        }
                        Switch(
                            checked = settings.sfxEnabled,
                            onCheckedChange = { enabled ->
                                onUpdateSettings { it.copy(sfxEnabled = enabled) }
                            },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = DarkInkText,
                                checkedTrackColor = NeonCyan
                            ),
                            modifier = Modifier.testTag("setting_sfx_switch")
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Vibration,
                                contentDescription = null,
                                tint = NeonMagenta
                            )
                            Text(
                                text = stringResource(R.string.settings_vibration),
                                style = MaterialTheme.typography.bodyLarge,
                                color = PureIceText
                            )
                        }
                        Switch(
                            checked = settings.vibrationEnabled,
                            onCheckedChange = { enabled ->
                                onUpdateSettings { it.copy(vibrationEnabled = enabled) }
                            },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = PureIceText,
                                checkedTrackColor = NeonMagenta
                            ),
                            modifier = Modifier.testTag("setting_vibration_switch")
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Button(
                    onClick = onBack,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NeonCyan,
                        contentColor = DarkInkText
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("settings_save_back_button")
                ) {
                    Text(
                        text = stringResource(R.string.action_save_and_return),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun ValueStepperRow(
    label: String,
    accent: Color,
    canDecrease: Boolean,
    canIncrease: Boolean,
    decreaseTag: String,
    increaseTag: String,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit
) {
    Surface(
        color = MidnightSurface,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(
                color = ElevatedCardSurface,
                shape = CircleShape,
                border = BorderStroke(1.dp, if (canDecrease) accent else NeonOutline),
                modifier = Modifier.size(44.dp)
            ) {
                IconButton(
                    onClick = onDecrease,
                    enabled = canDecrease,
                    modifier = Modifier.testTag(decreaseTag)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Remove,
                        contentDescription = "Azalt",
                        tint = if (canDecrease) accent else SecondaryIceText.copy(alpha = 0.35f)
                    )
                }
            }

            Text(
                text = label,
                fontFamily = MonoFontFamily,
                style = MaterialTheme.typography.titleLarge,
                color = accent,
                fontWeight = FontWeight.ExtraBold
            )

            Surface(
                color = ElevatedCardSurface,
                shape = CircleShape,
                border = BorderStroke(1.dp, if (canIncrease) accent else NeonOutline),
                modifier = Modifier.size(44.dp)
            ) {
                IconButton(
                    onClick = onIncrease,
                    enabled = canIncrease,
                    modifier = Modifier.testTag(increaseTag)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = "Artır",
                        tint = if (canIncrease) accent else SecondaryIceText.copy(alpha = 0.35f)
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingSectionCard(
    title: String,
    subtitle: String,
    content: @Composable () -> Unit
) {
    Surface(
        color = ElevatedCardSurface.copy(alpha = 0.94f),
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.2.dp, NeonOutline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = PureIceText
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = SecondaryIceText
            )
            Spacer(modifier = Modifier.height(14.dp))
            content()
        }
    }
}

@Composable
private fun NeonChoiceChip(
    label: String,
    selected: Boolean,
    accent: Color,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(14.dp)
    Surface(
        color = if (selected) accent.copy(alpha = 0.24f) else MidnightSurface,
        shape = shape,
        border = BorderStroke(
            width = if (selected) 1.6.dp else 1.dp,
            color = if (selected) accent else NeonOutline
        ),
        modifier = modifier
            .clip(shape)
            .clickable(onClick = onClick)
            .minimumInteractiveComponentSize()
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = if (selected) accent else SecondaryIceText,
                fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.SemiBold
            )
        }
    }
}
