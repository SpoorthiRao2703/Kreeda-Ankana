package com.kreedaankana.app.data

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import java.time.LocalDate
import java.util.UUID

class KreedaRepository(
    private val dao: KreedaDao,
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    val teams = dao.observeTeams()

    // BOOKINGS - Live from Firestore Mumbai
    val bookings: Flow<List<BookingEntity>> = callbackFlow {
        val listener = firestore.collection("bookings")
            .orderBy("date", Query.Direction.ASCENDING)
            .orderBy("startHour", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val list = snapshot?.documents.orEmpty().mapNotNull { doc ->
                    doc.toObject(BookingEntity::class.java)?.copy(id = doc.id)
                }
                trySend(list)
                // Correct: use callbackFlow's scope
                this@callbackFlow.launch(kotlinx.coroutines.Dispatchers.IO) {
                    list.forEach { booking ->
                        runCatching { dao.insertBooking(booking) }
                    }
                }
            }
        awaitClose { listener.remove() }
    }.catch { emit(dao.observeBookings().first()) }
    fun bookingsForDate(date: String): Flow<List<BookingEntity>> = callbackFlow {
        val listener = firestore.collection("bookings")
            .whereEqualTo("date", date)
            .orderBy("startHour", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val list = snapshot?.documents.orEmpty().mapNotNull { doc ->
                    doc.toObject(BookingEntity::class.java)?.copy(id = doc.id)
                }
                trySend(list)
            }
        awaitClose { listener.remove() }
    }.catch { emit(dao.observeBookingsForDate(date).first()) }

    // SCORES - Live from Firestore
    val scores: Flow<List<ScoreEntity>> = callbackFlow {
        val listener = firestore.collection("scores")
            .orderBy("playedOn", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val list = snapshot?.documents.orEmpty().mapNotNull { doc ->
                    doc.toObject(ScoreEntity::class.java)?.copy(id = doc.id)
                }
                trySend(list)
                this@callbackFlow.launch(kotlinx.coroutines.Dispatchers.IO) {
                    list.forEach { score ->
                        runCatching { dao.upsertScore(score) }
                    }
                }
            }
        awaitClose { listener.remove() }
    }.catch { emit(dao.observeScores().first()) }

    // CHALLENGES - Live from Firestore
    fun challenges(): Flow<List<ChallengeWithReplies>> {
        val firebaseFlow = callbackFlow {
            val listener = firestore.collection("challenges")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .addSnapshotListener { snapshot, error ->
                    if (error != null) {
                        close(error)
                        return@addSnapshotListener
                    }
                    val list = snapshot?.documents.orEmpty().mapNotNull { doc ->
                        doc.toObject(ChallengeEntity::class.java)?.copy(id = doc.id)
                    }
                    trySend(list)
                    this@callbackFlow.launch(kotlinx.coroutines.Dispatchers.IO) {
                        list.forEach { challenge ->
                            runCatching { dao.upsertChallenge(challenge) }
                        }
                    }
                }
            awaitClose { listener.remove() }
        }.catch { emit(dao.observeLocalChallenges().first()) }

        return firebaseFlow.combineReplies(dao.observeAllReplies())
    }

    suspend fun seedIfNeeded() {
        if (teams.first().isNotEmpty()) return

        val t1 = TeamEntity("t1", "Green Warriors", "Basavanahalli", "Cricket")
        val t2 = TeamEntity("t2", "Smash Kings", "Kittur", "Volleyball")
        dao.upsertTeam(t1)
        dao.upsertTeam(t2)

        val b1 = BookingEntity("b1", "Main Village Ground", "Cricket", LocalDate.now().toString(), 16, 18, "Green Warriors")
        dao.insertBooking(b1)
        runCatching { firestore.collection("bookings").document(b1.id).set(b1).await() }

        val c1 = ChallengeEntity("c1", "Smash Kings", "Kittur", "Volleyball", "Ready for a Sunday evening friendly match. Who wants to play?", LocalDate.now().plusDays(3).toString(), System.currentTimeMillis())
        dao.upsertChallenge(c1)
        runCatching { firestore.collection("challenges").document(c1.id).set(c1).await() }

        val s1 = ScoreEntity("s1", "Cricket", "Green Warriors", "River XI", "86/4 - 82/7", "Green Warriors", LocalDate.now().minusDays(1).toString())
        dao.upsertScore(s1)
        runCatching { firestore.collection("scores").document(s1.id).set(s1).await() }
    }

    // BOOK SLOT - Checks Firestore for conflicts
    suspend fun bookSlot(ground: String, sport: String, date: String, startHour: Int, endHour: Int, teamName: String): BookingResult {
        if (endHour <= startHour) return BookingResult.InvalidTime

        val conflicts = firestore.collection("bookings")
            .whereEqualTo("date", date)
            .whereEqualTo("ground", ground)
            .get().await()

        val hasOverlap = conflicts.documents.any { doc ->
            val s = doc.getLong("startHour")?.toInt() ?: 0
            val e = doc.getLong("endHour")?.toInt() ?: 0
            startHour < e && endHour > s
        }
        if (hasOverlap) return BookingResult.AlreadyBooked

        val booking = BookingEntity(
            id = UUID.randomUUID().toString(),
            ground = ground,
            sport = sport,
            date = date,
            startHour = startHour,
            endHour = endHour,
            teamName = teamName
        )

        dao.insertBooking(booking)
        firestore.collection("bookings").document(booking.id).set(booking).await()
        return BookingResult.Success
    }

    suspend fun postChallenge(teamName: String, village: String, sport: String, message: String, matchDate: String) {
        val challenge = ChallengeEntity(UUID.randomUUID().toString(), teamName, village, sport, message, matchDate, System.currentTimeMillis())
        dao.upsertChallenge(challenge)
        firestore.collection("challenges").document(challenge.id).set(challenge).await()
    }

    suspend fun replyToChallenge(challengeId: String, teamName: String, message: String) {
        val reply = ReplyEntity(UUID.randomUUID().toString(), challengeId, teamName, message, System.currentTimeMillis())
        dao.upsertReply(reply)
        firestore.collection("challenges")
            .document(challengeId)
            .collection("replies")
            .document(reply.id)
            .set(reply)
            .await()
    }

    suspend fun postScore(sport: String, teamA: String, teamB: String, scoreLine: String, winner: String, playedOn: String) {
        val score = ScoreEntity(UUID.randomUUID().toString(), sport, teamA, teamB, scoreLine, winner, playedOn)
        dao.upsertScore(score)
        firestore.collection("scores").document(score.id).set(score).await()
    }
}

private fun Flow<List<ChallengeEntity>>.combineReplies(replies: Flow<List<ReplyEntity>>): Flow<List<ChallengeWithReplies>> =
    combine(this, replies) { challenges, allReplies ->
        challenges.map { challenge ->
            ChallengeWithReplies(challenge, allReplies.filter { it.challengeId == challenge.id })
        }
    }

data class ChallengeWithReplies(
    val challenge: ChallengeEntity,
    val replies: List<ReplyEntity>
)

sealed interface BookingResult {
    data object Success : BookingResult
    data object AlreadyBooked : BookingResult
    data object InvalidTime : BookingResult
}