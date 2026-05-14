# Kreeda-Ankana Sports App - Complete Android Studio Project

This folder now contains a working Kotlin Android app scaffold for the **Kreeda-Ankana Ground & Match Organizer**.

## Open in Android Studio

1. Open Android Studio.
2. Select **Open**.
3. Choose `C:\Users\Dell\Desktop\KreedaAnkana`.
4. Let Gradle sync.
5. Run the `app` configuration on an emulator or Android phone.

## What Is Implemented

- **Ground Calendar:** bold slot grid from 6 AM to 10 PM.
- **Book Slot:** Room DB prevents overlapping bookings for the same ground/date/time.
- **Challenge Board:** teams can post match challenges and reply to challenges.
- **Score Wall:** latest match results can be published locally.
- **Room Database:** stores teams, bookings, challenges, replies, and match scores.
- **Firebase-ready Repository:** challenge posts/replies sync to Firestore after Firebase is configured; until then the app runs locally for demos.
- **Sporty UI:** dark field background, orange action color, cricket/volleyball icons, and bottom navigation.

## Firebase Setup

The app compiles and runs without Firebase so you can demo it immediately. To enable real-time Firestore:

1. Create a Firebase project at `console.firebase.google.com`.
2. Add an Android app with package name `com.kreedaankana.app`.
3. Download `google-services.json`.
4. Place it inside `app/`.
5. In `app/build.gradle.kts`, add this plugin line inside the existing `plugins` block:

```kotlin
id("com.google.gms.google-services")
```

6. In Firestore, create a database and allow authenticated or test access according to your college/demo rules.

Expected Firestore path:

```text
challenges/{challengeId}
challenges/{challengeId}/replies/{replyId}
```

## Main Code Files

- `app/src/main/java/com/kreedaankana/app/MainActivity.kt`
- `app/src/main/java/com/kreedaankana/app/data/Entities.kt`
- `app/src/main/java/com/kreedaankana/app/data/KreedaDao.kt`
- `app/src/main/java/com/kreedaankana/app/data/KreedaRepository.kt`
- `app/src/main/java/com/kreedaankana/app/data/AppDatabase.kt`

---

# Original Development Guide

I'll provide you with a comprehensive SOP and development guide for your internship project.

---

## **PART 1: WHY THIS PROJECT IS IMPORTANT**

### **Social Impact:**
1. **Democratizes Sports Access** - Prevents monopolization of public sports grounds
2. **Builds Community Bridges** - Connects villages through sports, reducing social barriers
3. **Youth Engagement** - Channels youth energy into organized sports rather than unstructive activities
4. **Digital Literacy** - Introduces rural areas to technology for community benefit
5. **Health & Fitness** - Encourages regular sports participation through easy access

### **Technical Learning Value:**
- Real-world app development experience
- Cloud database integration
- Real-time synchronization
- User authentication
- Complex UI/UX design
- MVVM architecture implementation

---

## **PART 2: ARTISTIC FLOW & USER JOURNEY**

### **User Story Flow:**

```
📱 USER OPENS APP
    ↓
🔐 LOGIN/REGISTER
    ↓
🏠 DASHBOARD (4 Main Options)
    ├─ 📅 Ground Calendar (View Bookings)
    ├─ ⚡ Book Slot (Reserve Time)
    ├─ 🏆 Challenge Board (Find Opponents)
    └─ 📊 Score Wall (Match Results)
```

### **Detailed Flow:**

**Scenario 1: Booking a Ground**
```
Ravi's Cricket Team wants to practice
↓
Opens Kreeda-Ankana → Login
↓
Clicks "Book Slot" → Selects Cricket Ground
↓
Views Calendar (Grid showing available slots)
↓
Selects: Sunday, 4 PM - 6 PM
↓
Confirms Booking
↓
Receives Confirmation Notification
↓
Slot appears as "Booked by Ravi's Team" on calendar
```

**Scenario 2: Posting a Challenge**
```
Sneha's Volleyball Team wants a match
↓
Opens Challenge Board
↓
Creates Post: "Looking for Volleyball match, Sunday 5 PM"
↓
Teams from nearby villages see the challenge
↓
Another team replies: "We accept!"
↓
Both teams get notification
↓
Match is scheduled and added to calendar
```

---

## **PART 3: SOFTWARE & TOOLS REQUIRED**

### **Essential Software:**

| Software | Purpose | Download Link |
|----------|---------|---------------|
| **Android Studio** | IDE for development | developer.android.com |
| **Firebase Console** | Backend & Database | console.firebase.google.com |
| **Git & GitHub** | Version control | git-scm.com |
| **Figma** (Optional) | UI/UX Design | figma.com |

### **Android Studio Plugins:**
- Kotlin plugin (pre-installed)
- Firebase plugin
- Material Design Components

---

## **PART 4: COMPLETE SOP - STANDARD OPERATING PROCEDURE**

---

# 📋 **KREEDA-ANKANA SOP DOCUMENT**

## **SECTION A: PROJECT SETUP**

### **Step 1: Environment Setup (Day 1)**

#### 1.1 Install Android Studio
```
1. Download Android Studio from developer.android.com
2. Install with default settings
3. Install Android SDK (API Level 33 - Android 13)
4. Set up Android Emulator (Pixel 5, API 33)
```

#### 1.2 Create New Project
```kotlin
// In Android Studio:
File → New → New Project
→ Select "Empty Activity"
→ Name: KreedaAnkana
→ Package: com.yourname.kreedaankana
→ Language: Kotlin
→ Minimum SDK: API 24 (Android 7.0)
→ Build configuration: Kotlin DSL (build.gradle.kts)
```

