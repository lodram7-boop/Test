package com.example.viewmodel

import android.app.Application
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.FanfarePlayer
import com.example.data.JournalDatabase
import com.example.data.JournalRepository
import com.example.data.PhotoStorage
import com.example.data.RouteCompletionEntity
import com.example.data.RouteGuessEntity
import com.example.data.RouteQuizEntity
import com.example.model.ActiveRouteView
import com.example.model.BadgeItem
import com.example.model.JournalConstants
import com.example.model.JournalStats
import com.example.model.MainBadgeInfo
import com.example.model.MainTab
import com.example.model.RouteSpec
import com.example.model.RouteStatus
import com.example.model.RoutesCatalog
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.io.OutputStream
import java.text.Normalizer
import java.util.Calendar
import java.util.Locale
import kotlin.math.min
import kotlin.math.roundToInt

enum class AppToastType { SUCCESS, ERROR, INFO }

data class AppToastMessage(
    val text: String,
    val type: AppToastType = AppToastType.INFO
)

data class CountdownParts(
    val diffMs: Long,
    val days: Int,
    val hours: Int,
    val mins: Int,
    val secs: Int
)

data class JournalUiState(
    val nowMs: Long = System.currentTimeMillis(),
    val isSimulatedTime: Boolean = false,
    val simOffline: Boolean = false,
    val isDeviceOffline: Boolean = false,
    val autoDeactivateOnRewind: Boolean = true,
    val activeTab: MainTab = MainTab.ROUTES,
    val sealBroken2027: Boolean = false,
    val tourCompleted2027: Boolean = false,
    val showNewYearOverlay: Boolean = false,
    val isDeferredSealBreaking: Boolean = false,
    val showTourOverlay: Boolean = false,
    val tourStepIndex: Int = 0,
    val showParaglidingSurprise: Boolean = false,
    val confettiBurstId: Int = 0,
    val openDetailMonth: Int? = null,
    val openCompleteMonth: Int? = null,
    val showTimeSimulator: Boolean = false,
    val showSettings: Boolean = false,
    val zoomPhotoPath: String? = null,
    val zoomPhotoTitle: String = "",
    val completions: Map<Int, RouteCompletionEntity> = emptyMap(),
    val guesses: Map<Int, RouteGuessEntity> = emptyMap(),
    val quizzes: Map<Int, RouteQuizEntity> = emptyMap(),
    val revealedFacts: Set<String> = emptySet(),
    val variantByMonth: Map<Int, String> = emptyMap(),
    val announcedSurprise8: Boolean = false
) {
    val isOffline: Boolean get() = simOffline || isDeviceOffline
    val isPre2027: Boolean get() = nowMs < JournalDates.NEW_YEAR_2027_MS

    val activeRoutesViews: List<ActiveRouteView>
        get() = RoutesCatalog.routes.map { base ->
            RoutesCatalog.activeView(base, variantByMonth[base.month])
        }

    fun activeRouteView(month: Int): ActiveRouteView? {
        val base = RoutesCatalog.byMonth(month) ?: return null
        return RoutesCatalog.activeView(base, variantByMonth[month])
    }

    fun firstHalfCompletedCount(): Int {
        var count = 0
        for (m in 1..7) {
            val revealStart = JournalDates.routeRevealStartMs(m)
            if (completions.containsKey(m) && nowMs >= revealStart) {
                count++
            }
        }
        return count
    }

    fun isAugustSurpriseUnlocked(): Boolean = firstHalfCompletedCount() >= 4

    fun routeStatus(month: Int): RouteStatus {
        val teaserStart = JournalDates.routeTeaserStartMs(month)
        val revealStart = JournalDates.routeRevealStartMs(month)
        val monthEnd = JournalDates.routeMonthEndMs(month)
        val guess = guesses[month]

        if (completions.containsKey(month) && nowMs >= revealStart) {
            return RouteStatus.COMPLETED
        }
        if (nowMs < JournalDates.NEW_YEAR_2027_MS) {
            return if (month == 1 && nowMs >= JournalDates.PRE_REVEAL_MS) {
                RouteStatus.PRE2027_IMAGE
            } else {
                RouteStatus.LOCKED
            }
        }
        if (month == 8 && !isAugustSurpriseUnlocked()) {
            return RouteStatus.AUGUST_LOCKED_REQ
        }
        if (nowMs in revealStart until monthEnd) {
            return RouteStatus.ACTIVE
        }
        if (nowMs >= monthEnd) {
            return RouteStatus.MISSED
        }
        val cal = Calendar.getInstance().apply { timeInMillis = nowMs }
        val currentMonth2027 = if (cal.get(Calendar.YEAR) == 2027) {
            cal.get(Calendar.MONTH) + 1
        } else {
            13
        }
        if (month == currentMonth2027 + 1) {
            return if (nowMs >= teaserStart) {
                if (guess?.unlockedEarly == true) RouteStatus.UPCOMING_GUESSED_REVEALED
                else RouteStatus.UPCOMING_TEASER
            } else {
                RouteStatus.UPCOMING_WAIT
            }
        }
        return RouteStatus.LOCKED
    }

    fun computeStats(): JournalStats {
        var completedCount = 0
        var totalKm = 0.0
        var totalElevation = 0
        var routePointsSum = 0
        var ratingSum = 0
        var ratedCount = 0
        var overnightCount = 0
        var bikeCount = 0
        var skisCount = 0
        var outsideComfortZoneCount = 0
        var correctGuessesCount = 0
        var quizSolvedQuestions = 0
        var quizCompletedRoutes = 0
        val completedMonths = mutableSetOf<Int>()

        for (base in RoutesCatalog.routes) {
            val m = base.month
            val isRevealed = nowMs >= JournalDates.routeRevealStartMs(m)
            val comp = completions[m]
            val guess = guesses[m]
            val quiz = quizzes[m]
            val activeView = RoutesCatalog.activeView(base, variantByMonth[m])

            if (guess?.guessedCorrectly == true) {
                correctGuessesCount++
            }
            if (quiz != null) {
                val solvedCount = (if (quiz.solved0) 1 else 0) + (if (quiz.solved1) 1 else 0)
                quizSolvedQuestions += solvedCount
                if (base.quiz.isNotEmpty() && solvedCount >= base.quiz.size) {
                    quizCompletedRoutes++
                }
            }
            if (comp != null && isRevealed) {
                completedCount++
                completedMonths.add(m)
                totalKm += activeView.distanceKm
                totalElevation += activeView.elevationM
                routePointsSum += (activeView.distanceKm * 10.0 + activeView.elevationM / 10.0 + base.difficulty * 25.0).roundToInt()
                ratingSum += comp.rating
                ratedCount++
                if (comp.overnight) overnightCount++
                if (comp.bike) bikeCount++
                if (comp.skis) skisCount++
                val inComfort = JournalConstants.COMFORT_ZONE_REGIONS.any { reg ->
                    activeView.region.contains(reg, ignoreCase = true)
                }
                if (!inComfort) outsideComfortZoneCount++
            }
        }

        val quizBonusPoints = quizSolvedQuestions * JournalConstants.QUIZ_POINTS_PER_ANSWER
        val totalPoints = routePointsSum + quizBonusPoints
        val roundedKm = (totalKm * 10.0).roundToInt() / 10.0

        var currentRank = JournalConstants.RANKS.first()
        var nextRank = JournalConstants.RANKS.getOrNull(1)
        for (i in JournalConstants.RANKS.indices) {
            if (totalPoints >= JournalConstants.RANKS[i].minPoints) {
                currentRank = JournalConstants.RANKS[i]
                nextRank = JournalConstants.RANKS.getOrNull(i + 1)
            }
        }

        val rankProgress = if (nextRank != null) {
            val span = (nextRank.minPoints - currentRank.minPoints).coerceAtLeast(1)
            ((totalPoints - currentRank.minPoints).toFloat() / span.toFloat()).coerceIn(0f, 1f)
        } else {
            1f
        }

        val mainBadge = MainBadgeInfo(
            icon = "👑",
            name = "Rok na značkách",
            desc = "Hlavní odznak roku 2027 — dokončete všech 12 tras bez jediné pauzy!",
            unlocked = completedCount == 12,
            progressText = "$completedCount / 12 tras",
            progressFraction = (completedCount / 12f).coerceIn(0f, 1f)
        )

        val (tipariIcon, tipariTitle, tipariTier) = when {
            correctGuessesCount >= 12 -> Triple("🥇", "Tipaři profíci", 3)
            correctGuessesCount >= 8 -> Triple("🥈", "Pokročilí tipaři", 2)
            correctGuessesCount >= 4 -> Triple("🥉", "Příležitostní tipaři", 1)
            else -> Triple("🎯", "Tipaři (úroveň 0/3)", 0)
        }

        val badges = listOf(
            BadgeItem("winter", "❄️", "Zimní otužilci", "Splňte lednovou i únorovou trasu.",
                completedMonths.contains(1) && completedMonths.contains(2)),
            BadgeItem("fifty", "🥾", "První padesátka", "Nachoďte nebo ujeďte společně alespoň 50 km.",
                roundedKm >= 50.0),
            BadgeItem("hundred", "🔥", "Stovkaři", "Překonejte magickou hranici 100 km.",
                roundedKm >= 100.0),
            BadgeItem("halfway", "🧭", "V půlce cesty", "Zvládněte alespoň 6 měsíčních výzev.",
                completedCount >= 6),
            BadgeItem("elevation2000", "🏔️", "Vzhůru do oblak",
                "Nastoupejte celkem 2 000 výškových metrů (${min(2000, totalElevation)} / 2 000 m).",
                totalElevation >= 2000),
            BadgeItem("overnight", "⛺", "Jako za mlada",
                "Přespěte během některé výpravy venku pod širákem či ve stanu.",
                overnightCount >= 1),
            BadgeItem("bike", "🚴", "Řidítkama napřed",
                "Absolvujte některou z tras na kole.",
                bikeCount >= 1),
            BadgeItem("skis", "⛷️", "Koukalová by koukala",
                "Absolvujte některou z tras na běžkách.",
                skisCount >= 1),
            BadgeItem("comfort_zone", "🧳", "Mimo komfortní zónu",
                "Absolvujte trasu mimo Královéhradecký, Liberecký a Pardubický kraj.",
                outsideComfortZoneCount >= 1),
            BadgeItem("detective", "🕵️", "Terénní detektivové",
                "Správně zodpovědět všechny ověřovací otázky alespoň u 3 tras.",
                quizCompletedRoutes >= 3),
            BadgeItem("facts_explorer", "✨", "Zvědaví objevitelé",
                "Odhalte alespoň 10 tajných faktů u zastávek na trasách.",
                revealedFacts.size >= 10),
            BadgeItem("tipari", tipariIcon, "Tipaři • $tipariTitle",
                "Úrovně podle správných tipů před 1. dnem měsíce: Příležitostní (4), Pokročilí (8), Profíci (12).",
                tipariTier >= 1,
                progressFraction = (correctGuessesCount / 12f).coerceIn(0f, 1f),
                progressLabel = "$correctGuessesCount / 12 správných tipů")
        )

        return JournalStats(
            completedCount = completedCount,
            completedMonths = completedMonths,
            totalKm = roundedKm,
            totalElevation = totalElevation,
            avgRatingText = if (ratedCount > 0) String.format(Locale.US, "%.1f", ratingSum.toDouble() / ratedCount) else "—",
            overnightCount = overnightCount,
            bikeCount = bikeCount,
            skisCount = skisCount,
            outsideComfortZoneCount = outsideComfortZoneCount,
            correctGuessesCount = correctGuessesCount,
            quizSolvedQuestions = quizSolvedQuestions,
            quizCompletedRoutes = quizCompletedRoutes,
            quizBonusPoints = quizBonusPoints,
            revealedFactsCount = revealedFacts.size,
            totalPoints = totalPoints,
            currentRank = currentRank,
            nextRank = nextRank,
            rankProgressFraction = rankProgress,
            mainBadge = mainBadge,
            badges = badges
        )
    }
}

