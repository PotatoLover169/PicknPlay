package com.example.pickleball

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun MyBookingsPage(allBookings: List<Booking>, onCancelBooking: (String) -> Unit) {
    var selectedTab by remember { mutableStateOf("Upcoming") }

    val filteredBookings = when (selectedTab) {
        "Upcoming" -> allBookings.filter { (it.status == "Confirmed") || (it.status == "Pending") }
        "Completed" -> allBookings.filter { it.status == "Completed" }
        "Cancelled" -> {
            val twentyFourHoursAgo = System.currentTimeMillis() - (24 * 60 * 60 * 1000)
            allBookings.filter { 
                ((it.status == "Cancelled") || (it.status == "Rejected")) && (it.statusUpdatedAt > twentyFourHoursAgo)
            }
        }
        else -> allBookings
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Color(0xFFF8F9FA)),
        contentPadding = PaddingValues(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Column {
                Text("My Bookings", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text("Track your court bookings.", fontSize = 14.sp, color = Color.Gray)

                Spacer(modifier = Modifier.height(24.dp))

                Surface(
                    color = Color(0xFFF1F3F4),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(modifier = Modifier.padding(4.dp)) {
                        val tabs = listOf("Upcoming", "Completed", "Cancelled")
                        tabs.forEach { tab ->
                            val isSelected = selectedTab == tab
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(38.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(if (isSelected) Color.White else Color.Transparent)
                                    .clickable { selectedTab = tab },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = tab,
                                    fontSize = 12.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSelected) Color.Black else Color(0xFF5F6368)
                                )
                            }
                        }
                    }
                }
            }
        }

        if (filteredBookings.isNotEmpty()) {
            items(items = filteredBookings) { booking ->
                BookingCard(
                    booking = booking,
                    onCancelClick = { onCancelBooking(booking.id) }
                )
            }
        } else {
            item {
                EmptyBookingsState(selectedTab)
            }
        }
    }
}

@Composable
fun BookingCard(booking: Booking, onCancelClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    model = booking.imageUrl.toIntOrNull() ?: booking.imageUrl,
                    contentDescription = null,
                    modifier = Modifier.size(64.dp).clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(text = booking.courtName, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(text = booking.facilityName, fontSize = 13.sp, color = Color.Gray)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = booking.price, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF1A73E8))
                }

                val statusConfig = when (booking.status) {
                    "Confirmed" -> Color(0xFFE6F4EA) to Color(0xFF1E8E3E)
                    "Pending" -> Color(0xFFFFF3CD) to Color(0xFF856404)
                    "Completed" -> Color(0xFFF1F3F4) to Color(0xFF5F6368)
                    "Cancelled", "Rejected" -> Color(0xFFFCE8E6) to Color(0xFFD93025)
                    else -> Color(0xFFF1F3F4) to Color(0xFF5F6368)
                }

                Surface(
                    color = statusConfig.first,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = booking.status.uppercase(),
                        color = statusConfig.second,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = Color(0xFFF1F3F4))
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CalendarToday, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.Gray)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = booking.date, fontSize = 13.sp, color = Color.DarkGray)
                    Spacer(modifier = Modifier.width(16.dp))
                    Icon(Icons.Default.Schedule, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.Gray)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = booking.time, fontSize = 13.sp, color = Color.DarkGray)
                }

                if (booking.status == "Confirmed" || booking.status == "Pending") {
                    Text(
                        text = "Cancel",
                        color = Color(0xFFD93025),
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        modifier = Modifier.clickable { onCancelClick() }
                    )
                }
            }
        }
    }
}

@Composable
fun EmptyBookingsState(tab: String) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(top = 80.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            modifier = Modifier.size(100.dp),
            shape = CircleShape,
            color = Color(0xFFF1F3F4)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = when(tab) {
                        "Upcoming" -> Icons.Default.CalendarToday
                        "Completed" -> Icons.Outlined.CheckCircle
                        else -> Icons.Outlined.Cancel
                    },
                    contentDescription = null,
                    modifier = Modifier.size(48.dp),
                    tint = Color(0xFFDADCE0)
                )
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = if (tab == "Upcoming") "You have no bookings yet." else "No $tab bookings found.",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Book a court or join an open play session to get started on your athletic journey.",
            fontSize = 14.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 48.dp)
        )
    }
}
