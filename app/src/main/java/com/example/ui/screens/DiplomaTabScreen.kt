package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.RouteCompletionEntity
import com.example.model.JournalStats
import com.example.model.RoutesCatalog
import com.example.ui.theme.AmberBright
import com.example.ui.theme.AmberGold
import com.example.ui.theme.AmberLight
import com.example.ui.theme.AmberSubtleBorder
import com.example.ui.theme.ForestBg
import com.example.ui.theme.ForestGreenButton
import com.example.ui.theme.ForestSurface
import com.example.ui.theme.InkMain
import com.example.ui.theme.InkMuted
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.ParchmentBrown
import com.example.ui.theme.ParchmentGoldTint
import com.example.ui.theme.ParchmentInk
import com.example.ui.theme.ParchmentWhite
import com.example.viewmodel.JournalDates
import java.io.File

@Composable
fun DiplomaTabScreen(
    stats: JournalStats,
    nowMs: Long,
    completions: Map<Int, RouteCompletionEntity>,
    onExportPdf: () -> Unit,
    modifier: Modifier = Modifier
) {
    val unlocked = nowMs >= JournalDates.DIPLOMA_UNLOCK_MS || stats.completedCount >= 12

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (!unlocked) {
            item(key = "diploma_locked") {
                val cd = JournalDates.countdownParts(JournalDates.DIPLOMA_UNLOCK_MS, nowMs)
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(ForestSurface.copy(alpha = 0.84f))
                        .border(1.dp, AmberSubtleBorder, RoundedCornerShape(24.dp))
                        .padding(26.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(64.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .background(AmberBright.copy(alpha = 0.15f))
                            .border(1.dp, AmberBright.copy(alpha = 0.35f), RoundedCornerShape(18.dp))
                    ) {
                        Icon(
                            Icons.Rounded.EmojiEvents,
                            contentDescription = null,
                            tint = AmberBright,
                            modifier = Modifier.size(34.dp)
                        )
                    }

                    Text(
                        text = "SILVESTR 31. 12. 2027",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.4.sp,
                        color = AmberBright
                    )
                    Text(
                        text = "Pamětní diplom 2027",
                        style = MaterialTheme.typography.headlineMedium,
                        color = InkMain,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "Váš společný pamětní list s fotkami ze všech výletů se slavnostně odemkne na Silvestra 2027 (nebo po splnění všech 12 tras).",
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkMuted,
                        textAlign = TextAlign.Center
                    )

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(ForestBg)
                            .border(1.dp, AmberGold.copy(alpha = 0.32f), RoundedCornerShape(16.dp))
                            .padding(horizontal = 18.dp, vertical = 10.dp)
                    ) {
                        Text(
                            text = "Do odemčení zbývá: ${cd.days} dní, ${cd.hours.toString().padStart(2, '0')} hod",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = AmberLight
                        )
                    }
                }
            }
        } else {
            item(key = "diploma_unlocked") {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    // Ornate golden parchment diploma card
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(18.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(28.dp))
                            .background(Brush.linearGradient(listOf(ParchmentWhite, ParchmentWhite, ParchmentGoldTint)))
                            .border(2.dp, AmberGold.copy(alpha = 0.78f), RoundedCornerShape(28.dp))
                            .padding(22.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "OFICIÁLNÍ PAMĚTNÍ LIST • 2027",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 1.8.sp,
                                color = ParchmentBrown
                            )
                            Text(
                                text = "Rok na značkách 2027",
                                style = MaterialTheme.typography.displaySmall,
                                color = ParchmentInk,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Uděluje se dvojici Radek & Lada za celoroční putování po krásách Česka a pohraničí.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF44403C),
                                textAlign = TextAlign.Center
                            )
                        }

                        HorizontalDivider(color = AmberGold.copy(alpha = 0.35f))

                        // 3 Stat Tiles
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            DiplomaStatTile(
                                label = "SPLNĚNO TRAS",
                                value = "${stats.completedCount} / 12",
                                bg = Color(0xB3FEF3C7),
                                border = AmberGold.copy(alpha = 0.45f),
                                labelColor = ParchmentBrown,
                                modifier = Modifier.weight(1f)
                            )
                            DiplomaStatTile(
                                label = "CELKEM KM",
                                value = "${stats.totalKm} km",
                                bg = Color(0xB3DCFCE7),
                                border = Color(0x6622C55E),
                                labelColor = Color(0xFF1E6B34),
                                modifier = Modifier.weight(1f)
                            )
                            DiplomaStatTile(
                                label = "HODNOST",
                                value = stats.currentRank.title,
                                bg = Color(0xB3FEF3C7),
                                border = AmberGold.copy(alpha = 0.45f),
                                labelColor = ParchmentBrown,
                                smallValue = true,
                                modifier = Modifier.weight(1f)
                            )
                        }

                        // 12-Month Photo Collage Grid (4x3)
                        val rows = RoutesCatalog.routes.chunked(4)
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            rows.forEach { rowRoutes ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    rowRoutes.forEach { route ->
                                        val photoFile = completions[route.month]?.photoPath
                                            ?.takeIf { it.isNotBlank() }
                                            ?.let { File(it) }

                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier
                                                .weight(1f)
                                                .aspectRatio(1f)
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(Color(0xFFF5F0E1))
                                                .border(1.dp, AmberGold.copy(alpha = 0.38f), RoundedCornerShape(12.dp))
                                        ) {
                                            if (photoFile != null && photoFile.exists()) {
                                                AsyncImage(
                                                    model = photoFile,
                                                    contentDescription = route.monthName,
                                                    contentScale = ContentScale.Crop,
                                                    modifier = Modifier.fillMaxSize()
                                                )
                                            } else {
                                                Text(
                                                    text = route.monthName,
                                                    fontFamily = JetBrainsMonoFontFamily,
                                                    fontSize = 9.5.sp,
                                                    color = Color(0xFF78716C),
                                                    textAlign = TextAlign.Center,
                                                    modifier = Modifier.padding(4.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        Text(
                            text = "Nastoupáno ↑ ${stats.totalElevation} m  •  ${stats.totalPoints} bodů  •  Průměr ${stats.avgRatingText} ★",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 10.5.sp,
                            color = Color(0xFF57534E),
                            textAlign = TextAlign.Center
                        )
                    }

                    // Export PDF Button
                    Button(
                        onClick = onExportPdf,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ForestGreenButton,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("export_diploma_pdf_button")
                    ) {
                        Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "Stáhnout pamětní diplom (PDF)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DiplomaStatTile(
    label: String,
    value: String,
    bg: Color,
    border: Color,
    labelColor: Color,
    smallValue: Boolean = false,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(bg)
            .border(1.dp, border, RoundedCornerShape(14.dp))
            .padding(vertical = 10.dp, horizontal = 6.dp)
    ) {
        Text(
            text = label,
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 8.5.sp,
            fontWeight = FontWeight.ExtraBold,
            color = labelColor,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = value,
            fontFamily = if (smallValue) MaterialTheme.typography.titleSmall.fontFamily else JetBrainsMonoFontFamily,
            fontSize = if (smallValue) 11.5.sp else 16.sp,
            fontWeight = FontWeight.ExtraBold,
            color = ParchmentInk,
            textAlign = TextAlign.Center,
            maxLines = 2
        )
    }
}
