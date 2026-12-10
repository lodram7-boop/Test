package com.example

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.MilitaryTech
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.JournalStats
import com.example.model.MainTab
import com.example.ui.components.AppEmblemLogo
import com.example.ui.components.AppTourOverlay
import com.example.ui.components.ConfettiOverlay
import com.example.ui.components.ForestAtmosphereBackground
import com.example.ui.components.ImageZoomOverlay
import com.example.ui.components.SettingsSheet
import com.example.ui.components.TimeSimulatorSheet
import com.example.ui.screens.CompleteRouteSheet
import com.example.ui.screens.DeferredSealScreen
import com.example.ui.screens.DiplomaTabScreen
import com.example.ui.screens.MysteryScreen
import com.example.ui.screens.NewYearRevealOverlay
import com.example.ui.screens.ParaglidingSurpriseOverlay
import com.example.ui.screens.RouteDetailSheet
import com.example.ui.screens.RoutesTabScreen
import com.example.ui.screens.StatsTabScreen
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
import com.example.ui.theme.ForestSurface
import com.example.ui.theme.ForestSurfaceSoft
import com.example.ui.theme.InkLight
import com.example.ui.theme.InkMain
import com.example.ui.theme.InkMuted
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.RokNaZnackachTheme
import com.example.viewmodel.AppToastType
import com.example.viewmodel.JournalDates
import com.example.viewmodel.JournalUiState
import com.example.viewmodel.JournalViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT)
        )
        setContent {
            RokNaZnackachTheme {
                RokNaZnackachRoot()
            }
        }
    }
}

