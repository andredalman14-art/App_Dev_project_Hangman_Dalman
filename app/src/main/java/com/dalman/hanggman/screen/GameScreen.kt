package com.dalman.hanggman.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dalman.hanggman.GameState
import com.dalman.hanggman.R
import com.dalman.hanggman.ui.theme.PressStart2P
import androidx.compose.material.icons.filled.Lightbulb

private val GameTeal = Color(0xFF4CC9D4)
private val GameTealDark = Color(0xFF2A9BA5)
private val GameWhite = Color.White
private val GameBlack = Color.Black
private val GameRed = Color(0xFFFF4444)
private val GameGreen = Color(0xFF00CC44)
private val OverlayDark = Color(0xCC1A1A2E)
private val OverlayMed = Color(0x991A1A2E)

private val keyboardRows = listOf(
    listOf('A', 'B', 'C', 'D', 'E', 'F'),
    listOf('G', 'H', 'I', 'J', 'K', 'L'),
    listOf('M', 'N', 'O', 'P', 'Q', 'R'),
    listOf('S', 'T', 'U', 'V', 'W', 'X'),
    listOf('Y', 'Z')
)

@Composable
fun GameScreen(
    word: String,
    guessedLetters: Set<Char>,
    wrongGuessedLetters: Set<Char>,
    wrongGuesses: Int,
    hangmanDrawable: Int,
    round: Int,
    bestRound: Int,
    gameState: GameState.State,
    onLetterClick: (Char) -> Unit,
    onHintClick: () -> Unit,
    onPlayAgainClick: () -> Unit,
    onNextRoundClick: () -> Unit,
    onBackClick: () -> Unit
) {
    val adaptive = rememberAdaptiveUi()

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.background_game),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = if (adaptive.isSmallPhone) 10.dp else 16.dp)
                .padding(
                    top = if (adaptive.isSmallPhone) 24.dp else 48.dp,
                    bottom = 24.dp
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(OverlayDark)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = GameWhite,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    RoundPill(label = "ROUND", value = "$round")
                    RoundPill(label = "BEST", value = "$bestRound")
                }
            }

            Spacer(modifier = Modifier.height(if (adaptive.isSmallPhone) 14.dp else 24.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(if (adaptive.isSmallPhone) 165.dp else 220.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xF0FFFFFF)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = hangmanDrawable),
                    contentDescription = "Hangman stage $wrongGuesses",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .height(if (adaptive.isSmallPhone) 150.dp else 200.dp)
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                )
            }

            Spacer(modifier = Modifier.height(if (adaptive.isSmallPhone) 14.dp else 24.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(if (adaptive.isSmallPhone) 6.dp else 10.dp),
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(OverlayMed)
                    .padding(
                        horizontal = if (adaptive.isSmallPhone) 12.dp else 20.dp,
                        vertical = if (adaptive.isSmallPhone) 10.dp else 14.dp
                    )
            ) {
                word.forEach { letter ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = if (letter in guessedLetters) letter.toString() else " ",
                            fontSize = if (adaptive.isSmallPhone) 18.sp else 26.sp,
                            fontFamily = PressStart2P,
                            fontWeight = FontWeight.ExtraBold,
                            color = GameWhite
                        )

                        Spacer(modifier = Modifier.height(2.dp))

                        Box(
                            modifier = Modifier
                                .width(if (adaptive.isSmallPhone) 16.dp else 22.dp)
                                .height(3.dp)
                                .background(GameWhite)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            if (wrongGuessedLetters.isNotEmpty()) {
                Text(
                    text = "Wrong: ${wrongGuessedLetters.sortedBy { it }.joinToString(" ")}",
                    fontSize = 13.sp,
                    fontFamily = PressStart2P,
                    fontWeight = FontWeight.Bold,
                    color = GameWhite.copy(alpha = 0.85f),
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(OverlayMed)
                        .padding(horizontal = 14.dp, vertical = 6.dp)
                )
            }

            Spacer(modifier = Modifier.height(if (adaptive.isSmallPhone) 10.dp else 16.dp))

            when (gameState) {
                GameState.State.LOST -> {
                    GameResultPanel(
                        title = "YOU DIED!!",
                        titleColor = GameRed,
                        buttonText = "PLAY AGAIN",
                        onButtonClick = onPlayAgainClick,
                        adaptive = adaptive
                    ) {
                        Text(
                            text = "The word was:  $word",
                            fontFamily = PressStart2P,
                            fontSize = if (adaptive.isSmallPhone) 12.sp else 15.sp,
                            color = GameWhite,
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }

                GameState.State.WON -> {
                    GameResultPanel(
                        title = "WELL DONE!",
                        titleColor = GameGreen,
                        buttonText = "NEXT ROUND",
                        onButtonClick = onNextRoundClick,
                        adaptive = adaptive
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                }

                GameState.State.PLAYING -> Unit
            }

            if (gameState == GameState.State.PLAYING) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(OverlayDark)
                        .padding(if (adaptive.isSmallPhone) 8.dp else 12.dp),
                    verticalArrangement = Arrangement.spacedBy(if (adaptive.isSmallPhone) 6.dp else 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    keyboardRows.forEach { row ->
                        Row(horizontalArrangement = Arrangement.spacedBy(if (adaptive.isSmallPhone) 5.dp else 8.dp)) {
                            row.forEach { letter ->
                                val isUsed = letter in guessedLetters
                                val isWrong = letter in wrongGuessedLetters
                                val enabled = !isUsed && gameState == GameState.State.PLAYING

                                Button(
                                    onClick = { onLetterClick(letter) },
                                    enabled = enabled,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (isWrong) GameTealDark else GameTeal,
                                        disabledContainerColor = if (isWrong) {
                                            GameTealDark
                                        } else {
                                            GameTeal.copy(alpha = 0.5f)
                                        }
                                    ),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.size(
                                        width = if (adaptive.isSmallPhone) 38.dp else 46.dp,
                                        height = if (adaptive.isSmallPhone) 38.dp else 46.dp
                                    ),
                                    contentPadding = PaddingValues(0.dp)
                                ) {
                                    Text(
                                        text = letter.toString(),
                                        fontFamily = PressStart2P,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = if (adaptive.isSmallPhone) 15.sp else 20.sp,
                                        color = GameBlack
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        if (gameState == GameState.State.PLAYING) {
    IconButton(
                onClick = onHintClick,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = if (adaptive.isSmallPhone) 8.dp else 12.dp)
                    .size(if (adaptive.isSmallPhone) 44.dp else 50.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(GameTeal)
            ) {
                Icon(
                    imageVector = Icons.Filled.Lightbulb,
                    contentDescription = "Hint",
                    tint = Color.Yellow,
                    modifier = Modifier.size(if (adaptive.isSmallPhone) 24.dp else 28.dp)
                )
            }
        }
    }
}

@Composable
private fun GameResultPanel(
    title: String,
    titleColor: Color,
    buttonText: String,
    onButtonClick: () -> Unit,
    adaptive: AdaptiveUi,
    extraContent: @Composable (() -> Unit)? = null
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(OverlayDark)
            .padding(if (adaptive.isSmallPhone) 14.dp else 20.dp)
    ) {
        Text(
            text = title,
            fontFamily = PressStart2P,
            fontWeight = FontWeight.ExtraBold,
            fontSize = if (adaptive.isSmallPhone) 20.sp else 28.sp,
            color = titleColor,
            textAlign = TextAlign.Center
        )

        extraContent?.let {
            Spacer(modifier = Modifier.height(8.dp))
            it()
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onButtonClick,
            colors = ButtonDefaults.buttonColors(containerColor = GameTeal),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(adaptive.buttonHeight)
        ) {
            Text(
                text = buttonText,
                fontFamily = PressStart2P,
                fontWeight = FontWeight.ExtraBold,
                fontSize = if (adaptive.isSmallPhone) 14.sp else 18.sp,
                color = GameBlack
            )
        }
    }
}

@Composable
private fun RoundPill(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(OverlayDark)
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = label,
            fontFamily = PressStart2P,
            fontWeight = FontWeight.Bold,
            fontSize = 11.sp,
            color = GameWhite.copy(alpha = 0.7f)
        )

        Text(
            text = value,
            fontFamily = PressStart2P,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 13.sp,
            color = GameTeal
        )
    }
}

@Preview(showBackground = true, widthDp = 380, heightDp = 820)
@Composable
fun GameScreenPreview() {
    GameScreen(
        word = "ZEBRA",
        guessedLetters = setOf('E', 'R', 'C', 'H', 'L', 'N', 'P', 'V', 'W'),
        wrongGuessedLetters = setOf('C', 'H', 'L', 'N', 'P', 'V', 'W'),
        wrongGuesses = 6,
        hangmanDrawable = R.drawable.game2,
        round = 1,
        bestRound = 1,
        gameState = GameState.State.LOST,
        onLetterClick = {},
        onHintClick = {},
        onPlayAgainClick = {},
        onNextRoundClick = {},
        onBackClick = {}
    )
}
