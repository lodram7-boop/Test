package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.KtcColor
import com.example.model.OfflineSeed
import com.example.ui.theme.AmberBright
import com.example.ui.theme.AmberGold
import com.example.ui.theme.AmberLight
import com.example.ui.theme.ForestBg
import com.example.ui.theme.ForestEmerald
import com.example.ui.theme.ForestSurface
import com.example.ui.theme.ForestSurfaceSoft
import com.example.ui.theme.InkMuted
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.KtcBlue
import com.example.ui.theme.KtcGreen
import com.example.ui.theme.KtcRed
import com.example.ui.theme.KtcYellow
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

@Composable
fun ForestAtmosphereBackground(
    showTopoLayer: Boolean,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "topoTraveler")
    val progress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 22000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "travelerProgress"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF0B1710), Color(0xFF14261C), Color(0xFF0D1B13))
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            // Subtle ambient radial glows matching HTML
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0x26E5A900), Color.Transparent),
                    center = Offset(size.width * 0.18f, size.height * 0.12f),
                    radius = size.maxDimension * 0.45f
                ),
                radius = size.maxDimension * 0.45f,
                center = Offset(size.width * 0.18f, size.height * 0.12f)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0x3D237A3B), Color.Transparent),
                    center = Offset(size.width * 0.82f, size.height * 0.78f),
                    radius = size.maxDimension * 0.50f
                ),
                radius = size.maxDimension * 0.50f,
                center = Offset(size.width * 0.82f, size.height * 0.78f)
            )

            if (showTopoLayer) {
                val contourGold = Color(0x30E8D59E)
                val contourGreen = Color(0x2486EFAC)

                // Topographic contour ellipses top-left
                for (i in 1..4) {
                    val rx = size.width * (0.12f * i)
                    val ry = size.height * (0.06f * i)
                    drawOval(
                        color = contourGold,
                        topLeft = Offset(-rx * 0.35f, size.height * 0.34f - ry / 2f),
                        size = Size(rx * 1.6f, ry * 1.4f),
                        style = Stroke(width = 1.6f)
                    )
                }

                // Topographic contour ellipses bottom-right
                for (i in 1..4) {
                    val rx = size.width * (0.14f * i)
                    val ry = size.height * (0.07f * i)
                    drawOval(
                        color = contourGreen,
                        topLeft = Offset(size.width * 0.85f - rx * 0.8f, size.height * 0.70f - ry * 0.7f),
                        size = Size(rx * 1.5f, ry * 1.4f),
                        style = Stroke(width = 1.5f)
                    )
                }

                // Dashed hiking trail across canvas + animated golden traveler dot
                val path = Path().apply {
                    moveTo(-20f, size.height * 0.28f)
                    cubicTo(
                        size.width * 0.28f, size.height * 0.18f,
                        size.width * 0.52f, size.height * 0.42f,
                        size.width * 1.04f, size.height * 0.30f
                    )
                }
                drawPath(
                    path = path,
                    color = Color(0x45FDE047),
                    style = Stroke(
                        width = 2.6f,
                        cap = StrokeCap.Round,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 14f), 0f)
                    )
                )

                // Compute cubic bezier point at `progress`
                val t = progress
                val u = 1f - t
                val p0 = Offset(-20f, size.height * 0.28f)
                val p1 = Offset(size.width * 0.28f, size.height * 0.18f)
                val p2 = Offset(size.width * 0.52f, size.height * 0.42f)
                val p3 = Offset(size.width * 1.04f, size.height * 0.30f)

                val dotX = u * u * u * p0.x + 3 * u * u * t * p1.x + 3 * u * t * t * p2.x + t * t * t * p3.x
                val dotY = u * u * u * p0.y + 3 * u * u * t * p1.y + 3 * u * t * t * p2.y + t * t * t * p3.y
                val dotCenter = Offset(dotX, dotY)

                val edgeAlpha = when {
                    t < 0.08f -> t / 0.08f
                    t > 0.92f -> (1f - t) / 0.08f
                    else -> 1f
                }

                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0xFFFDE047).copy(alpha = 0.85f * edgeAlpha),
                            Color(0xFFE5A900).copy(alpha = 0.35f * edgeAlpha),
                            Color.Transparent
                        ),
                        center = dotCenter,
                        radius = 28f
                    ),
                    radius = 28f,
                    center = dotCenter
                )
                drawCircle(
                    color = Color(0xFFFEF08A).copy(alpha = edgeAlpha),
                    radius = 6f,
                    center = dotCenter
                )
            }
        }
    }
}

/**
 * Custom 4-quadrant vector emblem from the HTML header (green/gold/cyan/blue quadrants).
 */
