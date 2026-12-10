package com.example.model

enum class KtcColor { RED, BLUE, GREEN, YELLOW }

enum class PoiType { START, PRIRODA, VYHLIDKA, PAMATKA, OBCERSTVENI, CIL }

enum class RouteStatus {
    COMPLETED,
    ACTIVE,
    MISSED,
    UPCOMING_GUESSED_REVEALED,
    UPCOMING_TEASER,
    UPCOMING_WAIT,
    AUGUST_LOCKED_REQ,
    PRE2027_IMAGE,
    LOCKED
}

enum class MainTab { ROUTES, STATS, DIPLOMA }

data class RoutePoi(
    val km: String,
    val name: String,
    val note: String,
    val type: PoiType,
    val secretFact: String? = null
)

data class QuizQuestion(
    val question: String,
    val placeholder: String,
    val accepted: List<String>,
    val hint: String
)

data class OfflineSeed(
    /** Normalized points (x in 0..1, y in 0..1) for vector map trace */
    val normalizedPoints: List<Pair<Float, Float>>,
    val profileMeters: List<Int>
)

data class RouteVariant(
    val key: String,
    val label: String,
    val title: String? = null,
    val region: String? = null,
    val distanceKm: Double,
    val elevationM: Int,
    val durationText: String,
    val description: String,
    val startInfo: String,
    val foodTip: String,
    val gearHint: String,
    val mapyUrl: String,
    val mapyEmbedUrl: String? = null,
    val offlineSeed: OfflineSeed? = null,
    val pois: List<RoutePoi>
)

data class RouteSpec(
    val month: Int,
    val monthName: String,
    val title: String,
    val region: String,
    val areaName: String,
    val acceptedGuesses: List<String>,
    val difficulty: Int,
    val ktcColor: KtcColor,
    val distanceKm: Double,
    val elevationM: Int,
    val durationText: String,
    val gearHint: String,
    val description: String,
    val startInfo: String,
    val foodTip: String,
    val mapyUrl: String,
    val mapyEmbedUrl: String,
    val offlineSeed: OfflineSeed,
    val pois: List<RoutePoi>,
    val quiz: List<QuizQuestion>,
    val variants: List<RouteVariant> = emptyList(),
    val defaultVariantKey: String? = null,
    val isChoiceDestination: Boolean = false,
    val specialSurprise: String? = null,
    val overnightOption: Boolean = false
)

data class ActiveRouteView(
    val base: RouteSpec,
    val activeVariantKey: String?,
    val title: String,
    val region: String,
    val distanceKm: Double,
    val elevationM: Int,
    val durationText: String,
    val gearHint: String,
    val description: String,
    val startInfo: String,
    val foodTip: String,
    val mapyUrl: String,
    val mapyEmbedUrl: String,
    val offlineSeed: OfflineSeed,
    val pois: List<RoutePoi>
) {
    val month: Int get() = base.month
    val monthName: String get() = base.monthName
    val areaName: String get() = base.areaName
    val ktcColor: KtcColor get() = base.ktcColor
    val difficulty: Int get() = base.difficulty
    val quiz: List<QuizQuestion> get() = base.quiz
}

data class RankInfo(
    val minPoints: Int,
    val title: String,
    val icon: String,
    val desc: String
)

data class MainBadgeInfo(
    val icon: String,
    val name: String,
    val desc: String,
    val unlocked: Boolean,
    val progressText: String,
    val progressFraction: Float
)

data class BadgeItem(
    val id: String,
    val icon: String,
    val title: String,
    val desc: String,
    val unlocked: Boolean,
    val progressFraction: Float? = null,
    val progressLabel: String? = null
)

data class JournalStats(
    val completedCount: Int,
    val completedMonths: Set<Int>,
    val totalKm: Double,
    val totalElevation: Int,
    val avgRatingText: String,
    val overnightCount: Int,
    val bikeCount: Int,
    val skisCount: Int,
    val outsideComfortZoneCount: Int,
    val correctGuessesCount: Int,
    val quizSolvedQuestions: Int,
    val quizCompletedRoutes: Int,
    val quizBonusPoints: Int,
    val revealedFactsCount: Int,
    val totalPoints: Int,
    val currentRank: RankInfo,
    val nextRank: RankInfo?,
    val rankProgressFraction: Float,
    val mainBadge: MainBadgeInfo,
    val badges: List<BadgeItem>
)

data class RatingMeta(
    val emoji: String,
    val label: String
)

object JournalConstants {
    const val MAX_GUESS_ATTEMPTS = 3
    const val QUIZ_POINTS_PER_ANSWER = 50
    val COMFORT_ZONE_REGIONS = listOf("Královéhradecký kraj", "Liberecký kraj", "Pardubický kraj")

    val RANKS = listOf(
        RankInfo(0, "Sváteční výletníci", "🌱", "Každé velké dobrodružství začíná prvním krokem na značce."),
        RankInfo(500, "Zdatní tuláci", "🥾", "Turistické rozcestníky už čtete poslepu a batoh máte připravený."),
        RankInfo(1300, "Horští kamzíci", "⛰️", "Převýšení ani rozmary počasí vás už jen tak nezastaví."),
        RankInfo(2300, "Mistři značkaři", "🏅", "Absolutní elita českých stezek a legenda roku 2027!")
    )

    val RATING_META = listOf(
        RatingMeta("🥶", "Nikdy víc..."),
        RatingMeta("😕", "Slabší kousek"),
        RatingMeta("🫤", "Trochu zklamání"),
        RatingMeta("😐", "Ušlo to"),
        RatingMeta("🙂", "Příjemná procházka"),
        RatingMeta("😊", "Fajn výlet"),
        RatingMeta("😄", "Moc hezká trasa!"),
        RatingMeta("🤩", "Parádní zážitek!"),
        RatingMeta("😍", "Skvělý výlet!"),
        RatingMeta("🔥", "Neskutečná paráda!"),
        RatingMeta("🏆", "Absolutní pecka roku!")
    )
}
