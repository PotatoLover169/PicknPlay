package com.example.pickleball

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import kotlinx.coroutines.delay
import java.util.*

@Composable
fun PaddleIcon(modifier: Modifier = Modifier, tint: Color = Color.Black) {
    Icon(
        painter = painterResource(id = android.R.drawable.ic_menu_myplaces), 
        contentDescription = "Pickleball Paddle",
        modifier = modifier,
        tint = tint,
    )
}

@Composable
fun LogoText(modifier: Modifier = Modifier, fontSize: androidx.compose.ui.unit.TextUnit = 16.sp) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = modifier) {
        PaddleIcon(modifier = Modifier.size((fontSize.value * 1.2).dp), tint = Color(0xFF98FB00))
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = buildAnnotatedString {
                withStyle(style = SpanStyle(color = Color.Black, fontWeight = FontWeight.Black)) {
                    append("PICK ")
                }
                withStyle(style = SpanStyle(color = Color(0xFF98FB00), fontWeight = FontWeight.Black)) {
                    append("'N")
                }
                withStyle(style = SpanStyle(color = Color.Black, fontWeight = FontWeight.Black)) {
                    append(" PLAY")
                }
            },
            fontSize = fontSize
        )
    }
}

@Composable
fun Header(currentPage: Page, onPageSelected: (Page) -> Unit, onSignOut: () -> Unit, isAdmin: Boolean = false) {
    var showMenu by remember { mutableStateOf(value = false) }

    Surface(
        color = Color.White,
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 2.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(modifier = Modifier.width(2.dp))

            LogoText(
                fontSize = 12.sp,
                modifier = Modifier.clickable { 
                    if (isAdmin) onPageSelected(Page.Admin) else onPageSelected(Page.Facilities) 
                },
            )

            Spacer(modifier = Modifier.width(1.dp))

            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(0.dp, Alignment.End),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (isAdmin) {
                    HeaderItem(
                        "Admin",
                        Icons.Default.AdminPanelSettings,
                        currentPage == Page.Admin
                    ) { onPageSelected(Page.Admin) }
                } else {
                    HeaderItem(
                        "Shop",
                        Icons.Default.ShoppingCart,
                        currentPage == Page.Shop
                    ) { onPageSelected(Page.Shop) }

                    HeaderItem(
                        "Open Play",
                        Icons.Default.EmojiEvents,
                        currentPage == Page.OpenPlay
                    ) { onPageSelected(Page.OpenPlay) }

                    HeaderItem(
                        "Facilities",
                        Icons.Outlined.LocationOn,
                        (currentPage == Page.Facilities) || (currentPage == Page.FacilityDetail),
                    ) { onPageSelected(Page.Facilities) }

                    HeaderItem(
                        "My Bookings",
                        Icons.Default.CalendarToday,
                        currentPage == Page.MyBookings
                    ) { onPageSelected(Page.MyBookings) }

                    HeaderItem(
                        "Messages",
                        Icons.Default.ChatBubble,
                        currentPage == Page.Messages
                    ) { onPageSelected(Page.Messages) }
                }
            }

            Box {
                IconButton(onClick = { showMenu = true }, modifier = Modifier.size(32.dp)) {
                    Icon(
                        Icons.Default.AccountCircle,
                        contentDescription = "Profile",
                        modifier = Modifier.size(22.dp),
                        tint = Color.Gray
                    )
                }

                DropdownMenu(
                    expanded = showMenu,
                    onDismissRequest = { showMenu = false },
                    modifier = Modifier.background(Color.White)
                ) {
                    DropdownMenuItem(
                        text = { Text("Sign out", fontSize = 14.sp) },
                        onClick = {
                            showMenu = false
                            onSignOut()
                        },
                        leadingIcon = {
                            Icon(
                                Icons.AutoMirrored.Filled.Logout,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun HeaderItem(label: String, icon: ImageVector, isSelected: Boolean, onClick: () -> Unit) {
    Surface(
        shape = CircleShape,
        color = if (isSelected) Color(0xFFE8F0FE) else Color.Transparent,
        modifier = Modifier.clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 3.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(13.dp),
                tint = if (isSelected) Color(0xFF1A73E8) else Color(0xFF5F6368)
            )
            Spacer(modifier = Modifier.width(2.dp))
            Text(
                text = label,
                fontSize = 9.sp,
                color = if (isSelected) Color(0xFF1A73E8) else Color(0xFF5F6368),
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                maxLines = 1, softWrap = false
            )
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 12.dp)
    )
}

@Composable
fun InfoSidebarCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Surface(
        color = Color.White,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Color(0xFFE8EAED))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
fun DetailTab(label: String, isSelected: Boolean, onSelect: (String) -> Unit) {
    Column(modifier = Modifier.clickable { onSelect(label) }.width(IntrinsicSize.Max)) {
        Text(
            text = label,
            fontSize = 15.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) Color(0xFF1A73E8) else Color(0xFF5F6368),
            modifier = Modifier.padding(bottom = 6.dp)
        )
        if (isSelected) {
            Box(modifier = Modifier.fillMaxWidth().height(3.dp).background(Color(0xFF1A73E8), RoundedCornerShape(topStart = 3.dp, topEnd = 3.dp)))
        } else {
            Box(modifier = Modifier.fillMaxWidth().height(3.dp).background(Color.Transparent))
        }
    }
}

@Composable
fun CourtItem(name: String, imageUrl: String, facilityName: String, onBookingConfirmed: (Booking) -> Unit) {
    var showPaymentDialog by remember { mutableStateOf(value = false) }

    if (showPaymentDialog) {
        PaymentMethodDialog(
            courtName = name,
            facilityName = facilityName,
            imageUrl = imageUrl,
            onDismiss = { showPaymentDialog = false },
            onBookingConfirmed = {
                onBookingConfirmed(it)
                showPaymentDialog = false
            }
        )
    }

    Surface(
        color = Color.White,
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(1.dp, Color(0xFFF1F3F4))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = imageUrl.toIntOrNull() ?: imageUrl,
                contentDescription = null,
                modifier = Modifier.size(54.dp).clip(RoundedCornerShape(6.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(text = "Pickleball • Indoor", fontSize = 12.sp, color = Color.Gray)
            }
            Button(
                onClick = { showPaymentDialog = true },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier.height(34.dp),
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                Text("Book Now", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun PaymentMethodDialog(
    courtName: String,
    facilityName: String,
    imageUrl: String,
    fixedDate: String? = null,
    fixedTime: String? = null,
    fixedTimes: List<String>? = null,
    onDismiss: () -> Unit,
    onBookingConfirmed: (Booking) -> Unit
) {
    var step by remember { mutableIntStateOf(if (fixedDate != null && (fixedTime != null || fixedTimes != null)) 2 else 1) } 
    var selectedDate by remember { mutableStateOf("") }
    val selectedTimes = remember { 
        val list = mutableStateListOf<String>()
        if (fixedTimes != null) {
            list.addAll(fixedTimes)
        } else if (fixedTime != null) {
            list.add(fixedTime)
        }
        list
    }
    var phoneNumber by remember { mutableStateOf("") }
    var isSimulatingExternalPayment by remember { mutableStateOf(false) }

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
            selectedDate = fixedDate ?: dates.first()
        }
    }

    val totalPrice = selectedTimes.size * 300
    val formattedPrice = "₱$totalPrice.00"

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = Color.White,
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .padding(vertical = 24.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                when (step) {
                    1 -> {
                        Text("Select Booking Schedule", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                        Text("Pick your preferred date and time slots", fontSize = 13.sp, color = Color.Gray)
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        Text("1. Choose Date", fontSize = 15.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(12.dp))
                        DateSelector(selectedDate) { selectedDate = it }
                        
                        Spacer(modifier = Modifier.height(32.dp))
                        
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("2. Select Time Slots", fontSize = 15.sp, fontWeight = FontWeight.Bold)
                            if (selectedTimes.isNotEmpty()) {
                                Surface(color = Color(0xFFE8F0FE), shape = RoundedCornerShape(4.dp)) {
                                    Text("${selectedTimes.size} selected", modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp), fontSize = 11.sp, color = Color(0xFF1A73E8), fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                        Text("You can select multiple consecutive hours", fontSize = 12.sp, color = Color.Gray)
                        Spacer(modifier = Modifier.height(16.dp))
                        TimeSelector(selectedTimes)
                        
                        Spacer(modifier = Modifier.height(40.dp))
                        
                        Button(
                            onClick = { step = 2 },
                            modifier = Modifier.fillMaxWidth().height(54.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                            enabled = selectedTimes.isNotEmpty()
                        ) {
                            Text("PROCEED TO PAYMENT ($formattedPrice)", fontWeight = FontWeight.Bold)
                        }
                    }
                    2 -> {
                        Text("Select Payment Method", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text("Total Amount: $formattedPrice", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1A73E8))
                        Spacer(modifier = Modifier.height(24.dp))

                        PaymentOption("GCash", "Real-time automated payment", Icons.Default.Smartphone) { 
                            step = 3 
                        }
                    }
                    3 -> {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                            CircularProgressIndicator(color = Color(0xFF1A73E8))
                            Spacer(modifier = Modifier.height(16.dp))
                            Text("Connecting to GCash...", fontWeight = FontWeight.Bold)
                            Text("Please do not close the app", fontSize = 12.sp, color = Color.Gray)
                        }
                        
                        LaunchedEffect(Unit) {
                            delay(2000)
                            step = 4 
                        }
                    }
                    4 -> {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(modifier = Modifier.size(40.dp).background(Color(0xFF0056D3), RoundedCornerShape(8.dp)), contentAlignment = Alignment.Center) {
                                    Text("G", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 24.sp)
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Text("GCash Checkout", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            }
                            
                            Spacer(modifier = Modifier.height(24.dp))
                            Text("Total Amount: $formattedPrice", fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Items: ${selectedTimes.size} court slot(s)", fontSize = 12.sp, color = Color.Gray)
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            OutlinedTextField(
                                value = phoneNumber,
                                onValueChange = { if (it.length <= 11) phoneNumber = it },
                                label = { Text("Mobile Number") },
                                modifier = Modifier.fillMaxWidth(),
                                placeholder = { Text("09XXXXXXXXX") }
                            )
                            
                            Spacer(modifier = Modifier.height(24.dp))
                            
                            Button(
                                onClick = { 
                                    isSimulatingExternalPayment = true
                                },
                                modifier = Modifier.fillMaxWidth().height(48.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0056D3)),
                                enabled = phoneNumber.length == 11
                            ) {
                                if (isSimulatingExternalPayment) {
                                    CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                                } else {
                                    Text("PAY $formattedPrice", fontWeight = FontWeight.Bold)
                                }
                            }
                            
                            if (isSimulatingExternalPayment) {
                                LaunchedEffect(Unit) {
                                    delay(2500) 
                                    val newBooking = Booking(
                                        id = UUID.randomUUID().toString(),
                                        courtName = courtName,
                                        facilityName = facilityName,
                                        date = fixedDate ?: "$selectedDate, 2024",
                                        time = selectedTimes.joinToString(", "),
                                        status = "Pending", 
                                        imageUrl = imageUrl,
                                        price = formattedPrice
                                    )
                                    onBookingConfirmed(newBooking)
                                    step = 5
                                }
                            }
                        }
                    }
                    5 -> {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF1E8E3E), modifier = Modifier.size(64.dp))
                            Spacer(modifier = Modifier.height(16.dp))
                            Text("Payment Successful!", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Your payment of $formattedPrice via GCash has been received. ${selectedTimes.size} slot(s) submitted for final approval.", fontSize = 14.sp, color = Color.Gray, textAlign = TextAlign.Center)
                            Spacer(modifier = Modifier.height(32.dp))
                            Button(
                                onClick = onDismiss,
                                modifier = Modifier.fillMaxWidth().height(48.dp),
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                            ) {
                                Text("DONE", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                if ((step < 5) && !isSimulatingExternalPayment) {
                    Spacer(modifier = Modifier.height(16.dp))
                    TextButton(onClick = onDismiss, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                        Text("CANCEL", color = Color.Gray)
                    }
                }
            }
        }
    }
}

@Composable
fun DateSelector(selectedDate: String, onDateSelected: (String) -> Unit) {
    val dateItems = remember {
        val list = mutableListOf<Triple<String, String, String>>() 
        val calendar = Calendar.getInstance()
        val dayNameFormat = java.text.SimpleDateFormat("EEE", Locale.getDefault())
        val monthFormat = java.text.SimpleDateFormat("MMM", Locale.getDefault())
        repeat(30) {
            val dayName = dayNameFormat.format(calendar.time).uppercase()
            val dayNum = calendar[Calendar.DAY_OF_MONTH].toString()
            val full = "${monthFormat.format(calendar.time)} $dayNum"
            list.add(Triple(dayName, dayNum, full))
            calendar.add(Calendar.DAY_OF_MONTH, 1)
        }
        list
    }

    Row(
        modifier = Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        dateItems.forEach { (dayName, dayNum, full) ->
            val isSelected = selectedDate == full
            Surface(
                onClick = { onDateSelected(full) },
                shape = RoundedCornerShape(12.dp),
                color = if (isSelected) Color.Black else Color.White,
                border = if (isSelected) null else BorderStroke(1.dp, Color(0xFFDADCE0)),
                modifier = Modifier.width(65.dp)
            ) {
                Column(
                    modifier = Modifier.padding(vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = dayName,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected) Color.LightGray else Color.Gray
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = dayNum,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isSelected) Color.White else Color.Black
                    )
                }
            }
        }
    }
}

@Composable
fun TimeSelector(selectedTimes: MutableList<String>) {
    val times = listOf(
        "08:00 AM - 09:00 AM", "09:00 AM - 10:00 AM",
        "10:00 AM - 11:00 AM", "11:00 AM - 12:00 PM",
        "01:00 PM - 02:00 PM", "02:00 PM - 03:00 PM",
        "03:00 PM - 04:00 PM", "04:00 PM - 05:00 PM",
        "05:00 PM - 06:00 PM", "06:00 PM - 07:00 PM"
    )

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        times.chunked(2).forEach { rowTimes ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                rowTimes.forEach { time ->
                    val isSelected = selectedTimes.contains(time)
                    Surface(
                        onClick = { 
                            if (isSelected) selectedTimes.remove(time) else selectedTimes.add(time)
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(8.dp),
                        color = if (isSelected) Color(0xFFE8F0FE) else Color.White,
                        border = BorderStroke(1.dp, if (isSelected) Color(0xFF1A73E8) else Color(0xFFDADCE0))
                    ) {
                        Text(
                            text = time,
                            modifier = Modifier.padding(vertical = 12.dp),
                            textAlign = TextAlign.Center,
                            color = if (isSelected) Color(0xFF1A73E8) else Color.Black,
                            fontSize = 11.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PaymentOption(name: String, details: String, icon: ImageVector, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Color(0xFFE9ECEF)),
        color = Color(0xFFF8F9FA)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = Color.Black, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(details, fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun AmenityItem(label: String, icon: ImageVector, modifier: Modifier = Modifier) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = modifier) {
        Surface(modifier = Modifier.size(32.dp), shape = CircleShape, color = Color(0xFFF1F3F4)) {
            Box(contentAlignment = Alignment.Center) {
                Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color(0xFF5F6368))
            }
        }
        Spacer(modifier = Modifier.width(12.dp))
        Text(text = label, fontSize = 13.sp, color = Color(0xFF3C4043))
    }
}

@Composable
fun ContactItem(icon: ImageVector, text: String) {
    Row(modifier = Modifier.padding(vertical = 6.dp), verticalAlignment = Alignment.Top) {
        Icon(imageVector = icon, contentDescription = null, modifier = Modifier.size(18.dp), tint = Color(0xFF5F6368))
        Spacer(modifier = Modifier.width(12.dp))
        Text(text = text, fontSize = 13.sp, color = Color(0xFF3C4043), maxLines = 2, overflow = TextOverflow.Ellipsis)
    }
}

@Composable
fun HeaderFilterBadge(label: String, hasArrow: Boolean = false, isSelected: Boolean = false, onClick: () -> Unit = {}) {
    Surface(
        border = BorderStroke(1.dp, if (isSelected) Color(0xFF1A73E8) else Color(0xFFDADCE0)),
        shape = RoundedCornerShape(8.dp),
        color = if (isSelected) Color(0xFFE8F0FE) else Color.White,
        modifier = Modifier.clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(label, fontSize = 13.sp, color = if (isSelected) Color(0xFF1A73E8) else Color(0xFF3C4043), fontWeight = FontWeight.Bold)
            if (hasArrow) {
                Spacer(modifier = Modifier.width(6.dp))
                Icon(Icons.Default.ArrowDropDown, contentDescription = null, modifier = Modifier.size(18.dp), tint = if (isSelected) Color(0xFF1A73E8) else Color(0xFF5F6368))
            }
        }
    }
}

@Composable
fun SearchFilters(
    query: String,
    onSearchQueryChange: (String) -> Unit
) {
    OutlinedTextField(
        value = query,
        onValueChange = onSearchQueryChange,
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(12.dp)),
        placeholder = { Text("Search by name, location, or venue...", fontSize = 14.sp, color = Color.LightGray) },
        leadingIcon = { Icon(Icons.Default.Search, null, tint = Color.LightGray, modifier = Modifier.size(20.dp)) },
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedBorderColor = Color(0xFFE8EAED),
            focusedBorderColor = Color(0xFFE8EAED)
        ),
        singleLine = true
    )
}

@Composable
fun PromoBanner(isSelected: Boolean = false, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(90.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF8B0000))
            .border(
                width = if (isSelected) 3.dp else 0.dp,
                color = if (isSelected) Color(0xFFFFD700) else Color.Transparent,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = "Pick 'n Play", color = Color.White, fontWeight = FontWeight.Black, fontSize = 18.sp, letterSpacing = 0.5.sp)
                Text("SPECIAL OFFER • 20% OFF", color = Color(0xFFFFD700), fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
            Icon(Icons.Default.Stars, contentDescription = null, tint = Color(0xFFFFD700), modifier = Modifier.size(40.dp))
        }
    }
}
