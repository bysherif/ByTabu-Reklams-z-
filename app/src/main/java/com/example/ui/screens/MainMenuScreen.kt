package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.OfflineBolt
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.ByTabuUiState
import com.example.model.EndConditionType
import com.example.model.TabuCategory
import com.example.ui.components.NeonBackdrop
import com.example.ui.components.NeonMenuCard
import com.example.ui.components.NeonPillBadge
import com.example.ui.theme.DarkInkText
import com.example.ui.theme.ElevatedCardSurface
import com.example.ui.theme.MidnightSurface
import com.example.ui.theme.MonoFontFamily
import com.example.ui.theme.NeonAmber
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.NeonOutline
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.PureIceText
import com.example.ui.theme.SecondaryIceText

@Composable
fun MainMenuScreen(
    uiState: ByTabuUiState,
    onStartGame: () -> Unit,
    onOpenTeams: () -> Unit,
    onOpenCategories: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenHowToPlay: () -> Unit,
    onOpenAbout: () -> Unit
) {
    NeonBackdrop {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            val isWide = maxWidth >= 760.dp

            if (isWide) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 32.dp, vertical = 24.dp),
                    horizontalArrangement = Arrangement.spacedBy(28.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        MenuHeroHeader(uiState = uiState, heroHeight = 260.dp)
                        StartGameCtaButton(onClick = onStartGame)
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        MenuOptionList(
                            uiState = uiState,
                            onOpenTeams = onOpenTeams,
                            onOpenCategories = onOpenCategories,
                            onOpenSettings = onOpenSettings,
                            onOpenHowToPlay = onOpenHowToPlay,
                            onOpenAbout = onOpenAbout
                        )
                    }
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 580.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        MenuHeroHeader(uiState = uiState, heroHeight = 205.dp)

                        StartGameCtaButton(onClick = onStartGame)

                        Spacer(modifier = Modifier.height(2.dp))

                        MenuOptionList(
                            uiState = uiState,
                            onOpenTeams = onOpenTeams,
                            onOpenCategories = onOpenCategories,
                            onOpenSettings = onOpenSettings,
                            onOpenHowToPlay = onOpenHowToPlay,
                            onOpenAbout = onOpenAbout
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun MenuHeroHeader(
    uiState: ByTabuUiState,
    heroHeight: androidx.compose.ui.unit.Dp
) {
    Surface(
        color = MidnightSurface,
        shape = RoundedCornerShape(28.dp),
        border = BorderStroke(
            width = 1.5.dp,
            brush = Brush.linearGradient(
                listOf(NeonCyan.copy(alpha = 0.7f), NeonMagenta.copy(alpha = 0.65f))
            )
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(heroHeight)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_menu_hero_1795855129895),
                contentDescription = "ByTabu oyun masası görseli",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                ObsidianBg.copy(alpha = 0.16f),
                                ObsidianBg.copy(alpha = 0.42f),
                                ObsidianBg.copy(alpha = 0.88f)
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    NeonPillBadge(
                        text = stringResource(R.string.menu_offline_badge),
                        color = NeonEmerald,
                        icon = Icons.Filled.OfflineBolt
                    )
                    Surface(
                        color = ElevatedCardSurface.copy(alpha = 0.85f),
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, NeonOutline)
                    ) {
                        Text(
                            text = "${uiState.selectedPoolCount} KART",
                            fontFamily = MonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = NeonCyan,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                        )
                    }
                }

                Column {
                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontSize = 42.sp,
                            letterSpacing = 2.sp
                        ),
                        color = PureIceText,
                        modifier = Modifier.testTag("main_menu_title")
                    )
                    Text(
                        text = stringResource(R.string.menu_subtitle),
                        style = MaterialTheme.typography.labelMedium,
                        color = NeonCyan,
                        letterSpacing = 1.6.sp
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val endSummary = if (uiState.settings.endConditionType == EndConditionType.ROUNDS) {
                            "${uiState.settings.totalRoundsPerTeam} Tur"
                        } else {
                            "${uiState.settings.targetScore} Puan"
                        }
                        QuickStatChip("${uiState.configuredTeams.size} Takım", NeonMagenta)
                        QuickStatChip("${uiState.selectedCategories.size} Kategori", NeonAmber)
                        QuickStatChip("${uiState.settings.roundDurationSeconds} sn • $endSummary", NeonCyan)
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickStatChip(text: String, accent: Color) {
    Surface(
        color = MidnightSurface.copy(alpha = 0.85f),
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f))
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = PureIceText,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun StartGameCtaButton(onClick: () -> Unit) {
    val shape = RoundedCornerShape(22.dp)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(68.dp)
            .clip(shape)
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(NeonCyan, Color(0xFF00C2FF), NeonMagenta)
                )
            )
            .clickable(onClick = onClick)
            .minimumInteractiveComponentSize()
            .testTag("menu_start_game_button"),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Surface(
                color = DarkInkText.copy(alpha = 0.16f),
                shape = CircleShape,
                modifier = Modifier.size(38.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        contentDescription = null,
                        tint = DarkInkText,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = stringResource(R.string.menu_start_game).uppercase(),
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.4.sp
                ),
                color = DarkInkText
            )
        }
    }
}

@Composable
private fun MenuOptionList(
    uiState: ByTabuUiState,
    onOpenTeams: () -> Unit,
    onOpenCategories: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenHowToPlay: () -> Unit,
    onOpenAbout: () -> Unit
) {
    val totalPlayers = uiState.configuredTeams.sumOf { it.playerCount }
    val teamSummary = uiState.configuredTeams.joinToString(" • ") { it.name }
    NeonMenuCard(
        title = stringResource(R.string.menu_create_teams),
        subtitle = "${uiState.configuredTeams.size} Takım • $totalPlayers Oyuncu ($teamSummary)",
        icon = Icons.Filled.Groups,
        accentColor = NeonMagenta,
        testTag = "menu_teams_button",
        onClick = onOpenTeams
    )

    NeonMenuCard(
        title = stringResource(R.string.menu_select_categories),
        subtitle = "${uiState.selectedCategories.size} / ${TabuCategory.entries.size} Kategori • Çocuklar + Özel Paketler",
        icon = Icons.Filled.Category,
        accentColor = NeonCyan,
        testTag = "menu_categories_button",
        onClick = onOpenCategories
    )

    val passLabel = if (uiState.settings.passPenalty == 0) "Pas cezasız" else "Pas ${uiState.settings.passPenalty} puan"
    NeonMenuCard(
        title = stringResource(R.string.menu_settings),
        subtitle = "${uiState.settings.roundDurationSeconds} sn • $passLabel • Tabu ${uiState.settings.tabooPenalty}",
        icon = Icons.Filled.Tune,
        accentColor = NeonAmber,
        testTag = "menu_settings_button",
        onClick = onOpenSettings
    )

    NeonMenuCard(
        title = stringResource(R.string.menu_how_to_play),
        subtitle = "Kurallar, puanlama ve örnek kart rehberi",
        icon = Icons.Filled.HelpOutline,
        accentColor = NeonViolet,
        testTag = "menu_how_to_play_button",
        onClick = onOpenHowToPlay
    )

    NeonMenuCard(
        title = stringResource(R.string.menu_about),
        subtitle = "Geliştirici bilgisi ve uygulama hakkında",
        icon = Icons.Filled.Info,
        accentColor = NeonEmerald,
        testTag = "menu_about_button",
        onClick = onOpenAbout
    )
}