@Composable
private fun RokNaZnackachRoot(
    viewModel: JournalViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val stats = remember(
        uiState.completions,
        uiState.guesses,
        uiState.quizzes,
        uiState.revealedFacts,
        uiState.variantByMonth,
        uiState.nowMs
    ) {
        uiState.computeStats()
    }

    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    var lastToastType by remember { mutableStateOf(AppToastType.INFO) }
    var pendingPhotoPath by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(uiState.openCompleteMonth) {
        pendingPhotoPath = uiState.openCompleteMonth?.let { m ->
            uiState.completions[m]?.photoPath?.takeIf { it.isNotBlank() }
        }
    }

    LaunchedEffect(Unit) {
        viewModel.toasts.collect { toast ->
            lastToastType = toast.type
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(
                message = toast.text,
                duration = SnackbarDuration.Short
            )
        }
    }

    // Zero-permission Android Photo Picker for trip photos
    val pickPhotoLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                val compressedPath = viewModel.compressPickedPhoto(uri)
                if (compressedPath != null) {
                    pendingPhotoPath = compressedPath
                }
            }
        }
    }

    // SAF JSON Backup Export & Import
    val exportJsonLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            viewModel.exportBackupToUri(uri)
        }
    }

    val importJsonLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            viewModel.importBackupFromUri(uri)
        }
    }

    // SAF PDF Diploma Export
    val exportPdfLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri ->
        if (uri != null) {
            viewModel.exportDiplomaPdfToUri(uri)
        }
    }

    // Back navigation handling for overlays & non-home tabs
    BackHandler(enabled = uiState.zoomPhotoPath != null) {
        viewModel.closeImageZoom()
    }
    BackHandler(enabled = uiState.zoomPhotoPath == null && uiState.showTourOverlay) {
        viewModel.closeAppTour(markDone = true)
    }
    BackHandler(enabled = uiState.zoomPhotoPath == null && !uiState.showTourOverlay && uiState.showParaglidingSurprise) {
        viewModel.closeParaglidingSurprise()
    }
    BackHandler(enabled = uiState.zoomPhotoPath == null && !uiState.showTourOverlay && !uiState.showParaglidingSurprise && uiState.showNewYearOverlay) {
        viewModel.enterYear2027FromOverlay()
    }
    BackHandler(
        enabled = uiState.zoomPhotoPath == null &&
            !uiState.showTourOverlay &&
            !uiState.showParaglidingSurprise &&
            !uiState.showNewYearOverlay &&
            !uiState.isPre2027 &&
            uiState.sealBroken2027 &&
            uiState.activeTab != MainTab.ROUTES
    ) {
        viewModel.selectTab(MainTab.ROUTES)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        ForestAtmosphereBackground(
            showTopoLayer = !uiState.isPre2027 && uiState.sealBroken2027
        )

        // Primary screen state router
        when {
            uiState.isPre2027 -> {
                MysteryScreen(
                    nowMs = uiState.nowMs,
                    onOpenTimeSimulator = { viewModel.setShowTimeSimulator(true) }
                )
            }

            !uiState.sealBroken2027 -> {
                DeferredSealScreen(
                    nowMs = uiState.nowMs,
                    isBreaking = uiState.isDeferredSealBreaking,
                    onBreakSeal = { viewModel.triggerManualSealBreak() },
                    onOpenTimeSimulator = { viewModel.setShowTimeSimulator(true) }
                )
            }

            else -> {
                MainJournalShell(
                    uiState = uiState,
                    stats = stats,
                    onSelectTab = viewModel::selectTab,
                    onOpenRoute = viewModel::openRouteDetail,
                    onOpenSettings = { viewModel.setShowSettings(true) },
                    onOpenTimeSimulator = { viewModel.setShowTimeSimulator(true) },
                    onExportPdf = { exportPdfLauncher.launch("rok-na-znackach-2027-diplom.pdf") }
                )
            }
        }

        // One-shot celebratory confetti burst overlay
        ConfettiOverlay(burstId = uiState.confettiBurstId)

        // Modal Bottom Sheets
        val detailMonth = uiState.openDetailMonth
        if (detailMonth != null) {
            val detailRoute = uiState.activeRouteView(detailMonth)
            if (detailRoute != null) {
                RouteDetailSheet(
                    route = detailRoute,
                    status = uiState.routeStatus(detailMonth),
                    isOffline = uiState.isOffline,
                    firstHalfCompleted = uiState.firstHalfCompletedCount(),
                    completion = uiState.completions[detailMonth],
                    guess = uiState.guesses[detailMonth],
                    quiz = uiState.quizzes[detailMonth],
                    revealedFacts = uiState.revealedFacts,
                    onDismiss = viewModel::closeRouteDetail,
                    onSelectVariant = { variantKey -> viewModel.setRouteVariant(detailMonth, variantKey) },
                    onSubmitGuess = { guessInput -> viewModel.submitAreaGuess(detailMonth, guessInput) },
                    onRevealFact = viewModel::revealSecretFact,
                    onSubmitQuiz = { qIdx, ans -> viewModel.submitQuizAnswer(detailMonth, qIdx, ans) },
                    onOpenComplete = { viewModel.openCompleteModal(detailMonth) },
                    onZoomPhoto = viewModel::openImageZoom
                )
            }
        }

        val completeMonth = uiState.openCompleteMonth
        if (completeMonth != null) {
            val completeRoute = uiState.activeRouteView(completeMonth)
            if (completeRoute != null) {
                CompleteRouteSheet(
                    route = completeRoute,
                    nowMs = uiState.nowMs,
                    existingCompletion = uiState.completions[completeMonth],
                    pendingPhotoPath = pendingPhotoPath,
                    onPickPhoto = {
                        pickPhotoLauncher.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )
                    },
                    onGenerateTestPhoto = { viewModel.generateTestPhoto(completeMonth) },
                    onPhotoPathChanged = { pendingPhotoPath = it },
                    onDismiss = viewModel::closeCompleteModal,
                    onSubmit = { date, rating, q1, q2, q3, overnight, bike, skis, photoPath ->
                        viewModel.saveTripCompletion(
                            month = completeMonth,
                            date = date,
                            rating = rating,
                            q1 = q1,
                            q2 = q2,
                            q3 = q3,
                            overnight = overnight,
                            bike = bike,
                            skis = skis,
                            photoPath = photoPath
                        )
                    }
                )
            }
        }

        if (uiState.showTimeSimulator) {
            TimeSimulatorSheet(
                autoDeactivateOnRewind = uiState.autoDeactivateOnRewind,
                simOffline = uiState.simOffline,
                onJumpTime = viewModel::jumpToSimulatedTime,
                onToggleAutoDeactivate = viewModel::setAutoDeactivateOnRewind,
                onToggleSimOffline = viewModel::setSimOffline,
                onSeedDemoData = viewModel::seedDemoData,
                onDismiss = { viewModel.setShowTimeSimulator(false) }
            )
        }

        if (uiState.showSettings) {
            val photoCount = uiState.completions.values.count { it.photoPath.isNotBlank() }
            SettingsSheet(
                completedCount = uiState.completions.size,
                photoCount = photoCount,
                onExportJson = { exportJsonLauncher.launch("rok-na-znackach-2027-zaloha.json") },
                onImportJson = { importJsonLauncher.launch(arrayOf("application/json", "text/plain", "*/*")) },
                onReplayNewYear = viewModel::replayNewYearIntro,
                onStartTour = viewModel::startAppTour,
                onResetAllData = viewModel::resetAllData,
                onDismiss = { viewModel.setShowSettings(false) }
            )
        }

        // Full-screen celebratory & guide overlays
        if (uiState.showNewYearOverlay) {
            NewYearRevealOverlay(
                onEnter2027 = viewModel::enterYear2027FromOverlay
            )
        }

        if (uiState.showParaglidingSurprise) {
            ParaglidingSurpriseOverlay(
                onReplayFanfare = viewModel::replayFanfare,
                onDismiss = viewModel::closeParaglidingSurprise
            )
        }

        if (uiState.showTourOverlay && !uiState.showNewYearOverlay) {
            AppTourOverlay(
                stepIndex = uiState.tourStepIndex,
                onPrev = viewModel::prevTourStep,
                onNext = viewModel::nextTourStep,
                onSkip = { viewModel.closeAppTour(markDone = true) }
            )
        }

        val zoomPath = uiState.zoomPhotoPath
        if (zoomPath != null) {
            ImageZoomOverlay(
                photoPath = zoomPath,
                title = uiState.zoomPhotoTitle,
                onDismiss = viewModel::closeImageZoom
            )
        }

        // Styled toast snackbar host
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 84.dp)
        ) { data ->
            val (containerBg, borderColor, textColor) = when (lastToastType) {
                AppToastType.SUCCESS -> Triple(Color(0xFF0E291A), ForestEmerald.copy(alpha = 0.7f), ForestEmeraldSoft)
                AppToastType.ERROR -> Triple(ErrorRedBg, ErrorRedBorder, ErrorRedText)
                AppToastType.INFO -> Triple(ForestSurface, AmberSubtleBorder, InkMain)
            }
            Snackbar(
                containerColor = containerBg,
                contentColor = textColor,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.border(1.dp, borderColor, RoundedCornerShape(16.dp))
            ) {
                Text(
                    text = data.visuals.message,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold,
                    color = textColor
                )
            }
        }
    }
}