#### 1.3 Project Structure
```
KreedaAnkana/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/yourname/kreedaankana/
│   │   │   │   ├── data/
│   │   │   │   │   ├── model/
│   │   │   │   │   ├── repository/
│   │   │   │   │   └── local/
│   │   │   │   ├── ui/
│   │   │   │   │   ├── auth/
│   │   │   │   │   ├── dashboard/
│   │   │   │   │   ├── booking/
│   │   │   │   │   ├── challenge/
│   │   │   │   │   └── score/
│   │   │   │   ├── viewmodel/
│   │   │   │   └── utils/
│   │   │   └── res/
│   │   │       ├── layout/
│   │   │       ├── drawable/
│   │   │       └── values/
│   └── build.gradle.kts
└── build.gradle.kts
```

---

## **SECTION B: DEPENDENCY CONFIGURATION**

### **Step 2: Add Dependencies (Day 1)**

#### 2.1 Project-level build.gradle.kts
```kotlin
// build.gradle.kts (Project level)
plugins {
    id("com.android.application") version "8.1.0" apply false
    id("org.jetbrains.kotlin.android") version "1.9.0" apply false
    id("com.google.gms.google-services") version "4.3.15" apply false
}
```

#### 2.2 App-level build.gradle.kts
```kotlin
// app/build.gradle.kts
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.gms.google-services")
    id("kotlin-kapt")
}

android {
    namespace = "com.yourname.kreedaankana"
    compileSdk = 33

    defaultConfig {
        applicationId = "com.yourname.kreedaankana"
        minSdk = 24
        targetSdk = 33
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        viewBinding = true
        dataBinding = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    // Core Android
    implementation("androidx.core:core-ktx:1.10.1")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.9.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // Firebase
    implementation(platform("com.google.firebase:firebase-bom:32.2.0"))
    implementation("com.google.firebase:firebase-auth-ktx")
    implementation("com.google.firebase:firebase-firestore-ktx")
    implementation("com.google.firebase:firebase-messaging-ktx")

    // Room Database
    val roomVersion = "2.5.2"
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion")
    kapt("androidx.room:room-compiler:$roomVersion")

    // ViewModel & LiveData
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.6.1")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.6.1")
    
    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.1")
    
    // Navigation
    implementation("androidx.navigation:navigation-fragment-ktx:2.6.0")
    implementation("androidx.navigation:navigation-ui-ktx:2.6.0")

    // Calendar View
    implementation("com.github.prolificinteractive:material-calendarview:2.0.1")

    // Testing
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
}
```

---

## **SECTION C: FIREBASE SETUP**

### **Step 3: Firebase Configuration (Day 2)**

#### 3.1 Create Firebase Project
```
1. Go to console.firebase.google.com
2. Click "Add Project"
3. Name: Kreeda-Ankana
4. Enable Google Analytics: Yes
5. Create Project
```

#### 3.2 Add Android App to Firebase
```
1. Click Android icon
2. Package name: com.yourname.kreedaankana
3. Download google-services.json
4. Place in app/ directory
```

#### 3.3 Enable Firebase Services
```
Firebase Console → Build Section:

✅ Authentication
   → Sign-in method
   → Enable Email/Password
   
✅ Firestore Database
   → Create Database
   → Start in Test Mode
   → Location: asia-south1 (India)

✅ Cloud Messaging
   → (Automatically enabled)
```

#### 3.4 Firestore Database Structure
```javascript
// Firestore Collections Structure

grounds/
  └── {groundId}
      ├── name: "Village Ground 1"
      ├── sport: "Cricket"
      ├── location: "Village Name"
      └── bookings: []

bookings/
  └── {bookingId}
      ├── groundId: "ground123"
      ├── teamId: "team456"
      ├── date: "2024-06-15"
      ├── timeSlot: "16:00-18:00"
      ├── status: "confirmed"
      └── timestamp: ServerTimestamp

teams/
  └── {teamId}
      ├── name: "Ravi's Cricket Team"
      ├── captainId: "user123"
      ├── sport: "Cricket"
      ├── village: "Village A"
      └── members: []

challenges/
  └── {challengeId}
      ├── postedBy: "team456"
      ├── sport: "Volleyball"
      ├── date: "2024-06-20"
      ├── time: "17:00"
      ├── message: "Looking for a match"
      ├── status: "open" // open, accepted, completed
      ├── respondedBy: null
      └── timestamp: ServerTimestamp

matches/
  └── {matchId}
      ├── team1: "team456"
      ├── team2: "team789"
      ├── score1: 25
      ├── score2: 20
      ├── date: "2024-06-15"
      ├── ground: "ground123"
      └── sport: "Volleyball"

users/
  └── {userId}
      ├── name: "Ravi Kumar"
      ├── email: "ravi@example.com"
      ├── village: "Village A"
      ├── teamId: "team456"
      └── createdAt: Timestamp
```

---

## **SECTION D: DATA LAYER IMPLEMENTATION**

### **Step 4: Create Data Models (Day 3)**

#### 4.1 User Model
```kotlin
// data/model/User.kt
package com.yourname.kreedaankana.data.model

data class User(
    val userId: String = "",
    val name: String = "",
    val email: String = "",
    val village: String = "",
    val teamId: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)
```

#### 4.2 Team Model
```kotlin
// data/model/Team.kt
package com.yourname.kreedaankana.data.model

data class Team(
    val teamId: String = "",
    val name: String = "",
    val captainId: String = "",
    val sport: String = "", // Cricket, Volleyball
    val village: String = "",
    val members: List<String> = emptyList()
)
```

#### 4.3 Ground Model
```kotlin
// data/model/Ground.kt
package com.yourname.kreedaankana.data.model

data class Ground(
    val groundId: String = "",
    val name: String = "",
    val sport: String = "",
    val location: String = "",
    val bookings: List<String> = emptyList()
)
```

#### 4.4 Booking Model
```kotlin
// data/model/Booking.kt
package com.yourname.kreedaankana.data.model

data class Booking(
    val bookingId: String = "",
    val groundId: String = "",
    val teamId: String = "",
    val teamName: String = "",
    val date: String = "", // Format: yyyy-MM-dd
    val timeSlot: String = "", // Format: HH:mm-HH:mm
    val status: String = "confirmed",
    val timestamp: Long = System.currentTimeMillis()
)
```

