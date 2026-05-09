package com.dalman.hanggman.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dalman.hanggman.R
import com.dalman.hanggman.ui.theme.PressStart2P

// ── Color palette ─────────────────────────────────────────────────────────────
private val AnimalsGreen       = Color(0xFF90EE90)
private val AnimalsGreenDark   = Color(0xFF2D6A2D)
private val AnimalsGreenBorder = Color(0xFF5DBB5D)

private val CountryBlue        = Color(0xFFB0C4DE)
private val CountryBlueDark    = Color(0xFF1A3A6B)
private val CountryBlueBorder  = Color(0xFF7A9CC4)

private val FoodsPink          = Color(0xFFFFB6C1)
private val FoodsPinkDark      = Color(0xFF8B1A2A)
private val FoodsPinkBorder    = Color(0xFFE88090)

private val ArrowBg            = Color(0xFF1A1A2E)
private val White              = Color.White
private val Black              = Color.Black

@Composable
fun CategoryScreen(
    onBackClick:    () -> Unit,
    onAnimalsClick: () -> Unit,
    onCountryClick: () -> Unit,
    onFoodsClick:   () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {

        // ── Full-screen background ────────────────────────────────────────────
        Image(
            painter            = painterResource(id = R.drawable.background_game),
            contentDescription = null,
            contentScale       = ContentScale.Crop,
            modifier           = Modifier.fillMaxSize()
        )

        // ── Back arrow button — top-left ──────────────────────────────────────
        Button(
            onClick        = onBackClick,
            modifier       = Modifier
                .align(Alignment.TopStart)
                .padding(top = 100.dp, start = 16.dp)
                .width(56.dp)
                .height(44.dp),
            shape          = RoundedCornerShape(12.dp),
            colors         = ButtonDefaults.buttonColors(containerColor = ArrowBg),
            contentPadding = PaddingValues(0.dp)
        ) {
            Icon(
                imageVector        = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint               = White,
                modifier           = Modifier.size(28.dp)
            )
        }

        // ── Title "CATEGORIES" — pixel style matching Login ───────────────────
        Box(
            modifier         = Modifier
                .fillMaxWidth()
                .padding(top = 180.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            Text(
                text          = "CATEGORIES",
                fontSize      = 36.sp,
                fontWeight    = FontWeight.ExtraBold,
                fontFamily    = PressStart2P,
                color         = White,
                letterSpacing = 4.sp,
                modifier      = Modifier
                    .border(3.dp, White, RoundedCornerShape(4.dp))
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            )
        }

        // ── Category buttons — bottom-center ──────────────────────────────────
        Column(
            modifier            = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(start = 32.dp, end = 32.dp, bottom = 250.dp),
            verticalArrangement = Arrangement.spacedBy(30.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // ANIMALS ──────────────────────────────────────────────────────────
            Button(
                onClick        = onAnimalsClick,
                modifier       = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .border(3.dp, AnimalsGreenBorder, RoundedCornerShape(16.dp)),
                shape          = RoundedCornerShape(16.dp),
                colors         = ButtonDefaults.buttonColors(containerColor = AnimalsGreen),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(
                    text          = "ANIMALS",
                    fontFamily    = PressStart2P,
                    fontWeight    = FontWeight.ExtraBold,
                    fontSize      = 22.sp,
                    letterSpacing = 2.sp,
                    color         = AnimalsGreenDark
                )
            }

            // COUNTRY ──────────────────────────────────────────────────────────
            Button(
                onClick        = onCountryClick,
                modifier       = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .border(3.dp, CountryBlueBorder, RoundedCornerShape(16.dp)),
                shape          = RoundedCornerShape(16.dp),
                colors         = ButtonDefaults.buttonColors(containerColor = CountryBlue),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(
                    text          = "COUNTRY",
                    fontFamily    = PressStart2P,
                    fontWeight    = FontWeight.ExtraBold,
                    fontSize      = 22.sp,
                    letterSpacing = 2.sp,
                    color         = CountryBlueDark
                )
            }

            // FOODS ────────────────────────────────────────────────────────────
            Button(
                onClick        = onFoodsClick,
                modifier       = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .border(3.dp, FoodsPinkBorder, RoundedCornerShape(16.dp)),
                shape          = RoundedCornerShape(16.dp),
                colors         = ButtonDefaults.buttonColors(containerColor = FoodsPink),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(
                    text          = "FOODS",
                    fontFamily    = PressStart2P,
                    fontWeight    = FontWeight.ExtraBold,
                    fontSize      = 22.sp,
                    letterSpacing = 2.sp,
                    color         = FoodsPinkDark
                )
            }
        }
    }
}

// ── Preview ───────────────────────────────────────────────────────────────────
@Preview(showBackground = true, widthDp = 380, heightDp = 820)
@Composable
fun CategoryScreenPreview() {
    CategoryScreen(
        onBackClick    = {},
        onAnimalsClick = {},
        onCountryClick = {},
        onFoodsClick   = {}
    )
}