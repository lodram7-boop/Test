package com.example.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.FloatingPulseModifier
import com.example.ui.components.FourPointStarIcon
import com.example.ui.components.StarrySkyLayer
import com.example.ui.components.WaxSealDisc
import com.example.ui.theme.AmberBright
import com.example.ui.theme.AmberGold
import com.example.ui.theme.AmberLight
import com.example.ui.theme.ForestEmerald
import com.example.ui.theme.ForestSurface
import com.example.ui.theme.InkMain
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.viewmodel.JournalDates

@Composable
fun MysteryScreen(
    nowMs: Long,
    onOpenTimeSimulator: () -> Unit,
    modifier: Modifier = Modifier
) {
    val countdown = JournalDates.countdownParts(JournalDates.NEW_YEAR_2027_MS, nowMs)
    val clockBadge = JournalDates.formatCzechDateTime(nowMs)
    val showClue = nowMs >= JournalDates.PRE_REVEAL_MS

    val final15Active = countdown.diffMs in 1L..15_000L
    val final10Progress = if (countdown.diffMs in 1L..10_000L) {
        ((10_000L - countdown.diffMs) / 10_000f).coerceIn(0f, 1f)
    } else 0f

    val animatedPortalProgress by animateFloatAsState(
        targetValue = final10Progress,
        animationSpec = tween(durationMillis = 900, easing = LinearEasing),
        label = "midnightPortal"
    )
    val floatY = FloatingPulseModifier(amplitudeDp = 5f)

    Box(modifier = modifier.fillMaxSize()) {
        StarrySkyLayer()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top bar with clock badge + Test button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 560.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(AmberBright)
                    )
                    Text(
                        text = clockBadge,
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        color = AmberLight,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color.Black.copy(alpha = 0.38f))
                            .border(1.dp, AmberGold.copy(alpha = 0.28f), CircleShape)
                            .padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }

                Button(
                    onClick = onOpenTimeSimulator,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White.copy(alpha = 0.12f),
                        contentColor = AmberLight
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.testTag("mystery_test_button")
                ) {
                    Icon(Icons.Rounded.Schedule, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.size(6.dp))
                    Text("Test", style = MaterialTheme.typography.labelLarge)
                }
            }

            Spacer(Modifier.height(18.dp))

            // Center content
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                WaxSealDisc(
                    size = 108.dp,
                    modifier = Modifier.offset(y = floatY.dp)
                )

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(AmberBright.copy(alpha = 0.15f))
                            .border(1.dp, AmberBright.copy(alpha = 0.35f), CircleShape)
                            .padding(horizontal = 14.dp, vertical = 5.dp)
                    ) {
                        Icon(Icons.Rounded.Explore, contentDescription = null, tint = AmberLight, modifier = Modifier.size(14.dp))
                        Text(
                            text = "ZAPEČETĚNÝ DAR • 2027",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 1.6.sp,
                            color = AmberLight
                        )
                    }

                    Text(
                        text = "Veselé Vánoce,\nRadku a Lado",
                        style = MaterialTheme.typography.displaySmall,
                        color = InkMain,
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = "Pod touto pečetí se skrývá vaše společné dobrodružství na celý příští rok. První brána se otevře přesně se silvestrovskou půlnocí.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFD1FAE5).copy(alpha = 0.85f),
                        textAlign = TextAlign.Center
                    )
                }

                // Glass Countdown Box
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .alpha(if (final15Active) 0.15f else 1f)
                        .clip(RoundedCornerShape(24.dp))
                        .background(ForestSurface.copy(alpha = 0.82f))
                        .border(1.dp, AmberGold.copy(alpha = 0.35f), RoundedCornerShape(24.dp))
                        .padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "DO PROLOMENÍ PEČETI ZBÝVÁ",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 10.sp,
                        letterSpacing = 1.8.sp,
                        fontWeight = FontWeight.Bold,
                        color = AmberBright
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CountdownTile(countdown.days, "Dní", highlight = false, modifier = Modifier.weight(1f))
                        CountdownTile(countdown.hours, "Hodin", highlight = false, modifier = Modifier.weight(1f))
                        CountdownTile(countdown.mins, "Minut", highlight = false, modifier = Modifier.weight(1f))
                        CountdownTile(countdown.secs, "Sekund", highlight = true, modifier = Modifier.weight(1f))
                    }

                    Text(
                        text = "1. 1. 2027 • 00:00:00",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        color = Color(0xFFA7F3D0).copy(alpha = 0.7f)
                    )
                }

                // Dec 30 clue card or waiting notice
                if (showClue) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .background(ForestSurface.copy(alpha = 0.86f))
                            .border(1.dp, AmberBright.copy(alpha = 0.42f), RoundedCornerShape(18.dp))
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = AmberBright, modifier = Modifier.size(15.dp))
                                Text(
                                    text = "PRVNÍ INDICIE PRO LEDEN 2027",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = AmberBright
                                )
                            }
                            Text(
                                text = "30. 12. 2026",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 10.sp,
                                color = AmberLight.copy(alpha = 0.8f)
                            )
                        }
                        Text(
                            text = "Zimní hřeben pískovcových skal, kaple na půdorysu hvězdy a výhled až na zasněžené Krkonoše…",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFFD1FAE5)
                        )
                    }
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.Black.copy(alpha = 0.28f))
                            .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(16.dp))
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    ) {
                        Text(
                            text = "První vizuální nápověda se objeví 30. prosince 2026.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFA7F3D0).copy(alpha = 0.72f),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            Spacer(Modifier.height(18.dp))

            Text(
                text = "Vraťte se na Silvestra o půlnoci nebo vyzkoušejte Test v pravém horním rohu.",
                style = MaterialTheme.typography.bodySmall,
                color = ForestEmerald.copy(alpha = 0.55f),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        // Dramatic final 15s floating seconds + final 10s star portal glow!
        if (final15Active) {
            val secDisplay = ((countdown.diffMs + 999L) / 1000L).toInt().coerceIn(1, 15)
            val auraAlpha = ((animatedPortalProgress - 0.30f) / 0.65f).coerceIn(0f, 1f)
            val starScale = 1f + animatedPortalProgress * 7.5f
            val starColor = lerp(Color(0xFF451A03), Color(0xFFFFFBEB), animatedPortalProgress)
            val numColor = lerp(AmberLight, Color(0xFF14261C), auraAlpha)

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                Color.White.copy(alpha = auraAlpha),
                                Color(0xFFFFFDF5).copy(alpha = auraAlpha * 0.94f),
                                Color(0xFFFEF9C3).copy(alpha = auraAlpha * 0.88f)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (animatedPortalProgress > 0f) {
                    FourPointStarIcon(
                        size = 86.dp,
                        color = starColor,
                        modifier = Modifier
                            .scale(starScale)
                            .rotate(animatedPortalProgress * 95f)
                    )
                }
                Text(
                    text = secDisplay.toString(),
                    fontFamily = JetBrainsMonoFontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 96.sp,
                    color = numColor
                )
            }
        }
    }
}

@Composable
private fun CountdownTile(
    value: Int,
    label: String,
    highlight: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color.Black.copy(alpha = 0.42f))
            .border(
                1.dp,
                if (highlight) AmberBright.copy(alpha = 0.38f) else AmberGold.copy(alpha = 0.22f),
                RoundedCornerShape(16.dp)
            )
            .padding(vertical = 12.dp, horizontal = 4.dp)
    ) {
        Text(
            text = value.toString().padStart(2, '0'),
            fontFamily = JetBrainsMonoFontFamily,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 26.sp,
            color = if (highlight) AmberBright else InkMain
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = label.uppercase(),
            fontSize = 9.5.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.8.sp,
            color = AmberLight.copy(alpha = 0.72f)
        )
    }
}
