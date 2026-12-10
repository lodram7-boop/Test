package com.example.ui.screens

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Air
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Place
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.RouteCompletionEntity
import com.example.model.ActiveRouteView
import com.example.model.JournalConstants
import com.example.model.JournalStats
import com.example.model.RouteStatus
import com.example.model.RoutesCatalog
import com.example.ui.components.InkStampBadge
import com.example.ui.components.KtcBlazeBadge
import com.example.ui.components.VectorTrailMapCanvas
import com.example.ui.theme.AmberBright
import com.example.ui.theme.AmberGold
import com.example.ui.theme.AmberLight
import com.example.ui.theme.AmberSubtleBorder
import com.example.ui.theme.AugustBorder
import com.example.ui.theme.AugustCardBottom
import com.example.ui.theme.AugustCardTop
import com.example.ui.theme.CaveatFontFamily
import com.example.ui.theme.ForestBg
import com.example.ui.theme.ForestEmerald
import com.example.ui.theme.ForestEmeraldSoft
import com.example.ui.theme.ForestSurface
import com.example.ui.theme.InkLight
import com.example.ui.theme.InkMain
import com.example.ui.theme.InkMuted
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.KtcBlue
import com.example.ui.theme.KtcGreen
import com.example.ui.theme.KtcRed
import com.example.ui.theme.KtcYellow
import com.example.ui.theme.Q1Border
import com.example.ui.theme.Q1CardBottom
import com.example.ui.theme.Q1CardTop
import com.example.ui.theme.Q2Border
import com.example.ui.theme.Q2CardBottom
import com.example.ui.theme.Q2CardTop
import com.example.ui.theme.Q3Border
import com.example.ui.theme.Q3CardBottom
import com.example.ui.theme.Q3CardTop
import com.example.ui.theme.Q4Border
import com.example.ui.theme.Q4CardBottom
import com.example.ui.theme.Q4CardTop
import com.example.viewmodel.JournalDates
import com.example.viewmodel.JournalUiState
import java.io.File

