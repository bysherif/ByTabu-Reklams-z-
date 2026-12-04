package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.CardActionType
import com.example.model.EndConditionType
import com.example.model.GameSettings
import com.example.model.MatchState
import com.example.model.Team
import com.example.model.TurnPhase
import com.example.ui.components.NeonBackdrop
import com.example.ui.components.NeonPillBadge
import com.example.ui.components.TabuCardView
import com.example.ui.components.teamColor
import com.example.ui.theme.DarkInkText
import com.example.ui.theme.ElevatedCardSurface
import com.example.ui.theme.HighCardSurface
import com.example.ui.theme.MidnightSurface
import com.example.ui.theme.MonoFontFamily
import com.example.ui.theme.NeonAmber
import com.example.ui.theme.NeonAmberDeep
import com.example.ui.theme.NeonCrimson
import com.example.ui.theme.NeonCrimsonDeep
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.NeonEmeraldDeep
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.NeonOutline
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.PureIceText
import com.example.ui.theme.SecondaryIceText
import com.example.viewmodel.CompletedTurnSummary

@Composable
fun GameScreen(
    match: MatchState,
    settings: GameSettings,
    lastCompletedTurn: CompletedTurnSummary?,
    onStartTurn: () -> Unit,
    onCardAction: (CardActionType) -> Unit,
    onPause: () -> Unit,
    onResume: () -> Unit,
    onEndTurnEarly: () -> Unit,
    onFinishMatch: () -> Unit,
    onExitToMenu: () -> Unit
) {
    val activeTeam = match.activeTeam
    val accent = teamColor(activeTeam?.colorIndex ?: 0)
    var showExitDialog by remember { mutableStateOf(false) }
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(match.turnPhase, showExitDialog) {
        if (!showExitDialog) {
            runCatching { focusRequester.requestFocus() }
        }
    }

    BackHandler {
        when (match.turnPhase) {
            TurnPhase.PLAYING -> onPause()
            else -> showExitDialog = true
        }
    }

    NeonBackdrop(accentColor = accent, secondaryAccent = NeonMagenta) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .focusRequester(focusRequester)
                .focusable()
                .onPreviewKeyEvent { keyEvent ->
                    if (keyEvent.type != KeyEventType.KeyUp || showExitDialog) return@onPreviewKeyEvent false
                    when (match.turnPhase) {
                        TurnPhase.READY, TurnPhase.TURN_SUMMARY -> {
                            if (keyEvent.key == Key.Spacebar || keyEvent.key == Key.Enter) {
                                onStartTurn()
                                true
                            } else {
                                false
                            }
                        }

                        TurnPhase.PLAYING -> when (keyEvent.key) {
                            Key.DirectionRight, Key.D -> {
                                onCardAction(CardActionType.CORRECT)
                                true
                            }
                            Key.DirectionLeft, Key.T -> {
                                onCardAction(CardActionType.TABOO)
                                true
                            }
                            Key.DirectionDown, Key.P -> {
                                onCardAction(CardActionType.PASS)
                                true
                            }
                            Key.Spacebar -> {
                                onPause()
                                true
                            }
                            else -> false
                        }

                        TurnPhase.PAUSED -> {
                            if (keyEvent.key == Key.Spacebar) {
                                onResume()
                                true
                            } else {
                                false
                            }
                        }
                    }
                }
        ) {
            when (match.turnPhase) {
                TurnPhase.READY, TurnPhase.TURN_SUMMARY -> {
                    ReadyTurnContent(
                        match = match,
                        settings = settings,
                        lastCompletedTurn = lastCompletedTurn,
                        accent = accent,
                        onStartTurn = onStartTurn,
                        onFinishMatch = onFinishMatch,
                        onRequestExit = { showExitDialog = true }
                    )
                }

                TurnPhase.PLAYING -> {
                    ActivePlayContent(
                        match = match,
                        settings = settings,
                        accent = accent,
                        onCardAction = onCardAction,
                        onPause = onPause
                    )
                }

                TurnPhase.PAUSED -> {
                    PausedOverlayContent(
                        match = match,
                        accent = accent,
                        onResume = onResume,
                        onEndTurnEarly = onEndTurnEarly,
                        onFinishMatch = onFinishMatch,
                        onRequestExit = { showExitDialog = true }
                    )
                }
            }
        }
    }

    if (showExitDialog) {
        AlertDialog(
            onDismissRequest = { showExitDialog = false },
            containerColor = ElevatedCardSurface,
            titleContentColor = PureIceText,
            textContentColor = SecondaryIceText,
            title = {
                Text(
                    text = "Oyundan Çıkılsın mı?",
                    style = MaterialTheme.typography.headlineSmall
                )
            },
            text = {
                Text(
                    text = "Ana menüye dönerseniz mevcut maç skorları sıfırlanır.",
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showExitDialog = false
                        onExitToMenu()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NeonCrimson,
                        contentColor = PureIceText
                    ),
                    modifier = Modifier.testTag("confirm_exit_game_button")
                ) {
                    Text("Ana Menüye Dön")
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitDialog = false }) {
                    Text(stringResource(R.string.action_cancel), color = NeonCyan)
                }
            }
        )
    }
}

