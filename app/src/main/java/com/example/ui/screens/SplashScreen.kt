package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.NeonAmber
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.PureIceText
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private data class FloatingNeonCard(
    val xFraction: Float,
    val yFraction: Float,
    val widthDp: Float,
    val heightDp: Float,
    val baseRotation: Float,
    val speed: Float,
    val color: Color
)

@Composable
fun SplashScreen(
    onFinished: () -> Unit
) {
    // 3-step sequential word reveal within 3 seconds:
    // 1) MUHAMMED -> 2) ŞERİF -> 3) ÖZBAYSAR
    val word1Progress = remember { Animatable(0f) }
    val word2Progress = remember { Animatable(0f) }
    val word3Progress = remember { Animatable(0f) }
    val accentLineProgress = remember { Animatable(0f) }
    val exitAlpha = remember { Animatable(1f) }

    LaunchedEffect(Unit) {
        // 0.00s - 0.72s: MUHAMMED
        word1Progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 620, easing = FastOutSlowInEasing)
        )
        delay(120L)

        // 0.74s - 1.48s: ŞERİF
        word2Progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 620, easing = FastOutSlowInEasing)
        )
        delay(120L)

        // 1.48s - 2.25s: ÖZBAYSAR + glowing accent bar
        launch {
            accentLineProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 680, easing = FastOutSlowInEasing)
            )
        }
        word3Progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 640, easing = FastOutSlowInEasing)
        )

        // Brief cinematic hold then smooth fade-out (~3.0s total)
        delay(520L)
        exitAlpha.animateTo(
            targetValue = 0f,
            animationSpec = tween(durationMillis = 280, easing = FastOutSlowInEasing)
        )
        onFinished()
    }

    val infinite = rememberInfiniteTransition(label = "splash_motion")
    val orbitAngle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 8500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "orbit"
    )
    val pulse by infinite.animateFloat(
        initialValue = 0.88f,
        targetValue = 1.14f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    val floatingCards = remember {
        listOf(
            FloatingNeonCard(0.14f, 0.17f, 64f, 92f, -18f, 1.0f, NeonCyan),
            FloatingNeonCard(0.84f, 0.21f, 58f, 84f, 22f, -1.2f, NeonMagenta),
            FloatingNeonCard(0.17f, 0.79f, 54f, 78f, 14f, 0.9f, NeonAmber),
            FloatingNeonCard(0.83f, 0.77f, 68f, 96f, -16f, -0.8f, NeonViolet),
            FloatingNeonCard(0.50f, 0.10f, 44f, 64f, 8f, 1.4f, NeonCyan),
            FloatingNeonCard(0.50f, 0.89f, 48f, 68f, -10f, -1.3f, NeonMagenta)
        )
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBg)
            .alpha(exitAlpha.value)
            .testTag("splash_screen")
    ) {
        val isWide = maxWidth >= 600.dp
        val nameFontSize = if (isWide) 48.sp else 36.sp

        // Dynamic Game-Themed Neon Background Canvas
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            val minDim = size.width.coerceAtMost(size.height)

            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0xFF1A1E4D), ObsidianBg),
                    center = Offset(cx, cy),
                    radius = size.maxDimension * 0.74f
                )
            )

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        NeonCyan.copy(alpha = 0.26f * pulse),
                        NeonMagenta.copy(alpha = 0.14f),
                        Color.Transparent
                    ),
                    center = Offset(cx, cy),
                    radius = minDim * 0.58f * pulse
                ),
                center = Offset(cx, cy),
                radius = minDim * 0.58f * pulse
            )

            val ringRadius1 = minDim * 0.35f
            val ringRadius2 = minDim * 0.44f

            rotate(degrees = orbitAngle, pivot = Offset(cx, cy)) {
                drawCircle(
                    brush = Brush.sweepGradient(
                        colors = listOf(
                            Color.Transparent,
                            NeonCyan.copy(alpha = 0.7f),
                            Color.Transparent,
                            NeonMagenta.copy(alpha = 0.6f),
                            Color.Transparent
                        ),
                        center = Offset(cx, cy)
                    ),
                    radius = ringRadius1,
                    center = Offset(cx, cy),
                    style = Stroke(width = 2.6.dp.toPx())
                )
            }

            rotate(degrees = -orbitAngle * 0.75f, pivot = Offset(cx, cy)) {
                drawCircle(
                    brush = Brush.sweepGradient(
                        colors = listOf(
                            Color.Transparent,
                            NeonAmber.copy(alpha = 0.5f),
                            Color.Transparent,
                            NeonViolet.copy(alpha = 0.5f),
                            Color.Transparent
                        ),
                        center = Offset(cx, cy)
                    ),
                    radius = ringRadius2,
                    center = Offset(cx, cy),
                    style = Stroke(width = 1.8.dp.toPx())
                )
            }

            val rad = orbitAngle * (PI.toFloat() / 180f)
            floatingCards.forEachIndexed { idx, fc ->
                val driftX = cos(rad * fc.speed + idx) * 16.dp.toPx()
                val driftY = sin(rad * fc.speed + idx * 1.3f) * 20.dp.toPx()
                val px = size.width * fc.xFraction + driftX
                val py = size.height * fc.yFraction + driftY
                val cardW = fc.widthDp.dp.toPx()
                val cardH = fc.heightDp.dp.toPx()

                rotate(
                    degrees = fc.baseRotation + sin(rad + idx) * 7f,
                    pivot = Offset(px, py)
                ) {
                    drawRoundRect(
                        color = fc.color.copy(alpha = 0.12f),
                        topLeft = Offset(px - cardW / 2f, py - cardH / 2f),
                        size = Size(cardW, cardH),
                        cornerRadius = CornerRadius(12.dp.toPx(), 12.dp.toPx())
                    )
                    drawRoundRect(
                        color = fc.color.copy(alpha = 0.58f),
                        topLeft = Offset(px - cardW / 2f, py - cardH / 2f),
                        size = Size(cardW, cardH),
                        cornerRadius = CornerRadius(12.dp.toPx(), 12.dp.toPx()),
                        style = Stroke(width = 1.6.dp.toPx())
                    )
                    drawLine(
                        color = fc.color.copy(alpha = 0.48f),
                        start = Offset(px - cardW * 0.3f, py - cardH * 0.14f),
                        end = Offset(px + cardW * 0.3f, py - cardH * 0.14f),
                        strokeWidth = 1.5.dp.toPx()
                    )
                }
            }
        }

        // Strictly centered sequential name reveal ONLY (no other name or brand)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 24.dp)
                .testTag("splash_creator_name"),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top glowing bar
            Box(
                modifier = Modifier
                    .width((130 * word1Progress.value).dp)
                    .height(3.dp)
                    .background(
                        brush = Brush.horizontalGradient(listOf(NeonCyan, NeonMagenta)),
                        shape = RoundedCornerShape(50)
                    )
            )

            Spacer(modifier = Modifier.height(22.dp))

            SplashNameWord(
                text = "MUHAMMED",
                progress = word1Progress.value,
                glowColor = NeonCyan,
                fontSizeSp = nameFontSize
            )

            Spacer(modifier = Modifier.height(8.dp))

            SplashNameWord(
                text = "ŞERİF",
                progress = word2Progress.value,
                glowColor = NeonMagenta,
                fontSizeSp = nameFontSize
            )

            Spacer(modifier = Modifier.height(8.dp))

            SplashNameWord(
                text = "ÖZBAYSAR",
                progress = word3Progress.value,
                glowColor = NeonAmber,
                fontSizeSp = nameFontSize
            )

            Spacer(modifier = Modifier.height(22.dp))

            // Bottom glowing bar
            Box(
                modifier = Modifier
                    .width((200 * accentLineProgress.value).dp)
                    .height(3.dp)
                    .background(
                        brush = Brush.horizontalGradient(listOf(NeonMagenta, NeonCyan, NeonAmber)),
                        shape = RoundedCornerShape(50)
                    )
            )
        }
    }
}

@Composable
private fun SplashNameWord(
    text: String,
    progress: Float,
    glowColor: Color,
    fontSizeSp: androidx.compose.ui.unit.TextUnit
) {
    Text(
        text = text,
        style = TextStyle(
            fontFamily = DisplayFontFamily,
            fontWeight = FontWeight.ExtraBold,
            fontSize = fontSizeSp,
            letterSpacing = 4.sp,
            textAlign = TextAlign.Center,
            color = PureIceText,
            shadow = Shadow(
                color = glowColor.copy(alpha = 0.85f * progress),
                offset = Offset.Zero,
                blurRadius = 26f
            )
        ),
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                alpha = progress
                translationY = (1f - progress) * 34f
                scaleX = 0.82f + 0.18f * progress
                scaleY = 0.82f + 0.18f * progress
            }
    )
}