#### 4.5 Challenge Model
```kotlin
// data/model/Challenge.kt
package com.yourname.kreedaankana.data.model

data class Challenge(
    val challengeId: String = "",
    val postedBy: String = "", // teamId
    val teamName: String = "",
    val sport: String = "",
    val date: String = "",
    val time: String = "",
    val message: String = "",
    val status: String = "open", // open, accepted, completed
    val respondedBy: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)
```

#### 4.6 Match Model
```kotlin
// data/model/Match.kt
package com.yourname.kreedaankana.data.model

data class Match(
    val matchId: String = "",
    val team1: String = "",
    val team2: String = "",
    val team1Name: String = "",
    val team2Name: String = "",
    val score1: Int = 0,
    val score2: Int = 0,
    val date: String = "",
    val ground: String = "",
    val sport: String = ""
)
```

---

### **Step 5: Room Database Setup (Day 3)**

#### 5.1 Create Entity Classes
```kotlin
// data/local/BookingEntity.kt
package com.yourname.kreedaankana.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookings")
data class BookingEntity(
    @PrimaryKey val bookingId: String,
    val groundId: String,
    val teamId: String,
    val teamName: String,
    val date: String,
    val timeSlot: String,
    val status: String,
    val timestamp: Long
)
```

#### 5.2 Create DAO (Data Access Object)
```kotlin
// data/local/BookingDao.kt
package com.yourname.kreedaankana.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface BookingDao {
    @Query("SELECT * FROM bookings ORDER BY timestamp DESC")
    fun getAllBookings(): Flow<List<BookingEntity>>
    
    @Query("SELECT * FROM bookings WHERE date = :date")
    fun getBookingsByDate(date: String): Flow<List<BookingEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBooking(booking: BookingEntity)
    
    @Delete
    suspend fun deleteBooking(booking: BookingEntity)
    
    @Query("DELETE FROM bookings")
    suspend fun clearAll()
}
```

#### 5.3 Create Database Class
```kotlin
// data/local/AppDatabase.kt
package com.yourname.kreedaankana.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [BookingEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun bookingDao(): BookingDao
    
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "kreeda_ankana_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
```

---

### **Step 6: Repository Layer (Day 4)**

#### 6.1 Firebase Repository
```kotlin
// data/repository/FirebaseRepository.kt
package com.yourname.kreedaankana.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.yourname.kreedaankana.data.model.*
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class FirebaseRepository {
    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()
    
    // AUTHENTICATION
    suspend fun signUp(email: String, password: String, name: String): Result<User> {
        return try {
            val authResult = auth.createUserWithEmailAndPassword(email, password).await()
            val userId = authResult.user?.uid ?: throw Exception("User ID is null")
            
            val user = User(
                userId = userId,
                name = name,
                email = email
            )
            
            firestore.collection("users")
                .document(userId)
                .set(user)
                .await()
            
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun signIn(email: String, password: String): Result<User> {
        return try {
            val authResult = auth.signInWithEmailAndPassword(email, password).await()
            val userId = authResult.user?.uid ?: throw Exception("User ID is null")
            
            val userDoc = firestore.collection("users")
                .document(userId)
                .get()
                .await()
            
            val user = userDoc.toObject(User::class.java) 
                ?: throw Exception("User data not found")
            
            Result.success(user)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    fun signOut() {
        auth.signOut()
    }
    
    fun getCurrentUserId(): String? = auth.currentUser?.uid
    
    // BOOKINGS
    suspend fun createBooking(booking: Booking): Result<String> {
        return try {
            // Check for conflicts
            val conflicts = firestore.collection("bookings")
                .whereEqualTo("groundId", booking.groundId)
                .whereEqualTo("date", booking.date)
                .whereEqualTo("timeSlot", booking.timeSlot)
                .get()
                .await()
            
            if (!conflicts.isEmpty) {
                return Result.failure(Exception("Time slot already booked"))
            }
            
            val bookingRef = firestore.collection("bookings").document()
            val newBooking = booking.copy(bookingId = bookingRef.id)
            
            bookingRef.set(newBooking).await()
            Result.success(bookingRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    fun getBookings(): Flow<List<Booking>> = callbackFlow {
        val listener = firestore.collection("bookings")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val bookings = snapshot?.documents?.mapNotNull {
                    it.toObject(Booking::class.java)
                } ?: emptyList()
                
                trySend(bookings)
            }
        
        awaitClose { listener.remove() }
    }
    
    fun getBookingsByDate(date: String): Flow<List<Booking>> = callbackFlow {
        val listener = firestore.collection("bookings")
            .whereEqualTo("date", date)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val bookings = snapshot?.documents?.mapNotNull {
                    it.toObject(Booking::class.java)
                } ?: emptyList()
                
                trySend(bookings)
            }
        
        awaitClose { listener.remove() }
    }
    
    // CHALLENGES
    suspend fun createChallenge(challenge: Challenge): Result<String> {
        return try {
            val challengeRef = firestore.collection("challenges").document()
            val newChallenge = challenge.copy(challengeId = challengeRef.id)
            
            challengeRef.set(newChallenge).await()
            Result.success(challengeRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    fun getChallenges(): Flow<List<Challenge>> = callbackFlow {
        val listener = firestore.collection("challenges")
            .whereEqualTo("status", "open")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val challenges = snapshot?.documents?.mapNotNull {
                    it.toObject(Challenge::class.java)
                } ?: emptyList()
                
                trySend(challenges)
            }
        
        awaitClose { listener.remove() }
    }
    
    suspend fun respondToChallenge(challengeId: String, teamId: String): Result<Unit> {
        return try {
            firestore.collection("challenges")
                .document(challengeId)
                .update(
                    mapOf(
                        "status" to "accepted",
                        "respondedBy" to teamId
                    )
                )
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // MATCHES (Score Wall)
    suspend fun postMatchResult(match: Match): Result<String> {
        return try {
            val matchRef = firestore.collection("matches").document()
            val newMatch = match.copy(matchId = matchRef.id)
            
            matchRef.set(newMatch).await()
            Result.success(matchRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    fun getMatches(): Flow<List<Match>> = callbackFlow {
        val listener = firestore.collection("matches")
            .orderBy("date", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                
                val matches = snapshot?.documents?.mapNotNull {
                    it.toObject(Match::class.java)
                } ?: emptyList()
                
                trySend(matches)
            }
        
        awaitClose { listener.remove() }
    }
    
    // TEAMS
    suspend fun createTeam(team: Team): Result<String> {
        return try {
            val teamRef = firestore.collection("teams").document()
            val newTeam = team.copy(teamId = teamRef.id)
            
            teamRef.set(newTeam).await()
            
            // Update user's teamId
            getCurrentUserId()?.let { userId ->
                firestore.collection("users")
                    .document(userId)
                    .update("teamId", teamRef.id)
                    .await()
            }
            
            Result.success(teamRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getTeam(teamId: String): Result<Team> {
        return try {
            val teamDoc = firestore.collection("teams")
                .document(teamId)
                .get()
                .await()
            
            val team = teamDoc.toObject(Team::class.java)
                ?: throw Exception("Team not found")
            
            Result.success(team)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // GROUNDS
    suspend fun getGrounds(): Result<List<Ground>> {
        return try {
            val snapshot = firestore.collection("grounds")
                .get()
                .await()
            
            val grounds = snapshot.documents.mapNotNull {
                it.toObject(Ground::class.java)
            }
            
            Result.success(grounds)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
```

