package com.example.pickleball

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.edit
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PickNPlayApp()
        }
    }
}

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(2000)
        onTimeout()
    }
    Box(
        modifier = Modifier.fillMaxSize().background(Color.White),
        contentAlignment = Alignment.Center,
    ) {
        LogoText(fontSize = 32.sp)
    }
}

@Composable
fun PickNPlayApp() {
    val context = LocalContext.current
    val database = remember { AppDatabase.getDatabase(context) }
    val scope = rememberCoroutineScope()
    
    val dbBookings by database.bookingDao().getAllBookings().collectAsState(initial = emptyList())
    val chatMessages = remember { mutableStateListOf<ChatMessage>() }

    val sharedPref = remember { context.getSharedPreferences("PickNPlayPrefs", Context.MODE_PRIVATE) }
    
    var savedEmail by remember { mutableStateOf(sharedPref.getString("email", "") ?: "") }
    var savedPassword by remember { mutableStateOf(sharedPref.getString("password", "") ?: "") }
    var isRemembered by remember { mutableStateOf(sharedPref.getBoolean("rememberMe", false)) }

    var currentPage by remember { mutableStateOf(Page.SplashScreen) }
    var selectedFacility by remember { mutableStateOf<Facility?>(null) }
    val registeredUsers = remember {
        mutableStateListOf(
            User(email = "admin@picknplay.com", firstName = "Admin",
                lastName = "User", phone = "0000", password = "admin123", isAdmin = true),
        )
    }
    var currentUser by remember { mutableStateOf<User?>(null) }
    val allSessions = remember {
        mutableStateListOf(
            Session(1, "SUN", "12", "APRIL", "2024", "Burn Room", "Pickleball Court 2", "7th-f 712, Avida", "07:00:00 - 09:00:00", R.drawable.burn_room.toString(), "Full", "16/16", showDate = true),
            Session(2, "SUN", "12", "APRIL", "2024", "Burn", "Pickleball Court 3", "Location", "10:00:00 - 12:00:00", R.drawable.burn_room.toString(), "Session Over", "10/16", showDate = false),
            Session(3, "MON", "13", "APRIL", "2024", "Baseline Pickle Hub", "Court 1", "Davao City", "08:00:00 - 10:00:00", R.drawable.baseline_hub.toString(), "Available", "8/16", showDate = true),
            Session(4, "TUE", "14", "APRIL", "2024", "Casa Lucia Pamplona", "Court 2", "Pamplona City", "16:00:00 - 18:00:00", R.drawable.casa_lucia.toString(), "Available", "12/16", showDate = true),
            Session(5, "THU", "16", "APRIL", "2024", "Dad's Pickleball Club", "Court 1", "Dumaguete City", "19:00:00 - 21:00:00", R.drawable.dads_club.toString(), "Available", "4/16", showDate = true),
            Session(6, "SAT", "18", "APRIL", "2024", "Burn Room Indoor", "Court 3", "Dumaguete City", "14:00:00 - 16:00:00", R.drawable.burn_room.toString(), "Available", "6/20", showDate = true),
        )
    }

    fun saveBooking(booking: Booking) {
        scope.launch {
            database.bookingDao().insertBooking(booking)
        }
    }

    BackHandler(enabled = (currentPage != Page.Landing && currentPage != Page.SplashScreen)) {
        currentPage = when (currentPage) {
            Page.SignIn, Page.SignUp -> Page.Landing
            Page.FacilityDetail -> Page.Facilities
            Page.Admin -> if (currentUser?.isAdmin == true) Page.Landing else Page.Facilities
            Page.Messages -> Page.Facilities
            else -> Page.Landing
        }
    }

    MaterialTheme {
        Scaffold(
            topBar = {
                if (currentPage !in listOf(Page.SplashScreen, Page.Landing, Page.SignIn, Page.SignUp)) {
                    Header(
                        currentPage = currentPage,
                        onPageSelected = {
                            currentPage = it
                            if (it != Page.FacilityDetail) selectedFacility = null
                        },
                        onSignOut = {
                            currentUser = null
                            currentPage = Page.Landing
                        },
                        isAdmin = currentUser?.isAdmin ?: false,
                    )
                }
            },
            containerColor = Color.White,
        ) { paddingValues ->
            Box(modifier = Modifier.padding(if (currentPage in listOf(Page.SplashScreen, Page.Landing, Page.SignIn, Page.SignUp)) PaddingValues(0.dp) else paddingValues).fillMaxSize()) {
                when (currentPage) {
                    Page.SplashScreen -> SplashScreen { currentPage = Page.Landing }
                    Page.Landing -> LandingPage(
                        onSignInClick = { currentPage = Page.SignIn },
                        onSignUpClick = { currentPage = Page.SignUp }
                    )
                    Page.SignIn -> SignInPage(
                        initialEmail = if (isRemembered) savedEmail else "",
                        initialPassword = if (isRemembered) savedPassword else "",
                        initialRememberMe = isRemembered,
                        onSignInRequest = { email, password, rememberMe ->
                            val user = registeredUsers.find { it.email == email && it.password == password }
                            if (user != null) {
                                currentUser = user
                                sharedPref.edit {
                                    putBoolean("rememberMe", rememberMe)
                                    if (rememberMe) {
                                        putString("email", email)
                                        putString("password", password)
                                        savedEmail = email
                                        savedPassword = password
                                        isRemembered = true
                                    } else {
                                        putString("email", "")
                                        putString("password", "")
                                        savedEmail = ""
                                        savedPassword = ""
                                        isRemembered = false
                                    }
                                }
                                true
                            } else {
                                false
                            }
                        },
                        onSignInSuccess = {
                            currentPage = if (currentUser?.isAdmin == true) {
                                Page.Admin
                            } else {
                                Page.Facilities
                            }
                        },
                        onSignUpClick = { currentPage = Page.SignUp },
                        onLogoClick = { currentPage = Page.Facilities }
                    )
                    Page.SignUp -> SignUpPage(
                        onSignUpRequest = { newUser, rememberMe ->
                            if (registeredUsers.any { it.email == newUser.email }) {
                                false
                            } else {
                                registeredUsers.add(newUser)
                                currentUser = newUser
                                sharedPref.edit {
                                    putBoolean("rememberMe", rememberMe)
                                    if (rememberMe) {
                                        putString("email", newUser.email)
                                        putString("password", newUser.password)
                                        savedEmail = newUser.email
                                        savedPassword = newUser.password
                                        isRemembered = true
                                    } else {
                                        putString("email", "")
                                        putString("password", "")
                                        savedEmail = ""
                                        savedPassword = ""
                                        isRemembered = false
                                    }
                                }
                                true
                            }
                        },
                        onSignUpSuccess = { currentPage = Page.Facilities },
                        onLogoClick = { currentPage = Page.Facilities },
                        onSignInClick = { currentPage = Page.SignIn }
                    )
                    Page.Facilities -> FacilitiesPage(
                        onFacilityClick = {
                            selectedFacility = it
                            currentPage = Page.FacilityDetail
                        }
                    )
                    Page.OpenPlay -> OpenPlayPage(allSessions, onBookingConfirmed = { booking -> saveBooking(booking) })
                    Page.MyBookings -> MyBookingsPage(dbBookings, onCancelBooking = { id ->
                        scope.launch {
                            dbBookings.find { it.id == id }?.let { booking ->
                                database.bookingDao().updateBooking(booking.copy(status = "Cancelled",
                                    statusUpdatedAt = System.currentTimeMillis()))
                            }
                        }
                    })
                    Page.FacilityDetail -> selectedFacility?.let {
                        FacilityDetailPage(it, onBack = { currentPage = Page.Facilities }, onBookingConfirmed = { booking -> saveBooking(booking) })
                    }
                    Page.Shop -> ShopPage(onNavigateToMessages = { initialMsg ->
                        if (initialMsg.isNotBlank()) {
                            chatMessages.add(ChatMessage(initialMsg, isFromMe = true))
                            scope.launch {
                                delay(1000)
                                chatMessages.add(ChatMessage("Hi! Yes, that item is still available. Would you like to know more?", isFromMe = false))
                            }
                        }
                        currentPage = Page.Messages
                    })
                    Page.Messages -> ActiveChatPage(
                        ownerName = "Item Owner",
                        messages = chatMessages,
                        onSendMessage = { text -> chatMessages.add(ChatMessage(text, isFromMe = true)) }
                    )
                    Page.Admin -> AdminPage(
                        bookings = dbBookings,
                        sessions = allSessions,
                        onUpdateStatus = { id, newStatus ->
                            scope.launch {
                                dbBookings.find { it.id == id }?.let { booking ->
                                    database.bookingDao().updateBooking(booking.copy(status = newStatus, statusUpdatedAt = System.currentTimeMillis()))
                                }
                            }
                        },
                        onAddSession = { newSession ->
                            allSessions.add(newSession)
                        }
                    )
                }
            }
        }
    }
}
