package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.BadgeItem
import com.example.model.JournalStats
import com.example.ui.theme.AmberBright
import com.example.ui.theme.AmberGold
import com.example.ui.theme.AmberLight
import com.example.ui.theme.AmberSubtleBorder
import com.example.ui.theme.ForestBg
import com.example.ui.theme.ForestEmerald
import com.example.ui.theme.ForestEmeraldSoft
import com.example.ui.theme.ForestSurface
import com.example.ui.theme.InkLight
import com.example.ui.theme.InkMain
import com.example.ui.theme.InkMuted
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.KtcGreen

@Composable
fun StatsTabScreen(
    stats: JournalStats,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWide = maxWidth >= 560.dp
        val badgeCols = if (isWide) 2 else 1
        val badgeRows = stats.badges.chunked(badgeCols)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "stats_container") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(ForestSurface.copy(alpha = 0.84f))
                        .border(1.dp, AmberSubtleBorder, RoundedCornerShape(24.dp))
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "BILANCE ROKU 2027",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 1.sp,
                                color = AmberBright
                            )
                            Text(
                                text = "Statistiky & Odznaky",
                                style = MaterialTheme.typography.headlineMedium,
                                color = InkMain
                            )
                        }

                        Column(
                            horizontalAlignment = Alignment.End,
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .background(AmberBright.copy(alpha = 0.14f))
                                .border(1.dp, AmberBright.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = "CELKEM BODŮ",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = AmberLight
                            )
                            Text(
                                text = "${stats.totalPoints} b.",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = AmberBright
                            )
                        }
                    }

                    // 4 KPI Tiles (2x2 on phones, 4x1 on tablets)
                    if (isWide) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            KpiTile("SPLNĚNO TRAS", "${stats.completedCount}/12", InkMain, Modifier.weight(1f))
                            KpiTile("NACHOZENO", "${stats.totalKm} km", ForestEmeraldSoft, Modifier.weight(1f))
                            KpiTile("NASTOUPÁNO", "${stats.totalElevation} m", AmberBright, Modifier.weight(1f))
                            KpiTile("PRŮMĚR", "${stats.avgRatingText} ★", Color(0xFF7DD3FC), Modifier.weight(1f))
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                KpiTile("SPLNĚNO TRAS", "${stats.completedCount}/12", InkMain, Modifier.weight(1f))
                                KpiTile("NACHOZENO", "${stats.totalKm} km", ForestEmeraldSoft, Modifier.weight(1f))
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                KpiTile("NASTOUPÁNO", "${stats.totalElevation} m", AmberBright, Modifier.weight(1f))
                                KpiTile("PRŮMĚR", "${stats.avgRatingText} ★", Color(0xFF7DD3FC), Modifier.weight(1f))
                            }
                        }
                    }

                    // Featured Main Badge ("Rok na značkách")
                    val mainB = stats.mainBadge
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .background(
                                if (mainB.unlocked) {
                                    Brush.linearGradient(listOf(AmberBright.copy(alpha = 0.25f), ForestEmerald.copy(alpha = 0.22f)))
                                } else {
                                    Brush.linearGradient(listOf(ForestBg.copy(alpha = 0.90f), ForestBg.copy(alpha = 0.90f)))
                                }
                            )
                            .border(
                                width = 1.6.dp,
                                color = if (mainB.unlocked) AmberBright.copy(alpha = 0.85f) else AmberBright.copy(alpha = 0.38f),
                                shape = RoundedCornerShape(20.dp)
                            )
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(AmberBright.copy(alpha = 0.18f))
                                    .border(1.dp, AmberBright.copy(alpha = 0.50f), RoundedCornerShape(16.dp))
                            ) {
                                Text(text = mainB.icon, fontSize = 28.sp)
                            }
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "HLAVNÍ CELOROČNÍ ODZNAK",
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 9.5.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = AmberBright
                                    )
                                    Text(
                                        text = mainB.progressText,
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 10.5.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = AmberLight,
                                        modifier = Modifier
                                            .clip(CircleShape)
                                            .background(AmberBright.copy(alpha = 0.18f))
                                            .border(1.dp, AmberBright.copy(alpha = 0.4f), CircleShape)
                                            .padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = mainB.name,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = InkMain
                                )
                                Text(
                                    text = mainB.desc,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkMuted
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(CircleShape)
                                .background(Color.Black.copy(alpha = 0.50f))
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(mainB.progressFraction.coerceAtLeast(0.02f))
                                    .height(8.dp)
                                    .clip(CircleShape)
                                    .background(Brush.horizontalGradient(listOf(AmberGold, AmberBright, KtcGreen)))
                            )
                        }
                    }

                    // All 12 Tourist Badges
                    Text(
                        text = "Turistické odznaky",
                        style = MaterialTheme.typography.titleLarge,
                        color = InkMain
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        badgeRows.forEach { rowBadges ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                rowBadges.forEach { badge ->
                                    BadgeCard(badge = badge, modifier = Modifier.weight(1f))
                                }
                                if (rowBadges.size < badgeCols) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun KpiTile(
    label: String,
    value: String,
    valueColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0x9E0C1811))
            .border(1.dp, AmberGold.copy(alpha = 0.22f), RoundedCornerShape(16.dp))
            .padding(vertical = 12.dp, horizontal = 8.dp)
    ) {
        Text(
            text = label,
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 9.5.sp,
            fontWeight = FontWeight.Bold,
            color = InkLight
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = value,
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 19.sp,
            fontWeight = FontWeight.ExtraBold,
            color = valueColor
        )
    }
}

@Composable
private fun BadgeCard(
    badge: BadgeItem,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .alpha(if (badge.unlocked) 1f else 0.78f)
            .clip(RoundedCornerShape(18.dp))
            .background(
                if (badge.unlocked) ForestEmerald.copy(alpha = 0.14f) else ForestBg.copy(alpha = 0.72f)
            )
            .border(
                1.dp,
                if (badge.unlocked) ForestEmerald.copy(alpha = 0.42f) else Color.White.copy(alpha = 0.10f),
                RoundedCornerShape(18.dp)
            )
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (badge.unlocked) AmberBright.copy(alpha = 0.20f) else Color.White.copy(alpha = 0.06f))
                    .border(
                        1.dp,
                        if (badge.unlocked) AmberBright.copy(alpha = 0.42f) else Color.Transparent,
                        RoundedCornerShape(12.dp)
                    )
            ) {
                Text(text = badge.icon, fontSize = 22.sp)
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = badge.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = if (badge.unlocked) InkMain else InkMuted
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = badge.desc,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (badge.unlocked) InkMuted else InkLight
                )
            }
        }

        if (badge.progressFraction != null) {
            HorizontalDivider(color = Color.White.copy(alpha = 0.10f))
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Postup úrovní (4 / 8 / 12)",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = AmberBright
                    )
                    Text(
                        text = badge.progressLabel.orEmpty(),
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = InkMain
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(CircleShape)
                        .background(Color.Black.copy(alpha = 0.5f))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(badge.progressFraction.coerceAtLeast(0.02f))
                            .height(6.dp)
                            .clip(CircleShape)
                            .background(Brush.horizontalGradient(listOf(AmberGold, AmberBright, ForestEmerald)))
                    )
                }
            }
        }
    }
}