---

## **SECTION E: VIEWMODEL LAYER**

### **Step 7: Create ViewModels (Day 5)**

#### 7.1 Authentication ViewModel
```kotlin
// viewmodel/AuthViewModel.kt
package com.yourname.kreedaankana.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yourname.kreedaankana.data.model.User
import com.yourname.kreedaankana.data.repository.FirebaseRepository
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    private val repository = FirebaseRepository()
    
    private val _authState = MutableLiveData<AuthState>()
    val authState: LiveData<AuthState> = _authState
    
    private val _currentUser = MutableLiveData<User?>()
    val currentUser: LiveData<User?> = _currentUser
    
    sealed class AuthState {
        object Idle : AuthState()
        object Loading : AuthState()
        data class Success(val user: User) : AuthState()
        data class Error(val message: String) : AuthState()
    }
    
    fun signUp(email: String, password: String, name: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val result = repository.signUp(email, password, name)
            
            result.fold(
                onSuccess = { user ->
                    _currentUser.value = user
                    _authState.value = AuthState.Success(user)
                },
                onFailure = { exception ->
                    _authState.value = AuthState.Error(
                        exception.message ?: "Sign up failed"
                    )
                }
            )
        }
    }
    
    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val result = repository.signIn(email, password)
            
            result.fold(
                onSuccess = { user ->
                    _currentUser.value = user
                    _authState.value = AuthState.Success(user)
                },
                onFailure = { exception ->
                    _authState.value = AuthState.Error(
                        exception.message ?: "Sign in failed"
                    )
                }
            )
        }
    }
    
    fun signOut() {
        repository.signOut()
        _currentUser.value = null
        _authState.value = AuthState.Idle
    }
    
    fun resetState() {
        _authState.value = AuthState.Idle
    }
}
```

#### 7.2 Booking ViewModel
```kotlin
// viewmodel/BookingViewModel.kt
package com.yourname.kreedaankana.viewmodel

import androidx.lifecycle.*
import com.yourname.kreedaankana.data.model.Booking
import com.yourname.kreedaankana.data.model.Ground
import com.yourname.kreedaankana.data.repository.FirebaseRepository
import kotlinx.coroutines.launch

class BookingViewModel : ViewModel() {
    private val repository = FirebaseRepository()
    
    private val _bookings = MutableLiveData<List<Booking>>()
    val bookings: LiveData<List<Booking>> = _bookings
    
    private val _grounds = MutableLiveData<List<Ground>>()
    val grounds: LiveData<List<Ground>> = _grounds
    
    private val _bookingState = MutableLiveData<BookingState>()
    val bookingState: LiveData<BookingState> = _bookingState
    
    sealed class BookingState {
        object Idle : BookingState()
        object Loading : BookingState()
        object Success : BookingState()
        data class Error(val message: String) : BookingState()
    }
    
    init {
        loadBookings()
        loadGrounds()
    }
    
    private fun loadBookings() {
        viewModelScope.launch {
            repository.getBookings().collect { bookingList ->
                _bookings.value = bookingList
            }
        }
    }
    
    fun loadBookingsByDate(date: String) {
        viewModelScope.launch {
            repository.getBookingsByDate(date).collect { bookingList ->
                _bookings.value = bookingList
            }
        }
    }
    
    private fun loadGrounds() {
        viewModelScope.launch {
            val result = repository.getGrounds()
            result.fold(
                onSuccess = { groundList ->
                    _grounds.value = groundList
                },
                onFailure = { exception ->
                    _bookingState.value = BookingState.Error(
                        exception.message ?: "Failed to load grounds"
                    )
                }
            )
        }
    }
    
    fun createBooking(booking: Booking) {
        viewModelScope.launch {
            _bookingState.value = BookingState.Loading
            val result = repository.createBooking(booking)
            
            result.fold(
                onSuccess = {
                    _bookingState.value = BookingState.Success
                },
                onFailure = { exception ->
                    _bookingState.value = BookingState.Error(
                        exception.message ?: "Booking failed"
                    )
                }
            )
        }
    }
    
    fun resetState() {
        _bookingState.value = BookingState.Idle
    }
}
```

