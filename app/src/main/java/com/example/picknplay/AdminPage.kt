package com.example.pickleball

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Calendar
import java.util.Locale

@Composable
fun AdminPage(
    bookings: List<Booking>,
    sessions: MutableList<Session>,
    onUpdateStatus: (String, String) -> Unit,
    onAddSession: (Session) -> Unit,
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Dashboard", "Bookings", "Open Play")

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFF8F9FA))) {
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = Color.White,
            contentColor = Color.Black,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                    color = Color.Black
                )
            }
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title, fontSize = 14.sp, fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal) }
                )
            }
        }

        when (selectedTab) {
            0 -> CalendarAdminContent(bookings)
            1 -> BookingsAdminContent(bookings, onUpdateStatus)
            2 -> OpenPlayAdminContent(sessions, onAddSession)
        }
    }
}

@Composable
fun CalendarAdminContent(bookings: List<Booking>) {
    val dates = remember {
        val list = mutableListOf<String>()
        val calendar = Calendar.getInstance()
        val monthFormat = java.text.SimpleDateFormat("MMM", Locale.getDefault())
        repeat(30) {
            val month = monthFormat.format(calendar.time)
            val day = calendar[Calendar.DAY_OF_MONTH]
            list.add("$month $day")
            calendar.add(Calendar.DAY_OF_MONTH, 1)
        }
        list
    }
    var selectedDate by remember { mutableStateOf(dates.first()) }
    
    val timeSlots = listOf(
        "08:00 AM - 09:00 AM", "09:00 AM - 10:00 AM",
        "10:00 AM - 11:00 AM", "11:00 AM - 12:00 PM",
        "01:00 PM - 02:00 PM", "02:00 PM - 03:00 PM",
        "03:00 PM - 04:00 PM", "04:00 PM - 05:00 PM",
        "05:00 PM - 06:00 PM", "06:00 PM - 07:00 PM"
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Availability Calendar", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                Text("Select a date to view current bookings", fontSize = 12.sp, color = Color.Gray)
            }
            Icon(Icons.Default.CalendarToday, contentDescription = null, tint = Color.Black, modifier = Modifier.size(24.dp))
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Date Selector
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            dates.forEach { date ->
                val isSelected = selectedDate == date
                Surface(
                    onClick = { selectedDate = date },
                    shape = RoundedCornerShape(16.dp),
                    color = if (isSelected) Color.Black else Color.White,
                    border = if (isSelected) null else BorderStroke(1.dp, Color(0xFFEEEEEE)),
                    modifier = Modifier.width(85.dp),
                    shadowElevation = if (isSelected) 4.dp else 0.dp
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(date.split(" ")[0].uppercase(), fontSize = 10.sp, fontWeight = FontWeight.Bold, color = if (isSelected) Color.LightGray else Color.Gray)
                        Text(date.split(" ")[1], fontSize = 18.sp, fontWeight = FontWeight.Black, color = if (isSelected) Color.White else Color.Black)
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text("Daily Schedule - $selectedDate", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
        Spacer(modifier = Modifier.height(12.dp))
        
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(timeSlots) { slot ->
                val bookingAtSlot = bookings.find { it.date.contains(selectedDate) && it.time.contains(slot) && (it.status != "Cancelled" && it.status != "Rejected") }
                
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, if (bookingAtSlot != null) Color(0xFFFCE8E6) else Color(0xFFF1F3F4))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = if (bookingAtSlot != null) Color(0xFFFFEBEE) else Color(0xFFE8F5E9),
                            shape = CircleShape,
                            modifier = Modifier.size(44.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = if (bookingAtSlot != null) Icons.Default.Schedule else Icons.Default.Check,
                                    contentDescription = null,
                                    modifier = Modifier.size(22.dp),
                                    tint = if (bookingAtSlot != null) Color(0xFFD32F2F) else Color(0xFF388E3C)
                                )
                            }
                        }
                        
                        Spacer(modifier = Modifier.width(16.dp))
                        
                        Column(modifier = Modifier.weight(1f)) {
                            Text(slot, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Text(
                                text = if (bookingAtSlot != null) "Reserved: ${bookingAtSlot.courtName}" else "Free Slot",
                                fontSize = 12.sp,
                                color = if (bookingAtSlot != null) Color(0xFFD32F2F) else Color(0xFF388E3C)
                            )
                        }
                        
                        if (bookingAtSlot != null) {
                            Column(horizontalAlignment = Alignment.End) {
                                Surface(
                                    color = Color(0xFFF5F5F5),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        bookingAtSlot.status,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Black
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BookingsAdminContent(bookings: List<Booking>, onUpdateStatus: (String, String) -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Manage Bookings",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        val pendingBookings = bookings.filter { it.status == "Pending" }

        if (pendingBookings.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No pending bookings to review", color = Color.Gray)
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(pendingBookings) { booking ->
                    AdminBookingItem(booking, onUpdateStatus)
                }
            }
        }
    }
}

@Composable
fun OpenPlayAdminContent(sessions: MutableList<Session>, onAddSession: (Session) -> Unit) {
    var showAddDialog by remember { mutableStateOf(value = false) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Open Play Sessions",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Button(
                onClick = { showAddDialog = true },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Add Session", fontSize = 12.sp)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (sessions.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No sessions added yet", color = Color.Gray)
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(sessions) { session ->
                    AdminSessionItem(session, onDelete = { sessions.remove(session) })
                }
            }
        }
    }

    if (showAddDialog) {
        AddSessionDialog(
            onDismiss = { showAddDialog = false },
            onAdd = {
                onAddSession(it)
                showAddDialog = false
            }
        )
    }
}

@Composable
fun AdminSessionItem(session: Session, onDelete: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFF1F3F4))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(session.facilityName, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text("${session.day}, ${session.date} ${session.month} - ${session.time}", fontSize = 12.sp, color = Color.Gray)
                Text("Slots: ${session.slots}", fontSize = 12.sp, color = Color.Gray)
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red.copy(alpha = 0.7f))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddSessionDialog(onDismiss: () -> Unit, onAdd: (Session) -> Unit) {
    var facilityName by remember { mutableStateOf("") }
    var court by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var day by remember { mutableStateOf("MON") }
    var date by remember { mutableStateOf("01") }
    var month by remember { mutableStateOf("JAN") }
    var time by remember { mutableStateOf("08:00:00 - 10:00:00") }
    var slots by remember { mutableStateOf("0/16") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Open Play Session", fontWeight = FontWeight.Bold) },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(value = facilityName, onValueChange = { facilityName = it }, label = { Text("Facility Name") })
                OutlinedTextField(value = court, onValueChange = { court = it }, label = { Text("Court") })
                OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Address") })

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = day, onValueChange = { day = it }, label = { Text("Day (e.g. MON)") }, modifier = Modifier.weight(1f))
                    OutlinedTextField(value = date, onValueChange = { date = it }, label = { Text("Date (e.g. 15)") }, modifier = Modifier.weight(1f))
                }

                OutlinedTextField(value = month, onValueChange = { month = it }, label = { Text("Month (e.g. MAY)") })
                OutlinedTextField(value = time, onValueChange = { time = it }, label = { Text("Time Range") })
                OutlinedTextField(value = slots, onValueChange = { slots = it }, label = { Text("Slots (e.g. 0/16)") })
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onAdd(
                        Session(
                            id = (0..10000).random(),
                            day = day,
                            date = date,
                            month = month,
                            year = "2024",
                            facilityName = facilityName,
                            court = court,
                            address = address,
                            time = time,
                            imageUrl = "https://images.unsplash.com/photo-1626224583764-f87db24ac4ea?w=800",
                            status = "Available",
                            slots = slots,
                            showDate = true
                        )
                    )
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = Color.Gray)
            }
        }
    )
}