@Composable
fun AppEmblemLogo(
    size: Dp = 42.dp,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(Color(0xFF243B2A))
            .border(1.5.dp, AmberBright.copy(alpha = 0.65f), CircleShape)
            .padding(2.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .clip(CircleShape)
        ) {
            val halfW = this.size.width / 2f
            val halfH = this.size.height / 2f
            drawRect(Color(0xFF237A3B), Offset(0f, 0f), Size(halfW, halfH))
            drawRect(Color(0xFFE5A900), Offset(halfW, 0f), Size(halfW, halfH))
            drawRect(Color(0xFF57B5E6), Offset(0f, halfH), Size(halfW, halfH))
            drawRect(Color(0xFF1D5BA6), Offset(halfW, halfH), Size(halfW, halfH))

            // White silhouettes: leaf, tower, ski, paddle
            val w = this.size.width
            val h = this.size.height
            // Top-left leaf/peak
            val leaf = Path().apply {
                moveTo(w * 0.46f, h * 0.14f)
                cubicTo(w * 0.30f, h * 0.15f, w * 0.26f, h * 0.30f, w * 0.32f, h * 0.46f)
                lineTo(w * 0.46f, h * 0.46f)
                close()
            }
            drawPath(leaf, Color.White)

            // Top-right lookout tower
            drawRect(Color.White, Offset(w * 0.54f, h * 0.16f), Size(w * 0.11f, h * 0.30f))
            drawRect(Color.White, Offset(w * 0.67f, h * 0.28f), Size(w * 0.16f, h * 0.18f))

            // Bottom-left ski + pole
            drawLine(
                color = Color.White,
                start = Offset(w * 0.40f, h * 0.56f),
                end = Offset(w * 0.28f, h * 0.86f),
                strokeWidth = w * 0.08f,
                cap = StrokeCap.Round
            )
            drawLine(
                color = Color.White,
                start = Offset(w * 0.34f, h * 0.64f),
                end = Offset(w * 0.18f, h * 0.74f),
                strokeWidth = w * 0.03f,
                cap = StrokeCap.Round
            )

            // Bottom-right paddle + wave
            drawLine(
                color = Color.White,
                start = Offset(w * 0.58f, h * 0.58f),
                end = Offset(w * 0.84f, h * 0.84f),
                strokeWidth = w * 0.045f,
                cap = StrokeCap.Round
            )
            drawCircle(Color.White, radius = w * 0.08f, center = Offset(w * 0.80f, h * 0.80f))
        }
    }
}

/**
 * Iconic Czech KČT hiking trail blaze (white / colored / white horizontal stripes).
 */
@Composable
fun KtcBlazeBadge(
    ktcColor: KtcColor,
    modifier: Modifier = Modifier
) {
    val middleColor = when (ktcColor) {
        KtcColor.RED -> KtcRed
        KtcColor.BLUE -> KtcBlue
        KtcColor.GREEN -> KtcGreen
        KtcColor.YELLOW -> KtcYellow
    }
    Column(
        modifier = modifier
            .size(width = 28.dp, height = 21.dp)
            .clip(RoundedCornerShape(5.dp))
            .border(1.2.dp, Color(0x401C1917), RoundedCornerShape(5.dp))
    ) {
        Box(modifier = Modifier.fillMaxWidth().weight(1f).background(Color.White))
        Box(modifier = Modifier.fillMaxWidth().weight(1.2f).background(middleColor))
        Box(modifier = Modifier.fillMaxWidth().weight(1f).background(Color.White))
    }
}

@Composable
fun WaxSealDisc(
    size: Dp = 104.dp,
    starScale: Float = 1f,
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(
                Brush.radialGradient(
                    colors = listOf(Color(0xFFF7D788), Color(0xFFC9963B), Color(0xFF8A601B)),
                    center = Offset(30f, 30f)
                )
            )
            .border(5.dp, AmberGold.copy(alpha = 0.25f), CircleShape)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(size * 0.72f)
                .clip(CircleShape)
                .border(1.8.dp, Color(0x59451A03), CircleShape)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                FourPointStarIcon(
                    size = (size * 0.34f) * starScale,
                    color = Color(0xE6451A03)
                )
                Text(
                    text = "2027",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 10.sp,
                    letterSpacing = 1.5.sp,
                    color = Color(0xD9451A03)
                )
            }
        }
    }
}

@Composable
fun FourPointStarIcon(
    size: Dp,
    color: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val path = Path().apply {
            moveTo(w * 0.50f, h * 0.04f)
            lineTo(w * 0.62f, h * 0.38f)
            lineTo(w * 0.96f, h * 0.50f)
            lineTo(w * 0.62f, h * 0.62f)
            lineTo(w * 0.50f, h * 0.96f)
            lineTo(w * 0.38f, h * 0.62f)
            lineTo(w * 0.04f, h * 0.50f)
            lineTo(w * 0.38f, h * 0.38f)
            close()
        }
        drawPath(path, color = color)
    }
}