#### 7.3 Challenge ViewModel
```kotlin
// viewmodel/ChallengeViewModel.kt
package com.yourname.kreedaankana.viewmodel

import androidx.lifecycle.*
import com.yourname.kreedaankana.data.model.Challenge
import com.yourname.kreedaankana.data.repository.FirebaseRepository
import kotlinx.coroutines.launch

class ChallengeViewModel : ViewModel() {
    private val repository = FirebaseRepository()
    
    private val _challenges = MutableLiveData<List<Challenge>>()
    val challenges: LiveData<List<Challenge>> = _challenges
    
    private val _challengeState = MutableLiveData<ChallengeState>()
    val challengeState: LiveData<ChallengeState> = _challengeState
    
    sealed class ChallengeState {
        object Idle : ChallengeState()
        object Loading : ChallengeState()
        object Success : ChallengeState()
        data class Error(val message: String) : ChallengeState()
    }
    
    init {
        loadChallenges()
    }
    
    private fun loadChallenges() {
        viewModelScope.launch {
            repository.getChallenges().collect { challengeList ->
                _challenges.value = challengeList
            }
        }
    }
    
    fun createChallenge(challenge: Challenge) {
        viewModelScope.launch {
            _challengeState.value = ChallengeState.Loading
            val result = repository.createChallenge(challenge)
            
            result.fold(
                onSuccess = {
                    _challengeState.value = ChallengeState.Success
                },
                onFailure = { exception ->
                    _challengeState.value = ChallengeState.Error(
                        exception.message ?: "Failed to create challenge"
                    )
                }
            )
        }
    }
    
    fun respondToChallenge(challengeId: String, teamId: String) {
        viewModelScope.launch {
            _challengeState.value = ChallengeState.Loading
            val result = repository.respondToChallenge(challengeId, teamId)
            
            result.fold(
                onSuccess = {
                    _challengeState.value = ChallengeState.Success
                },
                onFailure = { exception ->
                    _challengeState.value = ChallengeState.Error(
                        exception.message ?: "Failed to respond"
                    )
                }
            )
        }
    }
    
    fun resetState() {
        _challengeState.value = ChallengeState.Idle
    }
}
```

---

## **SECTION F: UI LAYER - LAYOUTS**

### **Step 8: Create XML Layouts (Day 6-7)**

#### 8.1 Activity Main (Container)
```xml
<!-- res/layout/activity_main.xml -->
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout 
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <androidx.fragment.app.FragmentContainerView
        android:id="@+id/nav_host_fragment"
        android:name="androidx.navigation.fragment.NavHostFragment"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        app:defaultNavHost="true"
        app:navGraph="@navigation/nav_graph" />

</androidx.constraintlayout.widget.ConstraintLayout>
```

#### 8.2 Login Fragment
```xml
<!-- res/layout/fragment_login.xml -->
<?xml version="1.0" encoding="utf-8"?>
<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/primary_green"
    android:fillViewport="true">

    <androidx.constraintlayout.widget.ConstraintLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:padding="24dp">

        <!-- Logo/Title -->
        <ImageView
            android:id="@+id/iv_logo"
            android:layout_width="120dp"
            android:layout_height="120dp"
            android:layout_marginTop="48dp"
            android:src="@drawable/ic_sports"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent"
            android:contentDescription="@string/app_logo" />

        <TextView
            android:id="@+id/tv_app_name"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="16dp"
            android:text="@string/app_name"
            android:textColor="@android:color/white"
            android:textSize="32sp"
            android:textStyle="bold"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toBottomOf="@id/iv_logo" />

        <TextView
            android:id="@+id/tv_subtitle"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginTop="8dp"
            android:text="Sports Ground Organizer"
            android:textColor="@android:color/white"
            android:textSize="16sp"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toBottomOf="@id/tv_app_name" />

        <!-- Login Card -->
        <com.google.android.material.card.MaterialCardView
            android:id="@+id/card_login"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:layout_marginTop="48dp"
            app:cardCornerRadius="16dp"
            app:cardElevation="8dp"
            app:layout_constraintTop_toBottomOf="@id/tv_subtitle">

            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:orientation="vertical"
                android:padding="24dp">

                <TextView
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="Login"
                    android:textColor="@color/primary_dark"
                    android:textSize="24sp"
                    android:textStyle="bold" />

                <com.google.android.material.textfield.TextInputLayout
                    android:id="@+id/til_email"
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:layout_marginTop="24dp"
                    android:hint="Email"
                    app:startIconDrawable="@drawable/ic_email">

                    <com.google.android.material.textfield.TextInputEditText
                        android:id="@+id/et_email"
                        android:layout_width="match_parent"
                        android:layout_height="wrap_content"
                        android:inputType="textEmailAddress" />

                </com.google.android.material.textfield.TextInputLayout>

                <com.google.android.material.textfield.TextInputLayout
                    android:id="@+id/til_password"
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:layout_marginTop="16dp"
                    android:hint="Password"
                    app:endIconMode="password_toggle"
                    app:startIconDrawable="@drawable/ic_lock">

                    <com.google.android.material.textfield.TextInputEditText
                        android:id="@+id/et_password"
                        android:layout_width="match_parent"
                        android:layout_height="wrap_content"
                        android:inputType="textPassword" />

                </com.google.android.material.textfield.TextInputLayout>

                <com.google.android.material.button.MaterialButton
                    android:id="@+id/btn_login"
                    android:layout_width="match_parent"
                    android:layout_height="60dp"
                    android:layout_marginTop="24dp"
                    android:text="LOGIN"
                    android:textSize="16sp"
                    app:cornerRadius="8dp" />

                <ProgressBar
                    android:id="@+id/progress_bar"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:layout_gravity="center"
                    android:layout_marginTop="16dp"
                    android:visibility="gone" />

                <TextView
                    android:id="@+id/tv_signup"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:layout_gravity="center"
                    android:layout_marginTop="16dp"
                    android:text="Don't have an account? Sign Up"
                    android:textColor="@color/primary_green"
                    android:textSize="14sp" />

            </LinearLayout>

        </com.google.android.material.card.MaterialCardView>

    </androidx.constraintlayout.widget.ConstraintLayout>

</ScrollView>
```

