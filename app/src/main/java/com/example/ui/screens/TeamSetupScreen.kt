package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.Team
import com.example.ui.components.NeonBackdrop
import com.example.ui.components.NeonTopBar
import com.example.ui.components.teamColor
import com.example.ui.theme.DarkInkText
import com.example.ui.theme.ElevatedCardSurface
import com.example.ui.theme.MidnightSurface
import com.example.ui.theme.MonoFontFamily
import com.example.ui.theme.NeonCrimson
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.NeonOutline
import com.example.ui.theme.PureIceText
import com.example.ui.theme.SecondaryIceText

@Composable
fun TeamSetupScreen(
    teams: List<Team>,
    onAddTeam: () -> Unit,
    onRemoveTeam: (Int) -> Unit,
    onUpdateTeamName: (Int, String) -> Unit,
    onSetTeamPlayerCount: (Int, Int) -> Unit,
    onUpdatePlayerName: (Int, Int, String) -> Unit,
    onCycleTeamColor: (Int) -> Unit,
    onShuffleTeams: () -> Unit,
    onStartGame: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    NeonBackdrop(accentColor = NeonMagenta, secondaryAccent = NeonCyan) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            NeonTopBar(
                title = stringResource(R.string.teams_title),
                onBack = onBack,
                trailing = {
                    TextButton(
                        onClick = onShuffleTeams,
                        modifier = Modifier.testTag("shuffle_teams_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Shuffle,
                            contentDescription = "Sırayı karıştır",
                            tint = NeonCyan,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Karıştır",
                            color = NeonCyan,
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
                    .padding(horizontal = 20.dp)
            ) {
                // Team Count Stepper Header
                Surface(
                    color = ElevatedCardSurface.copy(alpha = 0.94f),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.2.dp, NeonOutline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Takım Sayısı",
                                style = MaterialTheme.typography.titleMedium,
                                color = PureIceText
                            )
                            Text(
                                text = "2–6 takım • Her takımda 1–8 oyuncu",
                                style = MaterialTheme.typography.bodySmall,
                                color = SecondaryIceText
                            )
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                color = MidnightSurface,
                                shape = CircleShape,
                                border = BorderStroke(
                                    1.2.dp,
                                    if (teams.size > 2) NeonCrimson else NeonOutline
                                ),
                                modifier = Modifier.size(48.dp)
                            ) {
                                IconButton(
                                    onClick = { teams.lastOrNull()?.let { onRemoveTeam(it.id) } },
                                    enabled = teams.size > 2,
                                    modifier = Modifier.testTag("decrease_team_count_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Remove,
                                        contentDescription = "Takım sayısını azalt",
                                        tint = if (teams.size > 2) NeonCrimson else SecondaryIceText.copy(alpha = 0.4f)
                                    )
                                }
                            }

                            Text(
                                text = "${teams.size}",
                                fontFamily = MonoFontFamily,
                                style = MaterialTheme.typography.headlineMedium,
                                color = NeonCyan,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier
                                    .padding(horizontal = 6.dp)
                                    .testTag("team_count_text")
                            )

                            Surface(
                                color = MidnightSurface,
                                shape = CircleShape,
                                border = BorderStroke(
                                    1.2.dp,
                                    if (teams.size < 6) NeonCyan else NeonOutline
                                ),
                                modifier = Modifier.size(48.dp)
                            ) {
                                IconButton(
                                    onClick = onAddTeam,
                                    enabled = teams.size < 6,
                                    modifier = Modifier.testTag("increase_team_count_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Add,
                                        contentDescription = stringResource(R.string.teams_add),
                                        tint = if (teams.size < 6) NeonCyan else SecondaryIceText.copy(alpha = 0.4f)
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    itemsIndexed(teams, key = { _, team -> team.id }) { index, team ->
                        TeamEditorCard(
                            index = index,
                            team = team,
                            canDelete = teams.size > 2,
                            onUpdateTeamName = { onUpdateTeamName(team.id, it) },
                            onCycleColor = { onCycleTeamColor(team.id) },
                            onRemoveTeam = { onRemoveTeam(team.id) },
                            onSetPlayerCount = { count -> onSetTeamPlayerCount(team.id, count) },
                            onUpdatePlayerName = { pIdx, name -> onUpdatePlayerName(team.id, pIdx, name) }
                        )
                    }

                    item {
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }

                // Bottom Action Row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = onBack,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ElevatedCardSurface,
                            contentColor = PureIceText
                        ),
                        border = BorderStroke(1.dp, NeonOutline),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp)
                            .testTag("teams_save_back_button")
                    ) {
                        Text(
                            text = stringResource(R.string.action_save_and_return),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }

                    Button(
                        onClick = onStartGame,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = NeonCyan,
                            contentColor = DarkInkText
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1.2f)
                            .height(54.dp)
                            .testTag("teams_start_game_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.menu_start_game),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TeamEditorCard(
    index: Int,
    team: Team,
    canDelete: Boolean,
    onUpdateTeamName: (String) -> Unit,
    onCycleColor: () -> Unit,
    onRemoveTeam: () -> Unit,
    onSetPlayerCount: (Int) -> Unit,
    onUpdatePlayerName: (Int, String) -> Unit
) {
    val accent = teamColor(team.colorIndex)
    var playersExpanded by rememberSaveable(team.id) { mutableStateOf(true) }

    Surface(
        color = ElevatedCardSurface.copy(alpha = 0.94f),
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.4.dp, accent.copy(alpha = 0.7f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("team_card_${team.id}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Team Name Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(accent.copy(alpha = 0.24f))
                        .border(2.dp, accent, CircleShape)
                        .clickable(onClick = onCycleColor)
                        .testTag("team_color_badge_${team.id}"),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${index + 1}",
                        fontFamily = MonoFontFamily,
                        style = MaterialTheme.typography.titleLarge,
                        color = accent,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                OutlinedTextField(
                    value = team.name,
                    onValueChange = onUpdateTeamName,
                    label = { Text("${index + 1}. ${stringResource(R.string.teams_name_label)}") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = accent,
                        unfocusedBorderColor = NeonOutline,
                        focusedLabelColor = accent,
                        unfocusedLabelColor = SecondaryIceText,
                        focusedTextColor = PureIceText,
                        unfocusedTextColor = PureIceText,
                        cursorColor = accent
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("team_name_input_${team.id}")
                )

                if (canDelete) {
                    Spacer(modifier = Modifier.width(4.dp))
                    IconButton(
                        onClick = onRemoveTeam,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("remove_team_button_${team.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.DeleteOutline,
                            contentDescription = stringResource(R.string.teams_remove),
                            tint = NeonCrimson
                        )
                    }
                }
            }

            HorizontalDivider(color = NeonOutline.copy(alpha = 0.45f))

            // Player Count Stepper + Expand Toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { playersExpanded = !playersExpanded }
                        .padding(vertical = 4.dp, horizontal = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Person,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "Kişi Sayısı (${team.playerCount})",
                        style = MaterialTheme.typography.titleSmall,
                        color = PureIceText,
                        fontWeight = FontWeight.Bold
                    )
                    Icon(
                        imageVector = if (playersExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                        contentDescription = null,
                        tint = SecondaryIceText,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        color = MidnightSurface,
                        shape = CircleShape,
                        border = BorderStroke(
                            1.dp,
                            if (team.playerCount > 1) accent.copy(alpha = 0.7f) else NeonOutline
                        ),
                        modifier = Modifier.size(40.dp)
                    ) {
                        IconButton(
                            onClick = { onSetPlayerCount(team.playerCount - 1) },
                            enabled = team.playerCount > 1,
                            modifier = Modifier.testTag("team_dec_players_${team.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Remove,
                                contentDescription = "Oyuncu azalt",
                                tint = if (team.playerCount > 1) accent else SecondaryIceText.copy(alpha = 0.35f),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    Text(
                        text = "${team.playerCount}",
                        fontFamily = MonoFontFamily,
                        style = MaterialTheme.typography.titleMedium,
                        color = accent,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .testTag("team_player_count_${team.id}")
                    )

                    Surface(
                        color = MidnightSurface,
                        shape = CircleShape,
                        border = BorderStroke(
                            1.dp,
                            if (team.playerCount < 8) accent.copy(alpha = 0.7f) else NeonOutline
                        ),
                        modifier = Modifier.size(40.dp)
                    ) {
                        IconButton(
                            onClick = { onSetPlayerCount(team.playerCount + 1) },
                            enabled = team.playerCount < 8,
                            modifier = Modifier.testTag("team_inc_players_${team.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Add,
                                contentDescription = "Oyuncu artır",
                                tint = if (team.playerCount < 8) accent else SecondaryIceText.copy(alpha = 0.35f),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            // Editable Player Name Fields
            AnimatedVisibility(visible = playersExpanded) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    team.players.forEachIndexed { pIdx, playerName ->
                        OutlinedTextField(
                            value = playerName,
                            onValueChange = { onUpdatePlayerName(pIdx, it) },
                            label = { Text("${pIdx + 1}. Oyuncu Adı") },
                            singleLine = true,
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Filled.Person,
                                    contentDescription = null,
                                    tint = accent.copy(alpha = 0.8f),
                                    modifier = Modifier.size(18.dp)
                                )
                            },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = accent,
                                unfocusedBorderColor = NeonOutline.copy(alpha = 0.75f),
                                focusedLabelColor = accent,
                                unfocusedLabelColor = SecondaryIceText,
                                focusedTextColor = PureIceText,
                                unfocusedTextColor = PureIceText,
                                cursorColor = accent
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("team_${team.id}_player_${pIdx}_input")
                        )
                    }
                }
            }
        }
    }
}
