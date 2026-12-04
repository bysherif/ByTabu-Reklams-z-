package com.example.ui.screens

import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Casino
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.MatchState
import com.example.model.SurpriseReward
import com.example.ui.components.NeonBackdrop
import com.example.ui.components.teamColor
import com.example.ui.theme.DarkInkText
import com.example.ui.theme.ElevatedCardSurface
import com.example.ui.theme.HighCardSurface
import com.example.ui.theme.MidnightSurface
import com.example.ui.theme.MonoFontFamily
import com.example.ui.theme.NeonAmber
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.NeonOutline
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.PureIceText
import com.example.ui.theme.SecondaryIceText
import kotlin.math.PI
import kotlin.math.sin
import kotlin.random.Random

private data class ConfettiParticle(
    val startX: Float,
    val startYOffset: Float,
    val speed: Float,
    val sizeDp: Float,
    val swayAmp: Float,
    val rotationSpeed: Float,
    val color: Color,
    val isCircle: Boolean
)

private data class MatchAwardBadge(
    val title: String,
    val holder: String,
    val icon: ImageVector,
    val color: Color
)

private val surpriseRewardsPool: List<SurpriseReward> = listOf(
    SurpriseReward(
        title = "Çay & Kahve Ismarlama Ödülü",
        description = "Kaybeden takım, kazanan takıma sıradaki molada çay veya kahve ısmarlar!",
        badge = "ALTIN ÖDÜL"
    ),
    SurpriseReward(
        title = "Şampiyonun Müzik Seçimi",
        description = "Kazanan takım sonraki 3 şarkıyı veya ortam müziğini tek başına seçme hakkı kazandı!",
        badge = "DJ HAKKI"
    ),
    SurpriseReward(
        title = "10 Saniye Alkış & Tezahürat",
        description = "Diğer tüm takımlar ayağa kalkıp şampiyon takımı 10 saniye boyunca coşkuyla alkışlar!",
        badge = "ONUR KUPASI"
    ),
    SurpriseReward(
        title = "Sıradaki Maçta +2 Bonus",
        description = "Kazanan takım bir sonraki ByTabu maçında istediği bir turda fazladan 1 ücretsiz pas hakkı kazanır!",
        badge = "STRATEJİ BONUSU"
    ),
    SurpriseReward(
        title = "Komik Taklit Görevi",
        description = "Son sırada kalan takımdan seçilen bir oyuncu, kazanan takımın istediği bir hayvanı 10 saniye taklit eder!",
        badge = "EĞLENCE SÜRPRİZİ"
    ),
    SurpriseReward(
        title = "Tatlı & Atıştırmalık Şampiyonu",
        description = "Masa başındaki en sevilen atıştırmalıktan ilk seçim hakkı şampiyon takımın!",
        badge = "ZİYAFET ÖDÜLÜ"
    ),
    SurpriseReward(
        title = "Kategori Seçim Kaptanı",
        description = "Bir sonraki oyunda hangi kategorilerin ve sürenin seçileceğine sadece şampiyon takım karar verir!",
        badge = "KAPTANLIK"
    ),
    SurpriseReward(
        title = "Şampiyonluk Hatıra Fotoğrafı",
        description = "Kazanan takım en havalı zafer pozunu verir, kaybeden takım fotoğrafçı olur!",
        badge = "HATIRA ÖDÜLÜ"
    ),
    SurpriseReward(
        title = "Tekerleme Meydan Okuması",
        description = "Kaybeden takım hep birlikte 'Şu köşe yaz köşesi, şu köşe kış köşesi' tekerlemesini hızlıca söyler!",
        badge = "PARTİ GÖREVİ"
    ),
    SurpriseReward(
        title = "Süper İltifat Turu",
        description = "Kaybeden takım üyeleri, şampiyon takımın her bir oyuncusuna yaratıcı bir iltifat eder!",
        badge = "CENTİLMENLİK"
    ),
    SurpriseReward(
        title = "İlk Anlatıcı Avantajı",
        description = "Sonraki oyunda hangi takımın ilk başlayacağını şampiyon takım belirler!",
        badge = "MAÇ AVANTAJI"
    ),
    SurpriseReward(
        title = "Efsane Şampiyon Unvanı",
        description = "Günün sonuna kadar kazanan takıma herkes 'ByTabu Ustaları' diye hitap eder!",
        badge = "EFSANE UNVAN"
    )
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GameOverScreen(
    match: MatchState,
    shareWebUrl: String,
    onRevealReward: () -> Unit,
    onPlayAgain: () -> Unit,
    onPlayOvertime: () -> Unit,
    onMainMenu: () -> Unit
) {
    BackHandler(onBack = onMainMenu)

    val context = LocalContext.current
    val sortedTeams = remember(match.teams) {
        match.teams.sortedByDescending { it.score }
    }
    val winners = match.winnerTeams
    val isTie = match.isTie
    val leadAccent = if (isTie) {
        NeonAmber
    } else {
        teamColor(winners.firstOrNull()?.colorIndex ?: 0)
    }

    var rewardRevealed by remember { mutableStateOf(false) }
    var rewardIndex by remember { mutableIntStateOf(Random.nextInt(surpriseRewardsPool.size)) }
    val currentReward = surpriseRewardsPool[rewardIndex]

    // Dynamic Match Award Badges
    val matchBadges = remember(match) {
        buildList {
            if (match.bestStreak >= 3) {
                add(
                    MatchAwardBadge(
                        title = "Alev Alan Seri (${match.bestStreak}x)",
                        holder = winners.firstOrNull()?.name ?: "Takım",
                        icon = Icons.Filled.LocalFireDepartment,
                        color = NeonAmber
                    )
                )
            }
            val topScorer = sortedTeams.firstOrNull()
            if (topScorer != null && topScorer.correctCount > 0) {
                add(
                    MatchAwardBadge(
                        title = "Altın Anlatıcı (${topScorer.correctCount} Doğru)",
                        holder = topScorer.name,
                        icon = Icons.Filled.MilitaryTech,
                        color = NeonCyan
                    )
                )
            }
            val cleanest = match.teams
                .filter { it.correctCount > 0 && it.tabooCount == 0 }
                .maxByOrNull { it.correctCount }
            if (cleanest != null) {
                add(
                    MatchAwardBadge(
                        title = "Keskin Nişancı (0 Tabu)",
                        holder = cleanest.name,
                        icon = Icons.Filled.Verified,
                        color = NeonEmerald
                    )
                )
            }
            if (isTie) {
                add(
                    MatchAwardBadge(
                        title = "Centilmenlik Kupası",
                        holder = winners.joinToString(" & ") { it.name },
                        icon = Icons.Filled.Handshake,
                        color = NeonMagenta
                    )
                )
            }
        }
    }

    NeonBackdrop(accentColor = leadAccent, secondaryAccent = NeonMagenta) {
        // Isolated lightweight confetti so the scrolling layout stays at locked 60 FPS
        LightweightVictoryConfetti()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 600.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Hero Celebration Card
                Surface(
                    color = MidnightSurface.copy(alpha = 0.95f),
                    shape = RoundedCornerShape(30.dp),
                    border = BorderStroke(
                        width = 2.dp,
                        brush = Brush.linearGradient(
                            listOf(leadAccent, NeonCyan, NeonMagenta)
                        )
                    ),
                    shadowElevation = 16.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("game_over_banner")
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    listOf(leadAccent.copy(alpha = 0.24f), Color.Transparent)
                                )
                            )
                            .padding(horizontal = 22.dp, vertical = 26.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        PulsingTrophyBadge(
                            isTie = isTie,
                            leadAccent = leadAccent
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        if (isTie) {
                            Text(
                                text = stringResource(R.string.gameover_tie_title),
                                style = MaterialTheme.typography.displayMedium,
                                color = NeonAmber,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.testTag("game_over_tie_title")
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = winners.joinToString(" & ") { it.name },
                                style = MaterialTheme.typography.headlineSmall,
                                color = PureIceText,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = stringResource(R.string.gameover_tie_subtitle),
                                style = MaterialTheme.typography.bodyMedium,
                                color = SecondaryIceText,
                                textAlign = TextAlign.Center
                            )
                        } else {
                            val champion = winners.firstOrNull()
                            Text(
                                text = stringResource(R.string.gameover_winner_badge),
                                style = MaterialTheme.typography.labelLarge,
                                color = leadAccent,
                                letterSpacing = 2.sp
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = champion?.name ?: "",
                                style = MaterialTheme.typography.displayMedium,
                                color = PureIceText,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.testTag("game_over_winner_name")
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Surface(
                                color = leadAccent.copy(alpha = 0.18f),
                                shape = RoundedCornerShape(50),
                                border = BorderStroke(1.2.dp, leadAccent)
                            ) {
                                Text(
                                    text = "${champion?.score ?: 0} PUAN İLE KAZANDI!",
                                    fontFamily = MonoFontFamily,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = leadAccent,
                                    fontWeight = FontWeight.ExtraBold,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 7.dp)
                                )
                            }
                        }
                    }
                }

                // Interactive Surprise Victory Reward Chest
                Surface(
                    color = MidnightSurface.copy(alpha = 0.96f),
                    shape = RoundedCornerShape(26.dp),
                    border = BorderStroke(
                        width = 1.8.dp,
                        brush = Brush.horizontalGradient(listOf(NeonAmber, NeonMagenta))
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("surprise_reward_card")
                ) {
                    AnimatedContent(
                        targetState = rewardRevealed to rewardIndex,
                        transitionSpec = {
                            (fadeIn(tween(180)) + scaleIn(initialScale = 0.94f)) togetherWith fadeOut(tween(120))
                        },
                        label = "surprise_reward_reveal"
                    ) { (isOpen, _) ->
                        if (!isOpen) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        Brush.verticalGradient(
                                            listOf(NeonAmber.copy(alpha = 0.18f), Color.Transparent)
                                        )
                                    )
                                    .padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(62.dp)
                                        .clip(CircleShape)
                                        .background(NeonAmber.copy(alpha = 0.22f))
                                        .border(1.5.dp, NeonAmber, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.CardGiftcard,
                                        contentDescription = null,
                                        tint = NeonAmber,
                                        modifier = Modifier.size(34.dp)
                                    )
                                }
                                Text(
                                    text = stringResource(R.string.gameover_surprise_title),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = PureIceText,
                                    fontWeight = FontWeight.ExtraBold,
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = "Kazanan takıma özel sürpriz ödülü ve parti görevini görmek için kutuyu açın!",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SecondaryIceText,
                                    textAlign = TextAlign.Center
                                )
                                Button(
                                    onClick = {
                                        rewardRevealed = true
                                        onRevealReward()
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = NeonAmber,
                                        contentColor = DarkInkText
                                    ),
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(52.dp)
                                        .testTag("open_surprise_reward_button")
                                ) {
                                    Icon(Icons.Filled.AutoAwesome, contentDescription = null)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "SÜRPRİZ ÖDÜLÜ AÇ!",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.ExtraBold,
                                        letterSpacing = 1.sp
                                    )
                                }
                            }
                        } else {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        Brush.verticalGradient(
                                            listOf(NeonMagenta.copy(alpha = 0.2f), NeonAmber.copy(alpha = 0.08f))
                                        )
                                    )
                                    .padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Surface(
                                    color = NeonAmber.copy(alpha = 0.22f),
                                    shape = RoundedCornerShape(50),
                                    border = BorderStroke(1.dp, NeonAmber)
                                ) {
                                    Text(
                                        text = currentReward.badge,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = NeonAmber,
                                        fontWeight = FontWeight.ExtraBold,
                                        letterSpacing = 1.2.sp,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                    )
                                }
                                Text(
                                    text = currentReward.title,
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = PureIceText,
                                    fontWeight = FontWeight.ExtraBold,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.testTag("surprise_reward_title")
                                )
                                Text(
                                    text = currentReward.description,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = SecondaryIceText,
                                    textAlign = TextAlign.Center
                                )
                                OutlinedButton(
                                    onClick = {
                                        var next = Random.nextInt(surpriseRewardsPool.size)
                                        if (next == rewardIndex && surpriseRewardsPool.size > 1) {
                                            next = (next + 1) % surpriseRewardsPool.size
                                        }
                                        rewardIndex = next
                                        onRevealReward()
                                    },
                                    border = BorderStroke(1.2.dp, NeonAmber),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.testTag("reroll_surprise_reward_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Casino,
                                        contentDescription = null,
                                        tint = NeonAmber,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "Yeni Sürpriz Çek",
                                        color = NeonAmber,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                // Dynamic Match Achievement Badges
                if (matchBadges.isNotEmpty()) {
                    FlowRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("gameover_award_badges_row"),
                        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        matchBadges.forEach { badge ->
                            Surface(
                                color = badge.color.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(50),
                                border = BorderStroke(1.dp, badge.color.copy(alpha = 0.7f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = badge.icon,
                                        contentDescription = null,
                                        tint = badge.color,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "${badge.title} • ${badge.holder}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = PureIceText,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                // Match Highlights Strip
                val totalCorrect = match.teams.sumOf { it.correctCount }
                val totalTaboo = match.teams.sumOf { it.tabooCount }
                val totalPass = match.teams.sumOf { it.passCount }
                val totalPlayed = totalCorrect + totalTaboo + totalPass
                val accuracyPct = if (totalPlayed > 0) (totalCorrect * 100) / totalPlayed else 0

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("gameover_highlights_row"),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    HighlightMetricTile(
                        label = "Oynanan Kart",
                        value = "$totalPlayed",
                        color = NeonCyan,
                        modifier = Modifier.weight(1f)
                    )
                    HighlightMetricTile(
                        label = "Toplam Doğru",
                        value = "$totalCorrect",
                        color = NeonEmerald,
                        modifier = Modifier.weight(1f)
                    )
                    HighlightMetricTile(
                        label = if (match.bestStreak >= 2) "En İyi Seri" else "İsabet Oranı",
                        value = if (match.bestStreak >= 2) "${match.bestStreak}x" else "%$accuracyPct",
                        color = NeonAmber,
                        modifier = Modifier.weight(1f)
                    )
                }

                // Final Scoreboard Table
                Surface(
                    color = ElevatedCardSurface.copy(alpha = 0.94f),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, NeonOutline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.gameover_scoreboard),
                            style = MaterialTheme.typography.titleLarge,
                            color = PureIceText
                        )

                        sortedTeams.forEachIndexed { index, team ->
                            val color = teamColor(team.colorIndex)
                            val isTop = winners.any { it.id == team.id }

                            Surface(
                                color = if (isTop) color.copy(alpha = 0.16f) else HighCardSurface.copy(alpha = 0.65f),
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(
                                    width = if (isTop) 1.5.dp else 1.dp,
                                    color = if (isTop) color else NeonOutline.copy(alpha = 0.5f)
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("final_score_row_${team.id}")
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(34.dp)
                                            .clip(CircleShape)
                                            .background(color.copy(alpha = 0.2f))
                                            .border(1.2.dp, color, CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "${index + 1}",
                                            fontFamily = MonoFontFamily,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = color,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(12.dp))

                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = team.name,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = PureIceText,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = "Doğru: ${team.correctCount} • Tabu: ${team.tabooCount} • Pas: ${team.passCount}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = SecondaryIceText
                                        )
                                    }

                                    Text(
                                        text = "${team.score}",
                                        fontFamily = MonoFontFamily,
                                        fontSize = 24.sp,
                                        color = color,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }
                            }
                        }
                    }
                }

                // Action Buttons
                if (isTie) {
                    Button(
                        onClick = onPlayOvertime,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = NeonAmber,
                            contentColor = DarkInkText
                        ),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(58.dp)
                            .testTag("gameover_overtime_button")
                    ) {
                        Icon(Icons.Filled.Bolt, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.gameover_tiebreaker).uppercase(),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }

                Button(
                    onClick = onPlayAgain,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NeonCyan,
                        contentColor = DarkInkText
                    ),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp)
                        .testTag("gameover_play_again_button")
                ) {
                    Icon(Icons.Filled.Replay, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.gameover_play_again).uppercase(),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            val summaryLines = sortedTeams.mapIndexed { idx, team ->
                                "${idx + 1}. ${team.name}: ${team.score} puan (${team.correctCount} doğru)"
                            }.joinToString("\n")
                            val headline = if (isTie) {
                                "ByTabu Maç Sonucu: BERABERLİK!"
                            } else {
                                "ByTabu Şampiyonu: ${winners.firstOrNull()?.name ?: ""}!"
                            }
                            val rewardLine = if (rewardRevealed) {
                                "\nSürpriz Ödül: ${currentReward.title}"
                            } else {
                                ""
                            }
                            val linkFooter = if (shareWebUrl.isNotBlank()) {
                                "\n\nAynı Wi-Fi üzerinden Safari'de oyna: $shareWebUrl"
                            } else {
                                "\n\nByTabu Kelime Oyunu ile oynandı!"
                            }
                            val shareText = "$headline\n\n$summaryLines$rewardLine$linkFooter"
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_SUBJECT, "ByTabu Maç Sonucu")
                                putExtra(Intent.EXTRA_TEXT, shareText)
                            }
                            runCatching {
                                context.startActivity(Intent.createChooser(intent, "Skoru Paylaş"))
                            }
                        },
                        border = BorderStroke(1.2.dp, NeonMagenta),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp)
                            .testTag("gameover_share_score_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Share,
                            contentDescription = null,
                            tint = NeonMagenta,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.gameover_share_score),
                            style = MaterialTheme.typography.labelLarge,
                            color = NeonMagenta,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    OutlinedButton(
                        onClick = onMainMenu,
                        border = BorderStroke(1.2.dp, NeonOutline),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp)
                            .testTag("gameover_main_menu_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Home,
                            contentDescription = null,
                            tint = PureIceText,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.game_return_menu),
                            style = MaterialTheme.typography.labelLarge,
                            color = PureIceText,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun PulsingTrophyBadge(
    isTie: Boolean,
    leadAccent: Color
) {
    val infinite = rememberInfiniteTransition(label = "trophy_pulse")
    val trophyBounce by infinite.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "trophy_bounce"
    )
    Box(
        modifier = Modifier
            .size(84.dp)
            .graphicsLayer {
                scaleX = trophyBounce
                scaleY = trophyBounce
            }
            .clip(CircleShape)
            .background(leadAccent.copy(alpha = 0.2f))
            .border(2.dp, leadAccent, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = if (isTie) Icons.Filled.Handshake else Icons.Filled.EmojiEvents,
            contentDescription = null,
            tint = leadAccent,
            modifier = Modifier.size(44.dp)
        )
    }
}

