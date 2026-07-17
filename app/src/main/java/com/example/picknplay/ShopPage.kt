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
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import android.content.Intent
import androidx.core.net.toUri
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.delay
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.CheckCircle

@Composable
fun ShopPage(onNavigateToMessages: (String) -> Unit) {
    val products = remember {
        listOf(
            Product(1, "Selkirk Boomstick Paddle", "Paddles", "₱ 16, 000.00", R.drawable.selkirk_paddle.toString(), 4.8f, 124),
            Product(2, "Coliseo Pickleball Balls", "Balls", "₱ 300.00", R.drawable.coliseo_balls.toString(), 4.8f, 124),
            Product(3, "Pickle ball Paddle Overgrips", "Accessories", "₱ 450.00", R.drawable.over_grip.toString(), 4.9f, 56),
            Product(4, "Pickleball Duffle Bags", "Bags", "₱ 20, 000.00", R.drawable.duffle_bags.toString(), 4.9f, 56),
            Product(5, "Lightweight Court Shoes", "Footwears", "₱ 4, 200.00", "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=800", 4.6f, 78),
            Product(6, "Carbon Fiber Paddle", "Paddles", "₱ 5, 800.00", R.drawable.selkirk_paddle.toString(), 5.0f, 31),
        )
    }

    var selectedCategory by remember { mutableStateOf("All") }
    val categories = listOf("All", "Paddles", "Balls", "Bags", "Footwears")

    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(span = { GridItemSpan(2) }) {
                Column {
                    Text(
                        text = "Pickleball Shop",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Text(
                        text = "Gear up with the best equipment",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    ScrollableTabRow(
                        selectedTabIndex = categories.indexOf(selectedCategory),
                        edgePadding = 0.dp,
                        containerColor = Color.Transparent,
                        contentColor = Color.Black,
                        divider = {},
                        indicator = {}
                    ) {
                        categories.forEach { category ->
                            val isSelected = selectedCategory == category
                            Tab(
                                selected = isSelected,
                                onClick = { selectedCategory = category },
                                modifier = Modifier.padding(bottom = 8.dp)
                            ) {
                                Surface(
                                    color = if (isSelected) Color.Black else Color(0xFFF1F3F4),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 8.dp)
                                ) {
                                    Text(
                                        text = category,
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                                        color = if (isSelected) Color.White else Color.Black,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            val filteredProducts = if (selectedCategory == "All") products else products.filter { it.category == selectedCategory }

            items(filteredProducts) { product ->
                ProductCard(product, onNavigateToMessages)
            }
        }
    }
}

@Composable
fun ProductCard(product: Product, onNavigateToMessages: (String) -> Unit) {
    var showMessageDialog by remember { mutableStateOf(value = false) }
    var showPaymentDialog by remember { mutableStateOf(value = false) }

    if (showMessageDialog) {
        MessageOwnerDialog(
            productName = product.name,
            onDismiss = { showMessageDialog = false },
            onSend = { initialMessage ->
                onNavigateToMessages(initialMessage)
                showMessageDialog = false
            }
        )
    }

    if (showPaymentDialog) {
        ShopPaymentDialog(
            product = product,
            onDismiss = { showPaymentDialog = false }
        )
    }

    Card(
        modifier = Modifier.fillMaxWidth().clickable { showPaymentDialog = true },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE0E0E0))
    ) {
        Column {
            Box(modifier = Modifier.height(160.dp).fillMaxWidth()) {
                AsyncImage(
                    model = product.imageUrl.toIntOrNull() ?: product.imageUrl,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = product.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = product.category,
                    fontSize = 11.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Star,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = Color(0xFFFFF176)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${product.rating} (${product.reviewCount})",
                        fontSize = 11.sp,
                        color = Color.Gray
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = product.price,
                        fontWeight = FontWeight.Black,
                        fontSize = 14.sp,
                        color = Color.Black
                    )

                    Surface(
                        modifier = Modifier.size(28.dp).clickable { showPaymentDialog = true },
                        shape = RoundedCornerShape(6.dp),
                        color = Color.Black
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.Default.ShoppingCart,
                                contentDescription = "Add to cart",
                                modifier = Modifier.size(14.dp),
                                tint = Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ShopPaymentDialog(
    product: Product,
    onDismiss: () -> Unit
) {
    var step by remember { mutableIntStateOf(1) } // 1: Select Payment, 2: Processing, 3: External GCash, 4: Success
    var phoneNumber by remember { mutableStateOf("") }
    var isSimulatingExternalPayment by remember { mutableStateOf(false) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = Color.White,
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                when (step) {
                    1 -> {
                        Text("Checkout", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            AsyncImage(
                                model = product.imageUrl.toIntOrNull() ?: product.imageUrl,
                                contentDescription = null,
                                modifier = Modifier.size(60.dp).clip(RoundedCornerShape(8.dp)),
                                contentScale = ContentScale.Crop
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Column {
                                Text(product.name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                Text(product.price, fontWeight = FontWeight.Black, color = Color(0xFF1A73E8))
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        Text("Select Payment Method", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                        Spacer(modifier = Modifier.height(12.dp))

                        PaymentOption("GCash", "Real-time automated payment", Icons.Default.Smartphone) { 
                            step = 2 
                        }
                    }
                    2 -> {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                            CircularProgressIndicator(color = Color(0xFF1A73E8))
                            Spacer(modifier = Modifier.height(16.dp))
                            Text("Connecting to GCash...", fontWeight = FontWeight.Bold)
                            Text("Please do not close the app", fontSize = 12.sp, color = Color.Gray)
                        }
                        
                        LaunchedEffect(Unit) {
                            delay(2000)
                            step = 3
                        }
                    }
                    3 -> {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(modifier = Modifier.size(40.dp).background(Color(0xFF0056D3), RoundedCornerShape(8.dp)), contentAlignment = Alignment.Center) {
                                    Text("G", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 24.sp)
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Text("GCash Checkout", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            }
                            
                            Spacer(modifier = Modifier.height(24.dp))
                            Text("Total Amount: ${product.price}", fontWeight = FontWeight.Bold)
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
                                onClick = { isSimulatingExternalPayment = true },
                                modifier = Modifier.fillMaxWidth().height(48.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0056D3)),
                                enabled = phoneNumber.length == 11
                            ) {
                                if (isSimulatingExternalPayment) {
                                    CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                                } else {
                                    Text("PAY NOW", fontWeight = FontWeight.Bold)
                                }
                            }
                            
                            if (isSimulatingExternalPayment) {
                                LaunchedEffect(Unit) {
                                    delay(2500)
                                    step = 4
                                }
                            }
                        }
                    }
                    4 -> {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF1E8E3E), modifier = Modifier.size(64.dp))
                            Spacer(modifier = Modifier.height(16.dp))
                            Text("Order Placed!", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Your payment for ${product.name} has been processed. We'll notify you when it's ready for pickup/delivery.", fontSize = 14.sp, color = Color.Gray, textAlign = TextAlign.Center)
                            Spacer(modifier = Modifier.height(32.dp))
                            Button(
                                onClick = onDismiss,
                                modifier = Modifier.fillMaxWidth().height(48.dp),
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                            ) {
                                Text("BACK TO SHOP", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                if ((step < 4) && !isSimulatingExternalPayment) {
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
fun MessageOwnerDialog(productName: String, onDismiss: () -> Unit, onSend: (String) -> Unit) {
    val initialMessage = "Hello! I am interested in buying the \"$productName\". Is it still available?"
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = Color.White,
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.AutoMirrored.Filled.Chat, contentDescription = null, tint = Color(0xFF1A73E8))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("Message Owner", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = initialMessage,
                    fontSize = 14.sp,
                    color = Color.DarkGray,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFF1F3F4), RoundedCornerShape(8.dp))
                        .padding(16.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = onDismiss) {
                        Text("CANCEL", color = Color.Gray)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            onSend(initialMessage)
                            onDismiss()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("SEND MESSAGE")
                    }
                }
            }
        }
    }
}

@Composable
fun ActiveChatPage(
    ownerName: String,
    messages: List<ChatMessage>,
    onSendMessage: (String) -> Unit
) {
    var typedText by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFF8F9FA))
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.AccountCircle,
                contentDescription = null,
                tint = Color.Gray,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(ownerName, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text("Online", fontSize = 12.sp, color = Color(0xFF1E8E3E))
            }
        }

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(messages) { message ->
                val alignment = if (message.isFromMe) Alignment.End else Alignment.Start
                val bubbleColor = if (message.isFromMe) Color.Black else Color(0xFFF1F3F4)
                val textColor = if (message.isFromMe) Color.White else Color.Black
                val cornerShape = if (message.isFromMe) {
                    RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 16.dp)
                } else {
                    RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomEnd = 16.dp)
                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = alignment
                ) {
                    Surface(
                        color = bubbleColor,
                        shape = cornerShape,
                        shadowElevation = 1.dp
                    ) {
                        Text(
                            text = message.text,
                            color = textColor,
                            fontSize = 14.sp,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                        )
                    }
                }
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shadowElevation = 8.dp,
            color = Color.White
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = typedText,
                    onValueChange = { typedText = it },
                    placeholder = { Text("Type your message...") },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(28.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color(0xFFF8F9FA),
                        focusedContainerColor = Color(0xFFF8F9FA),
                        unfocusedBorderColor = Color.Transparent,
                        focusedBorderColor = Color(0xFF1A73E8)
                    ),
                    trailingIcon = {
                        IconButton(
                            onClick = {
                                if (typedText.isNotBlank()) {
                                    onSendMessage(typedText)
                                    typedText = ""
                                }
                            },
                            enabled = typedText.isNotBlank()
                        ) {
                            Icon(
                                Icons.AutoMirrored.Filled.Send,
                                contentDescription = "Send",
                                tint = if (typedText.isNotBlank()) Color(0xFF1A73E8) else Color.Gray
                            )
                        }
                    },
                    maxLines = 3
                )
            }
        }
    }
}
