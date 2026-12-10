package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Restore
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.AmberBright
import com.example.ui.theme.AmberGold
import com.example.ui.theme.AmberLight
import com.example.ui.theme.AmberSubtleBorder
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

private data class TimeJumpPreset(
    val title: String,
    val subtitle: String,
    val targetMs: Long,
    val highlightGold: Boolean = false,
    val resetSealForJan1: Boolean = false,
    val tag: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimeSimulatorSheet(
    autoDeactivateOnRewind: Boolean,
    simOffline: Boolean,
    onJumpTime: (Long?, Boolean) -> Unit,
    onToggleAutoDeactivate: (Boolean) -> Unit,
    onToggleSimOffline: (Boolean) -> Unit,
    onSeedDemoData: () -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val presets = listOf(
        TimeJumpPreset(
            "24. 12. 2026 • 18:00",
            "Štědrý den – úplně zapečetěno",
            JournalDates.parseLocalDateTime(2026, 12, 24, 18, 0, 0),
            tag = "jump_christmas"
        ),
        TimeJumpPreset(
            "30. 12. 2026 • 12:00",
            "První indicie před odhalením",
            JournalDates.parseLocalDateTime(2026, 12, 30, 12, 0, 0),
            highlightGold = true,
            tag = "jump_dec30"
        ),
        TimeJumpPreset(
            "31. 12. 2026 • 23:59:43",
            "17 s do půlnoci – odpočet + hvězda!",
            JournalDates.parseLocalDateTime(2026, 12, 31, 23, 59, 43),
            highlightGold = true,
            tag = "jump_midnight"
        ),
        TimeJumpPreset(
            "1. 1. 2027 • 00:05",
            "Nový rok – prolomení pečeti & Leden",
            JournalDates.parseLocalDateTime(2027, 1, 1, 0, 5, 0),
            resetSealForJan1 = true,
            tag = "jump_jan1"
        ),
        TimeJumpPreset(
            "25. 6. 2027 • 12:00",
            "Červenec – slepá mapa Moravský kras",
            JournalDates.parseLocalDateTime(2027, 6, 25, 12, 0, 0),
            tag = "jump_jun25"
        ),
        TimeJumpPreset(
            "25. 7. 2027 • 12:00",
            "Srpen – hádání Beskydy + fanfáry",
            JournalDates.parseLocalDateTime(2027, 7, 25, 12, 0, 0),
            highlightGold = true,
            tag = "jump_jul25"
        ),
        TimeJumpPreset(
            "31. 12. 2027 • 12:00",
            "Silvestr 2027 – Diplom & PDF",
            JournalDates.parseLocalDateTime(2027, 12, 31, 12, 0, 0),
            highlightGold = true,
            tag = "jump_dec31"
        )
    )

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
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ForestSurface)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Rounded.Schedule, contentDescription = null, tint = AmberBright)
                    Column {
                        Text("Simulátor času & testovací režim", style = MaterialTheme.typography.titleLarge, color = InkMain)
                        Text("Testování brán, odhalení, slepých map i diplomu", style = MaterialTheme.typography.bodySmall, color = InkMuted)
                    }
                }
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.10f))
                ) {
                    Icon(Icons.Rounded.Close, contentDescription = stringResource(R.string.cd_close), tint = InkMain)
                }
            }
            HorizontalDivider(color = AmberSubtleBorder)

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                presets.forEach { preset ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(if (preset.highlightGold) Color(0xFF2B2310) else ForestSurface)
                            .border(
                                1.dp,
                                if (preset.highlightGold) AmberBright.copy(alpha = 0.45f) else Color.White.copy(alpha = 0.12f),
                                RoundedCornerShape(16.dp)
                            )
                            .clickable { onJumpTime(preset.targetMs, preset.resetSealForJan1) }
                            .padding(horizontal = 14.dp, vertical = 11.dp)
                            .testTag(preset.tag)
                    ) {
                        Text(
                            text = preset.title,
                            fontFamily = JetBrainsMonoFontFamily,
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (preset.highlightGold) AmberLight else ForestEmeraldSoft
                        )
                        Text(
                            text = preset.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = InkMuted
                        )
                    }
                }

                HorizontalDivider(color = Color.White.copy(alpha = 0.10f))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(ForestBg)
                        .clickable { onToggleAutoDeactivate(!autoDeactivateOnRewind) }
                        .padding(horizontal = 8.dp, vertical = 8.dp)
                ) {
                    Checkbox(
                        checked = autoDeactivateOnRewind,
                        onCheckedChange = onToggleAutoDeactivate,
                        colors = CheckboxDefaults.colors(checkedColor = ForestEmerald, checkmarkColor = Color(0xFF071A0E))
                    )
                    Column {
                        Text("Při vrácení času deaktivovat budoucí trasy", style = MaterialTheme.typography.titleSmall, color = InkMain)
                        Text("Smaže budoucí splnění a fotky při posunu zpět.", style = MaterialTheme.typography.bodySmall, color = InkLight)
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(ForestBg)
                        .clickable { onToggleSimOffline(!simOffline) }
                        .padding(horizontal = 8.dp, vertical = 8.dp)
                ) {
                    Checkbox(
                        checked = simOffline,
                        onCheckedChange = onToggleSimOffline,
                        colors = CheckboxDefaults.colors(checkedColor = AmberBright, checkmarkColor = Color(0xFF1C1405))
                    )
                    Column {
                        Text("Simulovat Offline režim", style = MaterialTheme.typography.titleSmall, color = InkMain)
                        Text("Přepne živou mapu na statický offline náhled s profilem.", style = MaterialTheme.typography.bodySmall, color = InkLight)
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { onJumpTime(null, false) },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("reset_realtime_button")
                    ) {
                        Icon(Icons.Rounded.Restore, contentDescription = null, tint = InkMain, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Reálný čas", color = InkMain, fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = onSeedDemoData,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ForestGreenButton,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1.3f)
                            .height(48.dp)
                            .testTag("seed_demo_data_button")
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Ukázková data", fontWeight = FontWeight.ExtraBold)
                    }
                }

                Spacer(Modifier.height(8.dp))
            }
        }
    }
}
