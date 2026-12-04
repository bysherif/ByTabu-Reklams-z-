package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Nightlife
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.TabuCard
import com.example.model.TabuCategory
import com.example.ui.theme.DarkInkText
import com.example.ui.theme.ElevatedCardSurface
import com.example.ui.theme.HighCardSurface
import com.example.ui.theme.MidnightSurface
import com.example.ui.theme.NeonCrimson
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.NeonOutline
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.PureIceText
import com.example.ui.theme.SecondaryIceText
import com.example.ui.theme.TeamNeonPalette

fun teamColor(colorIndex: Int): Color =
    TeamNeonPalette[colorIndex.mod(TeamNeonPalette.size)]

fun categoryIcon(category: TabuCategory): ImageVector = when (category) {
    TabuCategory.GENEL_KULTUR -> Icons.Filled.School
    TabuCategory.TEKNOLOJI -> Icons.Filled.Computer
    TabuCategory.SPOR -> Icons.Filled.SportsSoccer
    TabuCategory.TARIH -> Icons.Filled.AccountBalance
    TabuCategory.COGRAFYA -> Icons.Filled.Public
    TabuCategory.YEMEK -> Icons.Filled.Restaurant
    TabuCategory.HAYVANLAR -> Icons.Filled.Pets
    TabuCategory.FILMLER_DIZILER -> Icons.Filled.Movie
    TabuCategory.OYUNLAR -> Icons.Filled.SportsEsports
    TabuCategory.GUNLUK_YASAM -> Icons.Filled.Home
    TabuCategory.ZOR_KELIMELER -> Icons.Filled.Psychology
    TabuCategory.EGLENCELI_KELIMELER -> Icons.Filled.Celebration
    TabuCategory.COCUKLAR -> Icons.Filled.ChildCare
    TabuCategory.SURPRIZ_KELIMELER -> Icons.Filled.CardGiftcard
    TabuCategory.OZEL_KELIMELER -> Icons.Filled.WorkspacePremium
    TabuCategory.PARTI_MUHABBET -> Icons.Filled.Nightlife
    TabuCategory.BILIM_UZAY -> Icons.Filled.RocketLaunch
    TabuCategory.MUZIK_SANAT -> Icons.Filled.MusicNote
}

@Composable
fun NeonBackdrop(
    modifier: Modifier = Modifier,
    accentColor: Color = NeonCyan,
    secondaryAccent: Color = NeonMagenta,
    animated: Boolean = false,
    content: @Composable BoxScope.() -> Unit
) {
    // GPU-cached background draw (zero per-frame gradient allocation for locked 60 FPS)
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .drawWithCache {
                val w = size.width
                val h = size.height
                val baseBrush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF121536),
                        Color(0xFF0C0E26),
                        Color(0xFF140D2E)
                    )
                )
                val upperRadius = w.coerceAtLeast(h) * 0.56f
                val upperCenter = Offset(w * 0.16f, h * 0.14f)
                val upperBrush = Brush.radialGradient(
                    colors = listOf(
                        accentColor.copy(alpha = 0.28f),
                        accentColor.copy(alpha = 0.08f),
                        Color.Transparent
                    ),
                    center = upperCenter,
                    radius = upperRadius
                )
                val lowerRadius = w.coerceAtLeast(h) * 0.54f
                val lowerCenter = Offset(w * 0.84f, h * 0.84f)
                val lowerBrush = Brush.radialGradient(
                    colors = listOf(
                        secondaryAccent.copy(alpha = 0.25f),
                        NeonViolet.copy(alpha = 0.09f),
                        Color.Transparent
                    ),
                    center = lowerCenter,
                    radius = lowerRadius
                )
                onDrawBehind {
                    drawRect(brush = baseBrush)
                    drawCircle(brush = upperBrush, center = upperCenter, radius = upperRadius)
                    drawCircle(brush = lowerBrush, center = lowerCenter, radius = lowerRadius)
                }
            }
    ) {
        content()
    }
}

@Composable
fun NeonTopBar(
    title: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    trailing: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            color = ElevatedCardSurface.copy(alpha = 0.94f),
            shape = CircleShape,
            border = BorderStroke(1.2.dp, NeonOutline),
            modifier = Modifier.size(48.dp)
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("top_bar_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.action_back),
                    tint = PureIceText
                )
            }
        }
        Spacer(modifier = Modifier.width(14.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = PureIceText,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
        if (trailing != null) {
            trailing()
        }
    }
}

