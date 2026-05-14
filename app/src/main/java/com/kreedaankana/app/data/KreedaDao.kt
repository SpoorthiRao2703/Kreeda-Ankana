package com.kreedaankana.app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface KreedaDao {
    @Query("SELECT * FROM teams ORDER BY name")
    fun observeTeams(): Flow<List<TeamEntity>>

    @Query("SELECT * FROM bookings ORDER BY date, startHour")
    fun observeBookings(): Flow<List<BookingEntity>>

    @Query("SELECT * FROM bookings WHERE date = :date ORDER BY startHour")
    fun observeBookingsForDate(date: String): Flow<List<BookingEntity>>

    @Query(
        """
        SELECT COUNT(*) FROM bookings
        WHERE ground = :ground
        AND date = :date
        AND startHour < :endHour
        AND endHour > :startHour
        """
    )
    suspend fun countOverlappingBookings(ground: String, date: String, startHour: Int, endHour: Int): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTeam(team: TeamEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBooking(booking: BookingEntity)

    @Transaction
    suspend fun insertBookingIfAvailable(booking: BookingEntity): Boolean {
        val overlaps = countOverlappingBookings(booking.ground, booking.date, booking.startHour, booking.endHour)
        if (overlaps > 0) return false
        insertBooking(booking)
        return true
    }

    @Query("SELECT * FROM challenges ORDER BY createdAt DESC")
    fun observeLocalChallenges(): Flow<List<ChallengeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertChallenge(challenge: ChallengeEntity)

    @Query("SELECT * FROM replies WHERE challengeId = :challengeId ORDER BY createdAt")
    fun observeReplies(challengeId: String): Flow<List<ReplyEntity>>

    @Query("SELECT * FROM replies ORDER BY createdAt")
    fun observeAllReplies(): Flow<List<ReplyEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertReply(reply: ReplyEntity)

    @Query("SELECT * FROM scores ORDER BY playedOn DESC")
    fun observeScores(): Flow<List<ScoreEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertScore(score: ScoreEntity)
}
