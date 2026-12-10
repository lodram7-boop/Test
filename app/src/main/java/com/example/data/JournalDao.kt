package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface JournalDao {
    @Query("SELECT * FROM route_completions ORDER BY month ASC")
    fun observeCompletions(): Flow<List<RouteCompletionEntity>>

    @Query("SELECT * FROM route_completions ORDER BY month ASC")
    suspend fun getAllCompletionsOnce(): List<RouteCompletionEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCompletion(entity: RouteCompletionEntity)

    @Query("DELETE FROM route_completions WHERE month = :month")
    suspend fun deleteCompletion(month: Int)

    @Query("DELETE FROM route_completions")
    suspend fun clearCompletions()

    @Query("SELECT * FROM route_guesses")
    fun observeGuesses(): Flow<List<RouteGuessEntity>>

    @Query("SELECT * FROM route_guesses")
    suspend fun getAllGuessesOnce(): List<RouteGuessEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertGuess(entity: RouteGuessEntity)

    @Query("DELETE FROM route_guesses WHERE month = :month")
    suspend fun deleteGuess(month: Int)

    @Query("DELETE FROM route_guesses")
    suspend fun clearGuesses()

    @Query("SELECT * FROM route_quizzes")
    fun observeQuizzes(): Flow<List<RouteQuizEntity>>

    @Query("SELECT * FROM route_quizzes")
    suspend fun getAllQuizzesOnce(): List<RouteQuizEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertQuiz(entity: RouteQuizEntity)

    @Query("DELETE FROM route_quizzes WHERE month = :month")
    suspend fun deleteQuiz(month: Int)

    @Query("DELETE FROM route_quizzes")
    suspend fun clearQuizzes()

    @Query("SELECT * FROM revealed_facts")
    fun observeRevealedFacts(): Flow<List<RevealedFactEntity>>

    @Query("SELECT * FROM revealed_facts")
    suspend fun getAllRevealedFactsOnce(): List<RevealedFactEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertRevealedFact(entity: RevealedFactEntity)

    @Query("DELETE FROM revealed_facts")
    suspend fun clearRevealedFacts()

    @Query("SELECT * FROM app_flags")
    fun observeFlags(): Flow<List<AppFlagEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertFlag(entity: AppFlagEntity)

    @Query("DELETE FROM app_flags WHERE flagKey = :key")
    suspend fun deleteFlag(key: String)
}
