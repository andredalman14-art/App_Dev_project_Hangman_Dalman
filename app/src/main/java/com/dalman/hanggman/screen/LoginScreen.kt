package com.dalman.hanggman.screen

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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

// ── Color palette ─────────────────────────────────────────────────────────────
private val LightTeal       = Color(0xFF4CC9D4)
private val White           = Color.White
private val DarkText        = Color(0xFF1A2A2A)
private val FieldBorder     = Color(0xFFCCCCCC)
private val PlaceholderGray = Color(0xFF9E9E9E)


// ── Shared label style ────────────────────────────────────────────────────────
private val LabelStyle = TextStyle(
    fontSize   = 15.sp,
    fontWeight = FontWeight.ExtraBold,
    fontFamily = FontFamily.Monospace,
    color      = White,
    shadow     = Shadow(
        color      = Color.Black,
        offset     = Offset(1f, 1f),
        blurRadius = 4f
    )
)

// ── Shared input text style ───────────────────────────────────────────────────
private val InputTextStyle = TextStyle(
    fontSize   = 16.sp,
    fontFamily = FontFamily.Monospace,
    fontWeight = FontWeight.Medium,
    color      = DarkText
)

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onNavigateToRegister: (() -> Unit)? = null,
    onDismiss: (() -> Unit)? = null
) {
    var email       by remember { mutableStateOf("") }
    var password    by remember { mutableStateOf("") }
    var isLoading   by remember { mutableStateOf(false) }

    // true when rendered inside @Preview — Firebase must never be called then
    val isPreview   = LocalInspectionMode.current
    val context     = LocalContext.current
    val scrollState = rememberScrollState()

    // ── auth is created lazily only at runtime, never in Preview ─────────────
    // DO NOT call FirebaseAuth.getInstance() here at the top level.
    // It is called inside onClick below, guarded by isPreview check.

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter            = painterResource(id = R.drawable.background_game),
            contentDescription = null,
            contentScale       = ContentScale.Crop,
            modifier           = Modifier.fillMaxSize()
        )

        onDismiss?.let {
            IconButton(
                onClick  = it,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
                    .size(36.dp)
                    .border(2.dp, White, RoundedCornerShape(50))
            ) {
                Text("✕", color = White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 32.dp)
                .padding(vertical = 60.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text          = "LOGIN",
                fontSize      = 36.sp,
                fontWeight    = FontWeight.ExtraBold,
                fontFamily    = FontFamily.Monospace,
                color         = White,
                letterSpacing = 4.sp,
                modifier      = Modifier
                    .border(3.dp, White, RoundedCornerShape(4.dp))
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            // ── Email ─────────────────────────────────────────────────────────
            Text(
                text     = "Email",
                style    = LabelStyle,
                modifier = Modifier.fillMaxWidth().padding(bottom = 6.dp)
            )
            TextField(
                value         = email,
                onValueChange = { email = it },
                singleLine    = true,
                textStyle     = InputTextStyle,
                placeholder   = {
                    Text(
                        text       = "Enter your email",
                        color      = PlaceholderGray,
                        fontSize   = 14.sp,
                        fontFamily = FontFamily.Monospace
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor   = White,
                    unfocusedContainerColor = White,
                    focusedTextColor        = DarkText,
                    unfocusedTextColor      = DarkText,
                    focusedIndicatorColor   = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor             = DarkText
                ),
                shape    = RoundedCornerShape(6.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .border(1.5.dp, FieldBorder, RoundedCornerShape(6.dp))
            )

            Spacer(modifier = Modifier.height(16.dp))

            // ── Password ──────────────────────────────────────────────────────
            Text(
                text     = "Password",
                style    = LabelStyle,
                modifier = Modifier.fillMaxWidth().padding(bottom = 6.dp)
            )
            TextField(
                value                = password,
                onValueChange        = { password = it },
                singleLine           = true,
                visualTransformation = PasswordVisualTransformation(),
                textStyle            = InputTextStyle,
                placeholder          = {
                    Text(
                        text       = "Enter your password",
                        color      = PlaceholderGray,
                        fontSize   = 14.sp,
                        fontFamily = FontFamily.Monospace
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor   = White,
                    unfocusedContainerColor = White,
                    focusedTextColor        = DarkText,
                    unfocusedTextColor      = DarkText,
                    focusedIndicatorColor   = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor             = DarkText
                ),
                shape    = RoundedCornerShape(6.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .border(1.5.dp, FieldBorder, RoundedCornerShape(6.dp))
            )

            Spacer(modifier = Modifier.height(28.dp))

            // Login button
            Button(
                onClick = {
                    // Preview
                    if (isPreview) return@Button
                    when {
                        email.isBlank() || password.isBlank() -> {
                            Toast.makeText(context, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                        }
                        else -> {
                            isLoading = true
                            // ✅ Firebase only instantiated here — never at composable top level
                            val auth = com.google.firebase.auth.FirebaseAuth.getInstance()
                            auth.signInWithEmailAndPassword(email.trim(), password)
                                .addOnCompleteListener { task ->
                                    isLoading = false
                                    if (task.isSuccessful) {
                                        Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
                                        onLoginSuccess()
                                    } else {
                                        Toast.makeText(context, "Error: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                                    }
                                }
                        }
                    }
                },
                enabled  = !isLoading,
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape    = RoundedCornerShape(8.dp),
                colors   = ButtonDefaults.buttonColors(containerColor = LightTeal)
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        color       = White,
                        modifier    = Modifier.size(20.dp),
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(
                        text          = "LOGIN",
                        fontSize      = 16.sp,
                        fontWeight    = FontWeight.ExtraBold,
                        fontFamily    = FontFamily.Monospace,
                        letterSpacing = 3.sp,
                        color         = Color.Black
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text(
                    text       = "Don't have an account? ",
                    color      = White.copy(alpha = 0.9f),
                    fontSize   = 13.sp,
                    fontFamily = FontFamily.Monospace,
                    style      = TextStyle(
                        shadow = Shadow(
                            color      = Color.Black,
                            offset     = Offset(1f, 1f),
                            blurRadius = 3f
                        )
                    )
                )
                TextButton(
                    onClick        = { onNavigateToRegister?.invoke() },
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        text       = "Sign Up",
                        color      = Color.Cyan,
                        fontSize   = 13.sp,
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