object JournalDates {
    private fun localMs(year: Int, month1Based: Int, day: Int, hour: Int = 0, min: Int = 0, sec: Int = 0): Long {
        return Calendar.getInstance().apply {
            set(Calendar.YEAR, year)
            set(Calendar.MONTH, month1Based - 1)
            set(Calendar.DAY_OF_MONTH, day)
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, min)
            set(Calendar.SECOND, sec)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
    }

    val PRE_REVEAL_MS: Long = localMs(2026, 12, 30, 0, 0, 0)
    val NEW_YEAR_2027_MS: Long = localMs(2027, 1, 1, 0, 0, 0)
    val DIPLOMA_UNLOCK_MS: Long = localMs(2027, 12, 31, 0, 0, 0)

    fun routeTeaserStartMs(month: Int): Long {
        return if (month == 1) PRE_REVEAL_MS else localMs(2027, month - 1, 24, 0, 0, 0)
    }

    fun routeRevealStartMs(month: Int): Long = localMs(2027, month, 1, 0, 0, 0)

    fun routeMonthEndMs(month: Int): Long {
        return if (month == 12) localMs(2028, 1, 1, 0, 0, 0) else localMs(2027, month + 1, 1, 0, 0, 0)
    }

    fun countdownParts(targetMs: Long, nowMs: Long): CountdownParts {
        val diff = (targetMs - nowMs).coerceAtLeast(0L)
        val totalSec = diff / 1000L
        val days = (totalSec / 86400L).toInt()
        val hours = ((totalSec % 86400L) / 3600L).toInt()
        val mins = ((totalSec % 3600L) / 60L).toInt()
        val secs = (totalSec % 60L).toInt()
        return CountdownParts(diff, days, hours, mins, secs)
    }