@Composable
fun AdminBookingItem(booking: Booking, onUpdateStatus: (String, String) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text(booking.facilityName, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(booking.courtName, fontSize = 14.sp, color = Color.Gray)
                }
                Surface(
                    color = Color(0xFFFFF3CD),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        booking.status,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF856404)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("Date: ${booking.date}", fontSize = 12.sp)
                    Text("Time: ${booking.time}", fontSize = 12.sp)
                }
                Text(booking.price, fontWeight = FontWeight.Black, fontSize = 14.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = { onUpdateStatus(booking.id, "Rejected") },
                    modifier = Modifier.weight(1f).height(40.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFCE8E6)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    AdminIcon(Icons.Default.Close, contentDescription = null, size = 16.dp, tint = Color(0xFFD93025))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Reject", color = Color(0xFFD93025), fontSize = 12.sp)
                }

                Button(
                    onClick = { onUpdateStatus(booking.id, "Confirmed") },
                    modifier = Modifier.weight(1f).height(40.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE6F4EA)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    AdminIcon(Icons.Default.Check, contentDescription = null, size = 16.dp, tint = Color(0xFF1E8E3E))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Approve", color = Color(0xFF1E8E3E), fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
private fun AdminIcon(imageVector: ImageVector, contentDescription: String?, size: Dp, tint: Color) {
    Icon(imageVector = imageVector, contentDescription = contentDescription, modifier = Modifier.size(size), tint = tint)
}
