package com.dalman.hanggman.screen

import android.annotation.SuppressLint
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

// ─────────────────────────────────────────────────────────────────
//  COLORS  (match your deep-navy app palette)
// ─────────────────────────────────────────────────────────────────
private val NavyDeep      = Color(0xFF0D1B3E)
private val NavyMid       = Color(0xFF132040)
private val NavyLight     = Color(0xFF1E3160)
private val RopeGold      = Color(0xFFD4A85A)
private val RopeDark      = Color(0xFFA07840)
private val ChalkWhite    = Color(0xFFF0EDE6)
private val ChalkDim      = Color(0xFFB8C4D4)
private val DangerRed     = Color(0xFFD94040)
private val GlowBlue      = Color(0xFF4A8FE8)

/**
 * Custom Animated Splash Screen.
 * Logic: Sequences multiple animations (Gallows -> Stickman -> Title -> Dashes)
 * before navigating to the next screen.
 */
@SuppressLint("UseOfNonLambdaOffsetOverload")
@Composable
fun HangmanSplashScreen(
    onSplashFinished: () -> Unit
) {
    // ── timeline flags ──────────────────────────────────────────
    // Tracks the visibility state of each UI component for staggered entry
    var showGallows   by remember { mutableStateOf(false) }
    var showStickman  by remember { mutableStateOf(false) }
    var showTitle     by remember { mutableStateOf(false) }
    var showDashes    by remember { mutableStateOf(false) }
    var showParticles by remember { mutableStateOf(false) }

    // Coroutine to handle the timing of components appearing one after another
    LaunchedEffect(Unit) {
        delay(200);  showGallows   = true
        delay(600);  showStickman  = true
        delay(400);  showTitle     = true
        delay(300);  showDashes    = true
        delay(200);  showParticles = true
        delay(3300); onSplashFinished() // Total duration: 5 seconds
    }

    // ── ambient slow-rotate for background particles ─────────────
    // Perpetual rotation for background decorative elements
    val infiniteTransition = rememberInfiniteTransition(label = "ambient")
    val bgRotation by infiniteTransition.animateFloat(
        initialValue = 0f, targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(30_000, easing = LinearEasing)),
        label = "bgRot"
    )

    // ── rope swing ───────────────────────────────────────────────
    // Subtle swinging motion for the stickman on the gallows
    val swingAngle by infiniteTransition.animateFloat(
        initialValue = -6f, targetValue = 6f,
        animationSpec = infiniteRepeatable(
            tween(1800, easing = FastOutSlowInEasing),
            RepeatMode.Reverse
        ),
        label = "swing"
    )

    // ── title pulse glow ─────────────────────────────────────────
    // Pulsating alpha for the background glow of the "HANGMAN" text
    val titleGlow by infiniteTransition.animateFloat(
        initialValue = 0.6f, targetValue = 1f,
        animationSpec = infiniteRepeatable(
            tween(1200, easing = FastOutSlowInEasing),
            RepeatMode.Reverse
        ),
        label = "glow"
    )

    // ── entry animations ─────────────────────────────────────────
    // Smooth transitions for alpha and scale when components first appear
    val gallowsAlpha  by animateFloatAsState(if (showGallows)  1f else 0f, tween(500), label = "ga")
    val gallowsScale  by animateFloatAsState(if (showGallows)  1f else 0.7f, spring(dampingRatio = Spring.DampingRatioMediumBouncy), label = "gs")
    val stickAlpha    by animateFloatAsState(if (showStickman) 1f else 0f, tween(400), label = "sa")
    val titleAlpha    by animateFloatAsState(if (showTitle)    1f else 0f, tween(600), label = "ta")
    val titleOffset   by animateFloatAsState(if (showTitle)    0f else 40f, spring(dampingRatio = Spring.DampingRatioMediumBouncy), label = "to")
    val dashesAlpha   by animateFloatAsState(if (showDashes)   1f else 0f, tween(500), label = "da")

    // ── layout ───────────────────────────────────────────────────
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(NavyLight, NavyMid, NavyDeep),
                    center = Offset(0.5f, 0.35f),
                    radius = 1200f
                )
            ),
        contentAlignment = Alignment.Center
    ) {

        // ── background decorative particles ──────────────────────
        // Draws ambient glowing circles and X marks in the background
        if (showParticles) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawAmbientParticles(bgRotation)
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // ── GALLOWS + STICKMAN ────────────────────────────────
            // Custom drawn gallows with a swinging stickman animation
            Box(
                modifier = Modifier
                    .size(260.dp, 300.dp)
                    .alpha(gallowsAlpha)
                    .scale(gallowsScale),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    // Draw wooden gallows structure
                    drawGallows()
                    // Draw stickman with rotation applied at the rope pivot point
                    if (showStickman) {
                        withTransform({
                            rotate(
                                degrees = swingAngle,
                                pivot = Offset(size.width * 0.615f, size.height * 0.075f)
                            )
                        }) {
                            drawStickman(alpha = stickAlpha)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // ── TITLE ─────────────────────────────────────────────
            // Game title with a pulsating glow effect
            Box(modifier = Modifier.alpha(titleAlpha).offset(y = titleOffset.dp)) {
                // glow layer (behind text)
                Text(
                    text = "HANGMAN",
                    fontFamily = FontFamily.Serif,
                    fontWeight   = FontWeight.Black,
                    fontSize     = 52.sp,
                    color        = GlowBlue.copy(alpha = 0.35f * titleGlow),
                    letterSpacing = 6.sp,
                    modifier     = Modifier.offset(x = 2.dp, y = 2.dp)
                )
                // main text layer
                Text(
                    text = "HANGMAN",
                    fontFamily   = FontFamily.Serif,
                    fontWeight   = FontWeight.Black,
                    fontSize     = 52.sp,
                    color        = ChalkWhite,
                    letterSpacing = 6.sp
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ── DASHES ────────────────────────────────────────────
            // Represents the hidden word blanks appearing with a stagger effect
            AnimatedDashes(visible = showDashes, alpha = dashesAlpha)

            Spacer(modifier = Modifier.height(48.dp))

            // ── LOADING DOTS ──────────────────────────────────────
            // Three-dot indicator showing the app is preparing
            LoadingDots()
        }
    }
}

/**
 * Draws the wooden gallows using basic Canvas primitive shapes.
 */
private fun DrawScope.drawGallows() {
    val w = size.width
    val h = size.height

    // vertical post (dark shadow and main highlight)
    drawLine(RopeDark, Offset(w * 0.28f, h * 0.92f), Offset(w * 0.28f, h * 0.06f), strokeWidth = 22f, cap = StrokeCap.Round)
    drawLine(RopeGold, Offset(w * 0.25f, h * 0.92f), Offset(w * 0.25f, h * 0.06f), strokeWidth = 16f, cap = StrokeCap.Round)

    // horizontal beam
    drawLine(RopeDark, Offset(w * 0.24f, h * 0.07f), Offset(w * 0.68f, h * 0.07f), strokeWidth = 22f, cap = StrokeCap.Round)
    drawLine(RopeGold, Offset(w * 0.23f, h * 0.06f), Offset(w * 0.67f, h * 0.06f), strokeWidth = 16f, cap = StrokeCap.Round)

    // diagonal brace
    drawLine(RopeDark, Offset(w * 0.28f, h * 0.22f), Offset(w * 0.50f, h * 0.07f), strokeWidth = 16f, cap = StrokeCap.Round)
    drawLine(RopeGold, Offset(w * 0.26f, h * 0.21f), Offset(w * 0.48f, h * 0.06f), strokeWidth = 10f, cap = StrokeCap.Round)

    // base platform
    drawLine(RopeDark, Offset(w * 0.10f, h * 0.93f), Offset(w * 0.46f, h * 0.93f), strokeWidth = 28f, cap = StrokeCap.Round)
    drawLine(RopeGold, Offset(w * 0.10f, h * 0.92f), Offset(w * 0.46f, h * 0.92f), strokeWidth = 20f, cap = StrokeCap.Round)

    // multi-threaded rope detail
    val ropeColors = listOf(RopeGold, RopeDark, RopeGold, RopeDark, RopeGold)
    ropeColors.forEachIndexed { i, color ->
        drawLine(
            color,
            Offset(w * 0.615f + i * 0.5f, h * 0.065f),
            Offset(w * 0.615f + i * 0.5f, h * 0.185f),
            strokeWidth = if (i % 2 == 0) 4f else 2.5f
        )
    }
}

/**
 * Draws the sad stickman figure with facial features.
 */
private fun DrawScope.drawStickman(alpha: Float) {
    val w = size.width
    val h = size.height
    val cx = w * 0.615f
    val headY = h * 0.26f
    val headR = h * 0.075f
    val chalk = ChalkWhite.copy(alpha = alpha)

    // head circle
    drawCircle(chalk, radius = headR, center = Offset(cx, headY), style = Stroke(width = 5f))

    // sad face eyes
    val eyeY = headY - headR * 0.15f
    drawCircle(chalk.copy(alpha = alpha * 0.9f), radius = 3f, center = Offset(cx - headR * 0.35f, eyeY))
    drawCircle(chalk.copy(alpha = alpha * 0.9f), radius = 3f, center = Offset(cx + headR * 0.35f, eyeY))

    // frowning mouth path
    val mouthPath = Path().apply {
        moveTo(cx - headR * 0.3f, headY + headR * 0.35f)
        quadraticBezierTo(cx, headY + headR * 0.15f, cx + headR * 0.3f, headY + headR * 0.35f)
    }
    this.drawPath(mouthPath, chalk, style = Stroke(width = 3f, cap = StrokeCap.Round))

    val bodyTop = headY + headR
    val bodyBot = bodyTop + headR * 2.4f

    // body line
    drawLine(chalk, Offset(cx, bodyTop), Offset(cx, bodyBot), strokeWidth = 5f)

    // arms lines
    drawLine(chalk, Offset(cx, bodyTop + headR * 0.6f), Offset(cx - headR * 1.1f, bodyTop + headR * 1.5f), strokeWidth = 5f, cap = StrokeCap.Round)
    drawLine(chalk, Offset(cx, bodyTop + headR * 0.6f), Offset(cx + headR * 1.1f, bodyTop + headR * 1.5f), strokeWidth = 5f, cap = StrokeCap.Round)

    // legs lines
    drawLine(chalk, Offset(cx, bodyBot), Offset(cx - headR * 0.9f, bodyBot + headR * 1.4f), strokeWidth = 5f, cap = StrokeCap.Round)
    drawLine(chalk, Offset(cx, bodyBot), Offset(cx + headR * 0.9f, bodyBot + headR * 1.4f), strokeWidth = 5f, cap = StrokeCap.Round)
}

/**
 * Draws floating, oscillating particles in the background for atmospheric effect.
 */
private fun DrawScope.drawAmbientParticles(rotation: Float) {
    val particles = listOf(
        Triple(0.12f, 0.18f, 6f),  Triple(0.85f, 0.12f, 4f),
        Triple(0.92f, 0.55f, 8f),  Triple(0.08f, 0.72f, 5f),
        Triple(0.75f, 0.88f, 6f),  Triple(0.45f, 0.05f, 3f),
        Triple(0.60f, 0.95f, 7f),  Triple(0.22f, 0.42f, 4f),
        Triple(0.88f, 0.30f, 5f),  Triple(0.33f, 0.80f, 6f),
    )
    particles.forEachIndexed { i, (xf, yf, r) ->
        val phase = (rotation + i * 36f) % 360f
        val osc = (Math.sin(Math.toRadians(phase.toDouble())) * 0.3f + 0.15f).toFloat()
        drawCircle(
            color  = GlowBlue.run { copy(alpha = osc) },
            radius = r,
            center = Offset(size.width * xf, size.height * yf)
        )
        // Draw cross marks on every third particle
        if (i % 3 == 0) {
            drawLine(
                DangerRed.copy(alpha = osc * 0.7f),
                Offset(size.width * xf - r, size.height * yf - r),
                Offset(size.width * xf + r, size.height * yf + r),
                strokeWidth = 2f
            )
            drawLine(
                DangerRed.copy(alpha = osc * 0.7f),
                Offset(size.width * xf + r, size.height * yf - r),
                Offset(size.width * xf - r, size.height * yf + r),
                strokeWidth = 2f
            )
        }
    }
}

/**
 * Renders the word blanks (dashes) with a staggered entry animation.
 */
@Composable
private fun AnimatedDashes(visible: Boolean, alpha: Float) {
    val dashCount = 8
    val staggered = remember { List(dashCount) { Animatable(0f) } }

    LaunchedEffect(visible) {
        if (visible) {
            staggered.forEachIndexed { i, anim ->
                delay(i * 80L) // Stagger effect
                anim.animateTo(1f, spring(dampingRatio = Spring.DampingRatioLowBouncy))
            }
        }
    }

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.alpha(alpha)
    ) {
        staggered.forEach { anim ->
            Box(
                modifier = Modifier
                    .width(28.dp)
                    .height(3.dp)
                    .scale(scaleX = anim.value, scaleY = 1f)
                    .background(
                        Brush.horizontalGradient(listOf(ChalkDim, ChalkWhite, ChalkDim))
                    )
            )
        }
    }
}

/**
 * Renders three pulsating dots at the bottom to indicate loading activity.
 */
@Composable
private fun LoadingDots() {
    val infiniteTransition = rememberInfiniteTransition(label = "dots")
    val dots = List(3) { index ->
        infiniteTransition.animateFloat(
            initialValue = 0.2f, targetValue = 1f,
            animationSpec = infiniteRepeatable(
                tween(600, easing = FastOutSlowInEasing, delayMillis = index * 200),
                RepeatMode.Reverse
            ),
            label = "dot$index"
        )
    }

    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        dots.forEach { anim ->
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .scale(anim.value)
                    .background(
                        GlowBlue.copy(alpha = anim.value),
                        shape = androidx.compose.foundation.shape.CircleShape
                    )
            )
        }
    }
}
