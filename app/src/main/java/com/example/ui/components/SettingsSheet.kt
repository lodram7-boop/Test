package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.UploadFile
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.example.ui.theme.AmberLight
import com.example.ui.theme.AmberSubtleBorder
import com.example.ui.theme.ErrorRedBg
import com.example.ui.theme.ErrorRedBorder
import com.example.ui.theme.ErrorRedText
import com.example.ui.theme.ForestBg
import com.example.ui.theme.ForestEmeraldSoft
import com.example.ui.theme.ForestGreenButton
import com.example.ui.theme.ForestSurface
import com.example.ui.theme.ForestSurfaceSoft
import com.example.ui.theme.InkMain
import com.example.ui.theme.InkMuted
import com.example.ui.theme.JetBrainsMonoFontFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsSheet(
    completedCount: Int,
    photoCount: Int,
    onExportJson: () -> Unit,
    onImportJson: () -> Unit,
    onReplayNewYear: () -> Unit,
    onStartTour: () -> Unit,
    onResetAllData: () -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var showConfirmReset by remember { mutableStateOf(false) }

    if (showConfirmReset) {
        AlertDialog(
            onDismissRequest = { showConfirmReset = false },
            containerColor = ForestSurface,
            title = { Text("Smazat celý deník?", style = MaterialTheme.typography.titleLarge, color = InkMain) },
            text = {
                Text(
                    "Opravdu chcete vymazat všechny splněné trasy, tipy, kvízy a fotky?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkMuted
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showConfirmReset = false
                        onResetAllData()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD92B2B), contentColor = Color.White),
                    modifier = Modifier.testTag("confirm_reset_button")
                ) {
                    Text("Smazat vše", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showConfirmReset = false }) {
                    Text("Zrušit", color = InkMuted)
                }
            }
        )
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
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Rounded.Settings, contentDescription = null, tint = AmberBright)
                    Text("Nastavení a záloha", style = MaterialTheme.typography.titleLarge, color = InkMain)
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
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "ZÁLOHA DENÍKU A FOTEK",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = ForestEmeraldSoft
                )
                Text(
                    text = "Data i nahrané fotky se ukládají lokálně v telefonu. Můžete si je kdykoliv exportovat do souboru .json.",
                    style = MaterialTheme.typography.bodySmall,
                    color = InkMuted
                )

                Button(
                    onClick = onExportJson,
                    colors = ButtonDefaults.buttonColors(containerColor = ForestGreenButton, contentColor = Color.White),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("export_backup_button")
                ) {
                    Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Stáhnout zálohu deníku (.json)", fontWeight = FontWeight.ExtraBold)
                }

                OutlinedButton(
                    onClick = onImportJson,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("import_backup_button")
                ) {
                    Icon(Icons.Rounded.UploadFile, contentDescription = null, tint = AmberBright, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Obnovit ze zálohy (.json)", color = InkMain, fontWeight = FontWeight.Bold)
                }

                Text(
                    text = "Uloženo: $completedCount/12 splněných tras • $photoCount fotek v paměti",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 11.sp,
                    color = InkMuted,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(ForestBg)
                        .border(1.dp, AmberSubtleBorder, RoundedCornerShape(12.dp))
                        .padding(12.dp)
                )

                HorizontalDivider(color = AmberSubtleBorder)

                Text(
                    text = "NOVOROČNÍ ANIMACE & PRŮVODCE",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = AmberBright
                )

                OutlinedButton(
                    onClick = onReplayNewYear,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("replay_newyear_button")
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = AmberBright, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Přehrát znovu novoroční odhalení", color = AmberLight, fontWeight = FontWeight.Bold)
                }

                OutlinedButton(
                    onClick = onStartTour,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("start_tour_button")
                ) {
                    Icon(Icons.Rounded.Explore, contentDescription = null, tint = ForestEmeraldSoft, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Spustit průvodce aplikací", color = ForestEmeraldSoft, fontWeight = FontWeight.Bold)
                }

                HorizontalDivider(color = AmberSubtleBorder)

                Text(
                    text = "RESET DAT",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFFF87171)
                )

                Button(
                    onClick = { showConfirmReset = true },
                    colors = ButtonDefaults.buttonColors(containerColor = ErrorRedBg, contentColor = ErrorRedText),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .border(1.dp, ErrorRedBorder, RoundedCornerShape(14.dp))
                        .testTag("reset_all_data_button")
                ) {
                    Icon(Icons.Rounded.DeleteForever, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Smazat všechny splněné trasy a fotky", fontWeight = FontWeight.ExtraBold)
                }

                Spacer(Modifier.height(8.dp))
            }
        }
    }
}
