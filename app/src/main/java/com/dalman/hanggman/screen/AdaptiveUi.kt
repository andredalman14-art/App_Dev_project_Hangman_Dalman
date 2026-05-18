package com.dalman.hanggman.screen

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.min

/**
 * Data class to hold adaptive UI parameters for consistent rendering across different screen sizes.
 */
data class AdaptiveUi(
    val scale: Float,
    val horizontalPadding: Dp,
    val screenTopPadding: Dp,
    val screenBottomPadding: Dp,
    val buttonHeight: Dp,
    val fieldHeight: Dp,
    val titleSize: TextUnit,
    val headingSize: TextUnit,
    val bodySize: TextUnit,
    val buttonTextSize: TextUnit,
    val isSmallPhone: Boolean
)

/**
 * A Composable function that calculates and remembers UI scaling parameters based on the current screen configuration.
 * It provides values for padding, heights, and text sizes that adapt to the device's screen size.
 */
@Composable
fun rememberAdaptiveUi(): AdaptiveUi {
    val configuration = LocalConfiguration.current
    val width = configuration.screenWidthDp
    val height = configuration.screenHeightDp
    val shortestSide = min(width, height)

    // Calculate a scale factor based on a standard 380dp width
    val scale = (shortestSide / 380f).coerceIn(0.82f, 1.12f)
    val isSmallPhone = width < 360 || height < 700

    // Helper functions to apply scaling to DP and SP values
    fun dp(value: Float) = (value * scale).dp
    fun sp(value: Float) = (value * scale).sp

    return AdaptiveUi(
        scale = scale,
        horizontalPadding = dp(if (isSmallPhone) 22f else 32f),
        screenTopPadding = dp(if (isSmallPhone) 32f else 60f),
        screenBottomPadding = dp(if (isSmallPhone) 24f else 60f),
        buttonHeight = dp(if (isSmallPhone) 46f else 52f),
        fieldHeight = dp(if (isSmallPhone) 50f else 56f),
        titleSize = sp(if (isSmallPhone) 30f else 36f),
        headingSize = sp(if (isSmallPhone) 24f else 30f),
        bodySize = sp(if (isSmallPhone) 13f else 15f),
        buttonTextSize = sp(if (isSmallPhone) 15f else 18f),
        isSmallPhone = isSmallPhone
    )
}