@Composable
private fun MainJournalShell(
    uiState: JournalUiState,
    stats: JournalStats,
    onSelectTab: (MainTab) -> Unit,
    onOpenRoute: (Int) -> Unit,
    onOpenSettings: () -> Unit,
    onOpenTimeSimulator: () -> Unit,
    onExportPdf: () -> Unit
) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 840.dp

        if (useNavRail) {
            Row(modifier = Modifier.fillMaxSize()) {
                NavigationRail(
                    containerColor = ForestSurface.copy(alpha = 0.94f),
                    contentColor = InkMain,
                    header = {
                        Spacer(Modifier.height(10.dp))
                        AppEmblemLogo(size = 44.dp)
                    },
                    modifier = Modifier
                        .fillMaxHeight()
                        .statusBarsPadding()
                        .navigationBarsPadding()
                        .border(1.dp, AmberSubtleBorder)
                ) {
                    Spacer(Modifier.height(16.dp))
                    MainTab.entries.forEach { tab ->
                        val selected = uiState.activeTab == tab
                        NavigationRailItem(
                            selected = selected,
                            onClick = { onSelectTab(tab) },
                            icon = { TabIcon(tab, selected) },
                            label = { Text(tabLabel(tab), fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = Color(0xFF1C1405),
                                selectedTextColor = AmberBright,
                                indicatorColor = AmberBright,
                                unselectedIconColor = InkMuted,
                                unselectedTextColor = InkLight
                            ),
                            modifier = Modifier.testTag("nav_rail_${tab.name.lowercase()}")
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    JournalFloatingHeader(
                        uiState = uiState,
                        onOpenSettings = onOpenSettings,
                        onOpenTimeSimulator = onOpenTimeSimulator,
                        modifier = Modifier
                            .widthIn(max = 1120.dp)
                            .fillMaxWidth()
                            .statusBarsPadding()
                            .padding(horizontal = 16.dp, vertical = 10.dp)
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .widthIn(max = 1120.dp)
                            .fillMaxWidth()
                    ) {
                        TabContentRouter(
                            uiState = uiState,
                            stats = stats,
                            onOpenRoute = onOpenRoute,
                            onExportPdf = onExportPdf
                        )
                    }
                }
            }
        } else {
            Scaffold(
                containerColor = Color.Transparent,
                contentWindowInsets = WindowInsets.safeDrawing,
                topBar = {
                    JournalFloatingHeader(
                        uiState = uiState,
                        onOpenSettings = onOpenSettings,
                        onOpenTimeSimulator = onOpenTimeSimulator,
                        modifier = Modifier
                            .fillMaxWidth()
                            .statusBarsPadding()
                            .padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                },
                bottomBar = {
                    NavigationBar(
                        containerColor = ForestSurface.copy(alpha = 0.96f),
                        contentColor = InkMain,
                        tonalElevation = 0.dp,
                        modifier = Modifier.border(
                            width = 1.dp,
                            color = AmberSubtleBorder
                        )
                    ) {
                        MainTab.entries.forEach { tab ->
                            val selected = uiState.activeTab == tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { onSelectTab(tab) },
                                icon = { TabIcon(tab, selected) },
                                label = {
                                    Text(
                                        text = tabLabel(tab),
                                        fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.SemiBold,
                                        fontSize = 11.sp
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Color(0xFF1C1405),
                                    selectedTextColor = AmberBright,
                                    indicatorColor = AmberBright,
                                    unselectedIconColor = InkMuted,
                                    unselectedTextColor = InkLight
                                ),
                                modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
                            )
                        }
                    }
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    TabContentRouter(
                        uiState = uiState,
                        stats = stats,
                        onOpenRoute = onOpenRoute,
                        onExportPdf = onExportPdf
                    )
                }
            }
        }
    }
}

@Composable
private fun TabContentRouter(
    uiState: JournalUiState,
    stats: JournalStats,
    onOpenRoute: (Int) -> Unit,
    onExportPdf: () -> Unit
) {
    when (uiState.activeTab) {
        MainTab.ROUTES -> RoutesTabScreen(
            uiState = uiState,
            stats = stats,
            onOpenRoute = onOpenRoute
        )

        MainTab.STATS -> StatsTabScreen(
            stats = stats
        )

        MainTab.DIPLOMA -> DiplomaTabScreen(
            stats = stats,
            nowMs = uiState.nowMs,
            completions = uiState.completions,
            onExportPdf = onExportPdf
        )
    }
}

@Composable
private fun JournalFloatingHeader(
    uiState: JournalUiState,
    onOpenSettings: () -> Unit,
    onOpenTimeSimulator: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(22.dp))
            .background(ForestSurface.copy(alpha = 0.92f))
            .border(1.dp, AmberSubtleBorder, RoundedCornerShape(22.dp))
            .padding(horizontal = 12.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        AppEmblemLogo(size = 40.dp)

        Column(modifier = Modifier.weight(1f)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Rok na značkách",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = InkMain,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "2027",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = AmberBright,
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(AmberBright.copy(alpha = 0.16f))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
            Text(
                text = "Radek & Lada • ${JournalDates.formatCzechDateTime(uiState.nowMs)}",
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 10.sp,
                color = if (uiState.isSimulatedTime) AmberLight else InkMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        if (uiState.isOffline) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier
                    .clip(CircleShape)
                    .background(AmberGold.copy(alpha = 0.2f))
                    .border(1.dp, AmberBright.copy(alpha = 0.5f), CircleShape)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Icon(
                    Icons.Outlined.CloudOff,
                    contentDescription = stringResource(R.string.cd_offline),
                    tint = AmberLight,
                    modifier = Modifier.size(13.dp)
                )
                Text(
                    text = "Offline",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 9.5.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = AmberLight
                )
            }
        }

        IconButton(
            onClick = onOpenSettings,
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(ForestBg.copy(alpha = 0.7f))
                .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(14.dp))
                .testTag("header_settings_button")
        ) {
            Icon(
                Icons.Outlined.Settings,
                contentDescription = stringResource(R.string.cd_settings),
                tint = InkMain,
                modifier = Modifier.size(20.dp)
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier
                .height(48.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(if (uiState.isSimulatedTime) AmberBright.copy(alpha = 0.22f) else ForestSurfaceSoft)
                .border(
                    1.dp,
                    if (uiState.isSimulatedTime) AmberBright else AmberGold.copy(alpha = 0.4f),
                    RoundedCornerShape(14.dp)
                )
                .clickable(onClick = onOpenTimeSimulator)
                .padding(horizontal = 10.dp)
                .testTag("header_test_button")
        ) {
            Icon(
                Icons.Rounded.Schedule,
                contentDescription = stringResource(R.string.cd_time_simulator),
                tint = AmberBright,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = "Test",
                fontFamily = JetBrainsMonoFontFamily,
                fontSize = 11.sp,
                fontWeight = FontWeight.ExtraBold,
                color = AmberLight
            )
        }
    }
}

@Composable
private fun TabIcon(tab: MainTab, selected: Boolean) {
    val icon = when (tab) {
        MainTab.ROUTES -> if (selected) Icons.Rounded.Map else Icons.Outlined.Map
        MainTab.STATS -> if (selected) Icons.Rounded.MilitaryTech else Icons.Outlined.MilitaryTech
        MainTab.DIPLOMA -> if (selected) Icons.Rounded.EmojiEvents else Icons.Outlined.EmojiEvents
    }
    Icon(icon, contentDescription = tabLabel(tab))
}

@Composable
private fun tabLabel(tab: MainTab): String = when (tab) {
    MainTab.ROUTES -> stringResource(R.string.nav_routes)
    MainTab.STATS -> stringResource(R.string.nav_badges)
    MainTab.DIPLOMA -> stringResource(R.string.nav_diploma)
}
