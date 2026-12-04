package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.TabuCard
import com.example.model.TabuCategory
import com.example.ui.components.NeonBackdrop
import com.example.ui.components.NeonTopBar
import com.example.ui.components.TabuCardView
import com.example.ui.theme.DarkInkText
import com.example.ui.theme.ElevatedCardSurface
import com.example.ui.theme.NeonAmber
import com.example.ui.theme.NeonCrimson
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.NeonOutline
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.PureIceText
import com.example.ui.theme.SecondaryIceText

@Composable
fun HowToPlayScreen(
    onStartGame: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    val sampleCard = remember {
        TabuCard(
            id = "sample",
            word = "BİLGİSAYAR",
            forbiddenWords = listOf("Klavye", "Fare", "Ekran", "İnternet", "Oyun"),
            category = TabuCategory.TEKNOLOJI
        )
    }

    NeonBackdrop(accentColor = NeonViolet, secondaryAccent = NeonCyan) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            NeonTopBar(
                title = stringResource(R.string.howto_title),
                onBack = onBack
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 640.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                RuleStepCard(
                    number = "1",
                    title = "Takımları Kurun",
                    description = "En az 2 takım oluşturun. Her turda bir oyuncu anlatıcı olur, rakip takımdan bir kişi ise yasaklı kelimeleri kontrol eder.",
                    accent = NeonCyan
                )

                RuleStepCard(
                    number = "2",
                    title = "Yasaklı Kelimeleri Kullanmadan Anlat",
                    description = "Kartın üstündeki ana kelimeyi, alttaki 5 yasaklı kelimeyi ve bu kelimelerin türevlerini söylemeden takım arkadaşlarınıza anlatın.",
                    accent = NeonViolet
                )

                RuleStepCard(
                    number = "3",
                    title = "Süre Bitmeden Maksimum Puan Topla",
                    description = "Varsayılan süre 60 saniyedir. Süre dolduğunda sıra otomatik olarak bir sonraki takıma geçer. Tüm turlar bitince en yüksek puanı alan kazanır!",
                    accent = NeonAmber
                )

                // Scoring Reference
                Surface(
                    color = ElevatedCardSurface.copy(alpha = 0.92f),
                    shape = RoundedCornerShape(22.dp),
                    border = BorderStroke(1.dp, NeonOutline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Puanlama ve Kontroller",
                            style = MaterialTheme.typography.titleLarge,
                            color = PureIceText
                        )
                        ScoreRuleRow(
                            icon = Icons.Filled.CheckCircle,
                            title = "Doğru (+1 Puan)",
                            detail = "Takımınız kelimeyi doğru tahmin ettiğinde basın.",
                            color = NeonEmerald
                        )
                        ScoreRuleRow(
                            icon = Icons.Filled.Block,
                            title = "Tabu (-1 Puan)",
                            detail = "Yasaklı kelimelerden biri kullanıldığında basın.",
                            color = NeonCrimson
                        )
                        ScoreRuleRow(
                            icon = Icons.Filled.FastForward,
                            title = "Pas (-1 Puan / Ayarlanabilir)",
                            detail = "Zor kelimeleri geçmek için basın. Ceza ayarlardan 0 yapılabilir.",
                            color = NeonAmber
                        )
                        ScoreRuleRow(
                            icon = Icons.Filled.Timer,
                            title = "Kaydır, Geri Al ve Duraklat",
                            detail = "Kartı sağa kaydırarak Doğru, sola kaydırarak Tabu verebilir; yanlış dokunuşta Geri Al ile düzeltebilirsiniz.",
                            color = NeonCyan
                        )
                    }
                }

                // Example Card Preview
                Text(
                    text = stringResource(R.string.howto_example_title),
                    style = MaterialTheme.typography.titleLarge,
                    color = PureIceText,
                    modifier = Modifier.padding(top = 4.dp)
                )

                TabuCardView(
                    card = sampleCard,
                    accentColor = NeonCyan,
                    compact = true
                )

                Spacer(modifier = Modifier.height(4.dp))

                Button(
                    onClick = onStartGame,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NeonCyan,
                        contentColor = DarkInkText
                    ),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .testTag("howto_start_game_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.menu_start_game),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun RuleStepCard(
    number: String,
    title: String,
    description: String,
    accent: Color
) {
    Surface(
        color = ElevatedCardSurface.copy(alpha = 0.92f),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Surface(
                color = accent.copy(alpha = 0.2f),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, accent),
                modifier = Modifier.size(36.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = number,
                        style = MaterialTheme.typography.titleMedium,
                        color = accent,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = PureIceText,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SecondaryIceText
                )
            }
        }
    }
}

@Composable
private fun ScoreRuleRow(
    icon: ImageVector,
    title: String,
    detail: String,
    color: Color
) {
    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = color,
            modifier = Modifier
                .padding(top = 2.dp)
                .size(22.dp)
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = color,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = detail,
                style = MaterialTheme.typography.bodySmall,
                color = SecondaryIceText
            )
        }
    }
}
