package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AcUnit
import androidx.compose.material.icons.rounded.AddPhotoAlternate
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DirectionsBike
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Festival
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Upload
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.RouteCompletionEntity
import com.example.model.ActiveRouteView
import com.example.model.JournalConstants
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
import com.example.viewmodel.JournalDates
import kotlinx.coroutines.launch
import java.io.File
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompleteRouteSheet(
    route: ActiveRouteView,
    nowMs: Long,
    existingCompletion: RouteCompletionEntity?,
    pendingPhotoPath: String?,
    onPickPhoto: () -> Unit,
    onGenerateTestPhoto: suspend () -> String?,
    onPhotoPathChanged: (String?) -> Unit,
    onDismiss: () -> Unit,
    onSubmit: (
        date: String,
        rating: Int,
        q1: String,
        q2: String,
        q3: String,
        overnight: Boolean,
        bike: Boolean,
        skis: Boolean,
        photoPath: String
    ) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()

    var dateText by remember(route.month, existingCompletion) {
        mutableStateOf(existingCompletion?.date ?: JournalDates.formatIsoDate(nowMs))
    }
    var ratingFloat by remember(route.month, existingCompletion) {
        mutableFloatStateOf((existingCompletion?.rating ?: 8).toFloat())
    }
    var q1 by remember(route.month, existingCompletion) { mutableStateOf(existingCompletion?.q1.orEmpty()) }
    var q2 by remember(route.month, existingCompletion) { mutableStateOf(existingCompletion?.q2.orEmpty()) }
    var q3 by remember(route.month, existingCompletion) { mutableStateOf(existingCompletion?.q3.orEmpty()) }
    var overnight by remember(route.month, existingCompletion) { mutableStateOf(existingCompletion?.overnight == true) }
    var bike by remember(route.month, existingCompletion) { mutableStateOf(existingCompletion?.bike == true) }
    var skis by remember(route.month, existingCompletion) { mutableStateOf(existingCompletion?.skis == true) }
    var showPhotoError by remember { mutableStateOf(false) }
    var showFieldsError by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }

    val ratingInt = ratingFloat.roundToInt().coerceIn(0, 10)
    val ratingMeta = JournalConstants.RATING_META[ratingInt]
    val hasPhoto = !pendingPhotoPath.isNullOrBlank() && File(pendingPhotoPath).exists()

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(initialSelectedDateMillis = nowMs)
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { ms ->
                            dateText = JournalDates.formatIsoDate(ms)
                        }
                        showDatePicker = false
                    }
                ) { Text("Vybrat", color = AmberBright, fontWeight = FontWeight.Bold) }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Zrušit") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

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
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ForestSurface)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Splnit výlet — ${route.monthName}",
                        style = MaterialTheme.typography.titleLarge,
                        color = InkMain,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = route.title,
                        style = MaterialTheme.typography.bodySmall,
                        color = AmberBright,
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
                        .testTag("close_complete_modal_button")
                ) {
                    Icon(Icons.Rounded.Close, contentDescription = stringResource(R.string.cd_close), tint = InkMain)
                }
            }
            HorizontalDivider(color = AmberSubtleBorder)

            // Form body
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // 1. Required Photo Section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(ForestSurface)
                        .border(1.dp, AmberSubtleBorder, RoundedCornerShape(18.dp))
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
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
                            Icon(Icons.Rounded.CameraAlt, contentDescription = null, tint = AmberBright, modifier = Modifier.size(16.dp))
                            Text(
                                text = "FOTKA Z VÝLETU",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = AmberBright
                            )
                        }
                        Text(
                            text = "* POVINNÉ",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 9.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = ErrorRedText,
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(ErrorRedBg)
                                .border(1.dp, ErrorRedBorder, CircleShape)
                                .padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }

                    Text(
                        text = "Vlastní společná fotka z výletu nahradí mapu na kartě měsíce a objeví se ve vašem silvestrovém diplomu.",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkMuted
                    )

                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(176.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(ForestBg)
                            .border(1.5.dp, AmberBright.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
                    ) {
                        if (hasPhoto && pendingPhotoPath != null) {
                            AsyncImage(
                                model = File(pendingPhotoPath),
                                contentDescription = stringResource(R.string.cd_trip_photo),
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        } else {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Icon(Icons.Rounded.AddPhotoAlternate, contentDescription = null, tint = AmberBright.copy(alpha = 0.78f), modifier = Modifier.size(34.dp))
                                Text("Zatím není vybraná žádná fotka", style = MaterialTheme.typography.titleSmall, color = InkMain)
                                Text(
                                    "Fotka se automaticky zmenší (max. 1200 px) a bezpečně uloží.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkLight
                                )
                            }
                        }
                    }

                    if (showPhotoError && !hasPhoto) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(ErrorRedBg)
                                .border(1.dp, ErrorRedBorder, RoundedCornerShape(12.dp))
                                .padding(10.dp)
                        ) {
                            Icon(Icons.Rounded.ErrorOutline, contentDescription = null, tint = ErrorRedText, modifier = Modifier.size(18.dp))
                            Text(
                                text = "Pro splnění trasy je potřeba nejdříve nahrát vlastní fotku z výletu.",
                                style = MaterialTheme.typography.bodySmall,
                                color = ErrorRedText
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = {
                                showPhotoError = false
                                onPickPhoto()
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ForestGreenButton,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("pick_photo_button")
                        ) {
                            Icon(Icons.Rounded.Upload, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Z galerie", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
                        }

                        OutlinedButton(
                            onClick = {
                                showPhotoError = false
                                scope.launch {
                                    val generated = onGenerateTestPhoto()
                                    if (generated != null) onPhotoPathChanged(generated)
                                }
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("generate_test_photo_button")
                        ) {
                            Icon(Icons.Rounded.AutoFixHigh, contentDescription = null, tint = AmberBright, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Testovací fotka", fontSize = 12.sp, color = AmberLight, fontWeight = FontWeight.ExtraBold)
                        }
                    }
                }

                // 2. Date field
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(Icons.Rounded.CalendarMonth, contentDescription = null, tint = AmberBright, modifier = Modifier.size(15.dp))
                        Text(
                            text = "DATUM SPLNĚNÍ VÝLETU",
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 10.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = AmberBright
                        )
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(ForestSurface)
                            .border(1.dp, AmberSubtleBorder, RoundedCornerShape(14.dp))
                            .clickable { showDatePicker = true }
                            .padding(horizontal = 14.dp, vertical = 14.dp)
                            .testTag("complete_date_picker_button")
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = dateText,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = InkMain
                            )
                            Text("Změnit", style = MaterialTheme.typography.labelLarge, color = AmberBright)
                        }
                    }
                }

                // 3. Rating Slider (0 - 10)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(ForestSurface)
                        .border(1.dp, AmberSubtleBorder, RoundedCornerShape(18.dp))
                        .padding(14.dp),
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
                            Icon(Icons.Rounded.Star, contentDescription = null, tint = AmberBright, modifier = Modifier.size(16.dp))
                            Text(
                                text = "HODNOCENÍ TRASY",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = AmberBright
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(ratingMeta.emoji, fontSize = 20.sp)
                            Text(
                                text = "$ratingInt",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = InkMain
                            )
                            Text(
                                text = "/ 10",
                                fontFamily = JetBrainsMonoFontFamily,
                                fontSize = 12.sp,
                                color = InkLight
                            )
                        }
                    }

                    Slider(
                        value = ratingFloat,
                        onValueChange = { ratingFloat = it },
                        valueRange = 0f..10f,
                        steps = 9,
                        colors = SliderDefaults.colors(
                            thumbColor = AmberBright,
                            activeTrackColor = ForestEmerald,
                            inactiveTrackColor = ForestBg
                        ),
                        modifier = Modifier.testTag("complete_rating_slider")
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("0", fontFamily = JetBrainsMonoFontFamily, fontSize = 11.sp, color = InkLight)
                        Text(ratingMeta.label, style = MaterialTheme.typography.labelLarge, color = ForestEmeraldSoft)
                        Text("10", fontFamily = JetBrainsMonoFontFamily, fontSize = 11.sp, color = InkLight)
                    }
                }

                // 4. Chronicle Questions Q1, Q2, Q3
                ChronicleTextField(
                    label = "1. CO SE VÁM LÍBILO NEJVÍCE? *",
                    value = q1,
                    onValueChange = {
                        q1 = it
                        showFieldsError = false
                    },
                    placeholder = "Výhled z hřebene, tiché lesy, borůvkový koláč...",
                    tag = "complete_q1_input"
                )
                ChronicleTextField(
                    label = "2. JAKÝ MOMENT SI BUDETE PAMATOVAT? *",
                    value = q2,
                    onValueChange = {
                        q2 = it
                        showFieldsError = false
                    },
                    placeholder = "Když vykouklo slunce nad mlhou, srnka u cesty...",
                    tag = "complete_q2_input"
                )
                ChronicleTextField(
                    label = "3. KRÁTKÁ POZNÁMKA DO KRONIKY (VOLITELNÉ)",
                    value = q3,
                    onValueChange = { q3 = it },
                    placeholder = "Cokoliv dalšího na památku...",
                    tag = "complete_q3_input"
                )

                if (showFieldsError) {
                    Text(
                        text = "Vyplňte prosím první dvě povinné otázky do kroniky.",
                        style = MaterialTheme.typography.bodySmall,
                        color = ErrorRedText
                    )
                }

                // 5. Special Badge Checkboxes
                BadgeToggleRow(
                    icon = Icons.Rounded.Festival,
                    iconTint = ForestEmeraldSoft,
                    title = "Přespali jsme venku (stan / širák / útulna)",
                    subtitle = "Odemkne turistický odznak Jako za mlada.",
                    checked = overnight,
                    onCheckedChange = { overnight = it }
                )
                BadgeToggleRow(
                    icon = Icons.Rounded.DirectionsBike,
                    iconTint = Color(0xFF7DD3FC),
                    title = "Absolvováno na kole",
                    subtitle = "Odemkne odznak Řidítkama napřed.",
                    checked = bike,
                    onCheckedChange = { bike = it }
                )
                BadgeToggleRow(
                    icon = Icons.Rounded.AcUnit,
                    iconTint = Color(0xFF67E8F9),
                    title = "Absolvováno na běžkách",
                    subtitle = "Odemkne odznak Koukalová by koukala.",
                    checked = skis,
                    onCheckedChange = { skis = it }
                )

                // Status hint
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (hasPhoto) ForestEmerald.copy(alpha = 0.14f) else AmberBright.copy(alpha = 0.14f))
                        .border(
                            1.dp,
                            if (hasPhoto) ForestEmerald.copy(alpha = 0.35f) else AmberBright.copy(alpha = 0.35f),
                            RoundedCornerShape(12.dp)
                        )
                        .padding(11.dp)
                ) {
                    Icon(
                        if (hasPhoto) Icons.Rounded.CheckCircle else Icons.Rounded.CameraAlt,
                        contentDescription = null,
                        tint = if (hasPhoto) ForestEmeraldSoft else AmberBright,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = if (hasPhoto) {
                            "Fotka je připravená — můžete uložit splněný výlet."
                        } else {
                            "Pro dokončení výletu chybí nahrát povinná fotka z trasy."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = if (hasPhoto) ForestEmeraldSoft else AmberLight
                    )
                }

                // Action buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.height(52.dp)
                    ) {
                        Text("Zrušit", color = InkMuted, fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = {
                            if (!hasPhoto || pendingPhotoPath == null) {
                                showPhotoError = true
                                return@Button
                            }
                            if (q1.isBlank() || q2.isBlank()) {
                                showFieldsError = true
                                return@Button
                            }
                            onSubmit(
                                dateText,
                                ratingInt,
                                q1.trim(),
                                q2.trim(),
                                q3.trim(),
                                overnight,
                                bike,
                                skis,
                                pendingPhotoPath
                            )
                        },
                        contentPadding = PaddingValues(0.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("save_completed_trip_button")
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    if (hasPhoto) {
                                        Brush.horizontalGradient(listOf(AmberGold, AmberBright, AmberGold))
                                    } else {
                                        Brush.horizontalGradient(listOf(Color(0xFF44403C), Color(0xFF57534E)))
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (hasPhoto) "Uložit splněný výlet" else "Nejprve nahrajte fotku",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = if (hasPhoto) Color(0xFF1C1405) else InkMuted
                            )
                        }
                    }
                }

                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun ChronicleTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    tag: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = label,
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 10.5.sp,
            fontWeight = FontWeight.ExtraBold,
            color = AmberBright
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, color = InkLight, fontSize = 13.sp) },
            minLines = 2,
            maxLines = 4,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = AmberBright,
                unfocusedBorderColor = AmberSubtleBorder,
                focusedTextColor = InkMain,
                unfocusedTextColor = InkMain,
                focusedContainerColor = ForestSurface,
                unfocusedContainerColor = ForestSurface
            ),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag(tag)
        )
    }
}

@Composable
private fun BadgeToggleRow(
    icon: ImageVector,
    iconTint: Color,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(ForestSurface)
            .border(1.dp, AmberSubtleBorder, RoundedCornerShape(14.dp))
            .clickable { onCheckedChange(!checked) }
            .padding(horizontal = 10.dp, vertical = 10.dp)
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = AmberBright,
                checkmarkColor = Color(0xFF1C1405)
            )
        )
        Column(modifier = Modifier.weight(1f)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(15.dp))
                Text(title, style = MaterialTheme.typography.titleSmall, color = InkMain)
            }
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = InkMuted)
        }
    }
}
