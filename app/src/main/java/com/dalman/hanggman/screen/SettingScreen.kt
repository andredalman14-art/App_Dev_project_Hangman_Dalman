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

// ── Colors matching the Figma overlay elements ────────────────────────────────
private val CheckboxBlue  = Color(0xFF4DAFDF)   // filled checkbox
private val ButtonCyan    = Color(0xFF3BBDE0)   // button face
private val ButtonShadow  = Color(0xFF2799BC)   // button bottom shadow strip
private val PixelBorder   = Color(0xFF1A1A2E)   // all dark outlines
private val CloseCircle   = Color(0xFFE0E0E0)   // close button circle fill
private val TextBlack     = Color(0xFF1A1A2E)   // label + title text
private val White         = Color(0xFFFFFFFF)

@Composable
fun SettingScreen(
    onDismiss: () -> Unit = {}
) {
    var soundChecked by remember { mutableStateOf(true) }
    var musicChecked by remember { mutableStateOf(true) }

    Box(modifier = Modifier.fillMaxSize()) {

        // ── Background image — unchanged, same as every other screen ─────────
        Image(
            painter            = painterResource(id = R.drawable.background_game),
            contentDescription = null,
            contentScale       = ContentScale.Crop,
            modifier           = Modifier.fillMaxSize()
        )

        // ── Dialog content centred on top of the background ───────────────────
        Column(
            modifier            = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // ── Close (✕) circle — top-right ──────────────────────────────────
            Box(modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(34.dp)
                        .clip(RoundedCornerShape(50))
                        .background(CloseCircle)
                        .border(2.dp, PixelBorder, RoundedCornerShape(50))
                        .clickable { onDismiss() },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text       = "✕",
                        color      = PixelBorder,
                        fontSize   = 13.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // ── Title — white border box, identical to LOGIN title ────────────
            Text(
                text          = "SETTING",
                fontSize      = 30.sp,
                fontWeight    = FontWeight.ExtraBold,
                fontFamily    = FontFamily.Monospace,
                color         = White,
                letterSpacing = 4.sp,
                modifier      = Modifier
                    .border(3.dp, White, RoundedCornerShape(4.dp))
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            )

            Spacer(modifier = Modifier.height(28.dp))

            // ── Sound row ─────────────────────────────────────────────────────
            CheckboxRow(
                label           = "Sound",
                checked         = soundChecked,
                onCheckedChange = { soundChecked = it }
            )

            Spacer(modifier = Modifier.height(18.dp))

            // ── Music row ─────────────────────────────────────────────────────
            CheckboxRow(
                label           = "Music",
                checked         = musicChecked,
                onCheckedChange = { musicChecked = it }
            )

            Spacer(modifier = Modifier.height(32.dp))

            // ── SHARE button ──────────────────────────────────────────────────
            PixelButton(text = "SHARE", onClick = { /* TODO */ })

            Spacer(modifier = Modifier.height(12.dp))

            // ── RATE button ───────────────────────────────────────────────────
            PixelButton(text = "RATE",  onClick = { /* TODO */ })
        }
    }
}

// ── Checkbox row: label left, filled square right ─────────────────────────────
@Composable
private fun CheckboxRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier              = Modifier.fillMaxWidth(),
        verticalAlignment     = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text       = label,
            fontSize   = 17.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            color      = White
        )

        // Blue fill + ✓ when checked, white when unchecked
        Box(
            modifier = Modifier
                .size(30.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(if (checked) CheckboxBlue else CheckboxBlue)
                .border(2.5.dp, PixelBorder, RoundedCornerShape(3.dp))
                .clickable { onCheckedChange(!checked) },
            contentAlignment = Alignment.Center
        ) {
            if (checked) {
                Text(
                    text       = "✓",
                    color      = White,
                    fontSize   = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    fontFamily = FontFamily.Monospace
                )
            }
        }
    }
}

// ── Pixel button with 3-D shadow strip at the bottom ─────────────────────────
@Composable
private fun PixelButton(
    text: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(ButtonCyan)
            .border(2.5.dp, PixelBorder, RoundedCornerShape(6.dp))
            .clickable { onClick() }
    ) {
        // Bottom shadow strip
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(7.dp)
                .align(Alignment.BottomCenter)
                .background(ButtonShadow)
        )
        // Label
        Text(
            text          = text,
            fontSize      = 18.sp,
            fontWeight    = FontWeight.ExtraBold,
            fontFamily    = FontFamily.Monospace,
            color         = Color.Black,
            textAlign     = TextAlign.Center,
            letterSpacing = 3.sp,
            modifier      = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
        )
    }
}

// ── Preview ───────────────────────────────────────────────────────────────────
@Preview(showBackground = true, widthDp = 320, heightDp = 620)
@Composable
fun SettingsScreenPreview() {
    SettingScreen(onDismiss = {})
}