    fun formatCzechDateTime(ms: Long): String {
        val cal = Calendar.getInstance().apply { timeInMillis = ms }
        return String.format(
            Locale.US,
            "%02d.%02d.%04d %02d:%02d",
            cal.get(Calendar.DAY_OF_MONTH),
            cal.get(Calendar.MONTH) + 1,
            cal.get(Calendar.YEAR),
            cal.get(Calendar.HOUR_OF_DAY),
            cal.get(Calendar.MINUTE)
        )
    }

    fun formatIsoDate(ms: Long): String {
        val cal = Calendar.getInstance().apply { timeInMillis = ms }
        return String.format(
            Locale.US,
            "%04d-%02d-%02d",
            cal.get(Calendar.YEAR),
            cal.get(Calendar.MONTH) + 1,
            cal.get(Calendar.DAY_OF_MONTH)
        )
    }

    fun parseLocalDateTime(year: Int, month1Based: Int, day: Int, hour: Int, min: Int, sec: Int = 0): Long {
        return localMs(year, month1Based, day, hour, min, sec)
    }
}

class JournalViewModel(application: Application) : AndroidViewModel(application) {
    private val db = JournalDatabase.getInstance(application)
    val repository = JournalRepository(db.journalDao(), PhotoStorage(application))

    private val _transientState = MutableStateFlow(
        TransientUiState(
            nowMs = System.currentTimeMillis(),
            isDeviceOffline = !isNetworkAvailable(application)
        )
    )

