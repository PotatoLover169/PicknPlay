package com.example.pickleball


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun SignInPage(
    onSignInRequest: (String, String, Boolean) -> Boolean,
    onSignInSuccess: () -> Unit,
    onSignUpClick: () -> Unit,
    onLogoClick: () -> Unit,
    initialEmail: String = "",
    initialPassword: String = "",
    initialRememberMe: Boolean = false,
) {
    var email by remember { mutableStateOf(initialEmail) }
    var password by remember { mutableStateOf(initialPassword) }
    var passwordVisible by remember { mutableStateOf(value = false) }
    var rememberMe by remember { mutableStateOf(initialRememberMe) }
    var errorMessage by remember { mutableStateOf<String?>(null) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))


        LogoText(
            fontSize = 24.sp,
            modifier = Modifier.clickable { onLogoClick() }
        )


        Spacer(modifier = Modifier.height(32.dp))


        Text("Log in Account", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Welcome back! Select method to log in:", fontSize = 14.sp, color = Color.Gray)


        Spacer(modifier = Modifier.height(32.dp))


        if (errorMessage != null) {
            Text(errorMessage!!, color = Color.Red, fontSize = 14.sp, modifier = Modifier.padding(bottom = 16.dp))
        }


        OutlinedTextField(
            value = email,
            onValueChange = { email = it; errorMessage = null },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("avegaillopez@gmail.com", color = Color.LightGray) },
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, modifier = Modifier.size(18.dp), tint = Color.LightGray) },
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedContainerColor = Color(0xFFF8F9FA),
                focusedContainerColor = Color(0xFFF8F9FA),
                unfocusedBorderColor = Color(0xFFE9ECEF),
                focusedBorderColor = Color(0xFFE9ECEF)
            )
        )


        Spacer(modifier = Modifier.height(16.dp))


        OutlinedTextField(
            value = password,
            onValueChange = { password = it; errorMessage = null },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(".........", color = Color.LightGray) },
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, modifier = Modifier.size(18.dp), tint = Color.LightGray) },
            trailingIcon = {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                        tint = Color.LightGray
                    )
                }
            },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedContainerColor = Color(0xFFF8F9FA),
                focusedContainerColor = Color(0xFFF8F9FA),
                unfocusedBorderColor = Color(0xFFE9ECEF),
                focusedBorderColor = Color(0xFFE9ECEF)
            )
        )


        Spacer(modifier = Modifier.height(12.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = rememberMe,
                onCheckedChange = { rememberMe = it },
                colors = CheckboxDefaults.colors(checkedColor = Color.Black)
            )
            Text("Remember me next time", fontSize = 13.sp)
        }


        Spacer(modifier = Modifier.height(24.dp))


        Button(
            onClick = {
                if (onSignInRequest(email, password, rememberMe)) {
                    onSignInSuccess()
                } else {
                    errorMessage = "Invalid email or password"
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
        ) {
            Text("Login", fontWeight = FontWeight.Bold)
        }


        Spacer(modifier = Modifier.height(24.dp))


        Row {
            Text("Don't have an account? ", fontSize = 14.sp, color = Color.Gray)
            Text(
                "Sign up",
                fontSize = 14.sp,
                color = Color(0xFF1A73E8),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onSignUpClick() }
            )
        }


        Spacer(modifier = Modifier.height(32.dp))


        Row(verticalAlignment = Alignment.CenterVertically) {
            HorizontalDivider(modifier = Modifier.weight(1f), color = Color(0xFFE9ECEF))
            Text(" Or continue with Google ", fontSize = 12.sp, color = Color.Gray)
            HorizontalDivider(modifier = Modifier.weight(1f), color = Color(0xFFE9ECEF))
        }


        Spacer(modifier = Modifier.height(24.dp))


        OutlinedButton(
            onClick = { },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, Color(0xFFE9ECEF))
        ) {
            Text("G", fontWeight = FontWeight.Black, fontSize = 18.sp, color = Color.Black)
            Spacer(modifier = Modifier.width(12.dp))
            Text("Continue with Google", color = Color.Black, fontWeight = FontWeight.Medium)
        }


        Spacer(modifier = Modifier.height(40.dp))


        Text("Need help or have inquiries? Contact us", fontSize = 13.sp, color = Color.Gray)
        Spacer(modifier = Modifier.height(12.dp))
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth()) {
            Icon(Icons.Default.Email, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.Gray)
            Spacer(modifier = Modifier.width(4.dp))
            Text("picknplay@gmail.com", fontSize = 11.sp, color = Color.Gray)
            Spacer(modifier = Modifier.width(12.dp))
            Text("\uD83D\uDCDE", fontSize = 11.sp)
            Spacer(modifier = Modifier.width(4.dp))
            Text("+63 965 976 4157", fontSize = 11.sp, color = Color.Gray)
        }


        Spacer(modifier = Modifier.height(16.dp))
        Text("Pick 'n Play operates as Dev6200 Software Development Services", fontSize = 10.sp, color = Color.LightGray, textAlign = TextAlign.Center)
        Spacer(modifier = Modifier.height(24.dp))
    }
}


