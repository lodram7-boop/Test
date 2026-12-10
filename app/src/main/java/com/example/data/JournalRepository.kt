package com.example.data

import android.net.Uri
import com.example.model.JournalStats
import com.example.model.RoutesCatalog
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.OutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class JournalRepository(
    private val dao: JournalDao,
    val photoStorage: PhotoStorage
) {
    val completionsFlow: Flow<Map<Int, RouteCompletionEntity>> =
        dao.observeCompletions().map { list -> list.associateBy { it.month } }

    val guessesFlow: Flow<Map<Int, RouteGuessEntity>> =
        dao.observeGuesses().map { list -> list.associateBy { it.month } }

    val quizzesFlow: Flow<Map<Int, RouteQuizEntity>> =
        dao.observeQuizzes().map { list -> list.associateBy { it.month } }

    val revealedFactsFlow: Flow<Set<String>> =
        dao.observeRevealedFacts().map { list -> list.map { it.factKey }.toSet() }

    val flagsFlow: Flow<Map<String, String>> =
        dao.observeFlags().map { list -> list.associate { it.flagKey to it.flagValue } }

    suspend fun saveCompletion(
        month: Int,
        date: String,
        rating: Int,
        q1: String,
        q2: String,
        q3: String,
        overnight: Boolean,
        bike: Boolean,
        skis: Boolean,
        sourcePhotoPath: String
    ) {
        val permanentPath = photoStorage.saveTempOrPathForMonth(month, sourcePhotoPath)
        val isoNow = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).format(Date())
        dao.upsertCompletion(
            RouteCompletionEntity(
                month = month,
                date = date,
                rating = rating,
                q1 = q1,
                q2 = q2,
                q3 = q3,
                overnight = overnight,
                bike = bike,
                skis = skis,
                photoPath = permanentPath,
                completedAtIso = isoNow
            )
        )
    }

    suspend fun upsertGuess(entity: RouteGuessEntity) = dao.upsertGuess(entity)

    suspend fun upsertQuiz(entity: RouteQuizEntity) = dao.upsertQuiz(entity)

    suspend fun revealFact(factKey: String) = dao.upsertRevealedFact(RevealedFactEntity(factKey))

    suspend fun setFlag(key: String, value: String) = dao.upsertFlag(AppFlagEntity(key, value))

    suspend fun deleteFlag(key: String) = dao.deleteFlag(key)

    suspend fun deactivateMonths(months: List<Int>): Int {
        var removedCompletions = 0
        val existingCompletions = dao.getAllCompletionsOnce().map { it.month }.toSet()
        for (m in months) {
            if (existingCompletions.contains(m)) {
                dao.deleteCompletion(m)
                photoStorage.deletePhotoForMonth(m)
                removedCompletions++
            }
            dao.deleteGuess(m)
            dao.deleteQuiz(m)
            if (m == 8) {
                dao.deleteFlag(FLAG_ANNOUNCED_SURPRISE_8)
            }
        }
        return removedCompletions
    }

    suspend fun resetAllJournalData() {
        dao.clearCompletions()
        dao.clearGuesses()
        dao.clearQuizzes()
        dao.clearRevealedFacts()
        dao.deleteFlag(FLAG_ANNOUNCED_SURPRISE_8)
        photoStorage.clearAllPhotos()
    }

    suspend fun seedDemoData() {
        for (m in 1..7) {
            val route = RoutesCatalog.byMonth(m) ?: continue
            val photoPath = photoStorage.generateScenicSamplePhoto(route, saveDirectly = true)
            val dateStr = "2027-${m.toString().padStart(2, '0')}-15"
            saveCompletion(
                month = m,
                date = dateStr,
                rating = 9,
                q1 = "Nádherné výhledy a parádní společný den na čerstvém vzduchu.",
                q2 = "Zastávka na vyhlídce s termoskou teplého čaje.",
                q3 = "Ukázkový zápis v kronice.",
                overnight = m == 7,
                bike = m == 5,
                skis = m == 2,
                sourcePhotoPath = photoPath
            )
        }
        setFlag(FLAG_SEAL_BROKEN_2027, "true")
    }

    suspend fun compressPickedPhoto(uri: Uri): String? = photoStorage.compressUriToTempFile(uri)

    suspend fun exportBackupJson(): String = withContext(Dispatchers.IO) {
        val root = JSONObject()
        root.put("version", 5)
        root.put("exportedAt", SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).format(Date()))

        val completionsObj = JSONObject()
        val photoCacheObj = JSONObject()
        for (c in dao.getAllCompletionsOnce()) {
            val item = JSONObject().apply {
                put("date", c.date)
                put("rating", c.rating)
                put("q1", c.q1)
                put("q2", c.q2)
                put("q3", c.q3)
                put("overnight", c.overnight)
                put("bike", c.bike)
                put("skis", c.skis)
                put("hasPhoto", c.photoPath.isNotEmpty())
                put("completedAt", c.completedAtIso)
            }
            completionsObj.put(c.month.toString(), item)
            if (c.photoPath.isNotEmpty()) {
                photoStorage.readPhotoAsDataUrl(c.photoPath)?.let { dataUrl ->
                    photoCacheObj.put(c.month.toString(), dataUrl)
                }
            }
        }
        root.put("completions", completionsObj)
        root.put("photoCache", photoCacheObj)

        val guessesObj = JSONObject()
        for (g in dao.getAllGuessesOnce()) {
            guessesObj.put(
                g.month.toString(),
                JSONObject().apply {
                    put("attemptsUsed", g.attemptsUsed)
                    put("guessedCorrectly", g.guessedCorrectly)
                    put("unlockedEarly", g.unlockedEarly)
                    put("lastWrong", g.lastWrong)
                }
            )
        }
        root.put("guesses", guessesObj)

        val quizObj = JSONObject()
        for (q in dao.getAllQuizzesOnce()) {
            quizObj.put(
                q.month.toString(),
                JSONObject().apply {
                    put("solved", JSONArray().put(q.solved0).put(q.solved1))
                    put("lastWrong", JSONArray().put(q.lastWrong0).put(q.lastWrong1))
                }
            )
        }
        root.put("quizAnswers", quizObj)

        val factsObj = JSONObject()
        for (f in dao.getAllRevealedFactsOnce()) {
            factsObj.put(f.factKey, true)
        }
        root.put("revealedFacts", factsObj)

        root.toString(2)
    }

    suspend fun importBackupJson(jsonText: String): Boolean = withContext(Dispatchers.IO) {
        try {
            val root = JSONObject(jsonText)
            val photoCacheObj = root.optJSONObject("photoCache")
            val savedPhotoPaths = mutableMapOf<Int, String>()

            if (photoCacheObj != null) {
                val keys = photoCacheObj.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    val m = key.toIntOrNull() ?: continue
                    val dataUrl = photoCacheObj.optString(key)
                    if (dataUrl.isNotEmpty()) {
                        photoStorage.writeBase64DataUrlForMonth(m, dataUrl)?.let { path ->
                            savedPhotoPaths[m] = path
                        }
                    }
                }
            }

            val completionsObj = root.optJSONObject("completions")
            if (completionsObj != null) {
                val keys = completionsObj.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    val m = key.toIntOrNull() ?: continue
                    val c = completionsObj.optJSONObject(key) ?: continue
                    dao.upsertCompletion(
                        RouteCompletionEntity(
                            month = m,
                            date = c.optString("date", "2027-01-01"),
                            rating = c.optInt("rating", 8),
                            q1 = c.optString("q1", ""),
                            q2 = c.optString("q2", ""),
                            q3 = c.optString("q3", ""),
                            overnight = c.optBoolean("overnight", false),
                            bike = c.optBoolean("bike", false),
                            skis = c.optBoolean("skis", false),
                            photoPath = savedPhotoPaths[m] ?: "",
                            completedAtIso = c.optString("completedAt", "")
                        )
                    )
                }
            }

            val guessesObj = root.optJSONObject("guesses")
            if (guessesObj != null) {
                val keys = guessesObj.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    val m = key.toIntOrNull() ?: continue
                    val g = guessesObj.optJSONObject(key) ?: continue
                    dao.upsertGuess(
                        RouteGuessEntity(
                            month = m,
                            attemptsUsed = g.optInt("attemptsUsed", 0),
                            guessedCorrectly = g.optBoolean("guessedCorrectly", false),
                            unlockedEarly = g.optBoolean("unlockedEarly", false),
                            lastWrong = g.optString("lastWrong", "")
                        )
                    )
                }
            }

            val quizObj = root.optJSONObject("quizAnswers")
            if (quizObj != null) {
                val keys = quizObj.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    val m = key.toIntOrNull() ?: continue
                    val q = quizObj.optJSONObject(key) ?: continue
                    val solved = q.optJSONArray("solved")
                    val lastWrong = q.optJSONArray("lastWrong")
                    dao.upsertQuiz(
                        RouteQuizEntity(
                            month = m,
                            solved0 = solved?.optBoolean(0, false) ?: false,
                            solved1 = solved?.optBoolean(1, false) ?: false,
                            lastWrong0 = lastWrong?.optString(0, "") ?: "",
                            lastWrong1 = lastWrong?.optString(1, "") ?: ""
                        )
                    )
                }
            }

            val factsObj = root.optJSONObject("revealedFacts")
            if (factsObj != null) {
                val keys = factsObj.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    if (factsObj.optBoolean(key, false)) {
                        dao.upsertRevealedFact(RevealedFactEntity(key))
                    }
                }
            }
            true
        } catch (_: Exception) {
            false
        }
    }

    suspend fun exportDiplomaPdf(
        outputStream: OutputStream,
        stats: JournalStats
    ): Boolean {
        val photoMap = dao.getAllCompletionsOnce()
            .filter { it.photoPath.isNotEmpty() }
            .associate { it.month to it.photoPath }
        return photoStorage.writeDiplomaPdf(outputStream, stats, photoMap)
    }

    companion object {
        const val FLAG_SEAL_BROKEN_2027 = "sealBroken2027"
        const val FLAG_TOUR_COMPLETED_2027 = "tourCompleted2027"
        const val FLAG_ANNOUNCED_SURPRISE_8 = "announcedSurprise8"
        fun variantFlagKey(month: Int) = "variant_$month"
    }
}