#### 8.3 Dashboard Fragment
```xml
<!-- res/layout/fragment_dashboard.xml -->
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout 
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/background_light">

    <!-- Toolbar -->
    <com.google.android.material.appbar.MaterialToolbar
        android:id="@+id/toolbar"
        android:layout_width="match_parent"
        android:layout_height="?attr/actionBarSize"
        android:background="@color/primary_green"
        app:layout_constraintTop_toTopOf="parent"
        app:title="Kreeda-Ankana"
        app:titleTextColor="@android:color/white" />

    <!-- Welcome Card -->
    <com.google.android.material.card.MaterialCardView
        android:id="@+id/card_welcome"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_margin="16dp"
        app:cardCornerRadius="12dp"
        app:cardElevation="4dp"
        app:layout_constraintTop_toBottomOf="@id/toolbar">

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            android:padding="16dp">

            <TextView
                android:id="@+id/tv_welcome"
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="Welcome, User!"
                android:textColor="@color/primary_dark"
                android:textSize="20sp"
                android:textStyle="bold" />

            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:layout_marginTop="4dp"
                android:text="Organize your sports activities"
                android:textColor="@color/text_secondary"
                android:textSize="14sp" />

        </LinearLayout>

    </com.google.android.material.card.MaterialCardView>

    <!-- Menu Grid -->
    <androidx.gridlayout.widget.GridLayout
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:layout_margin="16dp"
        app:columnCount="2"
        app:rowCount="2"
        app:layout_constraintTop_toBottomOf="@id/card_welcome"
        app:layout_constraintBottom_toBottomOf="parent">

        <!-- Ground Calendar Card -->
        <com.google.android.material.card.MaterialCardView
            android:id="@+id/card_calendar"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_margin="8dp"
            app:cardCornerRadius="12dp"
            app:cardElevation="4dp"
            app:layout_column="0"
            app:layout_columnWeight="1"
            app:layout_row="0"
            app:layout_rowWeight="1">

            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="match_parent"
                android:background="@drawable/gradient_orange"
                android:gravity="center"
                android:orientation="vertical"
                android:padding="16dp">

                <ImageView
                    android:layout_width="64dp"
                    android:layout_height="64dp"
                    android:src="@drawable/ic_calendar"
                    android:contentDescription="Calendar" />

                <TextView
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:layout_marginTop="12dp"
                    android:text="Ground\nCalendar"
                    android:textAlignment="center"
                    android:textColor="@android:color/white"
                    android:textSize="16sp"
                    android:textStyle="bold" />

            </LinearLayout>

        </com.google.android.material.card.MaterialCardView>

        <!-- Book Slot Card -->
        <com.google.android.material.card.MaterialCardView
            android:id="@+id/card_booking"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_margin="8dp"
            app:cardCornerRadius="12dp"
            app:cardElevation="4dp"
            app:layout_column="1"
            app:layout_columnWeight="1"
            app:layout_row="0"
            app:layout_rowWeight="1">

            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="match_parent"
                android:background="@drawable/gradient_green"
                android:gravity="center"
                android:orientation="vertical"
                android:padding="16dp">

                <ImageView
                    android:layout_width="64dp"
                    android:layout_height="64dp"
                    android:src="@drawable/ic_booking"
                    android:contentDescription="Booking" />

                <TextView
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:layout_marginTop="12dp"
                    android:text="Book\nSlot"
                    android:textAlignment="center"
                    android:textColor="@android:color/white"
                    android:textSize="16sp"
                    android:textStyle="bold" />

            </LinearLayout>

        </com.google.android.material.card.MaterialCardView>

        <!-- Challenge Board Card -->
        <com.google.android.material.card.MaterialCardView
            android:id="@+id/card_challenge"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_margin="8dp"
            app:cardCornerRadius="12dp"
            app:cardElevation="4dp"
            app:layout_column="0"
            app:layout_columnWeight="1"
            app:layout_row="1"
            app:layout_rowWeight="1">

            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="match_parent"
                android:background="@drawable/gradient_blue"
                android:gravity="center"
                android:orientation="vertical"
                android:padding="16dp">

                <ImageView
                    android:layout_width="64dp"
                    android:layout_height="64dp"
                    android:src="@drawable/ic_challenge"
                    android:contentDescription="Challenge" />

                <TextView
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:layout_marginTop="12dp"
                    android:text="Challenge\nBoard"
                    android:textAlignment="center"
                    android:textColor="@android:color/white"
                    android:textSize="16sp"
                    android:textStyle="bold" />

            </LinearLayout>

        </com.google.android.material.card.MaterialCardView>

        <!-- Score Wall Card -->
        <com.google.android.material.card.MaterialCardView
            android:id="@+id/card_score"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:layout_margin="8dp"
            app:cardCornerRadius="12dp"
            app:cardElevation="4dp"
            app:layout_column="1"
            app:layout_columnWeight="1"
            app:layout_row="1"
            app:layout_rowWeight="1">

            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="match_parent"
                android:background="@drawable/gradient_red"
                android:gravity="center"
                android:orientation="vertical"
                android:padding="16dp">

                <ImageView
                    android:layout_width="64dp"
                    android:layout_height="64dp"
                    android:src="@drawable/ic_trophy"
                    android:contentDescription="Scores" />

                <TextView
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:layout_marginTop="12dp"
                    android:text="Score\nWall"
                    android:textAlignment="center"
                    android:textColor="@android:color/white"
                    android:textSize="16sp"
                    android:textStyle="bold" />

            </LinearLayout>

        </com.google.android.material.card.MaterialCardView>

    </androidx.gridlayout.widget.GridLayout>

</androidx.constraintlayout.widget.ConstraintLayout>
```