@Composable
fun SignUpPage(onSignUpRequest: (User, Boolean) -> Boolean, onSignUpSuccess: () -> Unit, onSignInClick: () -> Unit, onLogoClick: () -> Unit) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var acceptTerms by remember { mutableStateOf(value = false) }
    var rememberMe by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))


        LogoText(
            fontSize = 24.sp,
            modifier = Modifier.clickable { onLogoClick() }
        )


        Spacer(modifier = Modifier.height(24.dp))


        Text("Create Your Account", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Join PICK 'N PLAY to book courts easily", fontSize = 14.sp, color = Color.Gray)


        Spacer(modifier = Modifier.height(32.dp))


        if (errorMessage != null) {
            Text(errorMessage!!, color = Color.Red, fontSize = 14.sp, modifier = Modifier.padding(bottom = 16.dp))
        }


        AuthField(label = "First Name", value = firstName, onValueChange = { firstName = it; errorMessage = null }, placeholder = "Enter your first name")
        AuthField(label = "Last Name", value = lastName, onValueChange = { lastName = it; errorMessage = null }, placeholder = "Enter your last name")
        AuthField(label = "Email", value = email, onValueChange = { email = it; errorMessage = null }, placeholder = "your.email@example.com")
        AuthField(label = "Phone Number (Optional)", value = phone, onValueChange = { phone = it; errorMessage = null }, placeholder = "+63 9XX XXX XXXX", helperText = "Enter your mobile number in +63 format (e.g., +63 912 345 6789)")
        AuthField(label = "Password", value = password, onValueChange = { password = it; errorMessage = null }, placeholder = "Enter your password", isPassword = true)
        AuthField(label = "Confirm Password", value = confirmPassword, onValueChange = { confirmPassword = it; errorMessage = null }, placeholder = "Confirm your password", isPassword = true)


        Spacer(modifier = Modifier.height(16.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {
            Checkbox(
                checked = acceptTerms,
                onCheckedChange = { acceptTerms = it },
                colors = CheckboxDefaults.colors(checkedColor = Color.Black),
                modifier = Modifier.offset(y = (-12).dp)
            )
            Text(
                text = "I accept the Terms of Service and Privacy Policy",
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 2.dp)
            )
        }


        Spacer(modifier = Modifier.height(8.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {
            Checkbox(
                checked = rememberMe,
                onCheckedChange = { rememberMe = it },
                colors = CheckboxDefaults.colors(checkedColor = Color.Black),
                modifier = Modifier.offset(y = (-12).dp)
            )
            Text(
                text = "Remember me next time",
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 2.dp)
            )
        }


        Spacer(modifier = Modifier.height(24.dp))


        Button(
            onClick = {
                if (password != confirmPassword) {
                    errorMessage = "Passwords do not match"
                } else if (!acceptTerms) {
                    errorMessage = "Please accept the Terms of Service"
                } else if (firstName.isBlank() || lastName.isBlank() || email.isBlank() || password.isBlank()) {
                    errorMessage = "Please fill in all required fields"
                } else {
                    val user = User(
                        email = email,
                        firstName = firstName,
                        lastName = lastName,
                        phone = phone,
                        password = password
                    )
                    if (onSignUpRequest(user, rememberMe)) {
                        onSignUpSuccess()
                    } else {
                        errorMessage = "Email already registered"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
        ) {
            Text("SIGN UP", fontWeight = FontWeight.Bold)
        }


        Spacer(modifier = Modifier.height(24.dp))


        Row {
            Text("Already have an account? ", fontSize = 14.sp, color = Color.Gray)
            Text(
                "Sign in",
                fontSize = 14.sp,
                color = Color(0xFF1A73E8),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onSignInClick() }
            )
        }


        Spacer(modifier = Modifier.height(40.dp))
    }
}


@Composable
fun AuthField(label: String, value: String, onValueChange: (String) -> Unit, placeholder: String, helperText: String? = null, isPassword: Boolean = false) {
    var passwordVisible by remember { mutableStateOf(value = false) }


    Column(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
        Text(label, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF495057))
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(placeholder, color = Color.LightGray, fontSize = 14.sp) },
            shape = RoundedCornerShape(8.dp),
            visualTransformation = if (isPassword && !passwordVisible) PasswordVisualTransformation() else VisualTransformation.None,
            trailingIcon = if (isPassword) {
                {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = Color.LightGray
                        )
                    }
                }
            } else null,
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedContainerColor = Color(0xFFF8F9FA),
                focusedContainerColor = Color(0xFFF8F9FA),
                unfocusedBorderColor = Color(0xFFE9ECEF),
                focusedBorderColor = Color(0xFFE9ECEF)
            )
        )
        helperText?.let {
            Text(it, fontSize = 11.sp, color = Color.Gray, modifier = Modifier.padding(top = 4.dp))
        }
    }
}
