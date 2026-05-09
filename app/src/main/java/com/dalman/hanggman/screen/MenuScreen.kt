package com.dalman.hanggman.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dalman.hanggman.R
import kotlin.system.exitProcess

private val LightTeal = Color(0xFF4CC9D4)
private val White = Color.White
private val RedQuit = Color(0xFFEF2525)

@Composable
fun MenuScreen(
    onPlayClick: () -> Unit,
    onSettingClick: () -> Unit,
    onQuitClick: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {

        // Full-screen background
        Image(
            painter = painterResource(id = R.drawable.background_game),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Title Section — top-center
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 150.dp)
        ) {
            PixelTitle(text = "HANGMAN")
        }

        // Character image — centered between title and buttons
        Image(
            painter = painterResource(id = R.drawable.hm),
            contentDescription = "Hangman Character",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .height(400.dp)
                .align(Alignment.TopCenter)
                .padding(top = 150.dp)
        )

        // Button Section — bottom-center
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(30.dp),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(start = 32.dp, end = 32.dp, bottom = 250.dp)
        ) {
            MenuButton(
                label = "PLAY",
                textColor = Color.Black,
                onClick = onPlayClick
            )
            MenuButton(
                label = "SETTING",
                textColor = Color.Black,
                onClick = onSettingClick
            )
            MenuButton(
                label = "LOGOUT",
                textColor = RedQuit,
                onClick = onQuitClick
            )
        }
    }
}

@Composable
private fun PixelTitle(text: String) {
    Box {
        // Shadow / outline layer (offset black duplicate)
        Text(
            text = text,
            fontSize = 52.sp,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = FontFamily.Monospace,
            color = Color.Black,
            modifier = Modifier.padding(start = 3.dp, top = 3.dp)
        )
        // Foreground white text with shadow for extra depth
        Text(
            text = text,
            fontSize = 52.sp,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = FontFamily.Monospace,
            color = White,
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

@Composable
private fun MenuButton(
    label: String,
    textColor: Color,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = LightTeal),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
    ) {
        Text(
            text = label,
            color = textColor,
            fontSize = 18.sp,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = FontFamily.Monospace,
            letterSpacing = 3.sp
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