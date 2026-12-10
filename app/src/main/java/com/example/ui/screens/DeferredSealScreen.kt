package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.example.ui.theme.ForestEmeraldSoft
import com.example.ui.theme.InkMain
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.viewmodel.JournalDates
import kotlinx.coroutines.delay

@Composable
fun DeferredSealScreen(
    nowMs: Long,
    isBreaking: Boolean,
    onBreakSeal: () -> Unit,
    onOpenTimeSimulator: () -> Unit,
    modifier: Modifier = Modifier
) {
    val clockBadge = JournalDates.formatCzechDateTime(nowMs)
    val floatY = FloatingPulseModifier(amplitudeDp = 6f)

    val portalProgress by animateFloatAsState(
        targetValue = if (isBreaking) 1f else 0f,
        animationSpec = tween(durationMillis = 3100, easing = FastOutSlowInEasing),
        label = "deferredSealPortal"
    )

    var countdownNum by remember(isBreaking) { mutableIntStateOf(3) }
    LaunchedEffect(isBreaking) {
        if (isBreaking) {
            countdownNum = 3
            delay(1000L)
            countdownNum = 2
            delay(1000L)
            countdownNum = 1
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        StarrySkyLayer()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header row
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
                            .background(ForestEmerald)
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
                    modifier = Modifier.testTag("deferred_test_button")
                ) {
                    Icon(Icons.Rounded.Schedule, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.size(6.dp))
                    Text("Test", style = MaterialTheme.typography.labelLarge)
                }
            }

            // Center celebration card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 480.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(22.dp)
            ) {
                WaxSealDisc(
                    size = 122.dp,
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
                            .background(ForestEmerald.copy(alpha = 0.15f))
                            .border(1.dp, ForestEmerald.copy(alpha = 0.42f), CircleShape)
                            .padding(horizontal = 14.dp, vertical = 5.dp)
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = ForestEmeraldSoft, modifier = Modifier.size(14.dp))
                        Text(
                            text = "ROK 2027 JE TADY!",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 1.6.sp,
                            color = ForestEmeraldSoft
                        )
                    }

                    Text(
                        text = "Šťastný nový rok,\nRadku a Lado",
                        style = MaterialTheme.typography.displaySmall,
                        color = InkMain,
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = "Čas už nazrál — zlatá pečeť vašeho společného dobrodružství na rok 2027 je připravená k prolomení.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFD1FAE5).copy(alpha = 0.88f),
                        textAlign = TextAlign.Center
                    )
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Button(
                        onClick = onBreakSeal,
                        enabled = !isBreaking,
                        contentPadding = PaddingValues(0.dp),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .testTag("break_seal_button")
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(listOf(AmberGold, AmberBright, AmberGold))
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = Color(0xFF1C1405))
                                Text(
                                    text = "Prolomit pečeť & odhalit rok 2027",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF1C1405)
                                )
                            }
                        }
                    }
                    Text(
                        text = "Klepnutím spustíte novoroční odhalení vašeho překvapení",
                        style = MaterialTheme.typography.bodySmall,
                        color = ForestEmeraldSoft.copy(alpha = 0.65f),
                        textAlign = TextAlign.Center
                    )
                }
            }

            Text(
                text = "Zapečetěný dar 2027 • Radek & Lada",
                style = MaterialTheme.typography.bodySmall,
                color = ForestEmeraldSoft.copy(alpha = 0.45f),
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        // Animated breaking star portal
        if (isBreaking) {
            val auraAlpha = ((portalProgress - 0.25f) / 0.72f).coerceIn(0f, 1f)
            val starScale = 1f + portalProgress * 8.5f
            val starColor = lerp(Color(0xFF451A03), Color(0xFFFFFBEB), portalProgress)
            val numColor = lerp(AmberLight, Color(0xFF14261C), auraAlpha)

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                Color.White.copy(alpha = auraAlpha),
                                Color(0xFFFFFDF5).copy(alpha = auraAlpha * 0.95f),
                                Color(0xFFFEF9C3).copy(alpha = auraAlpha * 0.90f)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                FourPointStarIcon(
                    size = 90.dp,
                    color = starColor,
                    modifier = Modifier
                        .scale(starScale)
                        .rotate(portalProgress * 90f)
                )
                Text(
                    text = countdownNum.toString(),
                    fontFamily = JetBrainsMonoFontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 96.sp,
                    color = numColor
                )
            }
        }
    }
}