private fun computePreTurnMoraleMessage(
    match: MatchState,
    activeTeam: Team,
    isFirstTurnOfMatch: Boolean
): Pair<String, Color> {
    val seed = (match.currentRound * 7 + match.activeTeamIndex * 3 + activeTeam.score).let {
        if (it < 0) -it else it
    }
    if (isFirstTurnOfMatch) {
        val openers = listOf(
            "İlk tur başlıyor! Hadi yapabilirsiniz, sahne sizin!",
            "Harika bir başlangıç yapın, tempoyu siz belirleyin!",
            "Hazırsanız başlıyoruz! İlk puanlar sizden gelsin!"
        )
        return openers[seed % openers.size] to NeonCyan
    }

    val bestOpponentScore = match.teams
        .filter { it.id != activeTeam.id }
        .maxOfOrNull { it.score } ?: activeTeam.score
    val diff = activeTeam.score - bestOpponentScore

    return when {
        diff >= 5 -> {
            val bigLeadMessages = listOf(
                "Zaten fark ortada! Öndesiniz, biraz rahat olabilirsiniz!",
                "Öndesiniz, keyfinize bakın ama rehavete kapılmayın!",
                "Fark açıldı! Şampiyonluk havası esiyor, devam!"
            )
            bigLeadMessages[seed % bigLeadMessages.size] to NeonEmerald
        }
        diff in 1..4 -> {
            val smallLeadMessages = listOf(
                "Öndesiniz! Hadi yapabilirsiniz, liderliği koruyun!",
                "Zirvedesiniz! Bu turda farkı biraz daha açın!",
                "Harika gidiyorsunuz, üstünlüğü bırakmayın!"
            )
            smallLeadMessages[seed % smallLeadMessages.size] to NeonCyan
        }
        diff == 0 -> {
            val tieMessages = listOf(
                "Skorlar başa baş! Hadi yapabilirsiniz, şimdi öne geçin!",
                "Kıran kırana eşitlik! Bu tur dengeyi bozma zamanı!"
            )
            tieMessages[seed % tieMessages.size] to NeonAmber
        }
        diff in -4..-1 -> {
            val deficit = -diff
            val closeBehindMessages = listOf(
                "Sadece $deficit puan geridesiniz! Hadi yapabilirsiniz, öne geçin!",
                "Fark çok az! Güçlü bir turla liderlik sizin olur!",
                "Pes etmek yok, hadi yapabilirsiniz! Geri dönüş zamanı!"
            )
            closeBehindMessages[seed % closeBehindMessages.size] to NeonAmber
        }
        else -> {
            val farBehindMessages = listOf(
                "Büyük geri dönüşler buradan başlar! Hadi yapabilirsiniz!",
                "Hadi yapabilirsiniz! Efsane bir seriyle her şey değişir!",
                "Farkı kapatmak sizin elinizde, tam gaz sahneye çıkın!"
            )
            farBehindMessages[seed % farBehindMessages.size] to NeonMagenta
        }
    }
}

