package com.example.pickleball

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.platform.LocalContext
import java.util.Calendar
import java.util.Locale

@Composable
fun FacilityDetailPage(facility: Facility, onBack: () -> Unit, onBookingConfirmed: (Booking) -> Unit) {
    val scrollState = rememberScrollState()
    val context = LocalContext.current
    
    var selectedDate by remember { mutableStateOf("") }
    val selectedTimes = remember { mutableStateListOf<String>() }
    var showPaymentDialog by remember { mutableStateOf(false) }
    var selectedCourtForPayment by remember { mutableStateOf("") }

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

    LaunchedEffect(Unit) {
        if (selectedDate.isEmpty()) {
            selectedDate = dates.first()
        }
    }

    if (showPaymentDialog) {
        PaymentMethodDialog(
            courtName = selectedCourtForPayment,
            facilityName = facility.name,
            imageUrl = facility.imageUrl,
            fixedDate = "$selectedDate, 2024",
            fixedTimes = selectedTimes.toList(),
            onDismiss = { showPaymentDialog = false },
            onBookingConfirmed = { booking ->
                onBookingConfirmed(booking)
                showPaymentDialog = false
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            Text(
                text = facility.name,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f),
                maxLines = 1
            )
            IconButton(onClick = {}) {
                Icon(Icons.Outlined.Share, contentDescription = "Share", tint = Color.Gray)
            }
            IconButton(onClick = {}) {
                Icon(Icons.Outlined.FavoriteBorder, contentDescription = "Save", tint = Color.Gray)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {

            Text(
                text = facility.address,
                fontSize = 13.sp,
                color = Color.Gray,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .padding(horizontal = 16.dp)
            ) {
                AsyncImage(
                    model = facility.imageUrl.toIntOrNull() ?: facility.imageUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFFF1F3F4), RoundedCornerShape(12.dp))
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                DetailTab("Hourly Booking", true) { }
            }
            HorizontalDivider(color = Color(0xFFF1F3F4), thickness = 1.dp, modifier = Modifier.padding(horizontal = 24.dp))

            Spacer(modifier = Modifier.height(24.dp))

            Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Operating Hours", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(color = Color(0xFFFCE8E6), shape = RoundedCornerShape(4.dp)) {
                        Text("Open Now", color = Color(0xFFD93025), fontSize = 10.sp, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp), fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text("Today: ${facility.availability}", fontSize = 14.sp, color = Color.Black, fontWeight = FontWeight.Bold)
                Text("See Full Schedule", fontSize = 12.sp, color = Color(0xFF1A73E8), modifier = Modifier.clickable { })
            }

            Spacer(modifier = Modifier.height(32.dp))

            Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                SectionTitle("1. Select Date")
                DateSelector(selectedDate) { selectedDate = it }
                
                Spacer(modifier = Modifier.height(32.dp))
                
                SectionTitle("2. Select Time Slots")
                Text("Select multiple hours to play longer", fontSize = 12.sp, color = Color.Gray, modifier = Modifier.padding(bottom = 12.dp))
                TimeSelector(selectedTimes)

                Spacer(modifier = Modifier.height(32.dp))

                SectionTitle("3. Choose a Court")
                val courts = facility.courts.ifEmpty { listOf("Pickleball Court 1", "Pickleball Court 2", "Pickleball Court 3", "Pickleball Court 4") }

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    courts.forEach { court ->
                        val isEnabled = selectedTimes.isNotEmpty()
                        Surface(
                            color = if (isEnabled) Color.White else Color(0xFFF8F9FA),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, if (isEnabled) Color(0xFFE8EAED) else Color(0xFFF1F3F4))
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                AsyncImage(
                                    model = court.toIntOrNull() ?: facility.imageUrl.toIntOrNull() ?: facility.imageUrl,
                                    contentDescription = null,
                                    modifier = Modifier.size(54.dp).clip(RoundedCornerShape(6.dp)),
                                    contentScale = ContentScale.Crop
                                )
                                Spacer(modifier = Modifier.width(16.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = court, 
                                        fontWeight = FontWeight.Bold, 
                                        fontSize = 14.sp,
                                        color = if (isEnabled) Color.Black else Color.Gray
                                    )
                                    Text(text = "Pickleball • Indoor", fontSize = 12.sp, color = Color.Gray)
                                }
                                
                                Button(
                                    onClick = { 
                                        selectedCourtForPayment = court
                                        showPaymentDialog = true
                                    },
                                    enabled = isEnabled,
                                    shape = RoundedCornerShape(8.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color.Black,
                                        disabledContainerColor = Color(0xFFF1F3F4)
                                    ),
                                    contentPadding = PaddingValues(horizontal = 16.dp),
                                    modifier = Modifier.height(36.dp)
                                ) {
                                    Text(
                                        text = if (isEnabled) "Book Now" else "Select Time", 
                                        fontSize = 11.sp, 
                                        fontWeight = FontWeight.Bold,
                                        color = if (isEnabled) Color.White else Color.Gray
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                Text(
                    text = facility.description.ifEmpty { "Burn Room Pickleball Indoor is Dumaguete City's most revered pickleball court complex — engineered for premium experience and high-performance play." },
                    fontSize = 14.sp,
                    color = Color.DarkGray,
                    lineHeight = 22.sp
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                SectionTitle("What this place offers")
                val amenities = listOf(
                    "Toilet" to Icons.Default.Wc,
                    "Lockers" to Icons.Default.Lock,
                    "Coffee Shop" to Icons.Default.Coffee,
                    "Fitness Center" to Icons.Default.FitnessCenter,
                    "Equipment Rental" to Icons.Default.SportsTennis,
                    "Parking" to Icons.Default.LocalParking,
                    "Restaurant" to Icons.Default.Restaurant,
                    "Free Wi-Fi" to Icons.Default.Wifi,
                    "Lounge Area" to Icons.Default.Chair,
                    "Free Water" to Icons.Default.WaterDrop
                )

                amenities.forEach { (name, icon) ->
                    AmenityItem(name, icon, Modifier.padding(vertical = 8.dp))
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                SectionTitle("Facility Rules")
                val rules = listOf(
                    "Arrive 15 minutes before your booking time",
                    "Proper sports attire and non-marking shoes required",
                    "No food or drinks allowed on the court",
                    "Clean up after use and return equipment to designated areas",
                    "Follow all safety guidelines and facility staff instructions"
                )

                rules.forEach { rule ->
                    Row(modifier = Modifier.padding(vertical = 6.dp), verticalAlignment = Alignment.Top) {
                        Text("•", modifier = Modifier.width(20.dp), color = Color(0xFF1A73E8), fontWeight = FontWeight.Bold)
                        Text(text = rule, fontSize = 14.sp, color = Color.DarkGray)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                OutlinedButton(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, Color(0xFFDADCE0))
                ) {
                    Text("See Facility Rules", color = Color.Black)
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                SectionTitle("Contact Information")
                ContactItem(Icons.Default.Email, "burnroompickleball@gmail.com")
                ContactItem(Icons.Default.LocationOn, facility.address)
                Text("View on maps", fontSize = 12.sp, color = Color(0xFF1A73E8), modifier = Modifier.padding(start = 30.dp).clickable { })
            }

            Spacer(modifier = Modifier.height(40.dp))

            Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                SectionTitle("Where you'll be playing")
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clickable {
                            val gmmIntentUri = Uri.parse("geo:0,0?q=${Uri.encode(facility.address)}")
                            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
                            mapIntent.setPackage("com.google.android.apps.maps")
                            context.startActivity(mapIntent)
                        },
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFF1F3F4),
                    border = BorderStroke(1.dp, Color(0xFFDADCE0))
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        AsyncImage(
                            model = "https://images.unsplash.com/photo-1524661135-423995f22d0b?w=800",
                            contentDescription = "Map location",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        Button(
                            onClick = {
                                val gmmIntentUri = Uri.parse("geo:0,0?q=${Uri.encode(facility.address)}")
                                val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
                                context.startActivity(mapIntent)
                            },
                            modifier = Modifier.align(Alignment.TopEnd).padding(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                            elevation = ButtonDefaults.buttonElevation(2.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Icon(Icons.Default.Map, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color(0xFF1A73E8))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("View in Maps", color = Color(0xFF1A73E8), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}
