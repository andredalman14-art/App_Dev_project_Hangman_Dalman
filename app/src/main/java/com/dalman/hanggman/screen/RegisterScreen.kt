package com.dalman.hanggman.screen

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dalman.hanggman.R

private val LightTeal = Color(0xFF4CC9D4)
private val White = Color.White
private val DarkText = Color(0xFF1A2A2A)
private val FieldBorder = Color(0xFFCCCCCC)
private val PlaceholderGray = Color(0xFF9E9E9E)
private val ErrorRed = Color(0xFFD90416)
private val ValidGreen = Color(0xFF2EAD4B)

private val LabelStyle = TextStyle(
    fontSize = 15.sp,
    fontWeight = FontWeight.ExtraBold,
    fontFamily = FontFamily.Monospace,
    color = White,
    shadow = Shadow(
        color = Color.Black,
        offset = Offset(1f, 1f),
        blurRadius = 4f
    )
)

private val InputTextStyle = TextStyle(
    fontSize = 16.sp,
    fontFamily = FontFamily.Monospace,
    fontWeight = FontWeight.Medium,
    color = DarkText
)

@Composable
private fun ValidationMessage(message: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            modifier = Modifier.size(18.dp),
            shape = CircleShape,
            color = ErrorRed
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "!",
                    color = White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = message,
            color = ErrorRed,
            fontSize = 13.sp,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun SignUpScreen(
    onSignUpSuccess: () -> Unit,
    onNavigateToLogin: (() -> Unit)? = null,
    onDismiss: (() -> Unit)? = null
) {
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    var usernameTouched by remember { mutableStateOf(false) }
    var emailTouched by remember { mutableStateOf(false) }
    var passwordTouched by remember { mutableStateOf(false) }
    var confirmPasswordTouched by remember { mutableStateOf(false) }
    var submitAttempted by remember { mutableStateOf(false) }

    val isPreview = LocalInspectionMode.current
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    val adaptive = rememberAdaptiveUi()

    // Validation appears after the user interacts or tries to submit.
    val showUsernameState = usernameTouched || submitAttempted
    val showEmailState = emailTouched || submitAttempted
    val showPasswordState = passwordTouched || submitAttempted
    val showConfirmPasswordState = confirmPasswordTouched || submitAttempted

    val usernameError = showUsernameState && username.isBlank()
    val emailError = showEmailState && (email.isBlank() || !email.contains("@gmail", ignoreCase = true))
    val passwordError = showPasswordState && (password.isBlank() || password.length < 6)
    val confirmPasswordError = showConfirmPasswordState && (confirmPassword.isBlank() || password != confirmPassword)

    val usernameBorder = when {
        usernameError -> ErrorRed
        showUsernameState && username.isNotBlank() -> ValidGreen
        else -> FieldBorder
    }

    val emailBorder = when {
        emailError -> ErrorRed
        showEmailState && email.contains("@gmail", ignoreCase = true) -> ValidGreen
        else -> FieldBorder
    }

    val passwordBorder = when {
        passwordError -> ErrorRed
        showPasswordState && password.length >= 6 -> ValidGreen
        else -> FieldBorder
    }

    val confirmPasswordBorder = when {
        confirmPasswordError -> ErrorRed
        showConfirmPasswordState && confirmPassword.isNotBlank() && password == confirmPassword -> ValidGreen
        else -> FieldBorder
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.background_game),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        onDismiss?.let {
            IconButton(
                onClick = it,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(if (adaptive.isSmallPhone) 8.dp else 12.dp)
                    .size(if (adaptive.isSmallPhone) 32.dp else 36.dp)
                    .border(2.dp, White, RoundedCornerShape(50))
            ) {
                Text("X", color = White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = adaptive.horizontalPadding)
                .padding(
                    top = adaptive.screenTopPadding,
                    bottom = adaptive.screenBottomPadding
                ),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "SIGN UP",
                fontSize = adaptive.titleSize,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.Monospace,
                color = White,
                letterSpacing = 4.sp,
                modifier = Modifier
                    .border(3.dp, White, RoundedCornerShape(4.dp))
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            )

            Spacer(modifier = Modifier.height(if (adaptive.isSmallPhone) 20.dp else 32.dp))

            Text(
                text = "Username",
                style = LabelStyle,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 6.dp)
            )

            TextField(
                value = username,
                onValueChange = { username = it },
                singleLine = true,
                textStyle = InputTextStyle,
                placeholder = {
                    Text(
                        text = "Enter your username",
                        color = PlaceholderGray,
                        fontSize = 14.sp,
                        fontFamily = FontFamily.Monospace
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = White,
                    unfocusedContainerColor = White,
                    focusedTextColor = DarkText,
                    unfocusedTextColor = DarkText,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor = DarkText
                ),
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(adaptive.fieldHeight)
                    .onFocusChanged { focusState ->
                        if (focusState.isFocused) {
                            usernameTouched = true
                        }
                    }
                    .border(1.5.dp, usernameBorder, RoundedCornerShape(6.dp))
            )

            if (usernameError) {
                ValidationMessage("please fill up this field")
            }

            Spacer(modifier = Modifier.height(if (adaptive.isSmallPhone) 10.dp else 16.dp))

            Text(
                text = "Email",
                style = LabelStyle,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 6.dp)
            )

            TextField(
                value = email,
                onValueChange = { email = it },
                singleLine = true,
                textStyle = InputTextStyle,
                placeholder = {
                    Text(
                        text = "Enter your email",
                        color = PlaceholderGray,
                        fontSize = 14.sp,
                        fontFamily = FontFamily.Monospace
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = White,
                    unfocusedContainerColor = White,
                    focusedTextColor = DarkText,
                    unfocusedTextColor = DarkText,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor = DarkText
                ),
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(adaptive.fieldHeight)
                    .onFocusChanged { focusState ->
                        if (focusState.isFocused) {
                            emailTouched = true
                        }
                    }
                    .border(1.5.dp, emailBorder, RoundedCornerShape(6.dp))
            )

            if (emailError) {
                ValidationMessage(
                    if (email.isBlank()) "please fill up this field" else "invalid email"
                )
            }

            Spacer(modifier = Modifier.height(if (adaptive.isSmallPhone) 10.dp else 16.dp))

            Text(
                text = "Password",
                style = LabelStyle,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 6.dp)
            )

            TextField(
                value = password,
                onValueChange = { password = it },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                textStyle = InputTextStyle,
                placeholder = {
                    Text(
                        text = "Enter your password",
                        color = PlaceholderGray,
                        fontSize = 14.sp,
                        fontFamily = FontFamily.Monospace
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = White,
                    unfocusedContainerColor = White,
                    focusedTextColor = DarkText,
                    unfocusedTextColor = DarkText,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor = DarkText
                ),
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(adaptive.fieldHeight)
                    .onFocusChanged { focusState ->
                        if (focusState.isFocused) {
                            passwordTouched = true
                        }
                    }
                    .border(1.5.dp, passwordBorder, RoundedCornerShape(6.dp))
            )

            if (passwordError) {
                ValidationMessage(
                    if (password.isBlank()) "please fill up this field"
                    else "Password must be at least 6 characters"
                )
            }

            Spacer(modifier = Modifier.height(if (adaptive.isSmallPhone) 10.dp else 16.dp))

            Text(
                text = "Confirm Password",
                style = LabelStyle,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 6.dp)
            )

            TextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                textStyle = InputTextStyle,
                placeholder = {
                    Text(
                        text = "Re-enter your password",
                        color = PlaceholderGray,
                        fontSize = 14.sp,
                        fontFamily = FontFamily.Monospace
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = White,
                    unfocusedContainerColor = White,
                    focusedTextColor = DarkText,
                    unfocusedTextColor = DarkText,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor = DarkText
                ),
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(adaptive.fieldHeight)
                    .onFocusChanged { focusState ->
                        if (focusState.isFocused) {
                            confirmPasswordTouched = true
                        }
                    }
                    .border(1.5.dp, confirmPasswordBorder, RoundedCornerShape(6.dp))
            )

            if (confirmPasswordError) {
                ValidationMessage(
                    if (confirmPassword.isBlank()) "please fill up this field"
                    else "Password do not match"
                )
            }

            Spacer(modifier = Modifier.height(if (adaptive.isSmallPhone) 18.dp else 28.dp))

            Button(
                onClick = {
                    if (isPreview) return@Button

                    submitAttempted = true

                    // Stop before Firebase if the local input is invalid.
                    when {
                        username.isBlank() -> return@Button
                        email.isBlank() -> return@Button
                        password.isBlank() -> return@Button
                        confirmPassword.isBlank() -> return@Button
                        !email.contains("@gmail", ignoreCase = true) -> return@Button
                        password.length < 6 -> return@Button
                        password != confirmPassword -> return@Button

                        else -> {
                            isLoading = true

                            val auth = com.google.firebase.auth.FirebaseAuth.getInstance()
                            val db = com.google.firebase.firestore.FirebaseFirestore.getInstance()

                            // Firebase creates the account, then Firestore stores the profile.
                            auth.createUserWithEmailAndPassword(email.trim(), password)
                                .addOnCompleteListener { task ->
                                    if (task.isSuccessful) {
                                        val uid = auth.currentUser!!.uid
                                        val user = hashMapOf(
                                            "username" to username,
                                            "email" to email.trim()
                                        )

                                        db.collection("users").document(uid).set(user)
                                            .addOnSuccessListener {
                                                isLoading = false
                                                Toast.makeText(
                                                    context,
                                                    "Account Created!",
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                                onSignUpSuccess()
                                            }
                                            .addOnFailureListener { e ->
                                                isLoading = false
                                                Toast.makeText(
                                                    context,
                                                    "Failed to save user: ${e.message}",
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                            }
                                    } else {
                                        isLoading = false
                                        Toast.makeText(
                                            context,
                                            "Error: ${task.exception?.message}",
                                            Toast.LENGTH_LONG
                                        ).show()
                                    }
                                }
                        }
                    }
                },
                enabled = !isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(adaptive.buttonHeight),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = LightTeal)
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        color = White,
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(
                        text = "SIGN UP",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.ExtraBold,
                        fontFamily = FontFamily.Monospace,
                        letterSpacing = 3.sp,
                        color = Color.Black
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Already have an account? ",
                    color = White.copy(alpha = 0.9f),
                    fontSize = 13.sp,
                    fontFamily = FontFamily.Monospace,
                    style = TextStyle(
                        shadow = Shadow(
                            color = Color.Black,
                            offset = Offset(1f, 1f),
                            blurRadius = 3f
                        )
                    )
                )

                TextButton(
                    onClick = { onNavigateToLogin?.invoke() },
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        text = "Login",
                        color = LightTeal,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 380, heightDp = 820)
@Composable
fun SignUpScreenPreview() {
    SignUpScreen(onSignUpSuccess = {})
}