@Composable
private fun LightweightVictoryConfetti() {
    val infinite = rememberInfiniteTransition(label = "victory_confetti")
    val confettiTime by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 5200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "confetti_fall"
    )

    val particles = remember {
        val rng = Random(42)
        val palette = listOf(NeonCyan, NeonMagenta, NeonAmber, NeonEmerald, NeonViolet)
        List(22) { idx ->
            ConfettiParticle(
                startX = rng.nextFloat(),
                startYOffset = rng.nextFloat(),
                speed = 0.75f + rng.nextFloat() * 0.7f,
                sizeDp = 5f + rng.nextFloat() * 6f,
                swayAmp = 12f + rng.nextFloat() * 20f,
                rotationSpeed = if (idx % 2 == 0) 360f else -360f,
                color = palette[idx % palette.size],
                isCircle = idx % 3 == 0
            )
        }
    }

    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        particles.forEach { p ->
            val yProgress = (p.startYOffset + confettiTime * p.speed) % 1f
            val y = yProgress * (h + 60f) - 30f
            val sway = sin((yProgress * 4f * PI).toFloat()) * p.swayAmp
            val x = (p.startX * w + sway).coerceIn(0f, w)
            val sz = p.sizeDp.dp.toPx()

            if (p.isCircle) {
                drawCircle(
                    color = p.color.copy(alpha = 0.62f),
                    radius = sz * 0.45f,
                    center = Offset(x, y)
                )
            } else {
                rotate(degrees = confettiTime * p.rotationSpeed, pivot = Offset(x, y)) {
                    drawRect(
                        color = p.color.copy(alpha = 0.68f),
                        topLeft = Offset(x - sz / 2f, y - sz * 0.3f),
                        size = Size(sz, sz * 0.6f)
                    )
                }
            }
        }
    }
}

@Composable
private fun HighlightMetricTile(
    label: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        color = ElevatedCardSurface.copy(alpha = 0.92f),
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, color.copy(alpha = 0.45f)),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                fontFamily = MonoFontFamily,
                style = MaterialTheme.typography.headlineSmall,
                color = color,
                fontWeight = FontWeight.ExtraBold
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = SecondaryIceText,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
