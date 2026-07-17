package com.example.pickleball

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun LandingPage(onSignInClick: () -> Unit, onSignUpClick: () -> Unit) {
    val img1 = "https://images.unsplash.com/photo-1626224583764-f87db24ac4ea?w=800"
    val img2 = "https://images.unsplash.com/photo-1599411982010-023a9687e38c?w=800"

    val facilities = remember {
        listOf(
            Facility(id = 1, name = "Baseline Pickle Hub Davao", address = "Davao City", availability = "Pickleball", imageUrl = img1),
            Facility(id = 2, name = "Burn Room Pickleball Indoor", address = "Dumaguete City", availability = "Pickleball", imageUrl = img2),
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Color.White)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                LogoText(fontSize = 18.sp)

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Sign In", fontSize = 12.sp, modifier = Modifier.clickable { onSignInClick() })
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(
                        onClick = onSignUpClick,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                        shape = RoundedCornerShape(4.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp),
                        modifier = Modifier.height(32.dp)
                    ) {
                        Text("Sign Up", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
        item {
            Column(
                modifier = Modifier.fillMaxWidth().padding(top = 40.dp, bottom = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Book Your Game Now!",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Browse facilities, check availability, and book your next game",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(40.dp))

                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    modifier = Modifier.fillMaxWidth(0.9f).height(50.dp),
                    placeholder = { Text("Search by name, location, or description...", fontSize = 14.sp, color = Color.LightGray) },
                    leadingIcon = { Icon(Icons.Default.Search, null, tint = Color.LightGray, modifier = Modifier.size(20.dp)) },
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Color(0xFFE9ECEF),
                        focusedBorderColor = Color(0xFFE9ECEF)
                    )
                )
            }
        }

        item {
            Column(modifier = Modifier.padding(horizontal = 24.dp, vertical = 24.dp)) {
                Text("18 facilities found", fontSize = 12.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(16.dp))

                Row(modifier = Modifier.fillMaxWidth().height(160.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    facilities.forEach { facility ->
                        LandingFacilityItem(facility)
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(48.dp))
            HorizontalDivider(modifier = Modifier.padding(horizontal = 24.dp), color = Color(0xFFF1F3F4))
            Spacer(modifier = Modifier.height(48.dp))

            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(40.dp)
            ) {
                FeatureRow("\u2611", "No Double Bookings", "Real-time booking system ensures your reservation is secure and conflict-free")
                FeatureRow("\u23F1", "Real-time Availability", "See live court availability and book instantly without waiting for confirmation")
            }
            Spacer(modifier = Modifier.height(60.dp))
        }
    }
}

@Composable
fun LandingFacilityItem(facility: Facility) {
    Box(
        modifier = Modifier
            .width(200.dp)
            .fillMaxHeight()
            .clip(RoundedCornerShape(8.dp))
    ) {
        AsyncImage(
            model = facility.imageUrl.toIntOrNull() ?: facility.imageUrl,
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.4f)))

        Column(
            modifier = Modifier.align(Alignment.BottomStart).padding(12.dp)
        ) {
            Text(facility.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(facility.address, color = Color.White.copy(alpha = 0.8f), fontSize = 9.sp)
            Text(facility.availability, color = Color.White.copy(alpha = 0.8f), fontSize = 9.sp)
        }
    }
}

@Composable
fun FeatureRow(icon: String, title: String, description: String) {
    Column(horizontalAlignment = Alignment.Start) {
        Surface(
            modifier = Modifier.size(36.dp),
            shape = RoundedCornerShape(8.dp),
            color = Color(0xFFF1F3F4)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(icon, fontSize = 16.sp)
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text(description, fontSize = 12.sp, color = Color.Gray, lineHeight = 18.sp)
    }
}
