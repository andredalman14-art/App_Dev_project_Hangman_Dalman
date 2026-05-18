package com.dalman.hanggman.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dalman.hanggman.R

private val CheckboxBlue = Color(0xFF4DAFDF)
private val ButtonCyan = Color(0xFF3BBDE0)
private val PixelBorder = Color(0xFF1A1A2E)
private val CloseCircle = Color(0xFFE0E0E0)
private val TextBlack = Color(0xFF1A1A2E)
private val White = Color(0xFFFFFFFF)

/**
 * Settings screen allowing users to toggle sound and music, and view "About" information.
 * Uses a custom checkbox and button implementation to maintain the game's pixel-art aesthetic.
 */
@Composable
fun SettingScreen(
    onDismiss: () -> Unit = {}
) {
    // Local state for settings (currently not persisted beyond the session in this view)
    var soundChecked by remember { mutableStateOf(true) }
    var musicChecked by remember { mutableStateOf(true) }
    var showAbout by remember { mutableStateOf(false) }

    val adaptive = rememberAdaptiveUi()

    Box(modifier = Modifier.fillMaxSize()) {
        // Background: Full-screen image setting the atmosphere
        Image(
            painter = painterResource(id = R.drawable.background_game),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
                .padding(horizontal = adaptive.horizontalPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Dismiss button: Allows the user to close the settings overlay and return to the menu
            Box(modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(if (adaptive.isSmallPhone) 30.dp else 34.dp)
                        .clip(RoundedCornerShape(50))
                        .background(CloseCircle)
                        .border(2.dp, PixelBorder, RoundedCornerShape(50))
                        .clickable { onDismiss() },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "X",
                        color = PixelBorder,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            Spacer(modifier = Modifier.height(if (adaptive.isSmallPhone) 6.dp else 8.dp))

            // Screen title: Header text for the settings section
            Text(
                text = "SETTING",
                fontSize = adaptive.headingSize,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.Monospace,
                color = White,
                letterSpacing = 4.sp,
                modifier = Modifier
                    .border(3.dp, White, RoundedCornerShape(4.dp))
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            )

            Spacer(modifier = Modifier.height(if (adaptive.isSmallPhone) 20.dp else 28.dp))

            // Sound Toggle: Checkbox for enabling or disabling sound effects
            CheckboxRow(
                label = "Sound",
                checked = soundChecked,
                onCheckedChange = { soundChecked = it }
            )

            Spacer(modifier = Modifier.height(if (adaptive.isSmallPhone) 14.dp else 18.dp))

            // Music Toggle: Checkbox for enabling or disabling background music
            CheckboxRow(
                label = "Music",
                checked = musicChecked,
                onCheckedChange = { musicChecked = it }
            )

            Spacer(modifier = Modifier.height(if (adaptive.isSmallPhone) 24.dp else 32.dp))

            // About Button: Triggers the AboutCard overlay with game details
            PixelButton(
                text = "ABOUT",
                onClick = { showAbout = true }
            )
        }

        // About Information Overlay: Displays game descriptions when "ABOUT" is clicked
        if (showAbout) {
            AboutCard(
                onClose = { showAbout = false }
            )
        }
    }
}

/**
 * An overlay card displaying information about the game.
 */
@Composable
private fun AboutCard(
    onClose: () -> Unit
) {
    val adaptive = rememberAdaptiveUi()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.35f))
            .padding(horizontal = adaptive.horizontalPadding),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(White)
                .border(3.dp, PixelBorder, RoundedCornerShape(10.dp))
                .padding(18.dp)
        ) {
            // Close button for the card
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(32.dp)
                    .clip(RoundedCornerShape(50))
                    .background(CloseCircle)
                    .border(2.dp, PixelBorder, RoundedCornerShape(50))
                    .clickable { onClose() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "X",
                    color = PixelBorder,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace
                )
            }

            Column(
                modifier = Modifier.padding(top = 36.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "ABOUT",
                    color = TextBlack,
                    fontSize = adaptive.headingSize,
                    fontWeight = FontWeight.ExtraBold,
                    fontFamily = FontFamily.Monospace,
                    letterSpacing = 3.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Hangman is a word-guessing game where players try to uncover a hidden word by suggesting letters within a limited number of attempts. Its purpose is to entertain users while improving their vocabulary and spelling skills. It addresses the need for a simple, accessible, and educational game that can be played anytime on a mobile device.",
                    color = TextBlack,
                    fontSize = adaptive.bodySize,
                    fontWeight = FontWeight.Medium,
                    fontFamily = FontFamily.Monospace,
                    textAlign = TextAlign.Center,
                    lineHeight = 22.sp
                )
            }
        }
    }
}

/**
 * Reusable row with a label and a custom checkbox.
 */
@Composable
private fun CheckboxRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    val adaptive = rememberAdaptiveUi()

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = adaptive.buttonTextSize,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            color = White
        )

        Box(
            modifier = Modifier
                .size(30.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(CheckboxBlue)
                .border(2.5.dp, PixelBorder, RoundedCornerShape(3.dp))
                .clickable { onCheckedChange(!checked) },
            contentAlignment = Alignment.Center
        ) {
            if (checked) {
                Text(
                    text = "✓",
                    color = White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    fontFamily = FontFamily.Monospace
                )
            }
        }
    }
}

@Composable
private fun PixelButton(
    text: String,
    onClick: () -> Unit
) {
    val adaptive = rememberAdaptiveUi()

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(adaptive.buttonHeight)
            .clip(RoundedCornerShape(6.dp))
            .background(ButtonCyan)
            .border(2.5.dp, PixelBorder, RoundedCornerShape(6.dp))
            .clickable { onClick() }
    ) {
        Text(
            text = text,
            fontSize = adaptive.buttonTextSize,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = FontFamily.Monospace,
            color = Color.Black,
            textAlign = TextAlign.Center,
            letterSpacing = 3.sp,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
        )
    }
}

@Preview(showBackground = true, widthDp = 320, heightDp = 620)
@Composable
fun SettingsScreenPreview() {
    SettingScreen(onDismiss = {})
}
