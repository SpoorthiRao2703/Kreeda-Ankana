package com.kreedaankana.app

import android.app.Application
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Scoreboard
import androidx.compose.material.icons.filled.SportsCricket
import androidx.compose.material.icons.filled.SportsVolleyball
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import com.kreedaankana.app.data.AppDatabase
import com.kreedaankana.app.data.BookingEntity
import com.kreedaankana.app.data.BookingResult
import com.kreedaankana.app.data.ChallengeWithReplies
import com.kreedaankana.app.data.KreedaRepository
import com.kreedaankana.app.data.ScoreEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

class MainActivity : ComponentActivity() {
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        auth = FirebaseAuth.getInstance()

        setContent {
            MaterialTheme {
                var isLoggedIn by remember { mutableStateOf(auth.currentUser != null) }

                if (isLoggedIn) {
                    KreedaApp(auth) {
                        auth.signOut()
                        isLoggedIn = false
                    }
                } else {
                    LoginScreen(auth) {
                        isLoggedIn = true
                    }
                }
            }
        }
    }
}

@Composable
fun LoginScreen(auth: FirebaseAuth, onLoginSuccess: () -> Unit) {
    val context = LocalContext.current
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
        .requestIdToken(context.getString(R.string.default_web_client_id))
        .requestEmail()
        .build()

    val googleSignInClient = GoogleSignIn.getClient(context, gso)

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        try {
            val account = task.getResult(ApiException::class.java)!!
            val credential = GoogleAuthProvider.getCredential(account.idToken, null)
            auth.signInWithCredential(credential).addOnCompleteListener {
                if (it.isSuccessful) {
                    Toast.makeText(context, "Google Login Success", Toast.LENGTH_SHORT).show()
                    onLoginSuccess()
                } else {
                    Toast.makeText(context, "Google Login Failed: ${it.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
        } catch (e: ApiException) {
            Toast.makeText(context, "Google Sign In Failed: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF106B43), Color(0xFF07110D))))) {
        Column(Modifier.fillMaxSize().padding(24.dp), Arrangement.Center, Alignment.CenterHorizontally) {
            Icon(Icons.Default.SportsCricket, null, tint = Color(0xFFF97316), modifier = Modifier.size(64.dp))
            Spacer(Modifier.height(16.dp))
            Text("Kreeda-Ankana", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Black, color = Color.White)
            Spacer(Modifier.height(32.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Spacer(Modifier.height(24.dp))
            Button(
                onClick = {
                    if (email.isBlank() || password.isBlank()) {
                        Toast.makeText(context, "Enter email and password", Toast.LENGTH_SHORT).show()
                        return@Button
                    }
                    isLoading = true
                    auth.signInWithEmailAndPassword(email, password)
                        .addOnCompleteListener { task ->
                            isLoading = false
                            if (task.isSuccessful) {
                                Toast.makeText(context, "Login Success", Toast.LENGTH_SHORT).show()
                                onLoginSuccess()
                            } else {
                                Toast.makeText(context, "Login Failed: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                            }
                        }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading
            ) {
                Text(if (isLoading) "Loading..." else "Login")
            }
            Spacer(Modifier.height(8.dp))
            OutlinedButton(
                onClick = {
                    if (email.isBlank() || password.length < 6) {
                        Toast.makeText(context, "Email required, Password min 6 chars", Toast.LENGTH_SHORT).show()
                        return@OutlinedButton
                    }
                    isLoading = true
                    auth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener { task ->
                            isLoading = false
                            if (task.isSuccessful) {
                                Toast.makeText(context, "Sign Up Success", Toast.LENGTH_SHORT).show()
                                onLoginSuccess()
                            } else {
                                Toast.makeText(context, "Sign Up Failed: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                            }
                        }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading
            ) {
                Text("Sign Up")
            }
            Spacer(Modifier.height(24.dp))
            Button(
                onClick = { launcher.launch(googleSignInClient.signInIntent) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Sign in with Google")
            }
        }
    }
}

class KreedaViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = KreedaRepository(
        dao = AppDatabase.get(application).kreedaDao(),
        firestore = FirebaseFirestore.getInstance()
    )

    val bookings: StateFlow<List<BookingEntity>> = repository.bookings
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    val challenges: StateFlow<List<ChallengeWithReplies>> = repository.challenges()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    val scores: StateFlow<List<ScoreEntity>> = repository.scores
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        viewModelScope.launch { repository.seedIfNeeded() }
    }

    fun bookSlot(date: String, startHour: Int, endHour: Int, team: String, sport: String, onResult: (String) -> Unit) {
        viewModelScope.launch {
            val message = when (repository.bookSlot("Main Village Ground", sport, date, startHour, endHour, team)) {
                BookingResult.Success -> "Slot booked for $team"
                BookingResult.AlreadyBooked -> "That time is already booked. Choose another slot."
                BookingResult.InvalidTime -> "End time must be after start time."
            }
            onResult(message)
        }
    }

    fun postChallenge(team: String, village: String, sport: String, message: String, date: String) {
        viewModelScope.launch { repository.postChallenge(team, village, sport, message, date) }
    }

    fun reply(challengeId: String, team: String, message: String) {
        viewModelScope.launch { repository.replyToChallenge(challengeId, team, message) }
    }

    fun postScore(sport: String, teamA: String, teamB: String, scoreLine: String, winner: String, date: String) {
        viewModelScope.launch { repository.postScore(sport, teamA, teamB, scoreLine, winner, date) }
    }
}

@Composable
fun KreedaApp(auth: FirebaseAuth, onLogout: () -> Unit) {
    val viewModel: KreedaViewModel = androidx.lifecycle.viewmodel.compose.viewModel(
        factory = ViewModelProvider.AndroidViewModelFactory.getInstance(LocalContext.current.applicationContext as Application)
    )
    val green = Color(0xFF106B43)
    val orange = Color(0xFFF97316)
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = orange,
            secondary = Color(0xFF42D392),
            background = Color(0xFF07110D),
            surface = Color(0xFF102019),
            onPrimary = Color.Black,
            onSecondary = Color.Black,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        var tab by remember { mutableStateOf(AppTab.Calendar) }
        var sheetFor by remember { mutableStateOf<AppTab?>(null) }
        val snackbar = remember { SnackbarHostState() }
        val scope = rememberCoroutineScope()

        Scaffold(
            snackbarHost = { SnackbarHost(snackbar) },
            floatingActionButton = {
                if (tab == AppTab.Challenges || tab == AppTab.Scores) {
                    FloatingActionButton(onClick = { sheetFor = tab }, containerColor = orange) {
                        Icon(Icons.Default.Add, contentDescription = "Add")
                    }
                }
            },
            bottomBar = {
                NavigationBar(containerColor = Color(0xFF0C1712)) {
                    AppTab.entries.forEach { item ->
                        NavigationBarItem(
                            selected = tab == item,
                            onClick = { tab = item },
                            icon = { Icon(item.icon, item.title) },
                            label = { Text(item.title) }
                        )
                    }
                }
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Brush.verticalGradient(listOf(green, Color(0xFF07110D))))
                    .padding(padding)
            ) {
                when (tab) {
                    AppTab.Calendar -> CalendarScreen(viewModel, auth) { message ->
                        scope.launch { snackbar.showSnackbar(message) }
                    }
                    AppTab.Challenges -> ChallengeScreen(viewModel, auth, sheetFor == AppTab.Challenges) { sheetFor = null }
                    AppTab.Scores -> ScoreScreen(viewModel, auth, sheetFor == AppTab.Scores) { sheetFor = null }
                    AppTab.Teams -> TeamScreen(auth, onLogout)
                }
            }
        }
    }
}

enum class AppTab(val title: String, val icon: ImageVector) {
    Calendar("Ground", Icons.Default.CalendarMonth),
    Challenges("Challenge", Icons.Default.EmojiEvents),
    Scores("Scores", Icons.Default.Scoreboard),
    Teams("Teams", Icons.Default.Groups)
}

@Composable
fun Header(title: String, subtitle: String) {
    Column(Modifier.padding(18.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Icon(Icons.Default.SportsCricket, null, tint = Color(0xFFF97316), modifier = Modifier.size(34.dp))
            Text("Kreeda-Ankana", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Black)
        }
        Spacer(Modifier.height(10.dp))
        Text(title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Black)
        Text(subtitle, color = Color(0xFFBFE7D1))
    }
}

@Composable
fun CalendarScreen(viewModel: KreedaViewModel, auth: FirebaseAuth, onMessage: (String) -> Unit) {
    val bookings by viewModel.bookings.collectAsState()
    var selectedDate by remember { mutableStateOf(LocalDate.now().toString()) }
    var team by remember { mutableStateOf("Green Warriors") }
    var sport by remember { mutableStateOf("Cricket") }

    LazyColumn(contentPadding = PaddingValues(bottom = 96.dp)) {
        item { Header("Ground Calendar", "Book fairly. Play boldly. Keep the village ground moving.") }
        item {
            Row(Modifier.padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                (0..6).forEach { offset ->
                    val date = LocalDate.now().plusDays(offset.toLong())
                    AssistChip(
                        onClick = { selectedDate = date.toString() },
                        label = { Text(date.dayOfWeek.name.take(3)) },
                        leadingIcon = if (selectedDate == date.toString()) ({ Icon(Icons.Default.CalendarMonth, null, Modifier.size(16.dp)) }) else null
                    )
                }
            }
        }
        item {
            BookingForm(team, sport, onTeam = { team = it }, onSport = { sport = it })
        }
        item {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .height(520.dp)
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items((6..21).toList()) { hour ->
                    val booking = bookings.firstOrNull { it.date == selectedDate && it.startHour <= hour && it.endHour > hour }
                    SlotCard(hour, booking) {
                        viewModel.bookSlot(selectedDate, hour, hour + 1, team, sport, onMessage)
                    }
                }
            }
        }
    }
}

@Composable
fun BookingForm(team: String, sport: String, onTeam: (String) -> Unit, onSport: (String) -> Unit) {
    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        OutlinedTextField(team, onTeam, label = { Text("Team name") }, modifier = Modifier.fillMaxWidth())
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            SportChip("Cricket", sport == "Cricket", Icons.Default.SportsCricket) { onSport("Cricket") }
            SportChip("Volleyball", sport == "Volleyball", Icons.Default.SportsVolleyball) { onSport("Volleyball") }
        }
    }
}

@Composable
fun SportChip(label: String, selected: Boolean, icon: ImageVector, onClick: () -> Unit) {
    AssistChip(onClick = onClick, label = { Text(label) }, leadingIcon = { Icon(icon, null, Modifier.size(18.dp)) }, enabled = !selected)
}

@Composable
fun SlotCard(hour: Int, booking: BookingEntity?, onBook: () -> Unit) {
    val booked = booking != null
    Card(
        onClick = { if (!booked) onBook() },
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = if (booked) Color(0xFF412019) else Color(0xFF123D2A))
    ) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("${hourLabel(hour)} - ${hourLabel(hour + 1)}", fontWeight = FontWeight.Black)
            Text(if (booked) booking!!.teamName else "Available", color = if (booked) Color(0xFFFFC7A7) else Color(0xFFA7F3D0))
            Text(if (booked) booking!!.sport else "Tap to book", style = MaterialTheme.typography.labelMedium)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChallengeScreen(viewModel: KreedaViewModel, auth: FirebaseAuth, showSheet: Boolean, closeSheet: () -> Unit) {
    val challenges by viewModel.challenges.collectAsState()
    LazyColumn(contentPadding = PaddingValues(bottom = 96.dp)) {
        item { Header("Challenge Board", "Post a friendly match call and let nearby teams reply.") }
        items(challenges) { item -> ChallengeCard(item, viewModel) }
    }
    if (showSheet) {
        ModalBottomSheet(onDismissRequest = closeSheet) {
            ChallengeForm(viewModel, closeSheet)
        }
    }
}

@Composable
fun ChallengeCard(item: ChallengeWithReplies, viewModel: KreedaViewModel) {
    var reply by remember { mutableStateOf("") }
    Card(Modifier.padding(horizontal = 18.dp, vertical = 8.dp), shape = RoundedCornerShape(8.dp)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("${item.challenge.teamName} • ${item.challenge.village}", fontWeight = FontWeight.Black)
            Text("${item.challenge.sport} on ${item.challenge.matchDate}", color = Color(0xFFF97316), fontWeight = FontWeight.Bold)
            Text(item.challenge.message)
            item.replies.forEach { Text("Reply: ${it.teamName} - ${it.message}", color = Color(0xFFBFE7D1)) }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(reply, { reply = it }, label = { Text("Reply as your team") }, modifier = Modifier.weight(1f))
                Button(onClick = {
                    if (reply.isNotBlank()) {
                        viewModel.reply(item.challenge.id, "Local Team", reply)
                        reply = ""
                    }
                }) { Text("Send") }
            }
        }
    }
}

@Composable
fun ChallengeForm(viewModel: KreedaViewModel, done: () -> Unit) {
    var team by remember { mutableStateOf("") }
    var village by remember { mutableStateOf("") }
    var sport by remember { mutableStateOf("Volleyball") }
    var message by remember { mutableStateOf("") }
    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("New Challenge", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Black)
        OutlinedTextField(team, { team = it }, label = { Text("Team") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(village, { village = it }, label = { Text("Village") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(sport, { sport = it }, label = { Text("Sport") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(message, { message = it }, label = { Text("Challenge message") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = {
            viewModel.postChallenge(team, village, sport, message, LocalDate.now().plusDays(3).toString())
            done()
        }, modifier = Modifier.fillMaxWidth()) { Text("Post Challenge") }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScoreScreen(viewModel: KreedaViewModel, auth: FirebaseAuth, showSheet: Boolean, closeSheet: () -> Unit) {
    val scores by viewModel.scores.collectAsState()
    LazyColumn(contentPadding = PaddingValues(bottom = 96.dp)) {
        item { Header("Score Wall", "Celebrate the latest village match results.") }
        items(scores) { score ->
            Card(Modifier.padding(horizontal = 18.dp, vertical = 8.dp), shape = RoundedCornerShape(8.dp)) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(score.sport, color = Color(0xFFF97316), fontWeight = FontWeight.Bold)
                    Text("${score.teamA} vs ${score.teamB}", fontWeight = FontWeight.Black)
                    Text(score.scoreLine)
                    Text("Winner: ${score.winner} • ${score.playedOn}", color = Color(0xFFBFE7D1))
                }
            }
        }
    }
    if (showSheet) {
        ModalBottomSheet(onDismissRequest = closeSheet) { ScoreForm(viewModel, closeSheet) }
    }
}

@Composable
fun ScoreForm(viewModel: KreedaViewModel, done: () -> Unit) {
    var teamA by remember { mutableStateOf("") }
    var teamB by remember { mutableStateOf("") }
    var score by remember { mutableStateOf("") }
    var winner by remember { mutableStateOf("") }
    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Post Result", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Black)
        OutlinedTextField(teamA, { teamA = it }, label = { Text("Team A") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(teamB, { teamB = it }, label = { Text("Team B") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(score, { score = it }, label = { Text("Score line") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(winner, { winner = it }, label = { Text("Winner") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = {
            viewModel.postScore("Cricket", teamA, teamB, score, winner, LocalDate.now().toString())
            done()
        }, modifier = Modifier.fillMaxWidth()) { Text("Publish Score") }
    }
}

@Composable
fun TeamScreen(auth: FirebaseAuth, onLogout: () -> Unit) {
    LazyColumn(contentPadding = PaddingValues(bottom = 96.dp)) {
        item { Header("Village Teams", "Keep team identities clear before booking or accepting matches.") }
        item {
            Surface(Modifier.padding(18.dp), color = Color(0xFF102019), shape = RoundedCornerShape(8.dp)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Logged in as:", fontWeight = FontWeight.Black)
                    Text(auth.currentUser?.email ?: "Unknown", color = Color(0xFFF97316))
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = onLogout, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF412019))) {
                        Text("Logout", color = Color.White)
                    }
                }
            }
        }
    }
}

fun hourLabel(hour: Int): String {
    val normalized = if (hour == 0 || hour == 12) 12 else hour % 12
    val suffix = if (hour < 12) "AM" else "PM"
    return "$normalized $suffix"
}