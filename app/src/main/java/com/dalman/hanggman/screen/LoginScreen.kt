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
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException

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
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onNavigateToRegister: (() -> Unit)? = null,
    onDismiss: (() -> Unit)? = null
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    var emailTouched by remember { mutableStateOf(false) }
    var passwordTouched by remember { mutableStateOf(false) }
    var submitAttempted by remember { mutableStateOf(false) }

    var emailServerError by remember { mutableStateOf<String?>(null) }
    var passwordServerError by remember { mutableStateOf<String?>(null) }

    val isPreview = LocalInspectionMode.current
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    val adaptive = rememberAdaptiveUi()

    // Validation appears after the user interacts or tries to submit.
    val showEmailState = emailTouched || submitAttempted
    val showPasswordState = passwordTouched || submitAttempted

    val emailValidationError = when {
        !showEmailState -> null
        email.isBlank() -> "please fill up this field"
        !email.contains("@gmail", ignoreCase = true) -> "incorrect email"
        else -> null
    }

    val passwordValidationError = when {
        !showPasswordState -> null
        password.isBlank() -> "please fill up this field"
        else -> null
    }

    val emailErrorMessage = emailValidationError ?: emailServerError
    val passwordErrorMessage = passwordValidationError ?: passwordServerError

    val emailBorder = when {
        emailErrorMessage != null -> ErrorRed
        showEmailState && email.isNotBlank() && emailValidationError == null -> ValidGreen
        else -> FieldBorder
    }

    val passwordBorder = when {
        passwordErrorMessage != null -> ErrorRed
        showPasswordState && password.isNotBlank() && passwordValidationError == null -> ValidGreen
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
                text = "LOGIN",
                fontSize = adaptive.titleSize,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.Monospace,
                color = White,
                letterSpacing = 4.sp,
                modifier = Modifier
                    .border(3.dp, White, RoundedCornerShape(4.dp))
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            )

            Spacer(modifier = Modifier.height(if (adaptive.isSmallPhone) 22.dp else 32.dp))

            Text(
                text = "Email",
                style = LabelStyle,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 6.dp)
            )

            TextField(
                value = email,
                onValueChange = {
                    email = it
                    emailServerError = null
                    passwordServerError = null
                },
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

            emailErrorMessage?.let {
                ValidationMessage(it)
            }

            Spacer(modifier = Modifier.height(if (adaptive.isSmallPhone) 12.dp else 16.dp))

            Text(
                text = "Password",
                style = LabelStyle,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 6.dp)
            )

            TextField(
                value = password,
                onValueChange = {
                    password = it
                    passwordServerError = null
                },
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

            passwordErrorMessage?.let {
                ValidationMessage(it)
            }

            Spacer(modifier = Modifier.height(if (adaptive.isSmallPhone) 20.dp else 28.dp))

            Button(
                onClick = {
                    if (isPreview) return@Button

                    submitAttempted = true
                    emailServerError = null
                    passwordServerError = null

                    // Stop before Firebase if the local input is invalid.
                    when {
                        email.isBlank() -> return@Button
                        !email.contains("@gmail", ignoreCase = true) -> return@Button
                        password.isBlank() -> return@Button

                        else -> {
                            isLoading = true

                            val auth = com.google.firebase.auth.FirebaseAuth.getInstance()
                            val db = com.google.firebase.firestore.FirebaseFirestore.getInstance()

                            // Firebase signs in first, then Firestore confirms the profile exists.
                            auth.signInWithEmailAndPassword(email.trim(), password)
                                .addOnCompleteListener { task ->
                                    if (task.isSuccessful) {
                                        val uid = auth.currentUser?.uid

                                        if (uid == null) {
                                            isLoading = false
                                            emailServerError = "Account does not exist"
                                            Toast.makeText(context, "Account does not exist", Toast.LENGTH_SHORT).show()
                                            return@addOnCompleteListener
                                        }

                                        db.collection("users").document(uid).get()
                                            .addOnSuccessListener { document ->
                                                isLoading = false

                                                if (document.exists()) {
                                                    Toast.makeText(
                                                        context,
                                                        "Login Successful",
                                                        Toast.LENGTH_SHORT
                                                    ).show()
                                                    onLoginSuccess()
                                                } else {
                                                    auth.signOut()
                                                    emailServerError = "Account does not exist"
                                                    Toast.makeText(context, "Account does not exist", Toast.LENGTH_SHORT).show()
                                                }
                                            }
                                            .addOnFailureListener {
                                                isLoading = false
                                                emailServerError = "Account does not exist"
                                            }
                                    } else {
                                        isLoading = false

                                        val errorMessage = task.exception?.message.orEmpty()

                                        // Firebase errors are mapped to messages shown beside each field.
                                        when (task.exception) {
                                            is FirebaseAuthInvalidUserException -> {
                                                emailServerError = "Account does not exist"
                                                Toast.makeText(context, "Account does not exist", Toast.LENGTH_SHORT).show()
                                            }

                                            is FirebaseAuthInvalidCredentialsException -> {
                                                if (
                                                    errorMessage.contains("no user", ignoreCase = true) ||
                                                    errorMessage.contains("no account", ignoreCase = true) ||
                                                    errorMessage.contains("user record", ignoreCase = true)
                                                ) {
                                                    emailServerError = "Account does not exist"
                                                    Toast.makeText(context, "Account does not exist", Toast.LENGTH_SHORT).show()
                                                } else {
                                                    passwordServerError = "incorrect password"
                                                }
                                            }

                                            else -> {
                                                passwordServerError = "incorrect password"
                                            }
                                        }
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
                        text = "LOGIN",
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
                    text = "Don't have an account? ",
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
                    onClick = { onNavigateToRegister?.invoke() },
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        text = "Sign Up",
                        color = Color.Cyan,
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
fun LoginScreenPreview() {
    LoginScreen(onLoginSuccess = {})
}

