package com.example.spirittracker.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AuthenticationFlow(navController: NavHostController) {
    var isDarkMode by remember { mutableStateOf(false) }
    val authNavController = rememberNavController()

    val backgroundColor = if (isDarkMode) Color(0xFF1A1A1A) else Color(0xFFF0F4F8)

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = backgroundColor
    ) {
        NavHost(navController = authNavController, startDestination = "welcome") {
            composable("welcome") {
                WelcomeScreen(
                    isDarkMode = isDarkMode,
                    onDarkModeToggle = { isDarkMode = !isDarkMode },
                    onSignUpClick = { authNavController.navigate("signup") },
                    onHRLoginClick = { authNavController.navigate("hr_login") },
                    onEmployeeLoginClick = { authNavController.navigate("employee_login") }
                )
            }
            composable("signup") {
                SignUpScreen(
                    isDarkMode = isDarkMode,
                    onDarkModeToggle = { isDarkMode = !isDarkMode },
                    onBackClick = { authNavController.popBackStack() },
                    onSignUpSuccess = { authNavController.navigate("welcome") },
                    onLoginClick = { authNavController.navigate("welcome") }
                )
            }
            composable("hr_login") {
                HRLoginScreen(navController = navController, authNavController = authNavController)
            }
            composable("employee_login") {
                EmployeeLoginScreen(navController = navController, authNavController = authNavController)
            }
            composable("hr_signup") {
                HRSignUpScreen(navController = authNavController)
            }
        }
    }
}

