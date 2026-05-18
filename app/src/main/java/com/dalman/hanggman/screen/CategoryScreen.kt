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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dalman.hanggman.R
import com.dalman.hanggman.ui.theme.PressStart2P

private val AnimalsGreen = Color(0xFF90EE90)
private val AnimalsGreenDark = Color(0xFF2D6A2D)
private val AnimalsGreenBorder = Color(0xFF5DBB5D)

private val CountryBlue = Color(0xFFB0C4DE)
private val CountryBlueDark = Color(0xFF1A3A6B)
private val CountryBlueBorder = Color(0xFF7A9CC4)

private val FoodsPink = Color(0xFFFFB6C1)
private val FoodsPinkDark = Color(0xFF8B1A2A)
private val FoodsPinkBorder = Color(0xFFFF2F2F)

private val ArrowBg = Color(0xFF061432)
private val White = Color.White

/**
 * Category selection screen for the Hanggman game.
 * Provides options for different word categories: ANIMALS, COUNTRY, and FOODS.
 * Uses an adaptive UI to ensure consistent rendering across different screen sizes.
 */
@Composable
fun CategoryScreen(
    onBackClick: () -> Unit,
    onAnimalsClick: () -> Unit,
    onCountryClick: () -> Unit,
    onFoodsClick: () -> Unit
) {
    val adaptive = rememberAdaptiveUi()

    Box(modifier = Modifier.fillMaxSize()) {
        // Full-screen background image: Sets the visual theme of the screen
        Image(
            painter = painterResource(id = R.drawable.background_game),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Back button: Allows the user to return to the previous screen (Menu)
        Button(
            onClick = onBackClick,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(top = if (adaptive.isSmallPhone) 42.dp else 56.dp, start = 4.dp)
                .width(if (adaptive.isSmallPhone) 42.dp else 50.dp)
                .height(if (adaptive.isSmallPhone) 30.dp else 36.dp),
            shape = RoundedCornerShape(3.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ArrowBg),
            contentPadding = PaddingValues(0.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = White,
                modifier = Modifier.size(if (adaptive.isSmallPhone) 22.dp else 26.dp)
            )
        }

        // Screen title text is preserved; only its pixel styling and placement are adjusted.
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = if (adaptive.isSmallPhone) 102.dp else 140.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            PixelCategoryTitle(
                text = "CATEGORIES",
                fontSize = if (adaptive.isSmallPhone) 19.sp else 27.sp
            )
        }

        // Category selection container: Holds buttons for ANIMALS, COUNTRY, and FOODS
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth()
                .padding(
                    start = adaptive.horizontalPadding,
                    end = adaptive.horizontalPadding,
                    top = if (adaptive.isSmallPhone) 100.dp else 130.dp
                ),
            verticalArrangement = Arrangement.spacedBy(if (adaptive.isSmallPhone) 30.dp else 38.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Animal Category: Selects words related to the animal kingdom
            CategoryButton(
                text = "ANIMALS",
                backgroundColor = AnimalsGreen,
                borderColor = AnimalsGreenBorder,
                textColor = AnimalsGreenDark,
                onClick = onAnimalsClick
            )

            // Country Category: Selects words of various countries
            CategoryButton(
                text = "COUNTRY",
                backgroundColor = CountryBlue,
                borderColor = CountryBlueBorder,
                textColor = CountryBlueDark,
                onClick = onCountryClick
            )

            // Foods Category: Selects words related to food and cuisine
            CategoryButton(
                text = "FOODS",
                backgroundColor = FoodsPink,
                borderColor = FoodsPinkBorder,
                textColor = FoodsPinkDark,
                onClick = onFoodsClick
            )
        }
    }
}

/**
 * Reusable button component for categories with custom styling.
 */
@Composable
private fun CategoryButton(
    text: String,
    backgroundColor: Color,
    borderColor: Color,
    textColor: Color,
    onClick: () -> Unit
) {
    val adaptive = rememberAdaptiveUi()

    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(if (adaptive.isSmallPhone) 64.dp else 76.dp)
            .border(2.dp, borderColor, RoundedCornerShape(7.dp)),
        shape = RoundedCornerShape(7.dp),
        colors = ButtonDefaults.buttonColors(containerColor = backgroundColor),
        contentPadding = PaddingValues(0.dp)
    ) {
        Text(
            text = text,
            fontFamily = PressStart2P,
            fontWeight = FontWeight.ExtraBold,
            fontSize = if (adaptive.isSmallPhone) 18.sp else 23.sp,
            letterSpacing = 1.sp,
            textAlign = TextAlign.Center,
            color = textColor
        )
    }
}

@Composable
private fun PixelCategoryTitle(
    text: String,
    fontSize: androidx.compose.ui.unit.TextUnit
) {
    Box(contentAlignment = Alignment.Center) {
        Text(
            text = text,
            fontSize = fontSize,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = PressStart2P,
            color = Color.Black,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(start = 3.dp, top = 3.dp)
        )

        Text(
            text = text,
            fontSize = fontSize,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = PressStart2P,
            color = White,
            letterSpacing = 1.sp,
            style = TextStyle(
                shadow = Shadow(
                    color = Color.Black,
                    offset = Offset(3f, 3f),
                    blurRadius = 0f
                )
            )
        )
    }
}

@Preview(showBackground = true, widthDp = 380, heightDp = 820)
@Composable
fun CategoryScreenPreview() {
    CategoryScreen(
        onBackClick = {},
        onAnimalsClick = {},
        onCountryClick = {},
        onFoodsClick = {}
    )
}
