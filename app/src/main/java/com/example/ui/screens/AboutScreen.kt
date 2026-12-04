package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.OfflineBolt
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.NeonBackdrop
import com.example.ui.components.NeonPillBadge
import com.example.ui.components.NeonTopBar
import com.example.ui.theme.ElevatedCardSurface
import com.example.ui.theme.MidnightSurface
import com.example.ui.theme.NeonAmber
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.NeonOutline
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.PureIceText
import com.example.ui.theme.SecondaryIceText

@Composable
fun AboutScreen(
    totalCardCount: Int,
    onBack: () -> Unit
) {
    var showPrivacyDialog by remember { mutableStateOf(false) }

    BackHandler {
        if (showPrivacyDialog) {
            showPrivacyDialog = false
        } else {
            onBack()
        }
    }

    NeonBackdrop(accentColor = NeonCyan, secondaryAccent = NeonMagenta) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            NeonTopBar(
                title = stringResource(R.string.menu_about),
                onBack = onBack
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 640.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Featured Developer Spotlight Card
                Surface(
                    color = MidnightSurface.copy(alpha = 0.96f),
                    shape = RoundedCornerShape(28.dp),
                    border = BorderStroke(
                        width = 2.dp,
                        brush = Brush.linearGradient(listOf(NeonCyan, NeonMagenta, NeonAmber))
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("about_developer_card")
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    listOf(NeonMagenta.copy(alpha = 0.22f), Color.Transparent)
                                )
                            )
                            .padding(horizontal = 22.dp, vertical = 26.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(68.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.linearGradient(
                                        listOf(NeonCyan.copy(alpha = 0.3f), NeonMagenta.copy(alpha = 0.3f))
                                    )
                                )
                                .border(2.dp, NeonCyan, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Code,
                                contentDescription = null,
                                tint = NeonCyan,
                                modifier = Modifier.size(34.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        NeonPillBadge(
                            text = "BYTABU • SÜRÜM 1.0",
                            color = NeonAmber,
                            icon = Icons.Filled.AutoAwesome
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = "GELİŞTİRİCİ",
                            style = MaterialTheme.typography.labelMedium,
                            color = NeonCyan,
                            letterSpacing = 2.sp
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "MUHAMMED ŞERİF ÖZBAYSAR",
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 1.sp
                            ),
                            color = PureIceText,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.testTag("about_creator_name")
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "ByTabu, arkadaş grupları ve aileler için modern, akıcı ve tamamen Türkçe bir kutu oyunu deneyimi sunmak amacıyla Muhammed Şerif Özbaysar tarafından özenle tasarlanıp geliştirilmiştir.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = SecondaryIceText,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                // Feature Highlights
                AboutInfoRow(
                    icon = Icons.Filled.Style,
                    title = "$totalCardCount+ Benzersiz Türkçe Tabu Kartı",
                    description = "Genel Kültür'den Teknoloji'ye, Çocuklar İçin paketinden özel sürpriz kategorilere 18 farklı kategoride tekrar etmeyen zengin kelime havuzu.",
                    accent = NeonCyan
                )

                AboutInfoRow(
                    icon = Icons.Filled.Groups,
                    title = "Esnek Takım ve Oyuncu Sistemi",
                    description = "6 takıma kadar kurulum, her takım içinde kişi sayısı ve oyuncu isimleri belirleme, otomatik anlatıcı sırası ve canlı skor takibi.",
                    accent = NeonMagenta
                )

                AboutInfoRow(
                    icon = Icons.Filled.OfflineBolt,
                    title = "Tamamen Çevrimdışı ve Hızlı",
                    description = "İnternet bağlantısı gerekmeden her yerde oynanabilir. 60 FPS sabit akıcı animasyonlar ve kristal netliğinde özel oyun ses efektleri sunar.",
                    accent = NeonEmerald
                )

                AboutInfoRow(
                    icon = Icons.Filled.Devices,
                    title = "Mobil, Tablet ve Bilgisayar Uyumlu",
                    description = "Hem dokunmatik ekranlar hem de geniş ekranlı cihazlarda kesintisiz ve rahat oynanış için tasarlandı.",
                    accent = NeonViolet
                )

                // In-App Privacy Policy Card (Google Play Compliance)
                Surface(
                    color = ElevatedCardSurface.copy(alpha = 0.94f),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.2.dp, NeonEmerald.copy(alpha = 0.6f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("about_privacy_card")
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(13.dp))
                                    .background(NeonEmerald.copy(alpha = 0.2f))
                                    .border(1.dp, NeonEmerald.copy(alpha = 0.6f), RoundedCornerShape(13.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.PrivacyTip,
                                    contentDescription = null,
                                    tint = NeonEmerald,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Gizlilik Politikası",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = PureIceText,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Kişisel veri toplamaz, tamamen çevrimdışı çalışır.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = SecondaryIceText
                                )
                            }
                        }

                        OutlinedButton(
                            onClick = { showPrivacyDialog = true },
                            border = BorderStroke(1.2.dp, NeonEmerald),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("about_open_privacy_button")
                        ) {
                            Text(
                                text = "Gizlilik Politikasını Oku",
                                color = NeonEmerald,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // Footer Appreciation Note
                Surface(
                    color = ElevatedCardSurface.copy(alpha = 0.85f),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, NeonOutline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "İyi eğlenceler ve bol kahkahalı oyun geceleri dileriz!\n© ByTabu — Muhammed Şerif Özbaysar",
                        style = MaterialTheme.typography.bodySmall,
                        color = SecondaryIceText,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        if (showPrivacyDialog) {
            AlertDialog(
                onDismissRequest = { showPrivacyDialog = false },
                containerColor = MidnightSurface,
                titleContentColor = PureIceText,
                textContentColor = SecondaryIceText,
                title = {
                    Text(
                        text = "ByTabu Gizlilik Politikası",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                text = {
                    Column(
                        modifier = Modifier.verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "1. Veri Toplama ve Kullanım\nByTabu uygulaması hiçbir kişisel veya hassas kullanıcı verisi (ad, e-posta, konum, rehber, kamera, mikrofon veya cihaz kimliği) toplamaz, işlemez ve dış sunuculara aktarmaz.",
                            style = MaterialTheme.typography.bodySmall,
                            color = SecondaryIceText
                        )
                        Text(
                            text = "2. Cihaz İçi Yerel Depolama\nOyun içinde girdiğiniz takım/oyuncu isimleri, seçtiğiniz kategoriler ve tur ayarları yalnızca kendi cihazınızda yerel olarak saklanır; internet üzerinden hiçbir yere gönderilmez.",
                            style = MaterialTheme.typography.bodySmall,
                            color = SecondaryIceText
                        )
                        Text(
                            text = "3. Üçüncü Taraf Paylaşımı ve İzinler\nUygulama tamamen çevrimdışı çalışır. Üçüncü taraf reklam, analiz veya takip aracı içermez ve hiçbir hassas cihaz izni talep etmez.",
                            style = MaterialTheme.typography.bodySmall,
                            color = SecondaryIceText
                        )
                        Text(
                            text = "4. Çocukların Gizliliği\nByTabu, çocuklar dahil tüm yaş grupları için güvenlidir ve çocuklardan herhangi bir kişisel veri toplamaz.",
                            style = MaterialTheme.typography.bodySmall,
                            color = SecondaryIceText
                        )
                        Text(
                            text = "5. Geliştirici\nGeliştirici: Muhammed Şerif Özbaysar\nUygulama: ByTabu",
                            style = MaterialTheme.typography.bodySmall,
                            color = PureIceText,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                },
                confirmButton = {
                    TextButton(
                        onClick = { showPrivacyDialog = false },
                        modifier = Modifier.testTag("about_close_privacy_button")
                    ) {
                        Text("Kapat", color = NeonCyan, fontWeight = FontWeight.Bold)
                    }
                }
            )
        }
    }
}

@Composable
private fun AboutInfoRow(
    icon: ImageVector,
    title: String,
    description: String,
    accent: Color
) {
    Surface(
        color = ElevatedCardSurface.copy(alpha = 0.94f),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.2.dp, accent.copy(alpha = 0.5f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(13.dp))
                    .background(accent.copy(alpha = 0.2f))
                    .border(1.dp, accent.copy(alpha = 0.6f), RoundedCornerShape(13.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(22.dp)
                )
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
                    style = MaterialTheme.typography.bodySmall,
                    color = SecondaryIceText
                )
            }
        }
    }
}
