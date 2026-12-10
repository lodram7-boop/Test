package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Air
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.HelpOutline
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.Place
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.R
import com.example.data.RouteCompletionEntity
import com.example.data.RouteGuessEntity
import com.example.data.RouteQuizEntity
import com.example.model.ActiveRouteView
import com.example.model.JournalConstants
import com.example.model.RouteStatus
import com.example.ui.components.KtcBlazeBadge
import com.example.ui.components.VectorTrailMapCanvas
import com.example.ui.theme.AmberBright
import com.example.ui.theme.AmberGold
import com.example.ui.theme.AmberLight
import com.example.ui.theme.AmberSubtleBorder
import com.example.ui.theme.ErrorRedBg
import com.example.ui.theme.ErrorRedBorder
import com.example.ui.theme.ErrorRedText
import com.example.ui.theme.ForestBg
import com.example.ui.theme.ForestEmerald
import com.example.ui.theme.ForestEmeraldSoft
import com.example.ui.theme.ForestGreenButton
import com.example.ui.theme.ForestSurface
import com.example.ui.theme.ForestSurfaceSoft
import com.example.ui.theme.InkLight
import com.example.ui.theme.InkMain
import com.example.ui.theme.InkMuted
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.model.OfflineSeed
import com.example.ui.theme.ParchmentBrown
import java.io.File
import java.util.Locale
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.ln
import kotlin.math.pow
import kotlin.math.tan

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RouteDetailSheet(
    route: ActiveRouteView,
    status: RouteStatus,
    isOffline: Boolean,
    firstHalfCompleted: Int,
    completion: RouteCompletionEntity?,
    guess: RouteGuessEntity?,
    quiz: RouteQuizEntity?,
    revealedFacts: Set<String>,
    onDismiss: () -> Unit,
    onSelectVariant: (String) -> Unit,
    onSubmitGuess: (String) -> Unit,
    onRevealFact: (String) -> Unit,
    onSubmitQuiz: (Int, String) -> Unit,
    onOpenComplete: () -> Unit,
    onZoomPhoto: (String, String) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val context = LocalContext.current

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = ForestSurfaceSoft,
        dragHandle = null,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
        ) {
            // Sticky modal header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ForestSurface)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KtcBlazeBadge(ktcColor = route.ktcColor)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${route.month.toString().padStart(2, '0')}. ${route.monthName.uppercase()} 2027",
                        fontFamily = JetBrainsMonoFontFamily,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = AmberBright
                    )
                    Text(
                        text = if (status == RouteStatus.UPCOMING_TEASER) {
                            "Slepá mapa • ${route.monthName}"
                        } else {
                            route.title
                        },
                        style = MaterialTheme.typography.titleLarge,
                        color = InkMain,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.10f))
                        .testTag("close_route_detail_button")
                ) {
                    Icon(Icons.Rounded.Close, contentDescription = stringResource(R.string.cd_close), tint = InkMain)
                }
            }
            HorizontalDivider(color = AmberSubtleBorder)

            // Scrollable detail body
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                when (status) {
                    RouteStatus.AUGUST_LOCKED_REQ -> {
                        AugustLockedContent(firstHalfCompleted = firstHalfCompleted)
                    }

                    RouteStatus.UPCOMING_TEASER -> {
                        BlindMapTeaserContent(
                            route = route,
                            guess = guess,
                            onSubmitGuess = onSubmitGuess
                        )
                    }

                    else -> {
                        // Variant switcher (Months 2, 4, 7)
                        if (route.base.variants.isNotEmpty()) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    text = "VYBERTE VARIANTU / CÍL:",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 10.5.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = AmberBright
                                )
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    route.base.variants.forEach { variant ->
                                        val selected = route.activeVariantKey == variant.key
                                        Box(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(if (selected) AmberBright else ForestSurface)
                                                .border(
                                                    1.dp,
                                                    if (selected) AmberLight else Color.White.copy(alpha = 0.16f),
                                                    RoundedCornerShape(12.dp)
                                                )
                                                .clickable { onSelectVariant(variant.key) }
                                                .padding(horizontal = 14.dp, vertical = 10.dp)
                                                .testTag("variant_chip_${variant.key}")
                                        ) {
                                            Text(
                                                text = variant.label,
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = if (selected) Color(0xFF1C1405) else InkMain
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // 3 Metric tiles
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            MetricPanel("VZDÁLENOST", "${route.distanceKm} km", InkMain, Modifier.weight(1f))
                            MetricPanel("PŘEVÝŠENÍ", "↑ ${route.elevationM} m", ForestEmeraldSoft, Modifier.weight(1f))
                            MetricPanel(
                                "ČAS",
                                route.durationText.substringBefore("(").trim(),
                                AmberLight,
                                Modifier.weight(1f)
                            )
                        }

                        Text(
                            text = route.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkMain.copy(alpha = 0.92f)
                        )

                        // Interactive Native Online Map (OSM Tiles) OR Offline Vector Map + Elevation Profile
                        if (isOffline) {
                            VectorTrailMapCanvas(
                                offlineSeed = route.offlineSeed,
                                isBlindMap = false,
                                showElevationProfile = true
                            )
                        } else {
                            OnlineMapPreviewCard(
                                embedUrl = route.mapyEmbedUrl,
                                offlineSeed = route.offlineSeed
                            )
                        }

                        // Mapy.cz launcher button
                        Button(
                            onClick = {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(route.mapyUrl))
                                runCatching { context.startActivity(intent) }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ForestGreenButton,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("open_mapycz_button")
                        ) {
                            Icon(Icons.Rounded.Map, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Otevřít trasu v Mapy.cz", fontWeight = FontWeight.ExtraBold)
                        }

                        // Logistics cards
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            LogisticsInfoBox("START & DOPRAVA", route.startInfo, AmberBright)
                            LogisticsInfoBox("OBČERSTVENÍ", route.foodTip, ForestEmeraldSoft)
                            LogisticsInfoBox("VÝBAVA S SEBOU", route.gearHint, Color(0xFF7DD3FC))
                        }

                        // POIs with expandable Secret Facts
                        val variantSlug = route.activeVariantKey ?: "default"
                        val totalSecrets = route.pois.count { !it.secretFact.isNullOrBlank() }
                        val revealedCount = route.pois.withIndex().count { (idx, poi) ->
                            !poi.secretFact.isNullOrBlank() && revealedFacts.contains("${route.month}-$variantSlug-$idx")
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Zastávky na trase",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = InkMain
                                )
                                Text(
                                    text = "Fakta: $revealedCount/$totalSecrets",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = AmberBright
                                )
                            }

                            route.pois.forEachIndexed { idx, poi ->
                                val factKey = "${route.month}-$variantSlug-$idx"
                                val isRevealed = revealedFacts.contains(factKey)
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(Color(0x9E0C1811))
                                        .border(1.dp, AmberGold.copy(alpha = 0.22f), RoundedCornerShape(16.dp))
                                        .padding(13.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.Top
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = poi.km,
                                                fontFamily = JetBrainsMonoFontFamily,
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = AmberBright
                                            )
                                            Text(
                                                text = poi.name,
                                                style = MaterialTheme.typography.titleSmall,
                                                color = InkMain
                                            )
                                        }
                                        if (!poi.secretFact.isNullOrBlank() && !isRevealed) {
                                            Box(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(10.dp))
                                                    .background(AmberBright.copy(alpha = 0.16f))
                                                    .border(1.dp, AmberBright.copy(alpha = 0.42f), RoundedCornerShape(10.dp))
                                                    .clickable { onRevealFact(factKey) }
                                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                                                    .testTag("reveal_fact_$idx")
                                            ) {
                                                Text(
                                                    text = "✨ Tajný fakt",
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    color = AmberLight
                                                )
                                            }
                                        }
                                    }

                                    Text(
                                        text = poi.note,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = InkMuted
                                    )

                                    if (!poi.secretFact.isNullOrBlank() && isRevealed) {
                                        Column(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(Color(0xFFFDF6E2))
                                                .border(1.dp, AmberGold.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                                                .padding(11.dp),
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = ParchmentBrown, modifier = Modifier.size(13.dp))
                                                Text(
                                                    text = "TAJNÝ FAKT Z MÍSTA",
                                                    fontFamily = JetBrainsMonoFontFamily,
                                                    fontSize = 9.5.sp,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    color = ParchmentBrown
                                                )
                                            }
                                            Text(
                                                text = poi.secretFact,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = Color(0xFF1C1917)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Field Verification Quiz (only when completed)
                        if (completion != null && route.quiz.isNotEmpty()) {
                            FieldQuizCard(
                                route = route,
                                quizState = quiz,
                                onSubmitQuiz = onSubmitQuiz
                            )
                        }

                        // Chronicle Entry Card (when completed)
                        if (completion != null) {
                            ChronicleEntryCard(
                                route = route,
                                completion = completion,
                                onEdit = onOpenComplete,
                                onZoomPhoto = onZoomPhoto
                            )
                        }

                        // Complete CTA (when not yet completed and unlocked for real)
                        if (completion == null && status != RouteStatus.UPCOMING_GUESSED_REVEALED) {
                            Button(
                                onClick = onOpenComplete,
                                contentPadding = PaddingValues(0.dp),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(54.dp)
                                    .testTag("open_complete_trip_button")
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
                                        Icon(Icons.Rounded.CameraAlt, contentDescription = null, tint = Color(0xFF1C1405))
                                        Text(
                                            text = "Splnit výlet & zapsat do kroniky",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = Color(0xFF1C1405)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun AugustLockedContent(firstHalfCompleted: Int) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(ForestSurface)
            .border(1.dp, AmberBright.copy(alpha = 0.42f), RoundedCornerShape(20.dp))
            .padding(24.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(AmberBright.copy(alpha = 0.18f))
                .border(1.dp, AmberBright.copy(alpha = 0.42f), RoundedCornerShape(16.dp))
        ) {
            Icon(Icons.Rounded.Air, contentDescription = null, tint = AmberBright, modifier = Modifier.size(30.dp))
        }
        Text(
            text = "Srpnové překvapení čeká na odemčení",
            style = MaterialTheme.typography.headlineSmall,
            color = InkMain,
            textAlign = TextAlign.Center
        )
        Text(
            text = "Abyste odemkli srpnovou výzvu, splňte nejprve alespoň 4 trasy z období Leden – Červenec (aktuálně máte $firstHalfCompleted / 4).",
            style = MaterialTheme.typography.bodyMedium,
            color = InkMuted,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun BlindMapTeaserContent(
    route: ActiveRouteView,
    guess: RouteGuessEntity?,
    onSubmitGuess: (String) -> Unit
) {
    val used = guess?.attemptsUsed ?: 0
    val left = (JournalConstants.MAX_GUESS_ATTEMPTS - used).coerceAtLeast(0)
    var guessText by remember(route.month) { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(ForestSurface)
            .border(1.dp, AmberBright.copy(alpha = 0.42f), RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "SLEPÁ MAPA TRASY",
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 11.sp,
                fontWeight = FontWeight.ExtraBold,
                color = AmberBright
            )
            Text(
                text = "Zbývá pokusů: $left / ${JournalConstants.MAX_GUESS_ATTEMPTS}",
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 11.sp,
                color = AmberLight
            )
        }

        VectorTrailMapCanvas(
            offlineSeed = route.offlineSeed,
            isBlindMap = true,
            showElevationProfile = false
        )

        Text(
            text = "Délka trasy: ${route.distanceKm} km • Převýšení: ↑ ${route.elevationM} m. Zkuste uhodnout českou oblast nebo pohoří!",
            style = MaterialTheme.typography.bodySmall,
            color = InkMuted
        )

        if (!guess?.lastWrong.isNullOrBlank()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(ErrorRedBg)
                    .border(1.dp, ErrorRedBorder, RoundedCornerShape(12.dp))
                    .padding(10.dp)
            ) {
                Text(
                    text = "Poslední tip „${guess?.lastWrong}“ nebyl správně.",
                    style = MaterialTheme.typography.bodySmall,
                    color = ErrorRedText
                )
            }
        }

        if (left > 0) {
            OutlinedTextField(
                value = guessText,
                onValueChange = { guessText = it },
                placeholder = { Text("Např. Jizerské hory, Pálava, Beskydy...", color = InkLight) },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = AmberBright,
                    unfocusedBorderColor = AmberGold.copy(alpha = 0.4f),
                    focusedTextColor = InkMain,
                    unfocusedTextColor = InkMain,
                    focusedContainerColor = ForestBg,
                    unfocusedContainerColor = ForestBg
                ),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("area_guess_input")
            )
            Button(
                onClick = {
                    onSubmitGuess(guessText)
                    guessText = ""
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = AmberBright,
                    contentColor = Color(0xFF1C1405)
                ),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("submit_area_guess_button")
            ) {
                Text("Ověřit tip", fontWeight = FontWeight.ExtraBold)
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White.copy(alpha = 0.06f))
                    .border(1.dp, Color.White.copy(alpha = 0.14f), RoundedCornerShape(12.dp))
                    .padding(12.dp)
            ) {
                Text(
                    text = "Vyčerpali jste všechny 3 pokusy. Celá trasa se automaticky odemkne 1. ${route.monthName.lowercase()}.",
                    style = MaterialTheme.typography.bodySmall,
                    color = InkMuted
                )
            }
        }
    }
}

private data class MapViewport(
    val centerLat: Double,
    val centerLon: Double,
    val initialZoom: Int
)

private fun parseOsmViewport(embedUrl: String): MapViewport {
    val bboxParam = runCatching { Uri.parse(embedUrl).getQueryParameter("bbox") }.getOrNull()
    val parts = bboxParam?.split(",")?.mapNotNull { it.trim().toDoubleOrNull() }
    if (parts != null && parts.size == 4) {
        val minLon = parts[0]
        val minLat = parts[1]
        val maxLon = parts[2]
        val maxLat = parts[3]
        val centerLat = (minLat + maxLat) / 2.0
        val centerLon = (minLon + maxLon) / 2.0
        val span = maxOf(maxLon - minLon, maxLat - minLat)
        val zoom = when {
            span <= 0.045 -> 13
            span <= 0.11 -> 12
            else -> 11
        }
        return MapViewport(centerLat, centerLon, zoom)
    }
    return MapViewport(centerLat = 50.08, centerLon = 15.83, initialZoom = 11)
}

private fun latLonToTileFloat(lat: Double, lon: Double, zoom: Int): Pair<Double, Double> {
    val n = 2.0.pow(zoom)
    val x = (lon + 180.0) / 360.0 * n
    val latRad = Math.toRadians(lat.coerceIn(-85.0, 85.0))
    val y = (1.0 - ln(tan(latRad) + 1.0 / cos(latRad)) / PI) / 2.0 * n
    return x to y
}

@Composable
private fun OnlineMapPreviewCard(
    embedUrl: String,
    offlineSeed: OfflineSeed
) {
    val context = LocalContext.current
    val viewport = remember(embedUrl) { parseOsmViewport(embedUrl) }
    var zoom by remember(embedUrl) { mutableIntStateOf(viewport.initialZoom) }
    var panOffset by remember(embedUrl) { mutableStateOf(Offset.Zero) }
    var showElevationFallback by remember(embedUrl) { mutableStateOf(false) }

    if (showElevationFallback) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            VectorTrailMapCanvas(
                offlineSeed = offlineSeed,
                isBlindMap = false,
                showElevationProfile = true
            )
            OutlinedButton(
                onClick = { showElevationFallback = false },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text("Přepnout zpět na mapové podklady OSM", color = AmberLight, fontWeight = FontWeight.Bold)
            }
        }
        return
    }

    val (tileXf, tileYf) = remember(viewport, zoom) {
        latLonToTileFloat(viewport.centerLat, viewport.centerLon, zoom)
    }
    val centerTileX = floor(tileXf).toInt()
    val centerTileY = floor(tileYf).toInt()
    val fracX = (tileXf - centerTileX).toFloat()
    val fracY = (tileYf - centerTileY).toFloat()
    val maxTileIndex = (1 shl zoom) - 1
    val tileSizeDp = 192.dp

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(236.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(ForestBg)
            .border(1.dp, Color.White.copy(alpha = 0.16f), RoundedCornerShape(18.dp))
            .pointerInput(zoom) {
                detectDragGestures { change, dragAmount ->
                    change.consume()
                    panOffset = Offset(
                        x = (panOffset.x + dragAmount.x).coerceIn(-240f, 240f),
                        y = (panOffset.y + dragAmount.y).coerceIn(-180f, 180f)
                    )
                }
            }
    ) {
        // Fallback vector contour background while tiles load or if network is restricted
        VectorTrailMapCanvas(
            offlineSeed = offlineSeed,
            isBlindMap = false,
            showElevationProfile = false,
            modifier = Modifier.fillMaxSize()
        )

        // Seamless 3x3 OpenStreetMap raster tile grid rendered natively via Coil
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxSize()
                .wrapContentSize(unbounded = true)
                .graphicsLayer {
                    val tilePx = tileSizeDp.toPx()
                    translationX = panOffset.x + (0.5f - fracX) * tilePx
                    translationY = panOffset.y + (0.5f - fracY) * tilePx
                }
        ) {
            Column {
                for (dy in -1..1) {
                    Row {
                        for (dx in -1..1) {
                            val tx = (centerTileX + dx).coerceIn(0, maxTileIndex)
                            val ty = (centerTileY + dy).coerceIn(0, maxTileIndex)
                            val tileUrl = "https://tile.openstreetmap.org/$zoom/$tx/$ty.png"
                            val request = remember(tileUrl) {
                                ImageRequest.Builder(context)
                                    .data(tileUrl)
                                    .addHeader("User-Agent", "RokNaZnackach2027/1.0 (Android Hiking Journal)")
                                    .crossfade(true)
                                    .build()
                            }
                            AsyncImage(
                                model = request,
                                contentDescription = null,
                                contentScale = ContentScale.FillBounds,
                                modifier = Modifier.size(tileSizeDp)
                            )
                        }
                    }
                }
            }
        }

        // Route center marker pin
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .align(Alignment.Center)
                .graphicsLayer {
                    translationX = panOffset.x
                    translationY = panOffset.y - 12.dp.toPx()
                }
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(ForestSurface.copy(alpha = 0.92f))
                    .border(2.dp, AmberBright, CircleShape)
            ) {
                Icon(
                    Icons.Rounded.Place,
                    contentDescription = null,
                    tint = AmberBright,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        // Top-left coordinate & profile switch pill
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(10.dp)
        ) {
            Text(
                text = String.format(
                    Locale.US,
                    "%.3f°N, %.3f°E",
                    viewport.centerLat,
                    viewport.centerLon
                ),
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = InkMain,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(ForestSurface.copy(alpha = 0.88f))
                    .border(1.dp, AmberSubtleBorder, CircleShape)
                    .padding(horizontal = 9.dp, vertical = 5.dp)
            )
            Text(
                text = "Profil",
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 10.sp,
                fontWeight = FontWeight.ExtraBold,
                color = AmberLight,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(ForestSurface.copy(alpha = 0.90f))
                    .border(1.dp, AmberBright.copy(alpha = 0.48f), CircleShape)
                    .clickable { showElevationFallback = true }
                    .padding(horizontal = 10.dp, vertical = 5.dp)
                    .testTag("toggle_elevation_profile_button")
            )
        }

        // Right-side zoom & recenter controls (48dp touch targets)
        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 8.dp)
        ) {
            IconButton(
                onClick = { zoom = (zoom + 1).coerceAtMost(15) },
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(ForestSurface.copy(alpha = 0.92f))
                    .border(1.dp, AmberSubtleBorder, CircleShape)
                    .testTag("map_zoom_in_button")
            ) {
                Icon(Icons.Rounded.Add, contentDescription = stringResource(R.string.cd_zoom_in), tint = InkMain, modifier = Modifier.size(18.dp))
            }
            IconButton(
                onClick = { zoom = (zoom - 1).coerceAtLeast(10) },
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(ForestSurface.copy(alpha = 0.92f))
                    .border(1.dp, AmberSubtleBorder, CircleShape)
                    .testTag("map_zoom_out_button")
            ) {
                Icon(Icons.Rounded.Remove, contentDescription = stringResource(R.string.cd_zoom_out), tint = InkMain, modifier = Modifier.size(18.dp))
            }
            if (panOffset != Offset.Zero) {
                IconButton(
                    onClick = { panOffset = Offset.Zero },
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(ForestSurface.copy(alpha = 0.92f))
                        .border(1.dp, AmberBright.copy(alpha = 0.6f), CircleShape)
                        .testTag("map_recenter_button")
                ) {
                    Icon(Icons.Rounded.MyLocation, contentDescription = null, tint = AmberBright, modifier = Modifier.size(18.dp))
                }
            }
        }

        // Bottom-left OSM attribution badge
        Text(
            text = "© OpenStreetMap • z$zoom",
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 9.sp,
            color = InkMain.copy(alpha = 0.85f),
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(8.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(ForestSurface.copy(alpha = 0.84f))
                .padding(horizontal = 7.dp, vertical = 3.dp)
        )
    }
}