/**
 * Inter-team transition screen with previous narrator's exact word breakdown
 * (Correct / Taboo / Pass) and dynamic morale message for the upcoming team.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ReadyTurnContent(
    match: MatchState,
    settings: GameSettings,
    lastCompletedTurn: CompletedTurnSummary?,
    accent: Color,
    onStartTurn: () -> Unit,
    onFinishMatch: () -> Unit,
    onRequestExit: () -> Unit
) {
    val activeTeam = match.activeTeam ?: return
    val isFirstTurnOfMatch = lastCompletedTurn == null && match.currentRound == 1 && match.teams.all { it.score == 0 }
    val (moraleText, moraleColor) = remember(match.currentRound, match.activeTeamIndex, match.teams, lastCompletedTurn) {
        computePreTurnMoraleMessage(match, activeTeam, isFirstTurnOfMatch)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Minimal Top Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 560.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = ElevatedCardSurface.copy(alpha = 0.9f),
                shape = CircleShape,
                border = BorderStroke(1.dp, NeonOutline),
                modifier = Modifier.size(48.dp)
            ) {
                IconButton(
                    onClick = onRequestExit,
                    modifier = Modifier.testTag("game_ready_exit_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Oyundan çık",
                        tint = PureIceText
                    )
                }
            }

            val roundBadgeText = when {
                match.isOvertime -> "UZATMA"
                settings.endConditionType == EndConditionType.ROUNDS ->
                    "TUR ${match.currentRound} / ${settings.totalRoundsPerTeam}"
                else -> "TUR ${match.currentRound} • ${settings.targetScore} PUAN"
            }
            NeonPillBadge(text = roundBadgeText, color = accent, icon = Icons.Filled.EmojiEvents)

            Surface(
                color = ElevatedCardSurface.copy(alpha = 0.9f),
                shape = CircleShape,
                border = BorderStroke(1.dp, NeonOutline),
                modifier = Modifier.size(48.dp)
            ) {
                IconButton(
                    onClick = onFinishMatch,
                    modifier = Modifier.testTag("game_ready_finish_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Flag,
                        contentDescription = stringResource(R.string.game_finish_match),
                        tint = NeonAmber
                    )
                }
            }
        }

        // Scrollable Center Block (Turn-End Word Breakdown + Upcoming Team Spotlight)
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .widthIn(max = 540.dp)
                .verticalScroll(rememberScrollState())
                .padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp, Alignment.CenterVertically)
        ) {
            // Detailed Turn-End Word Breakdown for the Finished Narrator
            if (lastCompletedTurn != null) {
                CompletedTurnWordBreakdownCard(summary = lastCompletedTurn)
            }

            // Upcoming Team & Narrator Spotlight Card + Dynamic Morale Banner
            Surface(
                color = MidnightSurface.copy(alpha = 0.96f),
                shape = RoundedCornerShape(28.dp),
                border = BorderStroke(2.dp, accent),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(accent.copy(alpha = 0.24f), Color.Transparent)
                            )
                        )
                        .padding(horizontal = 22.dp, vertical = 22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Dynamic Morale / Banter Pill
                    Surface(
                        color = moraleColor.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.2.dp, moraleColor.copy(alpha = 0.75f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("ready_morale_banner")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AutoAwesome,
                                contentDescription = null,
                                tint = moraleColor,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = moraleText,
                                style = MaterialTheme.typography.labelLarge,
                                color = PureIceText,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = stringResource(R.string.game_ready_title),
                        style = MaterialTheme.typography.labelLarge,
                        color = accent,
                        letterSpacing = 2.2.sp
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = activeTeam.name,
                        style = MaterialTheme.typography.displayMedium.copy(fontSize = 32.sp),
                        color = PureIceText,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.testTag("ready_active_team_name")
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Highly Prominent Narrator Callout Pill
                    Surface(
                        color = accent.copy(alpha = 0.24f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.5.dp, accent)
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(horizontal = 16.dp, vertical = 10.dp)
                                .testTag("ready_narrator_badge"),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.RecordVoiceOver,
                                contentDescription = null,
                                tint = accent,
                                modifier = Modifier.size(22.dp)
                            )
                            Text(
                                text = "ANLATICI: ${activeTeam.currentNarratorName.uppercase()} • ${settings.roundDurationSeconds} SN",
                                style = MaterialTheme.typography.titleSmall,
                                color = PureIceText,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.6.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // Vibrant Primary Start Turn Button
                    val btnShape = RoundedCornerShape(20.dp)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                            .clip(btnShape)
                            .background(
                                Brush.horizontalGradient(
                                    listOf(accent, accent.copy(alpha = 0.84f))
                                )
                            )
                            .clickable(onClick = onStartTurn)
                            .minimumInteractiveComponentSize()
                            .testTag("start_turn_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.PlayArrow,
                                contentDescription = null,
                                tint = DarkInkText,
                                modifier = Modifier.size(28.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.game_start_turn).uppercase(),
                                style = MaterialTheme.typography.titleLarge,
                                color = DarkInkText,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 1.2.sp
                            )
                        }
                    }
                }
            }
        }

        // Clean Compact Bottom Score Strip
        CompactScoreStrip(
            teams = match.teams,
            activeTeamId = activeTeam.id,
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 560.dp)
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CompletedTurnWordBreakdownCard(
    summary: CompletedTurnSummary
) {
    val prevColor = teamColor(summary.teamColorIndex)
    val sign = if (summary.pointsDelta >= 0) "+" else ""
    val correctWords = remember(summary.cardLogs) {
        summary.cardLogs.filter { it.action == CardActionType.CORRECT }.map { it.word }
    }
    val tabooWords = remember(summary.cardLogs) {
        summary.cardLogs.filter { it.action == CardActionType.TABOO }.map { it.word }
    }
    val passWords = remember(summary.cardLogs) {
        summary.cardLogs.filter { it.action == CardActionType.PASS }.map { it.word }
    }

    Surface(
        color = ElevatedCardSurface.copy(alpha = 0.95f),
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.5.dp, prevColor.copy(alpha = 0.7f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("previous_turn_summary_card")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "TUR ÖZETİ • ${summary.narratorName.uppercase()}",
                        style = MaterialTheme.typography.titleSmall,
                        color = prevColor,
                        fontWeight = FontWeight.ExtraBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "${summary.teamName} • ${summary.correctCount} Doğru  •  ${summary.tabooCount} Tabu  •  ${summary.passCount} Pas",
                        style = MaterialTheme.typography.labelSmall,
                        color = SecondaryIceText
                    )
                }
                Surface(
                    color = prevColor.copy(alpha = 0.22f),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, prevColor)
                ) {
                    Text(
                        text = "$sign${summary.pointsDelta} PUAN",
                        fontFamily = MonoFontFamily,
                        style = MaterialTheme.typography.labelLarge,
                        color = prevColor,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            if (summary.cardLogs.isEmpty()) {
                Text(
                    text = "Bu turda işaretlenen kelime olmadı.",
                    style = MaterialTheme.typography.bodySmall,
                    color = SecondaryIceText
                )
            } else {
                HorizontalDivider(color = NeonOutline.copy(alpha = 0.45f))

                if (correctWords.isNotEmpty()) {
                    WordOutcomeGroup(
                        title = "DOĞRU BİLDİKLERİ (${correctWords.size})",
                        words = correctWords,
                        color = NeonEmerald,
                        prefix = "✓"
                    )
                }

                if (tabooWords.isNotEmpty()) {
                    WordOutcomeGroup(
                        title = "TABU YAPTIKLARI (${tabooWords.size})",
                        words = tabooWords,
                        color = NeonCrimson,
                        prefix = "✕"
                    )
                }

                if (passWords.isNotEmpty()) {
                    WordOutcomeGroup(
                        title = "PAS GEÇTİKLERİ (${passWords.size})",
                        words = passWords,
                        color = NeonAmber,
                        prefix = "⏭"
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WordOutcomeGroup(
    title: String,
    words: List<String>,
    color: Color,
    prefix: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 0.8.sp
        )
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            words.forEach { word ->
                Surface(
                    color = color.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, color.copy(alpha = 0.6f))
                ) {
                    Text(
                        text = "$prefix $word",
                        style = MaterialTheme.typography.labelMedium,
                        color = PureIceText,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ActivePlayContent(
    match: MatchState,
    settings: GameSettings,
    accent: Color,
    onCardAction: (CardActionType) -> Unit,
    onPause: () -> Unit
) {
    val activeTeam = match.activeTeam ?: return
    val haptics = LocalHapticFeedback.current

    val passRemaining = if (settings.passLimitPerTurn > 0) {
        (settings.passLimitPerTurn - match.turnPass).coerceAtLeast(0)
    } else {
        null
    }
    val canPass = passRemaining == null || passRemaining > 0

    val triggerAction: (CardActionType) -> Unit = { action ->
        if (settings.vibrationEnabled) {
            haptics.performHapticFeedback(
                if (action == CardActionType.TABOO) HapticFeedbackType.LongPress
                else HapticFeedbackType.TextHandleMove
            )
        }
        onCardAction(action)
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        val isWide = maxWidth >= 760.dp
        val isCompactHeight = maxHeight < 700.dp

        if (isWide) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier
                        .weight(1.25f)
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    PlayHudHeader(
                        activeTeam = activeTeam,
                        match = match,
                        settings = settings,
                        accent = accent,
                        onPause = onPause
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        AnimatedTabuCardSlot(
                            match = match,
                            accent = accent,
                            onSwipeAction = triggerAction,
                            modifier = Modifier.widthIn(max = 520.dp)
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(0.95f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    GameControlsBlock(
                        settings = settings,
                        passRemaining = passRemaining,
                        canPass = canPass,
                        onAction = triggerAction
                    )
                    CompactScoreStrip(
                        teams = match.teams,
                        activeTeamId = activeTeam.id
                    )
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 560.dp)
                    .align(Alignment.Center),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                PlayHudHeader(
                    activeTeam = activeTeam,
                    match = match,
                    settings = settings,
                    accent = accent,
                    onPause = onPause
                )

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    AnimatedTabuCardSlot(
                        match = match,
                        accent = accent,
                        onSwipeAction = triggerAction,
                        compact = isCompactHeight
                    )
                }

                GameControlsBlock(
                    settings = settings,
                    passRemaining = passRemaining,
                    canPass = canPass,
                    onAction = triggerAction
                )
            }
        }
    }
}

@Composable
private fun PlayHudHeader(
    activeTeam: Team,
    match: MatchState,
    settings: GameSettings,
    accent: Color,
    onPause: () -> Unit
) {
    val totalSeconds = settings.roundDurationSeconds.coerceAtLeast(1)
    val progress by animateFloatAsState(
        targetValue = (match.remainingSeconds.toFloat() / totalSeconds.toFloat()).coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = 220),
        label = "timer_progress"
    )
    val timerColor = when {
        match.remainingSeconds <= 10 -> NeonCrimson
        match.remainingSeconds <= 20 -> NeonAmber
        else -> NeonCyan
    }

    val urgentScale = if (match.remainingSeconds <= 10) {
        val pulseTransition = rememberInfiniteTransition(label = "urgent_pulse")
        pulseTransition.animateFloat(
            initialValue = 1f,
            targetValue = 1.09f,
            animationSpec = infiniteRepeatable(
                animation = tween(380, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "timer_scale"
        ).value
    } else {
        1f
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        // Row 1: Team + Score + Timer + Pause (NO undo/back button during gameplay)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                color = ElevatedCardSurface.copy(alpha = 0.96f),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.5.dp, accent.copy(alpha = 0.85f)),
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = activeTeam.name,
                            style = MaterialTheme.typography.titleMedium,
                            color = PureIceText,
                            fontWeight = FontWeight.ExtraBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "Tur ${match.currentRound} • ${match.turnCorrect}✓  ${match.turnTaboo}✕  ${match.turnPass}⏭",
                            style = MaterialTheme.typography.labelSmall,
                            color = SecondaryIceText
                        )
                    }
                    Surface(
                        color = accent,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "${activeTeam.score}",
                            fontFamily = MonoFontFamily,
                            style = MaterialTheme.typography.titleLarge,
                            color = DarkInkText,
                            fontWeight = FontWeight.ExtraBold,
                            modifier = Modifier
                                .padding(horizontal = 10.dp, vertical = 3.dp)
                                .testTag("active_team_score_text")
                        )
                    }
                }
            }

            // Vivid Countdown Timer Pill
            Surface(
                color = timerColor.copy(alpha = 0.24f),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.8.dp, timerColor),
                modifier = Modifier.graphicsLayer {
                    scaleX = urgentScale
                    scaleY = urgentScale
                }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Timer,
                        contentDescription = null,
                        tint = timerColor,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "%02d".format(match.remainingSeconds),
                        fontFamily = MonoFontFamily,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = timerColor,
                        modifier = Modifier.testTag("countdown_timer_text")
                    )
                }
            }

            // Pause Button
            Surface(
                color = ElevatedCardSurface,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.2.dp, NeonOutline),
                modifier = Modifier.size(48.dp)
            ) {
                IconButton(
                    onClick = onPause,
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("pause_game_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Pause,
                        contentDescription = stringResource(R.string.game_btn_pause),
                        tint = PureIceText
                    )
                }
            }
        }

        // Row 2: Dedicated High-Contrast Active Narrator Banner
        Surface(
            color = accent.copy(alpha = 0.22f),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.5.dp, accent),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("active_narrator_banner")
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.RecordVoiceOver,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "ANLATICI: ",
                    style = MaterialTheme.typography.labelLarge,
                    color = accent,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.sp
                )
                Text(
                    text = activeTeam.currentNarratorName.uppercase(),
                    style = MaterialTheme.typography.titleMedium,
                    color = PureIceText,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(7.dp)
                .clip(RoundedCornerShape(50)),
            color = timerColor,
            trackColor = ElevatedCardSurface,
            strokeCap = StrokeCap.Round
        )

        // Live Streak Indicator (appears cleanly on 3+ consecutive correct answers)
        AnimatedVisibility(visible = match.currentStreak >= 3) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Surface(
                    color = NeonAmber.copy(alpha = 0.24f),
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.2.dp, NeonAmber)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.LocalFireDepartment,
                            contentDescription = null,
                            tint = NeonAmber,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "${match.currentStreak}x SERİ! HARİKA GİDİYORSUNUZ!",
                            style = MaterialTheme.typography.labelSmall,
                            color = NeonAmber,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AnimatedTabuCardSlot(
    match: MatchState,
    accent: Color,
    onSwipeAction: (CardActionType) -> Unit,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    val currentCard = match.currentCard ?: return
    var dragOffsetX by remember(currentCard.id) { mutableFloatStateOf(0f) }
    val swipeThreshold = 115f
    val dynamicAccent = when {
        dragOffsetX > 40f -> NeonEmerald
        dragOffsetX < -40f -> NeonCrimson
        match.currentStreak >= 3 -> NeonAmber
        else -> accent
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .pointerInput(currentCard.id) {
                detectHorizontalDragGestures(
                    onHorizontalDrag = { _, dragAmount ->
                        dragOffsetX = (dragOffsetX + dragAmount).coerceIn(-220f, 220f)
                    },
                    onDragEnd = {
                        when {
                            dragOffsetX >= swipeThreshold -> onSwipeAction(CardActionType.CORRECT)
                            dragOffsetX <= -swipeThreshold -> onSwipeAction(CardActionType.TABOO)
                        }
                        dragOffsetX = 0f
                    },
                    onDragCancel = {
                        dragOffsetX = 0f
                    }
                )
            },
        contentAlignment = Alignment.Center
    ) {
        // Subtle Physical Deck Depth Card behind the active card
        Surface(
            color = HighCardSurface.copy(alpha = 0.45f),
            shape = RoundedCornerShape(28.dp),
            border = BorderStroke(1.dp, accent.copy(alpha = 0.25f)),
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .height(if (compact) 300.dp else 380.dp)
                .offset(y = 10.dp)
        ) {}

        AnimatedContent(
            targetState = currentCard,
            transitionSpec = {
                (slideInHorizontally(
                    animationSpec = tween(85),
                    initialOffsetX = { it / 4 }
                ) + fadeIn(tween(75))) togetherWith
                    (slideOutHorizontally(
                        animationSpec = tween(70),
                        targetOffsetX = { -it / 4 }
                    ) + fadeOut(tween(65)))
            },
            label = "tabu_card_transition"
        ) { card ->
            TabuCardView(
                card = card,
                accentColor = dynamicAccent,
                compact = compact,
                modifier = Modifier.graphicsLayer {
                    translationX = dragOffsetX * 0.45f
                    rotationZ = (dragOffsetX / 24f).coerceIn(-8f, 8f)
                }
            )
        }

        // Swipe Hint or Action Feedback Badge
        val swipeHint = when {
            dragOffsetX > 45f -> "+1 DOĞRU" to NeonEmerald
            dragOffsetX < -45f -> "TABU" to NeonCrimson
            else -> null
        }
        val feedback = match.lastFeedback
        val badgeData = swipeHint ?: feedback?.let { fb ->
            val fbColor = when (fb.action) {
                CardActionType.CORRECT -> NeonEmerald
                CardActionType.TABOO -> NeonCrimson
                CardActionType.PASS -> NeonAmber
            }
            fb.label to fbColor
        }

        if (badgeData != null) {
            val (labelText, badgeColor) = badgeData
            Surface(
                color = ObsidianBg.copy(alpha = 0.92f),
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.5.dp, badgeColor),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
                    .testTag("action_feedback_badge")
            ) {
                Text(
                    text = labelText,
                    fontFamily = MonoFontFamily,
                    style = MaterialTheme.typography.labelMedium,
                    color = badgeColor,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }
    }
}

/**
 * Clean 3-button saturated neon control bar: TABU, PAS, DOĞRU (no Next Word button).
 */
