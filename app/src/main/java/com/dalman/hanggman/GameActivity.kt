package com.dalman.hanggman

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.dalman.hanggman.screen.GameScreen

class GameActivity : ComponentActivity() {

    private val gameManager = GameManager()

    // ── Compose-observable state ──────────────────────────────────────────────
    private var word                by mutableStateOf("")
    private var guessed             by mutableStateOf(setOf<Char>()) // ALL — reveals word
    private var wrongGuessed        by mutableStateOf(setOf<Char>()) // WRONG — Letters used
    private var wrongGuesses        by mutableStateOf(0)
    private var round               by mutableStateOf(1)
    private var bestRound           by mutableStateOf(1)
    private var gameState           by mutableStateOf(GameState.State.PLAYING)
    private var hangmanDrawable     by mutableStateOf(R.drawable.game0)

    // ── Keep track of the category so NEXT ROUND / PLAY AGAIN reuses it ───────
    private var currentCategory     = GameConstants.Category.RANDOM

    // ── Push GameManager values into Compose state ────────────────────────────
    private fun syncState() {
        word            = gameManager.word
        guessed         = gameManager.guessed.toSet()
        wrongGuessed    = gameManager.wrongGuessed.toSet()
        wrongGuesses    = gameManager.tries
        gameState       = gameManager.state
        hangmanDrawable = gameManager.getHangmanDrawable()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ── Read the category selected by the user in CategoryScreen ──────────
        // CategoryScreen passes "ANIMALS", "COUNTRY", or "FOOD" via Intent extra.
        // If nothing is passed (e.g. launched directly), falls back to RANDOM.
        val categoryName = intent.getStringExtra("CATEGORY") ?: "RANDOM"
        currentCategory  = GameConstants.Category.valueOf(categoryName)

        // Start the first round using the selected category word list
        gameManager.startGame(currentCategory)
        syncState()

        setContent {
            GameScreen(
                word                = word,
                guessedLetters      = guessed,      // reveals correct letters on underline
                wrongGuessedLetters = wrongGuessed, // shown in "Letters used"
                wrongGuesses        = wrongGuesses,
                hangmanDrawable     = hangmanDrawable,
                round               = round,
                bestRound           = bestRound,
                gameState           = gameState,

                onLetterClick = { letter ->
                    gameManager.guess(letter)
                    syncState()
                },

                // PLAY AGAIN — reset round, restart with same category
                onPlayAgainClick = {
                    round = 1
                    gameManager.startGame(currentCategory)
                    syncState()
                },

                // NEXT ROUND — increment round, continue with same category
                onNextRoundClick = {
                    round++
                    if (round > bestRound) bestRound = round
                    gameManager.startGame(currentCategory)
                    syncState()
                },

                onBackClick = {
                    finish() // returns to CategoryScreen
                }
            )
        }
    }
}