#### 8.4 Booking Fragment
```xml
<!-- res/layout/fragment_booking.xml -->
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout 
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <com.google.android.material.appbar.MaterialToolbar
        android:id="@+id/toolbar"
        android:layout_width="match_parent"
        android:layout_height="?attr/actionBarSize"
        android:background="@color/primary_green"
        app:layout_constraintTop_toTopOf="parent"
        app:navigationIcon="@drawable/ic_back"
        app:title="Book a Slot"
        app:titleTextColor="@android:color/white" />

    <ScrollView
        android:layout_width="match_parent"
        android:layout_height="0dp"
        app:layout_constraintTop_toBottomOf="@id/toolbar"
        app:layout_constraintBottom_toBottomOf="parent">

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            android:padding="16dp">

            <!-- Ground Selection -->
            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="Select Ground"
                android:textColor="@color/primary_dark"
                android:textSize="16sp"
                android:textStyle="bold" />

            <Spinner
                android:id="@+id/spinner_ground"
                android:layout_width="match_parent"
                android:layout_height="56dp"
                android:layout_marginTop="8dp"
                android:background="@drawable/spinner_background" />

            <!-- Date Selection -->
            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:layout_marginTop="24dp"
                android:text="Select Date"
                android:textColor="@color/primary_dark"
                android:textSize="16sp"
                android:textStyle="bold" />

            <CalendarView
                android:id="@+id/calendar_view"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="8dp" />

            <!-- Time Slot Selection -->
            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:layout_marginTop="24dp"
                android:text="Select Time Slot"
                android:textColor="@color/primary_dark"
                android:textSize="16sp"
                android:textStyle="bold" />

            <androidx.recyclerview.widget.RecyclerView
                android:id="@+id/rv_time_slots"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="8dp" />

            <!-- Team Name -->
            <com.google.android.material.textfield.TextInputLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="24dp"
                android:hint="Team Name">

                <com.google.android.material.textfield.TextInputEditText
                    android:id="@+id/et_team_name"
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content" />

            </com.google.android.material.textfield.TextInputLayout>

            <!-- Book Button -->
            <com.google.android.material.button.MaterialButton
                android:id="@+id/btn_book"
                android:layout_width="match_parent"
                android:layout_height="60dp"
                android:layout_marginTop="32dp"
                android:text="BOOK SLOT"
                android:textSize="16sp"
                app:cornerRadius="8dp" />

        </LinearLayout>

    </ScrollView>

</androidx.constraintlayout.widget.ConstraintLayout>
```

---

## **SECTION G: FRAGMENT IMPLEMENTATION**

### **Step 9: Create Fragment Classes (Day 8-9)**

#### 9.1 Login Fragment
```kotlin
// ui/auth/LoginFragment.kt
package com.yourname.kreedaankana.ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.yourname.kreedaankana.R
import com.yourname.kreedaankana.databinding.FragmentLoginBinding
import com.yourname.kreedaankana.viewmodel.AuthViewModel

class LoginFragment : Fragment() {
    
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: AuthViewModel by viewModels()
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupObservers()
        setupClickListeners()
    }
    
    private fun setupObservers() {
        viewModel.authState.observe(viewLifecycleOwner) { state ->
            when (state) {
                is AuthViewModel.AuthState.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.btnLogin.isEnabled = false
                }
                is AuthViewModel.AuthState.Success -> {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
                    findNavController().navigate(R.id.action_login_to_dashboard)
                }
                is AuthViewModel.AuthState.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.btnLogin.isEnabled = true
                    Toast.makeText(context, state.message, Toast.LENGTH_LONG).show()
                }
                is AuthViewModel.AuthState.Idle -> {
                    binding.progressBar.visibility = View.GONE
                    binding.btnLogin.isEnabled = true
                }
            }
        }
    }
    
    private fun setupClickListeners() {
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()
            
            if (validateInput(email, password)) {
                viewModel.signIn(email, password)
            }
        }
        
        binding.tvSignup.setOnClickListener {
            findNavController().navigate(R.id.action_login_to_signup)
        }
    }
    
    private fun validateInput(email: String, password: String): Boolean {
        if (email.isEmpty()) {
            binding.tilEmail.error = "Email is required"
            return false
        }
        
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.tilEmail.error = "Invalid email format"
            return false
        }
        
        if (password.isEmpty()) {
            binding.tilPassword.error = "Password is required"
            return false
        }
        
        if (password.length < 6) {
            binding.tilPassword.error = "Password must be at least 6 characters"
            return false
        }
        
        return true
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
```

#### 9.2 Dashboard Fragment
```kotlin
// ui/dashboard/DashboardFragment.kt
package com.yourname.kreedaankana.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.yourname.kreedaankana.R
import com.yourname.kreedaankana.databinding.FragmentDashboardBinding

class DashboardFragment : Fragment() {
    
    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupClickListeners()
    }
    
    private fun setupClickListeners() {
        binding.cardCalendar.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_calendar)
        }
        
        binding.cardBooking.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_booking)
        }
        
        binding.cardChallenge.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_challenge)
        }
        
        binding.cardScore.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_score)
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
```