@Composable
fun InkStampBadge(
    dateText: String,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .rotate(-7f)
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xECFCFBF9))
            .border(2.dp, Color(0xFF1E6B34), RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = "SPLNĚNO",
            fontFamily = JetBrainsMonoFontFamily,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 9.sp,
            color = Color(0xFF1E6B34),
            lineHeight = 11.sp
        )
        if (dateText.isNotBlank()) {
            Text(
                text = dateText,
                fontFamily = JetBrainsMonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 8.5.sp,
                color = Color(0xFF1E6B34),
                lineHeight = 10.sp
            )
        }
    }
}

/**
 * Custom Compose Canvas vector trail preview + elevation profile (used for Offline Map and Blind Map!).
 */
@Composable
fun VectorTrailMapCanvas(
    offlineSeed: OfflineSeed,
    isBlindMap: Boolean,
    showElevationProfile: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(ForestBg)
            .border(1.dp, if (isBlindMap) AmberBright.copy(alpha = 0.35f) else Color.White.copy(alpha = 0.14f), RoundedCornerShape(16.dp))
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(if (showElevationProfile) 156.dp else 124.dp)
                .padding(14.dp)
        ) {
            // Subtle contour grid
            val gridColor = Color.White.copy(alpha = 0.06f)
            for (i in 1..3) {
                val y = size.height * (i / 4f)
                drawLine(gridColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 1f)
            }
            for (i in 1..4) {
                val x = size.width * (i / 5f)
                drawLine(gridColor, Offset(x, 0f), Offset(x, size.height), strokeWidth = 1f)
            }

            // Soft topo ellipses
            drawOval(
                color = AmberGold.copy(alpha = 0.12f),
                topLeft = Offset(size.width * 0.15f, size.height * 0.15f),
                size = Size(size.width * 0.50f, size.height * 0.55f),
                style = Stroke(1.3f)
            )
            drawOval(
                color = ForestEmerald.copy(alpha = 0.12f),
                topLeft = Offset(size.width * 0.42f, size.height * 0.28f),
                size = Size(size.width * 0.48f, size.height * 0.58f),
                style = Stroke(1.3f)
            )

            val pts = offlineSeed.normalizedPoints
            if (pts.size >= 2) {
                val trailPath = Path()
                pts.forEachIndexed { idx, (nx, ny) ->
                    val px = nx * size.width
                    val py = ny * size.height
                    if (idx == 0) trailPath.moveTo(px, py) else trailPath.lineTo(px, py)
                }

                val strokeColor = if (isBlindMap) AmberBright else KtcGreen
                // Glow underline
                drawPath(
                    path = trailPath,
                    color = strokeColor.copy(alpha = 0.28f),
                    style = Stroke(width = 11f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                )
                // Main crisp trail line
                drawPath(
                    path = trailPath,
                    color = strokeColor,
                    style = Stroke(
                        width = 4.5f,
                        cap = StrokeCap.Round,
                        join = StrokeJoin.Round,
                        pathEffect = if (isBlindMap) PathEffect.dashPathEffect(floatArrayOf(12f, 10f), 0f) else null
                    )
                )

                // Start & End markers
                val start = Offset(pts.first().first * size.width, pts.first().second * size.height)
                val end = Offset(pts.last().first * size.width, pts.last().second * size.height)
                drawCircle(Color.White, radius = 7f, center = start)
                drawCircle(KtcGreen, radius = 4.5f, center = start)
                drawCircle(Color.White, radius = 7f, center = end)
                drawCircle(KtcRed, radius = 4.5f, center = end)
            }
        }

        if (showElevationProfile && offlineSeed.profileMeters.size >= 2) {
            val minM = offlineSeed.profileMeters.minOrNull() ?: 0
            val maxM = offlineSeed.profileMeters.maxOrNull() ?: 100
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ForestSurface)
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Výškový profil (Offline)",
                        style = MaterialTheme.typography.bodySmall,
                        color = AmberBright,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "min $minM m – max $maxM m",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        color = InkMuted
                    )
                }
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                ) {
                    val values = offlineSeed.profileMeters
                    val span = (maxM - minM).coerceAtLeast(10).toFloat()
                    val areaPath = Path()
                    val linePath = Path()
                    values.forEachIndexed { idx, meters ->
                        val x = size.width * (idx.toFloat() / (values.size - 1).coerceAtLeast(1))
                        val normY = 1f - ((meters - minM) / span)
                        val y = 4f + normY * (size.height - 8f)
                        if (idx == 0) {
                            areaPath.moveTo(x, size.height)
                            areaPath.lineTo(x, y)
                            linePath.moveTo(x, y)
                        } else {
                            areaPath.lineTo(x, y)
                            linePath.lineTo(x, y)
                        }
                    }
                    areaPath.lineTo(size.width, size.height)
                    areaPath.close()
                    drawPath(
                        path = areaPath,
                        brush = Brush.verticalGradient(
                            colors = listOf(ForestEmerald.copy(alpha = 0.36f), Color.Transparent)
                        )
                    )
                    drawPath(
                        path = linePath,
                        color = ForestEmerald,
                        style = Stroke(width = 3f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                    )
                }
            }
        }
    }
}