@Composable
private fun GameControlsBlock(
    settings: GameSettings,
    passRemaining: Int?,
    canPass: Boolean,
    onAction: (CardActionType) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp, bottom = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        VividActionButton(
            title = stringResource(R.string.game_btn_taboo),
            badge = "${settings.tabooPenalty}",
            icon = Icons.Filled.Block,
            gradientColors = listOf(NeonCrimson, NeonCrimsonDeep),
            contentColor = PureIceText,
            enabled = true,
            testTag = "game_taboo_button",
            onClick = { onAction(CardActionType.TABOO) },
            modifier = Modifier.weight(1f)
        )

        val passBadge = buildString {
            append(if (settings.passPenalty == 0) "0" else "${settings.passPenalty}")
            if (passRemaining != null) {
                append(" • $passRemaining")
            }
        }
        VividActionButton(
            title = stringResource(R.string.game_btn_pass),
            badge = passBadge,
            icon = Icons.Filled.FastForward,
            gradientColors = listOf(NeonAmber, NeonAmberDeep),
            contentColor = DarkInkText,
            enabled = canPass,
            testTag = "game_pass_button",
            onClick = { onAction(CardActionType.PASS) },
            modifier = Modifier.weight(1f)
        )

        VividActionButton(
            title = stringResource(R.string.game_btn_correct),
            badge = "+1",
            icon = Icons.Filled.Check,
            gradientColors = listOf(NeonEmerald, NeonEmeraldDeep),
            contentColor = DarkInkText,
            enabled = true,
            testTag = "game_correct_button",
            onClick = { onAction(CardActionType.CORRECT) },
            modifier = Modifier.weight(1.18f)
        )
    }
}