@Composable
private fun FieldQuizCard(
    route: ActiveRouteView,
    quizState: RouteQuizEntity?,
    onSubmitQuiz: (Int, String) -> Unit
) {
    val solved0 = quizState?.solved0 == true
    val solved1 = quizState?.solved1 == true
    val solvedCount = (if (solved0) 1 else 0) + (if (solved1) 1 else 0)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(ForestSurface)
            .border(1.dp, AmberBright.copy(alpha = 0.48f), RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.weight(1f)
            ) {
                Icon(Icons.Rounded.HelpOutline, contentDescription = null, tint = AmberBright, modifier = Modifier.size(16.dp))
                Text(
                    text = "TERÉNNÍ OVĚŘENÍ • +${JournalConstants.QUIZ_POINTS_PER_ANSWER} B.",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = AmberBright
                )
            }
            Text(
                text = "$solvedCount / ${route.quiz.size}",
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 11.sp,
                fontWeight = FontWeight.ExtraBold,
                color = AmberLight,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(AmberBright.copy(alpha = 0.2f))
                    .border(1.dp, AmberBright.copy(alpha = 0.42f), CircleShape)
                    .padding(horizontal = 9.dp, vertical = 3.dp)
            )
        }

        Text(
            text = "Byli jste tam doopravdy?",
            style = MaterialTheme.typography.titleLarge,
            color = InkMain
        )

        route.quiz.forEachIndexed { qIdx, qItem ->
            val isSolved = if (qIdx == 0) solved0 else solved1
            var answerText by remember(route.month, qIdx) { mutableStateOf("") }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(ForestBg)
                    .border(1.dp, Color.White.copy(alpha = 0.10f), RoundedCornerShape(14.dp))
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "${qIdx + 1}. ${qItem.question}",
                    style = MaterialTheme.typography.titleSmall,
                    color = InkMain
                )

                if (isSolved) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = ForestEmeraldSoft, modifier = Modifier.size(16.dp))
                        Text(
                            text = "Ověřeno (+${JournalConstants.QUIZ_POINTS_PER_ANSWER} b.)",
                            style = MaterialTheme.typography.labelLarge,
                            color = ForestEmeraldSoft
                        )
                    }
                } else {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = answerText,
                            onValueChange = { answerText = it },
                            placeholder = { Text(qItem.placeholder, color = InkLight, fontSize = 12.sp) },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = AmberBright,
                                unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                                focusedTextColor = InkMain,
                                unfocusedTextColor = InkMain,
                                focusedContainerColor = ForestSurface,
                                unfocusedContainerColor = ForestSurface
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("quiz_input_${route.month}_$qIdx")
                        )
                        Button(
                            onClick = {
                                onSubmitQuiz(qIdx, answerText)
                                answerText = ""
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = AmberBright,
                                contentColor = Color(0xFF1C1405)
                            ),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 14.dp),
                            modifier = Modifier.testTag("quiz_submit_${route.month}_$qIdx")
                        ) {
                            Text("Ověřit", fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                        }
                    }
                    Text(
                        text = "Nápověda: ${qItem.hint}",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkLight
                    )
                }
            }
        }
    }
}