@Composable
fun RoutesTabScreen(
    uiState: JournalUiState,
    stats: JournalStats,
    onOpenRoute: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val activeViews = uiState.activeRoutesViews
    val activeRoute = activeViews.firstOrNull { uiState.routeStatus(it.month) == RouteStatus.ACTIVE }
    val teaserRoute = activeViews.firstOrNull { uiState.routeStatus(it.month) == RouteStatus.UPCOMING_TEASER }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val columns = when {
            maxWidth >= 860.dp -> 3
            maxWidth >= 560.dp -> 2
            else -> 1
        }
        val chunkedRoutes = activeViews.chunked(columns)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // 1. Journal Summary Card
            item(key = "summary_card") {
                JournalSummaryCard(stats = stats)
            }

            // 2. Hero Banner (Active month or Blind map teaser)
            if (activeRoute != null || teaserRoute != null) {
                item(key = "hero_banner") {
                    if (activeRoute != null) {
                        ActiveRouteHeroBanner(
                            route = activeRoute,
                            onOpen = { onOpenRoute(activeRoute.month) }
                        )
                    } else if (teaserRoute != null) {
                        val used = uiState.guesses[teaserRoute.month]?.attemptsUsed ?: 0
                        val left = (JournalConstants.MAX_GUESS_ATTEMPTS - used).coerceAtLeast(0)
                        TeaserHeroBanner(
                            route = teaserRoute,
                            attemptsLeft = left,
                            onOpen = { onOpenRoute(teaserRoute.month) }
                        )
                    }
                }
            }

            // 3. Responsive 1/2/3-column grid of all 12 monthly cards
            items(
                count = chunkedRoutes.size,
                key = { rowIdx -> "row_$rowIdx" }
            ) { rowIdx ->
                val rowItems = chunkedRoutes[rowIdx]
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    rowItems.forEach { routeView ->
                        val status = uiState.routeStatus(routeView.month)
                        val comp = uiState.completions[routeView.month]
                        val used = uiState.guesses[routeView.month]?.attemptsUsed ?: 0
                        val left = (JournalConstants.MAX_GUESS_ATTEMPTS - used).coerceAtLeast(0)
                        MonthRouteCard(
                            route = routeView,
                            status = status,
                            completion = comp,
                            nowMs = uiState.nowMs,
                            firstHalfCompleted = uiState.firstHalfCompletedCount(),
                            guessAttemptsLeft = left,
                            onClick = { onOpenRoute(routeView.month) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    repeat(columns - rowItems.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun JournalSummaryCard(stats: JournalStats) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(ForestSurface.copy(alpha = 0.84f))
            .border(1.dp, AmberSubtleBorder, RoundedCornerShape(24.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(ForestEmerald.copy(alpha = 0.15f))
                        .border(1.dp, ForestEmerald.copy(alpha = 0.30f), RoundedCornerShape(16.dp))
                ) {
                    Text(text = stats.currentRank.icon, fontSize = 22.sp)
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Text(
                            text = "TURISTICKÝ DENÍK",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 9.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 0.8.sp,
                            color = InkMuted
                        )
                        Text(
                            text = "• Radek & Lada",
                            fontFamily = CaveatFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = AmberBright
                        )
                    }
                    Text(
                        text = stats.currentRank.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = InkMain,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SummaryMiniStatPill(
                    label = "SPLNĚNO",
                    value = "${stats.completedCount} / 12",
                    bg = ForestEmerald.copy(alpha = 0.14f),
                    border = ForestEmerald.copy(alpha = 0.28f),
                    labelColor = ForestEmeraldSoft,
                    valueColor = InkMain
                )
                SummaryMiniStatPill(
                    label = "BODY",
                    value = "${stats.totalPoints} b.",
                    bg = AmberBright.copy(alpha = 0.14f),
                    border = AmberBright.copy(alpha = 0.32f),
                    labelColor = AmberLight,
                    valueColor = AmberBright
                )
            }
        }

        // Rainbow trail progress bar
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(CircleShape)
                    .background(Color.Black.copy(alpha = 0.42f))
                    .border(1.dp, Color.White.copy(alpha = 0.10f), CircleShape)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(stats.rankProgressFraction.coerceAtLeast(0.02f))
                        .height(10.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.horizontalGradient(listOf(KtcGreen, KtcYellow, KtcRed, KtcBlue))
                        )
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Nachozeno ${stats.totalKm} km",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 11.sp,
                    color = InkMuted
                )
                Text(
                    text = if (stats.nextRank != null) {
                        "Další hodnost (${stats.nextRank.title}) za ${stats.nextRank.minPoints - stats.totalPoints} b."
                    } else {
                        "Nejvyšší hodnost dosažena!"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = InkMuted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun SummaryMiniStatPill(
    label: String,
    value: String,
    bg: Color,
    border: Color,
    labelColor: Color,
    valueColor: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .background(bg)
            .border(1.dp, border, RoundedCornerShape(14.dp))
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Text(
            text = label,
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 8.5.sp,
            fontWeight = FontWeight.ExtraBold,
            color = labelColor
        )
        Text(
            text = value,
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = valueColor
        )
    }
}

@Composable
private fun ActiveRouteHeroBanner(
    route: ActiveRouteView,
    onOpen: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(listOf(Color(0xFF193324), Color(0xFF112218))))
            .border(1.2.dp, ForestEmerald.copy(alpha = 0.42f), RoundedCornerShape(24.dp))
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier
                .clip(CircleShape)
                .background(ForestEmerald.copy(alpha = 0.18f))
                .border(1.dp, ForestEmerald.copy(alpha = 0.42f), CircleShape)
                .padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .clip(CircleShape)
                    .background(ForestEmerald)
            )
            Text(
                text = "AKTUÁLNÍ VÝZVA • ${route.monthName.uppercase()} 2027",
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 10.sp,
                fontWeight = FontWeight.ExtraBold,
                color = ForestEmeraldSoft
            )
        }

        Text(
            text = route.title,
            style = MaterialTheme.typography.headlineSmall,
            color = InkMain
        )

        Text(
            text = "${route.region}  •  ${route.distanceKm} km  •  ↑ ${route.elevationM} m",
            style = MaterialTheme.typography.bodySmall,
            color = InkMuted
        )

        Button(
            onClick = onOpen,
            contentPadding = PaddingValues(0.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("hero_open_route_button")
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Brush.horizontalGradient(listOf(AmberGold, AmberBright, AmberGold))),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Otevřít trasu",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF1C1405)
                    )
                    Icon(
                        Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = Color(0xFF1C1405),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun TeaserHeroBanner(
    route: ActiveRouteView,
    attemptsLeft: Int,
    onOpen: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(ForestSurface.copy(alpha = 0.88f))
            .border(1.2.dp, AmberBright.copy(alpha = 0.44f), RoundedCornerShape(24.dp))
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "SLEPÁ MAPA ODEMČENA • ${route.monthName.uppercase()} 2027",
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 10.sp,
            fontWeight = FontWeight.ExtraBold,
            color = AmberBright
        )
        Text(
            text = "Uhodnete oblast pro ${route.monthName.lowercase()}?",
            style = MaterialTheme.typography.titleLarge,
            color = InkMain
        )
        Text(
            text = "Zbývá pokusů: $attemptsLeft z ${JournalConstants.MAX_GUESS_ATTEMPTS}. Uhodnutím odemknete trasu předčasně!",
            style = MaterialTheme.typography.bodySmall,
            color = InkMuted
        )
        Button(
            onClick = onOpen,
            colors = ButtonDefaults.buttonColors(
                containerColor = AmberBright.copy(alpha = 0.22f),
                contentColor = AmberLight
            ),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("hero_guess_button")
        ) {
            Icon(Icons.Rounded.Place, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text("Tipovat oblast", fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Composable
private fun MonthRouteCard(
    route: ActiveRouteView,
    status: RouteStatus,
    completion: RouteCompletionEntity?,
    nowMs: Long,
    firstHalfCompleted: Int,
    guessAttemptsLeft: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isAugust = route.month == 8
    val (bgTop, bgBottom, borderCol) = when {
        isAugust -> Triple(AugustCardTop, AugustCardBottom, AugustBorder)
        route.month <= 3 -> Triple(Q1CardTop, Q1CardBottom, Q1Border)
        route.month <= 6 -> Triple(Q2CardTop, Q2CardBottom, Q2Border)
        route.month <= 9 -> Triple(Q3CardTop, Q3CardBottom, Q3Border)
        else -> Triple(Q4CardTop, Q4CardBottom, Q4Border)
    }

    val isLocked = status == RouteStatus.LOCKED || status == RouteStatus.UPCOMING_WAIT
    val cardBg = if (isLocked) {
        Brush.verticalGradient(listOf(Color(0xB30E1B14), Color(0xB30A140F)))
    } else {
        Brush.verticalGradient(listOf(bgTop, bgBottom))
    }
    val cardBorder = if (status == RouteStatus.ACTIVE) {
        ForestEmerald.copy(alpha = 0.65f)
    } else if (isLocked) {
        borderCol.copy(alpha = 0.55f)
    } else {
        borderCol
    }

    val monthPrefix = "${route.month.toString().padStart(2, '0')}. ${route.monthName}"

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(22.dp))
            .background(cardBg)
            .border(if (status == RouteStatus.ACTIVE) 1.6.dp else 1.dp, cardBorder, RoundedCornerShape(22.dp))
            .clickable(enabled = !isLocked, onClick = onClick)
            .padding(15.dp)
            .testTag("route_card_${route.month}"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        when (status) {
            RouteStatus.COMPLETED -> {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = monthPrefix.uppercase(),
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = ForestEmeraldSoft
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(ForestEmerald.copy(alpha = 0.2f))
                            .border(1.dp, ForestEmerald.copy(alpha = 0.45f), CircleShape)
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = ForestEmeraldSoft, modifier = Modifier.size(12.dp))
                        Text("Splněno", fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, color = ForestEmeraldSoft)
                    }
                }

                // Completed trip photo + ink stamp
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(148.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(ForestBg)
                        .border(1.dp, Color.White.copy(alpha = 0.14f), RoundedCornerShape(16.dp))
                ) {
                    val photoFile = completion?.photoPath?.takeIf { it.isNotBlank() }?.let { File(it) }
                    if (photoFile != null && photoFile.exists()) {
                        AsyncImage(
                            model = photoFile,
                            contentDescription = route.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("Fotka z výletu", style = MaterialTheme.typography.bodySmall, color = InkLight)
                        }
                    }
                    InkStampBadge(
                        dateText = completion?.date.orEmpty(),
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(10.dp)
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(
                        text = route.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = InkMain,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = route.region,
                        style = MaterialTheme.typography.bodySmall,
                        color = InkMuted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                HorizontalDivider(color = Color.White.copy(alpha = 0.10f))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${route.distanceKm} km • ↑ ${route.elevationM} m",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        color = InkMuted
                    )
                    Text(
                        text = "★ ${completion?.rating ?: 8}/10",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = AmberBright
                    )
                }
            }

            RouteStatus.ACTIVE, RouteStatus.MISSED, RouteStatus.UPCOMING_GUESSED_REVEALED -> {
                val (badgeLabel, badgeBg, badgeTextCol) = when (status) {
                    RouteStatus.MISSED -> Triple("Lze doplnit", AmberGold.copy(alpha = 0.22f), AmberLight)
                    RouteStatus.UPCOMING_GUESSED_REVEALED -> Triple("Uhodnuto předem!", Color(0x3338BDF8), Color(0xFFBAE6FD))
                    else -> Triple("Aktivní trasa", ForestEmerald.copy(alpha = 0.22f), ForestEmeraldSoft)
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = monthPrefix.uppercase(),
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = AmberBright
                    )
                    Text(
                        text = badgeLabel,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = badgeTextCol,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(badgeBg)
                            .border(1.dp, badgeTextCol.copy(alpha = 0.45f), CircleShape)
                            .padding(horizontal = 9.dp, vertical = 3.dp)
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    KtcBlazeBadge(ktcColor = route.ktcColor)
                    Text(
                        text = route.region,
                        style = MaterialTheme.typography.bodySmall,
                        color = InkMuted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Text(
                    text = route.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = InkMain,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = route.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = InkMuted,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )

                HorizontalDivider(color = Color.White.copy(alpha = 0.10f))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("${route.distanceKm} km", fontFamily = JetBrainsMonoFontFamily, fontSize = 11.sp, color = InkMuted)
                    Text("↑ ${route.elevationM} m", fontFamily = JetBrainsMonoFontFamily, fontSize = 11.sp, color = ForestEmeraldSoft)
                    Text(
                        text = route.durationText.substringBefore("(").trim(),
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        color = AmberLight,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(AmberBright.copy(alpha = 0.18f))
                        .border(1.dp, AmberBright.copy(alpha = 0.40f), RoundedCornerShape(12.dp))
                        .padding(vertical = 10.dp)
                ) {
                    Text(
                        text = "Detail trasy & splnění →",
                        style = MaterialTheme.typography.labelLarge,
                        color = AmberLight
                    )
                }
            }

            RouteStatus.UPCOMING_TEASER -> {
                val revealStartMs = JournalDates.routeRevealStartMs(route.month)
                val cal = java.util.Calendar.getInstance().apply { timeInMillis = revealStartMs }
                val revealDateLabel = "${cal.get(java.util.Calendar.DAY_OF_MONTH)}. ${cal.get(java.util.Calendar.MONTH) + 1}."

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = monthPrefix.uppercase(),
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = AmberBright
                    )
                    Text(
                        text = "Slepá mapa",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = AmberLight,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(AmberBright.copy(alpha = 0.2f))
                            .border(1.dp, AmberBright.copy(alpha = 0.45f), CircleShape)
                            .padding(horizontal = 9.dp, vertical = 3.dp)
                    )
                }

                VectorTrailMapCanvas(
                    offlineSeed = route.offlineSeed,
                    isBlindMap = true,
                    showElevationProfile = false
                )

                Text(
                    text = "Tajná oblast #${route.month}",
                    style = MaterialTheme.typography.titleLarge,
                    color = InkMain
                )
                Text(
                    text = "Prohlédněte si slepou mapu a zkuste uhodnout oblast před oficiálním odemčením ($revealDateLabel).",
                    style = MaterialTheme.typography.bodySmall,
                    color = InkMuted
                )

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(AmberBright.copy(alpha = 0.20f))
                        .border(1.dp, AmberBright.copy(alpha = 0.45f), RoundedCornerShape(12.dp))
                        .padding(vertical = 10.dp)
                ) {
                    Text(
                        text = "Tipovat oblast ($guessAttemptsLeft pokusy) →",
                        style = MaterialTheme.typography.labelLarge,
                        color = AmberLight
                    )
                }
            }

            RouteStatus.AUGUST_LOCKED_REQ -> {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "08. SRPEN • SPECIÁL",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = AmberBright
                    )
                    Text(
                        text = "Zamčené překvapení",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = AmberLight,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(AmberBright.copy(alpha = 0.2f))
                            .border(1.dp, AmberBright.copy(alpha = 0.45f), CircleShape)
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(AmberBright.copy(alpha = 0.16f))
                        .border(1.dp, AmberBright.copy(alpha = 0.42f), RoundedCornerShape(14.dp))
                ) {
                    Icon(Icons.Rounded.Air, contentDescription = null, tint = AmberBright, modifier = Modifier.size(26.dp))
                }

                Text(
                    text = "Velké srpnové překvapení",
                    style = MaterialTheme.typography.titleLarge,
                    color = InkMain
                )
                Text(
                    text = "Odemkne se po splnění alespoň 4 ze 7 předchozích tras (aktuálně splněno: $firstHalfCompleted / 4).",
                    style = MaterialTheme.typography.bodySmall,
                    color = AmberLight.copy(alpha = 0.88f)
                )
                HorizontalDivider(color = AmberBright.copy(alpha = 0.25f))
                Text(
                    text = "Brána od 24. 7. 2027 (při splnění 4 tras)",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 11.sp,
                    color = AmberLight
                )
            }

            else -> {
                val teaserStartMs = JournalDates.routeTeaserStartMs(route.month)
                val cd = JournalDates.countdownParts(teaserStartMs, nowMs)
                val cal = java.util.Calendar.getInstance().apply { timeInMillis = teaserStartMs }
                val teaserDateStr = "${cal.get(java.util.Calendar.DAY_OF_MONTH).toString().padStart(2, '0')}. ${(cal.get(java.util.Calendar.MONTH) + 1).toString().padStart(2, '0')}. 2027"

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = monthPrefix.uppercase(),
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = InkLight
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.06f))
                            .border(1.dp, Color.White.copy(alpha = 0.12f), CircleShape)
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Icon(Icons.Rounded.Lock, contentDescription = null, tint = InkLight, modifier = Modifier.size(12.dp))
                        Text("Zapečetěno", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = InkLight)
                    }
                }

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color.White.copy(alpha = 0.06f))
                        .border(1.dp, Color.White.copy(alpha = 0.10f), RoundedCornerShape(14.dp))
                ) {
                    Icon(Icons.Rounded.Explore, contentDescription = null, tint = InkLight, modifier = Modifier.size(22.dp))
                }

                Text(
                    text = "Výprava #${route.month}",
                    style = MaterialTheme.typography.titleLarge,
                    color = InkMuted
                )
                Text(
                    text = "Slepá mapa se odemkne $teaserDateStr, celá trasa pak 1. ${route.monthName.lowercase()}.",
                    style = MaterialTheme.typography.bodySmall,
                    color = InkLight
                )

                HorizontalDivider(color = Color.White.copy(alpha = 0.08f))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Do slepé mapy:", fontFamily = JetBrainsMonoFontFamily, fontSize = 11.sp, color = InkLight)
                    Text(
                        text = "${cd.days}d ${cd.hours.toString().padStart(2, '0')}h",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = AmberLight.copy(alpha = 0.85f)
                    )
                }
            }
        }
    }
}