@Composable
fun WelcomeScreen(
    isDarkMode: Boolean,
    onDarkModeToggle: () -> Unit,
    onSignUpClick: () -> Unit,
    onHRLoginClick: () -> Unit,
    onEmployeeLoginClick: () -> Unit
) {
    val textColor = if (isDarkMode) Color.White else Color(0xFF2C3E50)
    val subtitleColor = if (isDarkMode) Color(0xFFB0B0B0) else Color(0xFF7F8C8D)

    Box(modifier = Modifier.fillMaxSize()) {
        // Dark Mode Toggle
        IconButton(
            onClick = onDarkModeToggle,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
        ) {
            Icon(
                imageVector = if (isDarkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                contentDescription = "Toggle Dark Mode",
                tint = textColor
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            // Logo
            Surface(
                modifier = Modifier.size(120.dp),
                shape = CircleShape,
                color = Color.White,
                shadowElevation = 8.dp
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Public,
                        contentDescription = "Logo",
                        modifier = Modifier.size(60.dp),
                        tint = Color(0xFF5F9EA0)
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Title
            Text(
                text = "Spirit Tracker",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = textColor
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Subtitle
            Text(
                text = "Track your growth, inspire your\njourney",
                fontSize = 16.sp,
                color = subtitleColor,
                textAlign = TextAlign.Center,
                lineHeight = 24.sp
            )

            Spacer(modifier = Modifier.height(60.dp))

            // HR Login Button
            Button(
                onClick = onHRLoginClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF5F9EA0)
                ),
                shape = RoundedCornerShape(28.dp)
            ) {
                Text(
                    text = "HR Login",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Employee Login Button
            OutlinedButton(
                onClick = onEmployeeLoginClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color(0xFF5F9EA0)
                ),
                border = ButtonDefaults.outlinedButtonBorder(enabled = true).copy(
                    width = 2.dp,
                    brush = androidx.compose.ui.graphics.SolidColor(Color(0xFF5F9EA0))
                ),
                shape = RoundedCornerShape(28.dp)
            ) {
                Text(
                    text = "Employee Login",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Sign Up Link
            Row {
                Text(
                    text = "Don't have an account? ",
                    color = subtitleColor,
                    fontSize = 14.sp
                )
                TextButton(onClick = onSignUpClick) {
                    Text(
                        text = "Sign In",
                        color = Color(0xFF5F9EA0),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreen(
    isDarkMode: Boolean,
    onDarkModeToggle: () -> Unit,
    onBackClick: () -> Unit,
    onSignUpSuccess: () -> Unit,
    onLoginClick: () -> Unit
) {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }
    var showError by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    val textColor = if (isDarkMode) Color.White else Color(0xFF2C3E50)
    val subtitleColor = if (isDarkMode) Color(0xFFB0B0B0) else Color(0xFF7F8C8D)
    val inputBackgroundColor = if (isDarkMode) Color(0xFF2A2A2A) else Color.White

    Box(modifier = Modifier.fillMaxSize()) {
        // Back Button
        IconButton(
            onClick = onBackClick,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(16.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = textColor
            )
        }

        // Dark Mode Toggle
        IconButton(
            onClick = onDarkModeToggle,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
        ) {
            Icon(
                imageVector = if (isDarkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                contentDescription = "Toggle Dark Mode",
                tint = textColor
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo
            Surface(
                modifier = Modifier.size(100.dp),
                shape = CircleShape,
                color = Color.White,
                shadowElevation = 8.dp
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Public,
                        contentDescription = "Logo",
                        modifier = Modifier.size(50.dp),
                        tint = Color(0xFF5F9EA0)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Spirit Tracker",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = textColor
            )

            Text(
                text = "CREATE NEW ACCOUNT",
                fontSize = 14.sp,
                color = subtitleColor,
                letterSpacing = 1.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Full Name Field
            OutlinedTextField(
                value = fullName,
                onValueChange = { fullName = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Full Name", color = subtitleColor) },
                leadingIcon = {
                    Icon(Icons.Default.Person, contentDescription = null, tint = subtitleColor)
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF5F9EA0),
                    unfocusedBorderColor = subtitleColor,
                    focusedContainerColor = inputBackgroundColor,
                    unfocusedContainerColor = inputBackgroundColor,
                    focusedTextColor = textColor,
                    unfocusedTextColor = textColor
                ),
                shape = RoundedCornerShape(12.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Email Field
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Email Address", color = subtitleColor) },
                leadingIcon = {
                    Icon(Icons.Default.Email, contentDescription = null, tint = subtitleColor)
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF5F9EA0),
                    unfocusedBorderColor = subtitleColor,
                    focusedContainerColor = inputBackgroundColor,
                    unfocusedContainerColor = inputBackgroundColor,
                    focusedTextColor = textColor,
                    unfocusedTextColor = textColor
                ),
                shape = RoundedCornerShape(12.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Password Field
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Password", color = subtitleColor) },
                leadingIcon = {
                    Icon(Icons.Default.Lock, contentDescription = null, tint = subtitleColor)
                },
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = "Toggle password visibility",
                            tint = subtitleColor
                        )
                    }
                },
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF5F9EA0),
                    unfocusedBorderColor = subtitleColor,
                    focusedContainerColor = inputBackgroundColor,
                    unfocusedContainerColor = inputBackgroundColor,
                    focusedTextColor = textColor,
                    unfocusedTextColor = textColor
                ),
                shape = RoundedCornerShape(12.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Confirm Password Field
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Confirm Password", color = subtitleColor) },
                leadingIcon = {
                    Icon(Icons.Default.Lock, contentDescription = null, tint = subtitleColor)
                },
                trailingIcon = {
                    IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                        Icon(
                            imageVector = if (confirmPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = "Toggle password visibility",
                            tint = subtitleColor
                        )
                    }
                },
                visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF5F9EA0),
                    unfocusedBorderColor = subtitleColor,
                    focusedContainerColor = inputBackgroundColor,
                    unfocusedContainerColor = inputBackgroundColor,
                    focusedTextColor = textColor,
                    unfocusedTextColor = textColor
                ),
                shape = RoundedCornerShape(12.dp),
                singleLine = true
            )

            if (showError) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = errorMessage,
                    color = Color.Red,
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Sign Up Button
            Button(
                onClick = {
                    when {
                        fullName.isBlank() -> {
                            showError = true
                            errorMessage = "Please enter your full name"
                        }
                        email.isBlank() || !email.contains("@") -> {
                            showError = true
                            errorMessage = "Please enter a valid email"
                        }
                        password.length < 6 -> {
                            showError = true
                            errorMessage = "Password must be at least 6 characters"
                        }
                        password != confirmPassword -> {
                            showError = true
                            errorMessage = "Passwords do not match"
                        }
                        else -> {
                            showError = false
                            // Handle successful sign up
                            onSignUpSuccess()
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF5F9EA0)
                ),
                shape = RoundedCornerShape(28.dp)
            ) {
                Text(
                    text = "Sign Up",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Login Link
            Row {
                Text(
                    text = "Already have an account? ",
                    color = subtitleColor,
                    fontSize = 14.sp
                )
                TextButton(onClick = onLoginClick) {
                    Text(
                        text = "Log In",
                        color = Color(0xFF5F9EA0),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}
