package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "route_completions")
data class RouteCompletionEntity(
    @PrimaryKey val month: Int,
    val date: String,
    val rating: Int,
    val q1: String,
    val q2: String,
    val q3: String,
    val overnight: Boolean,
    val bike: Boolean,
    val skis: Boolean,
    val photoPath: String,
    val completedAtIso: String
)

@Entity(tableName = "route_guesses")
data class RouteGuessEntity(
    @PrimaryKey val month: Int,
    val attemptsUsed: Int = 0,
    val guessedCorrectly: Boolean = false,
    val unlockedEarly: Boolean = false,
    val lastWrong: String = ""
)

@Entity(tableName = "route_quizzes")
data class RouteQuizEntity(
    @PrimaryKey val month: Int,
    val solved0: Boolean = false,
    val solved1: Boolean = false,
    val lastWrong0: String = "",
    val lastWrong1: String = ""
)

@Entity(tableName = "revealed_facts")
data class RevealedFactEntity(
    @PrimaryKey val factKey: String
)

@Entity(tableName = "app_flags")
data class AppFlagEntity(
    @PrimaryKey val flagKey: String,
    val flagValue: String
)