    private val _toasts = MutableSharedFlow<AppToastMessage>(extraBufferCapacity = 8)
    val toasts: SharedFlow<AppToastMessage> = _toasts.asSharedFlow()

    private var simDateMs: Long? = null
    private var wasPre2027: Boolean? = null

    val uiState: StateFlow<JournalUiState> = combine(
        _transientState,
        repository.completionsFlow,
        repository.guessesFlow,
        repository.quizzesFlow,
        combine(repository.revealedFactsFlow, repository.flagsFlow) { facts, flags -> facts to flags }
    ) { transient, completions, guesses, quizzes, (facts, flags) ->
        val variantMap = mutableMapOf<Int, String>()
        for (m in 1..12) {
            flags[JournalRepository.variantFlagKey(m)]?.let { variantMap[m] = it }
        }
        JournalUiState(
            nowMs = transient.nowMs,
            isSimulatedTime = transient.isSimulatedTime,
            simOffline = transient.simOffline,
            isDeviceOffline = transient.isDeviceOffline,
            autoDeactivateOnRewind = transient.autoDeactivateOnRewind,
            activeTab = transient.activeTab,
            sealBroken2027 = flags[JournalRepository.FLAG_SEAL_BROKEN_2027] == "true",
            tourCompleted2027 = flags[JournalRepository.FLAG_TOUR_COMPLETED_2027] == "true",
            showNewYearOverlay = transient.showNewYearOverlay,
            isDeferredSealBreaking = transient.isDeferredSealBreaking,
            showTourOverlay = transient.showTourOverlay,
            tourStepIndex = transient.tourStepIndex,
            showParaglidingSurprise = transient.showParaglidingSurprise,
            confettiBurstId = transient.confettiBurstId,
            openDetailMonth = transient.openDetailMonth,
            openCompleteMonth = transient.openCompleteMonth,
            showTimeSimulator = transient.showTimeSimulator,
            showSettings = transient.showSettings,
            zoomPhotoPath = transient.zoomPhotoPath,
            zoomPhotoTitle = transient.zoomPhotoTitle,
            completions = completions,
            guesses = guesses,
            quizzes = quizzes,
            revealedFacts = facts,
            variantByMonth = variantMap,
            announcedSurprise8 = flags[JournalRepository.FLAG_ANNOUNCED_SURPRISE_8] == "true"
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = JournalUiState()
    )

    init {
        startClockTicker()
    }

    private fun startClockTicker() {
        viewModelScope.launch {
            while (true) {
                delay(1000L)
                val nextMs = simDateMs?.let {
                    simDateMs = it + 1000L
                    simDateMs!!
                } ?: System.currentTimeMillis()

                val isNowPre2027 = nextMs < JournalDates.NEW_YEAR_2027_MS
                val crossedMidnight = wasPre2027 == true && !isNowPre2027 && !uiState.value.sealBroken2027
                wasPre2027 = isNowPre2027

                val offline = !isNetworkAvailable(getApplication())

                if (crossedMidnight) {
                    repository.setFlag(JournalRepository.FLAG_SEAL_BROKEN_2027, "true")
                    _transientState.value = _transientState.value.copy(
                        nowMs = nextMs,
                        isDeviceOffline = offline,
                        showNewYearOverlay = true,
                        confettiBurstId = _transientState.value.confettiBurstId + 1
                    )
                } else {
                    _transientState.value = _transientState.value.copy(
                        nowMs = nextMs,
                        isDeviceOffline = offline
                    )
                }
            }
        }
    }

    private fun emitToast(text: String, type: AppToastType = AppToastType.INFO) {
        _toasts.tryEmit(AppToastMessage(text, type))
    }

    fun selectTab(tab: MainTab) {
        _transientState.value = _transientState.value.copy(activeTab = tab)
    }

    fun setShowTimeSimulator(show: Boolean) {
        _transientState.value = _transientState.value.copy(showTimeSimulator = show)
    }

    fun setShowSettings(show: Boolean) {
        _transientState.value = _transientState.value.copy(showSettings = show)
    }

    fun setSimOffline(offline: Boolean) {
        _transientState.value = _transientState.value.copy(simOffline = offline)
    }

    fun setAutoDeactivateOnRewind(enabled: Boolean) {
        _transientState.value = _transientState.value.copy(autoDeactivateOnRewind = enabled)
    }

    fun openRouteDetail(month: Int) {
        val status = uiState.value.routeStatus(month)
        if (status == RouteStatus.LOCKED || status == RouteStatus.UPCOMING_WAIT) {
            emitToast("Tato trasa je zatím zapečetěná.", AppToastType.INFO)
            return
        }
        _transientState.value = _transientState.value.copy(openDetailMonth = month)
    }

    fun closeRouteDetail() {
        _transientState.value = _transientState.value.copy(openDetailMonth = null)
    }

    fun openCompleteModal(month: Int) {
        _transientState.value = _transientState.value.copy(openCompleteMonth = month)
    }

    fun closeCompleteModal() {
        _transientState.value = _transientState.value.copy(openCompleteMonth = null)
    }

    fun openImageZoom(path: String, title: String) {
        _transientState.value = _transientState.value.copy(zoomPhotoPath = path, zoomPhotoTitle = title)
    }

    fun closeImageZoom() {
        _transientState.value = _transientState.value.copy(zoomPhotoPath = null, zoomPhotoTitle = "")
    }

    fun setRouteVariant(month: Int, variantKey: String) {
        viewModelScope.launch {
            repository.setFlag(JournalRepository.variantFlagKey(month), variantKey)
        }
    }

    fun revealSecretFact(factKey: String) {
        viewModelScope.launch {
            repository.revealFact(factKey)
        }
    }

    fun triggerManualSealBreak() {
        if (_transientState.value.isDeferredSealBreaking) return
        viewModelScope.launch {
            _transientState.value = _transientState.value.copy(isDeferredSealBreaking = true)
            delay(3200L)
            repository.setFlag(JournalRepository.FLAG_SEAL_BROKEN_2027, "true")
            _transientState.value = _transientState.value.copy(
                isDeferredSealBreaking = false,
                showNewYearOverlay = true,
                confettiBurstId = _transientState.value.confettiBurstId + 1
            )
        }
    }

    fun enterYear2027FromOverlay() {
        val shouldStartTour = !uiState.value.tourCompleted2027
        _transientState.value = _transientState.value.copy(
            showNewYearOverlay = false,
            activeTab = MainTab.ROUTES,
            showTourOverlay = shouldStartTour,
            tourStepIndex = 0
        )
    }

    fun replayNewYearIntro() {
        viewModelScope.launch {
            repository.setFlag(JournalRepository.FLAG_SEAL_BROKEN_2027, "false")
            repository.setFlag(JournalRepository.FLAG_TOUR_COMPLETED_2027, "false")
            _transientState.value = _transientState.value.copy(
                showSettings = false,
                showNewYearOverlay = false,
                showTourOverlay = false
            )
        }
    }

    fun startAppTour() {
        _transientState.value = _transientState.value.copy(
            showSettings = false,
            activeTab = MainTab.ROUTES,
            showTourOverlay = true,
            tourStepIndex = 0
        )
    }

    fun nextTourStep() {
        val cur = _transientState.value.tourStepIndex
        if (cur < 4) {
            _transientState.value = _transientState.value.copy(tourStepIndex = cur + 1)
        } else {
            closeAppTour(markDone = true)
        }
    }

    fun prevTourStep() {
        val cur = _transientState.value.tourStepIndex
        if (cur > 0) {
            _transientState.value = _transientState.value.copy(tourStepIndex = cur - 1)
        }
    }

    fun closeAppTour(markDone: Boolean = true) {
        _transientState.value = _transientState.value.copy(showTourOverlay = false)
        if (markDone) {
            viewModelScope.launch {
                repository.setFlag(JournalRepository.FLAG_TOUR_COMPLETED_2027, "true")
            }
        }
    }

    fun closeParaglidingSurprise() {
        _transientState.value = _transientState.value.copy(showParaglidingSurprise = false)
    }

    fun replayFanfare() {
        viewModelScope.launch {
            FanfarePlayer.playFanfare()
        }
    }

    fun jumpToSimulatedTime(targetMs: Long?, resetSealForJan1: Boolean = false) {
        viewModelScope.launch {
            val newNow = targetMs ?: System.currentTimeMillis()
            simDateMs = targetMs
            val isPre = newNow < JournalDates.NEW_YEAR_2027_MS
            wasPre2027 = isPre

            if (isPre || resetSealForJan1) {
                repository.setFlag(JournalRepository.FLAG_SEAL_BROKEN_2027, "false")
                repository.setFlag(JournalRepository.FLAG_TOUR_COMPLETED_2027, "false")
            } else {
                repository.setFlag(JournalRepository.FLAG_SEAL_BROKEN_2027, "true")
            }

            if (_transientState.value.autoDeactivateOnRewind) {
                val futureMonths = (1..12).filter { JournalDates.routeRevealStartMs(it) > newNow }
                val removed = repository.deactivateMonths(futureMonths)
                if (removed > 0) {
                    emitToast("Vrácen čas: deaktivováno $removed budoucích splnění.", AppToastType.INFO)
                }
            }

            _transientState.value = _transientState.value.copy(
                nowMs = newNow,
                isSimulatedTime = targetMs != null,
                showTimeSimulator = false,
                showNewYearOverlay = false,
                isDeferredSealBreaking = false,
                openDetailMonth = null,
                openCompleteMonth = null
            )
        }
    }

    fun submitAreaGuess(month: Int, rawInput: String) {
        val route = RoutesCatalog.byMonth(month) ?: return
        if (month == 1) return
        if (month == 8 && !uiState.value.isAugustSurpriseUnlocked()) {
            emitToast("Srpnové překvapení se odemkne až po splnění alespoň 4 ze 7 předchozích tras.", AppToastType.INFO)
            return
        }
        val trimmed = rawInput.trim()
        if (trimmed.isEmpty()) {
            emitToast("Napište nejprve tip na českou oblast.", AppToastType.ERROR)
            return
        }

        val current = uiState.value.guesses[month] ?: RouteGuessEntity(month = month)
        if (current.guessedCorrectly || current.attemptsUsed >= JournalConstants.MAX_GUESS_ATTEMPTS) return

        val nextAttempts = current.attemptsUsed + 1
        val norm = normalizeCzech(trimmed)
        val accepted = route.acceptedGuesses.map(::normalizeCzech)
        val isCorrect = accepted.contains(norm)

        viewModelScope.launch {
            if (isCorrect) {
                repository.upsertGuess(
                    current.copy(
                        attemptsUsed = nextAttempts,
                        guessedCorrectly = true,
                        unlockedEarly = true,
                        lastWrong = ""
                    )
                )
                _transientState.value = _transientState.value.copy(
                    confettiBurstId = _transientState.value.confettiBurstId + 1
                )
                emitToast("Správně! Oblast ${route.areaName} uhodnuta — celá trasa se odhalila!", AppToastType.SUCCESS)
                if (route.specialSurprise == "paragliding" && !uiState.value.announcedSurprise8) {
                    repository.setFlag(JournalRepository.FLAG_ANNOUNCED_SURPRISE_8, "true")
                    _transientState.value = _transientState.value.copy(
                        showParaglidingSurprise = true,
                        confettiBurstId = _transientState.value.confettiBurstId + 1
                    )
                    FanfarePlayer.playFanfare()
                }
            } else {
                repository.upsertGuess(
                    current.copy(
                        attemptsUsed = nextAttempts,
                        lastWrong = trimmed
                    )
                )
                val left = JournalConstants.MAX_GUESS_ATTEMPTS - nextAttempts
                if (left > 0) {
                    emitToast("To není ono ($nextAttempts/${JournalConstants.MAX_GUESS_ATTEMPTS} pokusů). Zbývá pokusů: $left.", AppToastType.ERROR)
                } else {
                    emitToast("Všechny ${JournalConstants.MAX_GUESS_ATTEMPTS} pokusy byly vyčerpány. Trasa se otevře 1. den měsíce.", AppToastType.INFO)
                }
            }
        }
    }

    fun submitQuizAnswer(month: Int, questionIndex: Int, rawInput: String) {
        val route = RoutesCatalog.byMonth(month) ?: return
        val qItem = route.quiz.getOrNull(questionIndex) ?: return
        val trimmed = rawInput.trim()
        if (trimmed.isEmpty()) {
            emitToast("Napište prosím odpověď přímo z trasy.", AppToastType.ERROR)
            return
        }

        val current = uiState.value.quizzes[month] ?: RouteQuizEntity(month = month)
        val alreadySolved = if (questionIndex == 0) current.solved0 else current.solved1
        if (alreadySolved) return

        val norm = normalizeCzech(trimmed)
        val isOk = qItem.accepted.map(::normalizeCzech).any { acc ->
            acc.isNotEmpty() && (norm == acc || norm.contains(acc))
        }

        viewModelScope.launch {
            if (isOk) {
                val updated = if (questionIndex == 0) {
                    current.copy(solved0 = true, lastWrong0 = "")
                } else {
                    current.copy(solved1 = true, lastWrong1 = "")
                }
                repository.upsertQuiz(updated)
                _transientState.value = _transientState.value.copy(
                    confettiBurstId = _transientState.value.confettiBurstId + 1
                )
                emitToast("Správně! +${JournalConstants.QUIZ_POINTS_PER_ANSWER} bonusových bodů za ověření z terénu!", AppToastType.SUCCESS)
            } else {
                val updated = if (questionIndex == 0) {
                    current.copy(lastWrong0 = trimmed)
                } else {
                    current.copy(lastWrong1 = trimmed)
                }
                repository.upsertQuiz(updated)
                emitToast("To nesedí — mrkněte do nápovědy nebo na fotky z místa.", AppToastType.ERROR)
            }
        }
    }

    fun saveTripCompletion(
        month: Int,
        date: String,
        rating: Int,
        q1: String,
        q2: String,
        q3: String,
        overnight: Boolean,
        bike: Boolean,
        skis: Boolean,
        photoPath: String
    ) {
        viewModelScope.launch {
            repository.saveCompletion(
                month = month,
                date = date,
                rating = rating,
                q1 = q1,
                q2 = q2,
                q3 = q3,
                overnight = overnight,
                bike = bike,
                skis = skis,
                sourcePhotoPath = photoPath
            )
            _transientState.value = _transientState.value.copy(
                openCompleteMonth = null,
                openDetailMonth = month,
                confettiBurstId = _transientState.value.confettiBurstId + 1
            )
            emitToast("Výlet uložen! Teď si můžete ověřit trasu v terénním kvízu.", AppToastType.SUCCESS)
        }
    }

    suspend fun compressPickedPhoto(uri: Uri): String? = repository.compressPickedPhoto(uri)

    suspend fun generateTestPhoto(month: Int): String? {
        val route = RoutesCatalog.byMonth(month) ?: return null
        return repository.photoStorage.generateScenicSamplePhoto(route, saveDirectly = false)
    }

    fun seedDemoData() {
        viewModelScope.launch {
            repository.seedDemoData()
            val demoMs = JournalDates.parseLocalDateTime(2027, 8, 15, 14, 0, 0)
            simDateMs = demoMs
            wasPre2027 = false
            _transientState.value = _transientState.value.copy(
                nowMs = demoMs,
                isSimulatedTime = true,
                showTimeSimulator = false,
                showNewYearOverlay = false,
                confettiBurstId = _transientState.value.confettiBurstId + 1
            )
            emitToast("Ukázková data (Leden–Červenec) byla nahrána.", AppToastType.SUCCESS)
        }
    }

    fun resetAllData() {
        viewModelScope.launch {
            repository.resetAllJournalData()
            _transientState.value = _transientState.value.copy(
                showSettings = false,
                openDetailMonth = null,
                openCompleteMonth = null
            )
            emitToast("Data byla smazána.", AppToastType.INFO)
        }
    }

    fun exportBackupToUri(uri: Uri) {
        viewModelScope.launch {
            try {
                val json = repository.exportBackupJson()
                getApplication<Application>().contentResolver.openOutputStream(uri)?.use { out ->
                    out.write(json.toByteArray(Charsets.UTF_8))
                }
                emitToast("Záloha deníku byla úspěšně uložena.", AppToastType.SUCCESS)
            } catch (_: Exception) {
                emitToast("Nepodařilo se uložit zálohu.", AppToastType.ERROR)
            }
        }
    }

    fun importBackupFromUri(uri: Uri) {
        viewModelScope.launch {
            try {
                val text = getApplication<Application>().contentResolver.openInputStream(uri)?.use {
                    it.bufferedReader(Charsets.UTF_8).readText()
                }
                if (text != null && repository.importBackupJson(text)) {
                    emitToast("Záloha úspěšně obnovena!", AppToastType.SUCCESS)
                } else {
                    emitToast("Neplatný soubor zálohy.", AppToastType.ERROR)
                }
            } catch (_: Exception) {
                emitToast("Nepodařilo se načíst soubor zálohy.", AppToastType.ERROR)
            }
        }
    }

    fun exportDiplomaPdfToUri(uri: Uri) {
        viewModelScope.launch {
            try {
                val stats = uiState.value.computeStats()
                val out: OutputStream? = getApplication<Application>().contentResolver.openOutputStream(uri)
                val ok = out != null && repository.exportDiplomaPdf(out, stats)
                if (ok) {
                    emitToast("Pamětní diplom 2027 byl uložen jako PDF!", AppToastType.SUCCESS)
                } else {
                    emitToast("Nepodařilo se vytvořit PDF diplom.", AppToastType.ERROR)
                }
            } catch (_: Exception) {
                emitToast("Chyba při ukládání PDF diplomu.", AppToastType.ERROR)
            }
        }
    }

    private fun normalizeCzech(input: String): String {
        val decomposed = Normalizer.normalize(input, Normalizer.Form.NFD)
        return decomposed
            .replace(Regex("[\\p{InCombiningDiacriticalMarks}]"), "")
            .lowercase(Locale.US)
            .replace(Regex("[^a-z0-9\\s]"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    private fun isNetworkAvailable(context: Context): Boolean {
        return try {
            val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
                ?: return true
            val network = cm.activeNetwork ?: return false
            val caps = cm.getNetworkCapabilities(network) ?: return false
            caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
        } catch (_: Exception) {
            true
        }
    }

    private data class TransientUiState(
        val nowMs: Long,
        val isSimulatedTime: Boolean = false,
        val simOffline: Boolean = false,
        val isDeviceOffline: Boolean = false,
        val autoDeactivateOnRewind: Boolean = true,
        val activeTab: MainTab = MainTab.ROUTES,
        val showNewYearOverlay: Boolean = false,
        val isDeferredSealBreaking: Boolean = false,
        val showTourOverlay: Boolean = false,
        val tourStepIndex: Int = 0,
        val showParaglidingSurprise: Boolean = false,
        val confettiBurstId: Int = 0,
        val openDetailMonth: Int? = null,
        val openCompleteMonth: Int? = null,
        val showTimeSimulator: Boolean = false,
        val showSettings: Boolean = false,
        val zoomPhotoPath: String? = null,
        val zoomPhotoTitle: String = ""
    )
}
