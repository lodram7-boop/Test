package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material.icons.rounded.ZoomOut
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.ui.theme.AmberBright
import com.example.ui.theme.AmberGold
import com.example.ui.theme.AmberLight
import com.example.ui.theme.ForestSurface
import com.example.ui.theme.ForestSurfaceSoft
import com.example.ui.theme.InkLight
import com.example.ui.theme.InkMain
import com.example.ui.theme.InkMuted
import com.example.ui.theme.JetBrainsMonoFontFamily
import java.io.File
import kotlin.math.roundToInt

private data class TourStepSpec(
    val icon: String,
    val title: String,
    val text: String
)

private val TOUR_STEPS = listOf(
    TourStepSpec(
        "🧭",
        "Vítejte v Roku na značkách 2027!",
        "Celý příští rok vás čeká 12 společných dobrodružství — každý měsíc jedna pečlivě vybraná trasa nebo výzva. Pojďme si rychle ukázat, jak deník funguje."
    ),
    TourStepSpec(
        "🥾",
        "Váš turistický deník & hodnosti",
        "Nahoře v přehledu vidíte, kolik tras máte splněno, kolik kilometrů jste společně nachodili a jak stoupáte od Svátečních výletníků až po Mistry značkaře."
    ),
    TourStepSpec(
        "📸",
        "Aktuální trasa měsíce & kronika",
        "Vždy 1. den v měsíci se odemkne aktuální trasa s mapou, zastávkami a tajnými fakty. Po návratu nahrajete společnou fotku a ověříte si trasu v terénním kvízu."
    ),
    TourStepSpec(
        "🗺️",
        "Slepá mapa & tipování oblasti",
        "Vždy 24. dne v měsíci se u další trasy objeví slepá mapa. Máte 3 pokusy uhodnout oblast — když se trefíte, odhalíte trasu dřív a získáte odznak Tipařů!"
    ),
    TourStepSpec(
        "🏆",
        "Odznaky & Silvestrovský diplom",
        "Ve spodní liště přepínáte mezi Trasami, sbírkou Odznaků a Pamětním diplomem 2027, který se vám odemkne na Silvestra ke stažení v PDF. Šťastnou cestu!"
    )
)

@Composable
fun AppTourOverlay(
    stepIndex: Int,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    onSkip: () -> Unit,
    modifier: Modifier = Modifier
) {
    val safeIndex = stepIndex.coerceIn(0, TOUR_STEPS.lastIndex)
    val step = TOUR_STEPS[safeIndex]
    val isLast = safeIndex == TOUR_STEPS.lastIndex

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xDE050B08))
            .clickable(enabled = false) {},
        contentAlignment = Alignment.Center
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .padding(20.dp)
                .widthIn(max = 420.dp)
                .clip(RoundedCornerShape(26.dp))
                .background(Brush.verticalGradient(listOf(ForestSurface, ForestSurfaceSoft)))
                .border(2.dp, AmberGold.copy(alpha = 0.85f), RoundedCornerShape(26.dp))
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "KROK ${safeIndex + 1} / ${TOUR_STEPS.size}",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = AmberBright,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(AmberBright.copy(alpha = 0.18f))
                        .border(1.dp, AmberBright.copy(alpha = 0.45f), CircleShape)
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                )
                TextButton(
                    onClick = onSkip,
                    modifier = Modifier.testTag("tour_skip_button")
                ) {
                    Text("Přeskočit", color = InkLight, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(AmberBright.copy(alpha = 0.15f))
                        .border(1.dp, AmberBright.copy(alpha = 0.40f), RoundedCornerShape(14.dp))
                ) {
                    Text(step.icon, fontSize = 20.sp)
                }
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(step.title, style = MaterialTheme.typography.titleLarge, color = InkMain)
                    Text(step.text, style = MaterialTheme.typography.bodySmall, color = InkMuted)
                }
            }

            // Progress dots
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TOUR_STEPS.indices.forEach { i ->
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 3.dp)
                            .height(6.dp)
                            .width(if (i == safeIndex) 22.dp else 6.dp)
                            .clip(CircleShape)
                            .background(if (i == safeIndex) AmberBright else Color.White.copy(alpha = 0.25f))
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (safeIndex > 0) {
                    OutlinedButton(
                        onClick = onPrev,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("tour_prev_button")
                    ) {
                        Text("Zpět", color = InkMain, fontWeight = FontWeight.Bold)
                    }
                }
                Button(
                    onClick = onNext,
                    contentPadding = PaddingValues(0.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("tour_next_button")
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Brush.horizontalGradient(listOf(AmberGold, AmberBright, AmberGold))),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = if (isLast) "Začít objevovat" else "Další tip",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF1C1405)
                            )
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = Color(0xFF1C1405),
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ImageZoomOverlay(
    photoPath: String,
    title: String,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xF0090D0B))
            .safeDrawingPadding()
            .padding(14.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = InkMain,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                IconButton(
                    onClick = {
                        scale = (scale - 0.35f).coerceAtLeast(1f)
                        if (scale == 1f) offset = Offset.Zero
                    },
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.White.copy(alpha = 0.14f))
                ) {
                    Icon(Icons.Rounded.ZoomOut, contentDescription = stringResource(R.string.cd_zoom_out), tint = InkMain)
                }
                Text(
                    text = "${(scale * 100).roundToInt()}%",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = AmberLight
                )
                IconButton(
                    onClick = { scale = (scale + 0.35f).coerceAtMost(4f) },
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.White.copy(alpha = 0.14f))
                ) {
                    Icon(Icons.Rounded.ZoomIn, contentDescription = stringResource(R.string.cd_zoom_in), tint = InkMain)
                }
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(AmberBright)
                ) {
                    Icon(Icons.Rounded.Close, contentDescription = stringResource(R.string.cd_close), tint = Color(0xFF1C1405))
                }
            }
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(vertical = 12.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(Color.Black.copy(alpha = 0.45f))
                .pointerInput(Unit) {
                    detectTransformGestures { _, pan, zoom, _ ->
                        val nextScale = (scale * zoom).coerceIn(1f, 4f)
                        scale = nextScale
                        offset = if (nextScale > 1f) offset + pan else Offset.Zero
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            AsyncImage(
                model = File(photoPath),
                contentDescription = title,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer(
                        scaleX = scale,
                        scaleY = scale,
                        translationX = offset.x,
                        translationY = offset.y
                    )
            )
        }

        Text(
            text = "Roztažením prstů nebo tlačítky přiblížíte detaily fotky.",
            style = MaterialTheme.typography.bodySmall,
            color = InkLight,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}