#### 9.3 Booking Fragment
```kotlin
// ui/booking/BookingFragment.kt
package com.yourname.kreedaankana.ui.booking

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.yourname.kreedaankana.data.model.Booking
import com.yourname.kreedaankana.data.model.Ground
import com.yourname.kreedaankana.databinding.FragmentBookingBinding
import com.yourname.kreedaankana.viewmodel.BookingViewModel
import java.text.SimpleDateFormat
import java.util.*

class BookingFragment : Fragment() {
    
    private var _binding: FragmentBookingBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: BookingViewModel by viewModels()
    
    private var selectedDate: String = ""
    private var selectedTimeSlot: String = ""
    private var selectedGround: Ground? = null
    
    private lateinit var timeSlotAdapter: TimeSlotAdapter
    
    private val timeSlots = listOf(
        "06:00-08:00", "08:00-10:00", "10:00-12:00",
        "12:00-14:00", "14:00-16:00", "16:00-18:00",
        "18:00-20:00"
    )
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBookingBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupToolbar()
        setupRecyclerView()
        setupCalendar()
        setupObservers()
        setupClickListeners()
    }
    
    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            requireActivity().onBackPressed()
        }
    }
    
    private fun setupRecyclerView() {
        timeSlotAdapter = TimeSlotAdapter { timeSlot ->
            selectedTimeSlot = timeSlot
        }
        
        binding.rvTimeSlots.apply {
            layoutManager = GridLayoutManager(context, 2)
            adapter = timeSlotAdapter
        }
        
        timeSlotAdapter.submitList(timeSlots)
    }
    
    private fun setupCalendar() {
        // Set minimum date to today
        binding.calendarView.minDate = System.currentTimeMillis()
        
        binding.calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val calendar = Calendar.getInstance()
            calendar.set(year, month, dayOfMonth)
            
            val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            selectedDate = dateFormat.format(calendar.time)
            
            // Load bookings for selected date
            viewModel.loadBookingsByDate(selectedDate)
        }
        
        // Set initial date
        val calendar = Calendar.getInstance()
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        selectedDate = dateFormat.format(calendar.time)
    }
    
    private fun setupObservers() {
        viewModel.grounds.observe(viewLifecycleOwner) { grounds ->
            setupGroundSpinner(grounds)
        }
        
        viewModel.bookings.observe(viewLifecycleOwner) { bookings ->
            updateTimeSlotAvailability(bookings)
        }
        
        viewModel.bookingState.observe(viewLifecycleOwner) { state ->
            when (state) {
                is BookingViewModel.BookingState.Loading -> {
                    // Show loading
                }
                is BookingViewModel.BookingState.Success -> {
                    Toast.makeText(context, "Booking Successful!", Toast.LENGTH_SHORT).show()
                    requireActivity().onBackPressed()
                }
                is BookingViewModel.BookingState.Error -> {
                    Toast.makeText(context, state.message, Toast.LENGTH_LONG).show()
                }
                else -> {}
            }
        }
    }
    
    private fun setupGroundSpinner(grounds: List<Ground>) {
        val groundNames = grounds.map { it.name }
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            groundNames
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerGround.adapter = adapter
    }
    
    private fun updateTimeSlotAvailability(bookings: List<Booking>) {
        val bookedSlots = bookings
            .filter { it.groundId == selectedGround?.groundId }
            .map { it.timeSlot }
        
        timeSlotAdapter.setBookedSlots(bookedSlots)
    }
    
    private fun setupClickListeners() {
        binding.btnBook.setOnClickListener {
            val teamName = binding.etTeamName.text.toString().trim()
            
            if (validateBooking(teamName)) {
                val booking = Booking(
                    groundId = selectedGround!!.groundId,
                    teamName = teamName,
                    date = selectedDate,
                    timeSlot = selectedTimeSlot,
                    teamId = "" // You should get this from current user
                )
                
                viewModel.createBooking(booking)
            }
        }
    }
    
    private fun validateBooking(teamName: String): Boolean {
        if (selectedGround == null) {
            Toast.makeText(context, "Please select a ground", Toast.LENGTH_SHORT).show()
            return false
        }
        
        if (selectedDate.isEmpty()) {
            Toast.makeText(context, "Please select a date", Toast.LENGTH_SHORT).show()
            return false
        }
        
        if (selectedTimeSlot.isEmpty()) {
            Toast.makeText(context, "Please select a time slot", Toast.LENGTH_SHORT).show()
            return false
        }
        
        if (teamName.isEmpty()) {
            binding.etTeamName.error = "Team name is required"
            return false
        }
        
        return true
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
```

---

## **SECTION H: TESTING & DEPLOYMENT**

### **Step 10: Testing (Day 10)**

#### Create Test Data in Firebase
```kotlin
// Add this in MainActivity temporarily to populate test data

private fun addTestData() {
    val firestore = FirebaseFirestore.getInstance()
    
    // Add test grounds
    val grounds = listOf(
        Ground("ground1", "Village Cricket Ground", "Cricket", "Village A"),
        Ground("ground2", "Central Volleyball Court", "Volleyball", "Village B")
    )
    
    grounds.forEach { ground ->
        firestore.collection("grounds")
            .document(ground.groundId)
            .set(ground)
    }
}
```

---

## **COMPLETE DEVELOPMENT TIMELINE**

| Day | Task | Output |
|-----|------|--------|
| 1 | Setup + Dependencies | Project ready |
| 2 | Firebase Configuration | Backend connected |
| 3 | Data Models + Room DB | Data layer complete |
| 4 | Repository Layer | CRUD operations |
| 5 | ViewModels | Business logic |
| 6-7 | UI Layouts | All screens designed |
| 8-9 | Fragment Implementation | Features working |
| 10 | Testing + Bug Fixes | App complete |

---

## **FINAL CHECKLIST**

✅ **Backend Setup:**
- [ ] Firebase project created
- [ ] google-services.json added
- [ ] Firestore collections created
- [ ] Authentication enabled

✅ **Code Implementation:**
- [ ] All models created
- [ ] Repository implemented
- [ ] ViewModels working
- [ ] All fragments functional

✅ **Features:**
- [ ] User can register/login
- [ ] Booking system prevents conflicts
- [ ] Calendar shows availability
- [ ] Challenge board works
- [ ] Teams can respond to challenges
- [ ] Scores can be posted

✅ **Testing:**
- [ ] Login/Signup works
- [ ] No double booking
- [ ] Real-time updates work
- [ ] UI is responsive

---

This complete SOP provides everything you need to build Kreeda-Ankana from scratch. Follow each section sequentially, and you'll have a fully functional app ready for your internship submission!
