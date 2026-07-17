package com.example.pickleball

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun FacilitiesPage(onFacilityClick: (Facility) -> Unit) {
    var searchQuery by remember { mutableStateOf("") }
    var showOnlySpecialOffers by remember { mutableStateOf(value = false) }

    val allFacilities = remember {
        listOf(
            Facility(1, "Burn Room Pickleball Indoor", "17th-f 712, Avida Tower Dumaguete, Negros Or...", "Dumaguete City", "07:00:00 - 22:00:00", R.drawable.img.toString(), description = "Burn Room Pickleball Indoor is Dumaguete's most awaited premier court complex.", courts = listOf("Pickleball Court 1"), hasSpecialOffer = true, discount = "20% OFF"),
            Facility(2, "Burn Room Pickleball Club", "201 Valencia-M-Rd, Metro Daguete, Negros Or...", "Dumaguete City", "07:00:00 - 22:00:00", R.drawable.burn_room.toString(), courts = listOf("Court A")),
            Facility(3, "Baseline Pickle Hub Duva", "Barangay Matatag, Davao City", "Davao City", "07:00:00 - 22:00:00", R.drawable.baseline_hub.toString(), hasSpecialOffer = true, discount = "15% OFF"),
            Facility(4, "Casa Lucia Pamplona", "Barangay Matatag, Pamplona, Negros Or...", "Pamplona City", "06:00:00 - 21:00:00", R.drawable.casa_lucia.toString()),
            Facility(5, "Dad's Pickleball Club", "Inauguration City, Siquijor Province...", "Siquijor", "08:00:00 - 20:00:00", R.drawable.dads_club.toString()),
            Facility(6, "Binkery Sibulan", "451 S-Rd Highway, Sibulan, Negros Or...", "Sibulan", "09:00:00 - 22:00:00", R.drawable.binkery_sibulan.toString()),
        )
    }

    val filteredFacilities = allFacilities.filter { facility ->
        val matchesSearch = searchQuery.isEmpty() || 
            facility.name.contains(searchQuery, ignoreCase = true) || 
            facility.address.contains(searchQuery, ignoreCase = true)
        val matchesSpecial = !showOnlySpecialOffers || facility.hasSpecialOffer
        matchesSearch && matchesSpecial
    }

    LazyVerticalGrid(
        columns = GridCells.Adaptive(180.dp),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column(modifier = Modifier.padding(bottom = 16.dp), horizontalAlignment = Alignment.Start) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = if (showOnlySpecialOffers) "Special Offers!" else "Pick 'n Play",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        Text(
                            text = if (showOnlySpecialOffers) "Exclusive discounts for you" else "Find and book your favorite court venue",
                            fontSize = 13.sp,
                            color = Color.Gray
                        )
                    }
                    if (showOnlySpecialOffers || searchQuery.isNotEmpty()) {
                        TextButton(
                            onClick = {
                                showOnlySpecialOffers = false
                                searchQuery = ""
                            }
                        ) {
                            Text("Show All", color = Color.Gray)
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(20.dp))
                SearchFilters(query = searchQuery, onSearchQueryChange = { searchQuery = it })
                
                Spacer(modifier = Modifier.height(20.dp))
                PromoBanner(
                    isSelected = showOnlySpecialOffers,
                    onClick = { showOnlySpecialOffers = !showOnlySpecialOffers }
                )
                
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
        items(filteredFacilities) { facility ->
            FacilityItem(facility, onClick = { onFacilityClick(facility) })
        }
    }
}

@Composable
fun FacilityItem(facility: Facility, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { if (!facility.isComingSoon) onClick() },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFF1F3F4))
    ) {
        Column {
            Box(modifier = Modifier.height(110.dp).fillMaxWidth()) {
                AsyncImage(
                    model = facility.imageUrl.toIntOrNull() ?: facility.imageUrl,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                if (facility.isComingSoon) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.6f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "COMING SOON",
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            if (!facility.isComingSoon) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(text = facility.name, fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = facility.address, fontSize = 11.sp, color = Color.Gray, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Schedule, contentDescription = null, modifier = Modifier.size(12.dp), tint = Color.Gray)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = facility.availability.take(15) + "...", fontSize = 10.sp, color = Color.Gray)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = onClick,
                        modifier = Modifier.fillMaxWidth().height(32.dp),
                        shape = RoundedCornerShape(6.dp),
                        contentPadding = PaddingValues(0.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                    ) {
                        Text("View Details", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