private data class ConfettiParticle(
    val xFraction: Float,
    val startYOffset: Float,
    val speed: Float,
    val drift: Float,
    val size: Float,
    val color: Color,
    val rotationSpeed: Float
)

/**
 * Celebratory confetti overlay triggered by burstId increments or continuous display.
 */
@Composable
fun ConfettiOverlay(
    continuous: Boolean = false,
    burstId: Int = 0,
    modifier: Modifier = Modifier
) {
    val colors = remember {
        listOf(AmberBright, AmberGold, KtcGreen, KtcBlue, KtcRed, Color(0xFFFFFBEB))
    }
    val particles = remember {
        List(78) { i ->
            val rng = Random(i * 97 + 13)
            ConfettiParticle(
                xFraction = rng.nextFloat(),
                startYOffset = -rng.nextFloat() * 0.9f,
                speed = 0.35f + rng.nextFloat() * 0.55f,
                drift = -0.08f + rng.nextFloat() * 0.16f,
                size = 7f + rng.nextFloat() * 7f,
                color = colors[i % colors.size],
                rotationSpeed = -180f + rng.nextFloat() * 360f
            )
        }
    }

    if (continuous) {
        val inf = rememberInfiniteTransition(label = "continuousConfetti")
        val t by inf.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(tween(4200, easing = LinearEasing)),
            label = "confettiTick"
        )
        Canvas(modifier = modifier.fillMaxSize()) {
            particles.forEach { p ->
                val yFrac = ((p.startYOffset + t * (1.2f + p.speed)) % 1.25f)
                val xFrac = (p.xFraction + sin((t * 2f * PI + p.drift * 20f)).toFloat() * 0.03f)
                val cx = xFrac * size.width
                val cy = yFrac * size.height
                rotate(degrees = t * p.rotationSpeed * 2f, pivot = Offset(cx, cy)) {
                    drawRect(
                        color = p.color,
                        topLeft = Offset(cx - p.size / 2f, cy - p.size * 0.32f),
                        size = Size(p.size, p.size * 0.64f)
                    )
                }
            }
        }
    } else if (burstId > 0) {
        var progress by remember(burstId) { mutableFloatStateOf(0f) }
        LaunchedEffect(burstId) {
            progress = 0f
            val steps = 65
            for (s in 1..steps) {
                progress = s.toFloat() / steps
                delay(28L)
            }
            progress = 1.2f
        }
        if (progress < 1.15f) {
            val alpha = (1f - ((progress - 0.7f) / 0.35f).coerceIn(0f, 1f))
            Canvas(modifier = modifier.fillMaxSize()) {
                particles.forEach { p ->
                    val yFrac = (p.startYOffset * 0.35f + progress * (0.95f + p.speed))
                    val xFrac = (p.xFraction + p.drift * progress * 1.4f)
                    val cx = xFrac * size.width
                    val cy = yFrac * size.height
                    if (cy in -20f..(size.height + 20f)) {
                        rotate(degrees = progress * p.rotationSpeed * 2.5f, pivot = Offset(cx, cy)) {
                            drawRect(
                                color = p.color.copy(alpha = alpha),
                                topLeft = Offset(cx - p.size / 2f, cy - p.size * 0.35f),
                                size = Size(p.size, p.size * 0.7f)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StarrySkyLayer(modifier: Modifier = Modifier) {
    val stars = remember {
        List(38) { idx ->
            val rng = Random(idx * 41 + 7)
            Triple(rng.nextFloat(), rng.nextFloat(), 1.5f + rng.nextFloat() * 2.4f)
        }
    }
    val inf = rememberInfiniteTransition(label = "stars")
    val phase by inf.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(4600, easing = LinearEasing)),
        label = "starTwinkle"
    )
    Canvas(modifier = modifier.fillMaxSize()) {
        stars.forEachIndexed { idx, (xf, yf, r) ->
            val a = 0.25f + 0.65f * ((sin(phase + idx * 0.8f) + 1f) / 2f)
            drawCircle(
                color = Color(0xFFFEF3C7).copy(alpha = a),
                radius = r,
                center = Offset(xf * size.width, yf * size.height)
            )
        }
    }
}

@Composable
fun FloatingPulseModifier(amplitudeDp: Float = 6f): Float {
    val inf = rememberInfiniteTransition(label = "floatY")
    val y by inf.animateFloat(
        initialValue = -amplitudeDp,
        targetValue = amplitudeDp,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "floatOffset"
    )
    return y
}
