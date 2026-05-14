package com.kreedaankana.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "teams")
data class TeamEntity(
    @PrimaryKey val id: String = "",
    val name: String = "",
    val village: String = "",
    val sport: String = ""
)

@Entity(tableName = "bookings")
data class BookingEntity(
    @PrimaryKey val id: String = "",
    val ground: String = "",
    val sport: String = "",
    val date: String = "",
    val startHour: Int = 0,
    val endHour: Int = 0,
    val teamName: String = ""
)

@Entity(tableName = "challenges")
data class ChallengeEntity(
    @PrimaryKey val id: String = "",
    val teamName: String = "",
    val village: String = "",
    val sport: String = "",
    val message: String = "",
    val matchDate: String = "",
    val createdAt: Long = 0L
)

@Entity(tableName = "replies")
data class ReplyEntity(
    @PrimaryKey val id: String = "",
    val challengeId: String = "",
    val teamName: String = "",
    val message: String = "",
    val createdAt: Long = 0L
)

@Entity(tableName = "scores")
data class ScoreEntity(
    @PrimaryKey val id: String = "",
    val sport: String = "",
    val teamA: String = "",
    val teamB: String = "",
    val scoreLine: String = "",
    val winner: String = "",
    val playedOn: String = ""
)