@Composable
private fun ChronicleEntryCard(
    route: ActiveRouteView,
    completion: RouteCompletionEntity,
    onEdit: () -> Unit,
    onZoomPhoto: (String, String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(ForestSurface)
            .border(1.dp, ForestEmerald.copy(alpha = 0.45f), RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "✓ SPLNĚNO DNE ${completion.date}",
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 10.5.sp,
                fontWeight = FontWeight.ExtraBold,
                color = ForestEmeraldSoft
            )
            Text(
                text = "🏆 ${completion.rating}/10",
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 11.sp,
                fontWeight = FontWeight.ExtraBold,
                color = AmberLight,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(AmberBright.copy(alpha = 0.2f))
                    .border(1.dp, AmberBright.copy(alpha = 0.42f), CircleShape)
                    .padding(horizontal = 9.dp, vertical = 3.dp)
            )
        }

        if (completion.overnight || completion.bike || completion.skis) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                if (completion.overnight) SmallTagChip("⛺ Přespání venku", ForestEmeraldSoft)
                if (completion.bike) SmallTagChip("🚴 Na kole", Color(0xFF7DD3FC))
                if (completion.skis) SmallTagChip("⛷️ Na běžkách", Color(0xFF67E8F9))
            }
        }

        Text(
            text = "Váš zápis v kronice",
            style = MaterialTheme.typography.titleLarge,
            color = InkMain
        )

        val photoFile = completion.photoPath.takeIf { it.isNotBlank() }?.let { File(it) }
        if (photoFile != null && photoFile.exists()) {
            AsyncImage(
                model = photoFile,
                contentDescription = stringResource(R.string.cd_trip_photo),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, Color.White.copy(alpha = 0.16f), RoundedCornerShape(16.dp))
                    .clickable { onZoomPhoto(photoFile.absolutePath, route.title) }
            )
        }

        LogisticsInfoBox("CO SE LÍBILO NEJVÍCE", completion.q1, AmberBright)
        LogisticsInfoBox("NEZAPOMENUTELNÝ MOMENT", completion.q2, AmberBright)
        if (completion.q3.isNotBlank()) {
            LogisticsInfoBox("POZNÁMKA DO KRONIKY", completion.q3, AmberLight)
        }

        OutlinedButton(
            onClick = onEdit,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("edit_chronicle_button")
        ) {
            Icon(Icons.Rounded.Edit, contentDescription = null, tint = InkMain, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(8.dp))
            Text("Upravit zápis nebo fotku", color = InkMain, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun SmallTagChip(text: String, tint: Color) {
    Text(
        text = text,
        fontSize = 10.5.sp,
        fontWeight = FontWeight.Bold,
        color = tint,
        modifier = Modifier
            .clip(CircleShape)
            .background(tint.copy(alpha = 0.14f))
            .padding(horizontal = 9.dp, vertical = 4.dp)
    )
}

@Composable
private fun MetricPanel(
    label: String,
    value: String,
    valueColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0x9E0C1811))
            .border(1.dp, AmberGold.copy(alpha = 0.22f), RoundedCornerShape(14.dp))
            .padding(vertical = 10.dp, horizontal = 6.dp)
    ) {
        Text(
            text = label,
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold,
            color = InkLight
        )
        Spacer(Modifier.height(3.dp))
        Text(
            text = value,
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 13.5.sp,
            fontWeight = FontWeight.ExtraBold,
            color = valueColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun LogisticsInfoBox(
    label: String,
    content: String,
    accent: Color
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0x9E0C1811))
            .border(1.dp, AmberGold.copy(alpha = 0.20f), RoundedCornerShape(14.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = label,
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 9.5.sp,
            fontWeight = FontWeight.ExtraBold,
            color = accent
        )
        Text(
            text = content,
            style = MaterialTheme.typography.bodySmall,
            color = InkMuted
        )
    }
}
