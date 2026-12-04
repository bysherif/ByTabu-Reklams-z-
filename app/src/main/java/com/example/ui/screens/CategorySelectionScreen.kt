package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.TabuWordRepository
import com.example.model.TabuCategory
import com.example.ui.components.NeonBackdrop
import com.example.ui.components.NeonTopBar
import com.example.ui.components.categoryIcon
import com.example.ui.theme.DarkInkText
import com.example.ui.theme.ElevatedCardSurface
import com.example.ui.theme.MidnightSurface
import com.example.ui.theme.MonoFontFamily
import com.example.ui.theme.NeonAmber
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.NeonOutline
import com.example.ui.theme.PureIceText
import com.example.ui.theme.SecondaryIceText

@Composable
fun CategorySelectionScreen(
    selectedCategories: Set<TabuCategory>,
    unlockedPremiumCategories: Set<TabuCategory>,
    selectedPoolCount: Int,
    onToggleCategory: (TabuCategory) -> Unit,
    onSelectAll: () -> Unit,
    onSelectSingle: (TabuCategory) -> Unit,
    onUnlockCategory: (TabuCategory) -> Unit,
    onUnlockAllPremium: () -> Unit,
    onStartGame: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)

    var pendingPurchaseCategory by remember { mutableStateOf<TabuCategory?>(null) }
    val lockedPremiumCount = TabuCategory.premiumCategories.count { it !in unlockedPremiumCategories }

    NeonBackdrop(accentColor = NeonCyan) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            NeonTopBar(
                title = stringResource(R.string.categories_title),
                onBack = onBack,
                trailing = {
                    TextButton(
                        onClick = onSelectAll,
                        modifier = Modifier.testTag("categories_select_all_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.DoneAll,
                            contentDescription = null,
                            tint = NeonCyan,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.action_select_all),
                            color = NeonCyan,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            )

            BoxWithConstraints(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 960.dp)
            ) {
                val columns = when {
                    maxWidth >= 820.dp -> 4
                    maxWidth >= 560.dp -> 3
                    else -> 2
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${selectedCategories.size} / ${TabuCategory.entries.size} kategori aktif",
                            style = MaterialTheme.typography.bodyMedium,
                            color = SecondaryIceText
                        )
                        Surface(
                            color = NeonCyan.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.dp, NeonCyan.copy(alpha = 0.5f))
                        ) {
                            Text(
                                text = "$selectedPoolCount Kart Havuzu",
                                fontFamily = MonoFontFamily,
                                style = MaterialTheme.typography.labelMedium,
                                color = NeonCyan,
                                modifier = Modifier
                                    .padding(horizontal = 12.dp, vertical = 5.dp)
                                    .testTag("selected_pool_count_badge")
                            )
                        }
                    }

                    LazyVerticalGrid(
                        columns = GridCells.Fixed(columns),
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(bottom = 14.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // All-in-one Special Pack Promo Banner (when any paid packs remain locked)
                        if (lockedPremiumCount > 0) {
                            item(span = { GridItemSpan(maxLineSpan) }, key = "premium_bundle_banner") {
                                PremiumBundleBanner(
                                    lockedCount = lockedPremiumCount,
                                    onUnlockAll = onUnlockAllPremium
                                )
                            }
                        }

                        // Section 1: Kids (Free) + 5 Special & Surprise Categories (199 TL)
                        item(span = { GridItemSpan(maxLineSpan) }, key = "header_special") {
                            SectionHeaderRow(
                                title = "Çocuklar (Ücretsiz) & Özel Paketler",
                                subtitle = "Çocuklar 60 kart (Ücretsiz) • Özel paketler 95'er kart • 199 ₺",
                                accent = NeonAmber
                            )
                        }

                        items(TabuCategory.specialCategories, key = { it.id }) { category ->
                            val isUnlocked = !category.isPremium || category in unlockedPremiumCategories
                            val isSelected = isUnlocked && category in selectedCategories
                            val accent = Color(category.accentHex)
                            val count = TabuWordRepository.countForCategory(category)

                            CategoryTile(
                                category = category,
                                cardCount = count,
                                accent = accent,
                                isSelected = isSelected,
                                isUnlocked = isUnlocked,
                                onClick = {
                                    if (isUnlocked) {
                                        onToggleCategory(category)
                                    } else {
                                        pendingPurchaseCategory = category
                                    }
                                },
                                onOnlyThis = {
                                    if (isUnlocked) {
                                        onSelectSingle(category)
                                    } else {
                                        pendingPurchaseCategory = category
                                    }
                                }
                            )
                        }

                        // Section 2: 12 Classic Free Categories
                        item(span = { GridItemSpan(maxLineSpan) }, key = "header_classic") {
                            SectionHeaderRow(
                                title = "Klasik Kategoriler (Ücretsiz)",
                                subtitle = "12 temel kategori • Her birinde 60 kart (720 kart)",
                                accent = NeonCyan
                            )
                        }

                        items(TabuCategory.standardFreeCategories, key = { it.id }) { category ->
                            val isSelected = category in selectedCategories
                            val accent = Color(category.accentHex)
                            val count = TabuWordRepository.countForCategory(category)

                            CategoryTile(
                                category = category,
                                cardCount = count,
                                accent = accent,
                                isSelected = isSelected,
                                isUnlocked = true,
                                onClick = { onToggleCategory(category) },
                                onOnlyThis = { onSelectSingle(category) }
                            )
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp),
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
                                .testTag("categories_save_back_button")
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
                                .testTag("categories_start_game_button")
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

    val targetCategory = pendingPurchaseCategory
    if (targetCategory != null) {
        val catAccent = Color(targetCategory.accentHex)
        val count = TabuWordRepository.countForCategory(targetCategory)
        AlertDialog(
            onDismissRequest = { pendingPurchaseCategory = null },
            containerColor = ElevatedCardSurface,
            titleContentColor = PureIceText,
            textContentColor = SecondaryIceText,
            icon = {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(catAccent.copy(alpha = 0.2f))
                        .border(1.5.dp, catAccent, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = categoryIcon(targetCategory),
                        contentDescription = null,
                        tint = catAccent,
                        modifier = Modifier.size(28.dp)
                    )
                }
            },
            title = {
                Text(
                    text = "${targetCategory.displayName} • ${targetCategory.priceTl} ₺",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "$count özel hazırlanmış Türkçe Tabu kartını kalıcı olarak açın ve tüm oyunlarda hemen kullanın.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = PureIceText
                    )
                    Surface(
                        color = MidnightSurface,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, NeonAmber.copy(alpha = 0.5f))
                    ) {
                        Text(
                            text = "Önizleme / Test Modu: Google Play Faturalandırma bağlantısı öncesi paket kilidi anında açılır.",
                            style = MaterialTheme.typography.labelSmall,
                            color = NeonAmber,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                    if (lockedPremiumCount > 1) {
                        OutlinedButton(
                            onClick = {
                                onUnlockAllPremium()
                                pendingPurchaseCategory = null
                            },
                            border = BorderStroke(1.2.dp, NeonMagenta),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("dialog_unlock_all_premium_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.WorkspacePremium,
                                contentDescription = null,
                                tint = NeonMagenta,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Tüm 5 Özel Paketi Aç (699 ₺)",
                                color = NeonMagenta,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onUnlockCategory(targetCategory)
                        pendingPurchaseCategory = null
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = catAccent,
                        contentColor = DarkInkText
                    ),
                    modifier = Modifier.testTag("dialog_confirm_unlock_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.LockOpen,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "${targetCategory.priceTl} ₺ ile Aç",
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { pendingPurchaseCategory = null }) {
                    Text(stringResource(R.string.action_cancel), color = SecondaryIceText)
                }
            }
        )
    }
}

@Composable
private fun SectionHeaderRow(
    title: String,
    subtitle: String,
    accent: Color
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 6.dp, bottom = 2.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = accent,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.labelSmall,
            color = SecondaryIceText
        )
    }
}

@Composable
private fun PremiumBundleBanner(
    lockedCount: Int,
    onUnlockAll: () -> Unit
) {
    Surface(
        color = MidnightSurface.copy(alpha = 0.96f),
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(
            width = 1.6.dp,
            brush = Brush.horizontalGradient(listOf(NeonAmber, NeonMagenta))
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("premium_bundle_banner_card")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        listOf(NeonAmber.copy(alpha = 0.18f), NeonMagenta.copy(alpha = 0.16f))
                    )
                )
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(NeonAmber.copy(alpha = 0.24f))
                    .border(1.dp, NeonAmber, RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.AutoAwesome,
                    contentDescription = null,
                    tint = NeonAmber,
                    modifier = Modifier.size(24.dp)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "VIP Paket • Tüm Özel Kelimeler",
                    style = MaterialTheme.typography.titleSmall,
                    color = PureIceText,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "$lockedCount kilitli paket • Tekli 199 ₺ / Tümü 699 ₺",
                    style = MaterialTheme.typography.labelSmall,
                    color = NeonAmber
                )
            }

            Button(
                onClick = onUnlockAll,
                colors = ButtonDefaults.buttonColors(
                    containerColor = NeonAmber,
                    contentColor = DarkInkText
                ),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.testTag("unlock_all_bundle_button")
            ) {
                Text(
                    text = "699 ₺",
                    fontFamily = MonoFontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
private fun CategoryTile(
    category: TabuCategory,
    cardCount: Int,
    accent: Color,
    isSelected: Boolean,
    isUnlocked: Boolean,
    onClick: () -> Unit,
    onOnlyThis: () -> Unit
) {
    val shape = RoundedCornerShape(20.dp)
    val tileBg = when {
        !isUnlocked -> MidnightSurface.copy(alpha = 0.92f)
        isSelected -> accent.copy(alpha = 0.16f)
        else -> MidnightSurface.copy(alpha = 0.85f)
    }
    val borderColor = when {
        !isUnlocked -> NeonAmber.copy(alpha = 0.55f)
        isSelected -> accent
        else -> NeonOutline.copy(alpha = 0.65f)
    }

    Surface(
        color = tileBg,
        shape = shape,
        border = BorderStroke(
            width = if (isSelected || !isUnlocked) 1.6.dp else 1.dp,
            color = borderColor
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .clickable(onClick = onClick)
            .minimumInteractiveComponentSize()
            .testTag("category_tile_${category.id}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(accent.copy(alpha = if (isSelected) 0.24f else 0.14f))
                        .border(1.dp, accent.copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = categoryIcon(category),
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(22.dp)
                    )
                }

                if (!isUnlocked) {
                    // Paid 199 TL locked pill
                    Surface(
                        color = NeonAmber.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(1.dp, NeonAmber)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Lock,
                                contentDescription = "Kilitli",
                                tint = NeonAmber,
                                modifier = Modifier.size(12.dp)
                            )
                            Text(
                                text = "${category.priceTl} ₺",
                                fontFamily = MonoFontFamily,
                                style = MaterialTheme.typography.labelSmall,
                                color = NeonAmber,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                } else {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        if (category.isKidsCategory) {
                            Surface(
                                color = NeonEmerald.copy(alpha = 0.22f),
                                shape = RoundedCornerShape(50),
                                border = BorderStroke(1.dp, NeonEmerald)
                            ) {
                                Text(
                                    text = "ÜCRETSİZ",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = NeonEmerald,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 9.sp,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        } else if (category.isPremium) {
                            Surface(
                                color = NeonEmerald.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(50),
                                border = BorderStroke(1.dp, NeonEmerald)
                            ) {
                                Text(
                                    text = "AÇIK",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = NeonEmerald,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 9.sp,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .size(26.dp)
                                .clip(CircleShape)
                                .background(if (isSelected) accent else Color.Transparent)
                                .border(
                                    width = 1.5.dp,
                                    color = if (isSelected) accent else NeonOutline,
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isSelected) {
                                Icon(
                                    imageVector = Icons.Filled.Check,
                                    contentDescription = "Seçili",
                                    tint = DarkInkText,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }

            Column {
                Text(
                    text = category.displayName,
                    style = MaterialTheme.typography.titleMedium,
                    color = if (isSelected || !isUnlocked) PureIceText else SecondaryIceText,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    minLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "$cardCount Kart",
                        fontFamily = MonoFontFamily,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isSelected || !isUnlocked) accent else SecondaryIceText.copy(alpha = 0.7f)
                    )
                    Text(
                        text = if (isUnlocked) "Sadece" else "Satın Al",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isUnlocked) SecondaryIceText.copy(alpha = 0.78f) else NeonAmber,
                        fontWeight = if (isUnlocked) FontWeight.Medium else FontWeight.Bold,
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .clickable(onClick = onOnlyThis)
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                            .testTag("category_only_${category.id}")
                    )
                }
            }
        }
    }
}