@Composable
fun NeonMenuCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accentColor: Color,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = ElevatedCardSurface.copy(alpha = 0.95f),
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(
            width = 1.4.dp,
            brush = Brush.horizontalGradient(
                listOf(accentColor.copy(alpha = 0.85f), NeonOutline.copy(alpha = 0.65f))
            )
        ),
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick)
            .minimumInteractiveComponentSize()
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        listOf(accentColor.copy(alpha = 0.14f), Color.Transparent)
                    )
                )
                .padding(horizontal = 18.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(accentColor.copy(alpha = 0.34f), accentColor.copy(alpha = 0.14f))
                        )
                    )
                    .border(1.2.dp, accentColor.copy(alpha = 0.75f), RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = PureIceText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = SecondaryIceText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = accentColor,
                modifier = Modifier.size(26.dp)
            )
        }
    }
}

@Composable
fun TabuCardView(
    card: TabuCard,
    accentColor: Color,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    val categoryAccent = Color(card.category.accentHex)
    val cardShape = RoundedCornerShape(28.dp)

    Surface(
        color = MidnightSurface,
        shape = cardShape,
        border = BorderStroke(
            width = 2.2.dp,
            brush = Brush.verticalGradient(
                colors = listOf(
                    accentColor,
                    categoryAccent.copy(alpha = 0.75f),
                    NeonCrimson.copy(alpha = 0.85f)
                )
            )
        ),
        modifier = modifier
            .fillMaxWidth()
            .testTag("tabu_word_card")
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Vivid Saturated Header Band for Target Word
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                accentColor.copy(alpha = 0.92f),
                                categoryAccent.copy(alpha = 0.78f),
                                NeonViolet.copy(alpha = 0.85f)
                            )
                        )
                    )
                    .padding(
                        horizontal = 20.dp,
                        vertical = if (compact) 16.dp else 22.dp
                    )
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Clean Dark-Glass Category Pill over bright header
                    Surface(
                        color = ObsidianBg.copy(alpha = 0.58f),
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, PureIceText.copy(alpha = 0.35f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = categoryIcon(card.category),
                                contentDescription = null,
                                tint = PureIceText,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = card.category.displayName.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = PureIceText,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.8.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(if (compact) 8.dp else 12.dp))

                    Text(
                        text = stringResource(R.string.game_describe_word),
                        style = MaterialTheme.typography.labelSmall,
                        color = DarkInkText.copy(alpha = 0.78f),
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.6.sp
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = card.word,
                        style = (if (compact) {
                            MaterialTheme.typography.headlineMedium
                        } else {
                            MaterialTheme.typography.displaySmall.copy(fontSize = 30.sp)
                        }).copy(
                            shadow = Shadow(
                                color = ObsidianBg.copy(alpha = 0.55f),
                                offset = Offset(0f, 3f),
                                blurRadius = 10f
                            )
                        ),
                        color = PureIceText,
                        fontWeight = FontWeight.ExtraBold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.testTag("tabu_target_word")
                    )
                }
            }

            // Crisp Forbidden Words Body (Unified, clean, well-aligned, no visual clutter)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                HighCardSurface.copy(alpha = 0.92f),
                                MidnightSurface
                            )
                        )
                    )
                    .padding(
                        horizontal = 22.dp,
                        vertical = if (compact) 14.dp else 20.dp
                    ),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    color = NeonCrimson.copy(alpha = 0.18f),
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, NeonCrimson.copy(alpha = 0.55f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Block,
                            contentDescription = null,
                            tint = NeonCrimson,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = stringResource(R.string.game_forbidden_words),
                            style = MaterialTheme.typography.labelSmall,
                            color = NeonCrimson,
                            letterSpacing = 1.4.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(if (compact) 10.dp else 14.dp))

                card.forbiddenWords.forEachIndexed { index, forbidden ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = if (compact) 7.dp else 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = forbidden,
                            style = if (compact) {
                                MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp)
                            } else {
                                MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp)
                            },
                            color = PureIceText,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.testTag("tabu_forbidden_word_$index")
                        )
                    }
                    if (index < card.forbiddenWords.lastIndex) {
                        HorizontalDivider(
                            thickness = 1.dp,
                            color = NeonOutline.copy(alpha = 0.45f),
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun NeonPillBadge(
    text: String,
    color: Color,
    icon: ImageVector? = Icons.Filled.AutoAwesome,
    modifier: Modifier = Modifier
) {
    Surface(
        color = color.copy(alpha = 0.2f),
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.2.dp, color.copy(alpha = 0.7f)),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.size(14.dp)
                )
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium,
                color = color,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