@Composable
private fun VividActionButton(
    title: String,
    badge: String,
    icon: ImageVector,
    gradientColors: List<Color>,
    contentColor: Color,
    enabled: Boolean,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(22.dp)
    val bgBrush = if (enabled) {
        Brush.verticalGradient(gradientColors)
    } else {
        Brush.verticalGradient(listOf(ElevatedCardSurface, MidnightSurface))
    }
    val fgColor = if (enabled) contentColor else SecondaryIceText.copy(alpha = 0.4f)

    Box(
        modifier = modifier
            .height(84.dp)
            .clip(shape)
            .background(bgBrush)
            .border(
                width = 1.5.dp,
                color = if (enabled) PureIceText.copy(alpha = 0.35f) else NeonOutline.copy(alpha = 0.4f),
                shape = shape
            )
            .clickable(enabled = enabled, onClick = onClick)
            .minimumInteractiveComponentSize()
            .testTag(testTag),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = fgColor,
                modifier = Modifier.size(26.dp)
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = fgColor,
                fontWeight = FontWeight.ExtraBold,
                maxLines = 1
            )
            Text(
                text = badge,
                fontFamily = MonoFontFamily,
                style = MaterialTheme.typography.labelSmall,
                color = fgColor.copy(alpha = 0.88f),
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}

@Composable
private fun PausedOverlayContent(
    match: MatchState,
    accent: Color,
    onResume: () -> Unit,
    onEndTurnEarly: () -> Unit,
    onFinishMatch: () -> Unit,
    onRequestExit: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            color = MidnightSurface,
            shape = RoundedCornerShape(28.dp),
            border = BorderStroke(2.dp, accent),
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 440.dp)
                .testTag("paused_overlay_card")
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(accent.copy(alpha = 0.22f))
                        .border(1.8.dp, accent, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.VisibilityOff,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(30.dp)
                    )
                }

                Text(
                    text = stringResource(R.string.game_paused_title),
                    style = MaterialTheme.typography.headlineMedium,
                    color = PureIceText,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "${stringResource(R.string.game_paused_subtitle)} • ${match.remainingSeconds} sn",
                    style = MaterialTheme.typography.bodyMedium,
                    color = SecondaryIceText,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(6.dp))

                Button(
                    onClick = onResume,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NeonCyan,
                        contentColor = DarkInkText
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("resume_game_button")
                ) {
                    Icon(Icons.Filled.PlayArrow, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.game_btn_resume),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                OutlinedButton(
                    onClick = onEndTurnEarly,
                    border = BorderStroke(1.2.dp, NeonAmber),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("end_turn_early_button")
                ) {
                    Icon(Icons.Filled.SkipNext, contentDescription = null, tint = NeonAmber)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(stringResource(R.string.game_end_turn), color = NeonAmber)
                }

                OutlinedButton(
                    onClick = onFinishMatch,
                    border = BorderStroke(1.2.dp, NeonMagenta),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("paused_finish_match_button")
                ) {
                    Icon(Icons.Filled.Flag, contentDescription = null, tint = NeonMagenta)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(stringResource(R.string.game_finish_match), color = NeonMagenta)
                }

                TextButton(
                    onClick = onRequestExit,
                    modifier = Modifier.testTag("paused_return_menu_button")
                ) {
                    Icon(Icons.Filled.Home, contentDescription = null, tint = SecondaryIceText)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(stringResource(R.string.game_return_menu), color = SecondaryIceText)
                }
            }
        }
    }
}

@Composable
private fun CompactScoreStrip(
    teams: List<Team>,
    activeTeamId: Int,
    modifier: Modifier = Modifier
) {
    Surface(
        color = ElevatedCardSurface.copy(alpha = 0.92f),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, NeonOutline),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            teams.forEach { team ->
                val color = teamColor(team.colorIndex)
                val isCurrent = team.id == activeTeamId
                Surface(
                    color = if (isCurrent) color.copy(alpha = 0.24f) else MidnightSurface.copy(alpha = 0.7f),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(
                        width = if (isCurrent) 1.5.dp else 1.dp,
                        color = if (isCurrent) color else NeonOutline.copy(alpha = 0.5f)
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 7.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = team.name,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isCurrent) PureIceText else SecondaryIceText,
                            fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Medium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${team.score}",
                            fontFamily = MonoFontFamily,
                            style = MaterialTheme.typography.titleMedium,
                            color = color,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }
    }
}
