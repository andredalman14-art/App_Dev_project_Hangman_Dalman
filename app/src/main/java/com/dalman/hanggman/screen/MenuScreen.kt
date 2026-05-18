package com.dalman.hanggman.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dalman.hanggman.R
import kotlin.system.exitProcess

private val LightTeal = Color(0xFF4CC9D4)
private val White = Color.White
private val RedQuit = Color(0xFFEF2525)

/**
 * The main menu screen of the game.
 * Displays the game title, character image, and navigation buttons for Play, Settings, and Logout.
 * Adapts its layout and sizes for different devices using the AdaptiveUi helper.
 */
@Composable
fun MenuScreen(
    onPlayClick: () -> Unit,
    onSettingClick: () -> Unit,
    onQuitClick: () -> Unit
) {
    val adaptive = rememberAdaptiveUi()

    Box(modifier = Modifier.fillMaxSize()) {
        // Background: Sets the visual foundation with a themed image
        Image(
            painter = painterResource(id = R.drawable.background_game),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Main menu content: title, hm.png character, and centered action buttons
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp)
        ) {
            PixelTitle(
                text = "HANGMAN",
                fontSize = if (adaptive.isSmallPhone) 36.sp else 42.sp
            )

            // Mascot: Displays the hm.png hangman character image, pulled up to connect its rope to the title
            Image(
                painter = painterResource(id = R.drawable.hm),
                contentDescription = "Hangman Character",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .height(if (adaptive.isSmallPhone) 150.dp else 185.dp)
                    .offset(y = (-40).dp)
                    .padding(bottom = if (adaptive.isSmallPhone) 2.dp else 4.dp)
            )

            // Navigation Menu: Contains the main action buttons
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(if (adaptive.isSmallPhone) 22.dp else 26.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                // Play Button: Starts the game flow by navigating to category selection
                MenuButton(
                    label = "PLAY",
                    textColor = Color.Black,
                    onClick = onPlayClick
                )

                // Settings Button: Opens the options menu for sound and game info
                MenuButton(
                    label = "SETTING",
                    textColor = Color.Black,
                    onClick = onSettingClick
                )

                // Logout Button: Logs the user out of Firebase and returns to login
                MenuButton(
                    label = "LOGOUT",
                    textColor = RedQuit,
                    onClick = onQuitClick
                )
            }
        }
    }
}

/**
 * Custom text component for the title with a shadow effect to simulate a pixelated look.
 */
@Composable
private fun PixelTitle(
    text: String,
    fontSize: androidx.compose.ui.unit.TextUnit
) {
    Box {
        // Shadow layer
        Text(
            text = text,
            fontSize = fontSize,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = FontFamily.Monospace,
            color = Color.Black,
            textAlign = TextAlign.Center,
            lineHeight = fontSize * 0.88f,
            modifier = Modifier.padding(start = 4.dp, top = 4.dp)
        )

        // Main text layer
        Text(
            text = text,
            fontSize = fontSize,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = FontFamily.Monospace,
            color = White,
            textAlign = TextAlign.Center,
            lineHeight = fontSize * 0.88f,
            style = TextStyle(
                shadow = Shadow(
                    color = Color.Black,
                    offset = Offset(4f, 4f),
                    blurRadius = 0f
                )
            )
        )
    }
}

/**
 * Styled button used in the menu.
 */
@Composable
private fun MenuButton(
    label: String,
    textColor: Color,
    onClick: () -> Unit
) {
    val adaptive = rememberAdaptiveUi()

    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = LightTeal),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(if (adaptive.isSmallPhone) 36.dp else 44.dp)
    ) {
        Text(
            text = label,
            color = textColor,
            fontSize = if (adaptive.isSmallPhone) 12.sp else 14.sp,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = FontFamily.Monospace,
            letterSpacing = 1.sp
        )
    }
}

@Preview(
    showBackground = true,
    widthDp = 380,
    heightDp = 820
)
@Composable
fun MenuScreenPreview() {
    MenuScreen(
        onPlayClick = {},
        onSettingClick = {},
        onQuitClick = { exitProcess(0) }
    )
}
