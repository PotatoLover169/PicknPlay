package com.example.pickleball


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage


@Composable
fun OpenPlayPage(sessions: List<Session>, onBookingConfirmed: (Booking) -> Unit) {
    var selectedWeek by remember { mutableStateOf("This Week") }
    var showWeekOptions by remember { mutableStateOf(value = false) }
    var selectedSessionForPayment by remember { mutableStateOf<Session?>(null) }
    var showPaymentSuccess by remember { mutableStateOf(value = false) }


    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(Color.White),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            item {
                Column {
                    Text("Open Play Sessions", fontSize = 25.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(10.dp))


                    Surface(
                        color = Color(0xFFF1F3F4),
                        shape = CircleShape,
                        modifier = Modifier.fillMaxWidth().height(52.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 16.dp)
                        ) {
                            Icon(Icons.Default.Search, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(12.dp))
                            Text("Search facility or session name...", color = Color.Gray, fontSize = 14.sp)
                        }
                    }


                    Spacer(modifier = Modifier.height(20.dp))


                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        HeaderFilterBadge(label = "All Sports", hasArrow = true)
                        HeaderFilterBadge(label = "April 2024", hasArrow = true)


                        Box {
                            HeaderFilterBadge(
                                label = selectedWeek,
                                hasArrow = true,
                                isSelected = true,
                                onClick = { showWeekOptions = true }
                            )


                            DropdownMenu(
                                expanded = showWeekOptions,
                                onDismissRequest = { showWeekOptions = false },
                                modifier = Modifier.background(Color.White)
                            ) {
                                DropdownMenuItem(
                                    text = { Text("This Week", fontSize = 14.sp) },
                                    onClick = {
                                        selectedWeek = "This Week"
                                        showWeekOptions = false
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text("Next Week", fontSize = 14.sp) },
                                    onClick = {
                                        selectedWeek = "Next Week"
                                        showWeekOptions = false
                                    }
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }


            items(sessions) { session ->
                SessionRow(session, onApply = { selectedSessionForPayment = it })
            }
        }


        if (selectedSessionForPayment != null) {
            PaymentMethodDialog(
                courtName = "Open Play - ${selectedSessionForPayment!!.court}",
                facilityName = selectedSessionForPayment!!.facilityName,
                imageUrl = selectedSessionForPayment!!.imageUrl,
                onDismiss = { selectedSessionForPayment = null },
                onBookingConfirmed = { booking ->
                    onBookingConfirmed(booking)
                    selectedSessionForPayment = null
                    showPaymentSuccess = true
                }
            )
        }


        if (showPaymentSuccess) {
            AlertDialog(
                onDismissRequest = { showPaymentSuccess = false },
                confirmButton = {
                    TextButton(onClick = { showPaymentSuccess = false }) {
                        Text("OK")
                    }
                },
                title = { Text("Success") },
                text = { Text("You have successfully applied for the open play session!") }
            )
        }
    }
}


@Composable
fun SessionRow(session: Session, onApply: (Session) -> Unit) {
    val isAvailable = session.status == "Available"


    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column(
            modifier = Modifier.width(60.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(session.day, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
            Text(session.date, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = Color.Black)
            Text(session.month, fontSize = 11.sp, color = Color.Gray)
            Text(session.year, fontSize = 11.sp, color = Color.Gray)
        }
        Card(
            modifier = Modifier.weight(1f),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, Color(0xFFF1F3F4))
        ) {
            Box(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.Top) {
                    AsyncImage(
                        model = session.imageUrl.toIntOrNull() ?: session.imageUrl,
                        contentDescription = null,
                        modifier = Modifier.size(80.dp).clip(RoundedCornerShape(12.dp)),
                        contentScale = ContentScale.Crop
                    )


                    Spacer(modifier = Modifier.width(16.dp))


                    Column(modifier = Modifier.weight(1f)) {
                        Text("Open Play Session", fontSize = 11.sp, color = Color.Gray)
                        Text(session.facilityName, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                        Text(session.address, fontSize = 13.sp, color = Color.Gray, maxLines = 1, overflow = TextOverflow.Ellipsis)


                        Spacer(modifier = Modifier.height(8.dp))


                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Schedule, contentDescription = null, modifier = Modifier.size(14.dp), tint = Color.Gray)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(session.time, fontSize = 12.sp, color = Color.Gray)
                        }
                    }
                }




                Column(
                    modifier = Modifier.align(Alignment.TopEnd),
                    horizontalAlignment = Alignment.End
                ) {
                    Surface(
                        color = if (isAvailable) Color(0xFFE8F5E9) else Color(0xFFF1F3F4),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = session.status,
                            fontSize = 11.sp,
                            color = if (isAvailable) Color(0xFF2E7D32) else Color.Gray,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                            fontWeight = FontWeight.Bold
                        )
                    }


                    Spacer(modifier = Modifier.height(16.dp))


                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Group, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.Gray)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(session.slots, fontSize = 12.sp, color = Color.Gray)
                    }


                    if (isAvailable) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = { onApply(session) },
                            modifier = Modifier.height(32.dp),
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                        ) {
                            Text("Apply Now", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}


