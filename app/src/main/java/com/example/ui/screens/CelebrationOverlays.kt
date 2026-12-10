package com.example.ui.screens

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Air
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.ConfettiOverlay
import com.example.ui.theme.AmberBright
import com.example.ui.theme.AmberGold
import com.example.ui.theme.AmberLight
import com.example.ui.theme.ForestSurface
import com.example.ui.theme.InkMain
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.ParchmentBrown
import com.example.ui.theme.ParchmentGoldTint
import com.example.ui.theme.ParchmentInk
import com.example.ui.theme.ParchmentWhite

@Composable
fun NewYearRevealOverlay(
    onEnter2027: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(Color(0xFF0B1710), Color(0xFF14261C), Color(0xFF0D1B13)))
            ),
        contentAlignment = Alignment.Center
    ) {
        ConfettiOverlay(continuous = true)

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(18.dp),
            modifier = Modifier
                .padding(24.dp)
                .widthIn(max = 440.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(
                    Brush.linearGradient(listOf(ParchmentWhite, ParchmentWhite, ParchmentGoldTint))
                )
                .border(2.dp, AmberGold.copy(alpha = 0.78f), RoundedCornerShape(28.dp))
                .padding(28.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(Color(0xFFFEF3C7))
                    .border(1.2.dp, AmberGold.copy(alpha = 0.65f), RoundedCornerShape(18.dp))
            ) {
                Icon(
                    Icons.Rounded.AutoAwesome,
                    contentDescription = null,
                    tint = ParchmentBrown,
                    modifier = Modifier.size(32.dp)
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "1. LEDNA 2027 • 00:00",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.8.sp,
                    color = ParchmentBrown
                )
                Text(
                    text = "Šťastný nový rok 2027!",
                    style = MaterialTheme.typography.displaySmall,
                    color = ParchmentInk,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Pečeť je prolomena — vaše společná cesta Rok na značkách 2027 právě začíná!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF44403C),
                    textAlign = TextAlign.Center
                )
            }

            Button(
                onClick = onEnter2027,
                contentPadding = PaddingValues(0.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("enter_2027_button")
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
                            text = "Vstoupit do roku 2027",
                            style = MaterialTheme.typography.titleMedium,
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
}

@Composable
fun ParaglidingSurpriseOverlay(
    onReplayFanfare: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xEE0B1710)),
        contentAlignment = Alignment.Center
    ) {
        ConfettiOverlay(continuous = true)

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .padding(22.dp)
                .widthIn(max = 440.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(Brush.linearGradient(listOf(ForestSurface, Color(0xFF1E3A2B))))
                .border(2.dp, AmberBright.copy(alpha = 0.72f), RoundedCornerShape(28.dp))
                .padding(24.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(AmberBright.copy(alpha = 0.2f))
                    .border(1.dp, AmberBright.copy(alpha = 0.5f), RoundedCornerShape(18.dp))
            ) {
                Icon(Icons.Rounded.Air, contentDescription = null, tint = AmberBright, modifier = Modifier.size(32.dp))
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(AmberBright.copy(alpha = 0.18f))
                    .border(1.dp, AmberBright.copy(alpha = 0.45f), RoundedCornerShape(50))
                    .padding(horizontal = 12.dp, vertical = 5.dp)
            ) {
                Icon(Icons.Rounded.VolumeUp, contentDescription = null, tint = AmberLight, modifier = Modifier.size(14.dp))
                Text(
                    text = "FANFÁRY • SRPNOVÉ PŘEKVAPENÍ",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = AmberLight
                )
            }

            Text(
                text = "Vyhráli jste let na padáku na tandemu!",
                style = MaterialTheme.typography.headlineMedium,
                color = InkMain,
                textAlign = TextAlign.Center
            )

            Text(
                text = "Nad hřebeny Beskyd vás v srpnu nečeká jen obyčejný pochod — společně si zaletíte paragliding v tandemu!",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFD1FAE5),
                textAlign = TextAlign.Center
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedButton(
                    onClick = onReplayFanfare,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("replay_fanfare_button")
                ) {
                    Icon(Icons.Rounded.VolumeUp, contentDescription = null, tint = AmberLight, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.size(8.dp))
                    Text("Zahrát fanfáry znovu", color = AmberLight, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AmberBright,
                        contentColor = Color(0xFF1C1405)
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("close_paragliding_button")
                ) {
                    Text("Paráda, jdeme na to!", fontWeight = FontWeight.ExtraBold)
                    Spacer(Modifier.size(6.dp))
                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}
