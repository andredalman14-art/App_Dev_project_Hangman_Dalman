package com.dalman.hanggman

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.dalman.hanggman.screen.GameScreen
import com.google.firebase.auth.FirebaseAuth

class GameActivity : ComponentActivity() {

    private val gameManager = GameManager()

    private var word by mutableStateOf("")
    private var guessed by mutableStateOf(setOf<Char>())
    private var wrongGuessed by mutableStateOf(setOf<Char>())
    private var wrongGuesses by mutableStateOf(0)
    private var round by mutableStateOf(1)
    private var bestRound by mutableStateOf(1)
    private var gameState by mutableStateOf(GameState.State.PLAYING)
    private var hangmanDrawable by mutableStateOf(R.drawable.game0)
    private var currentCategory = GameConstants.Category.RANDOM

    // Best round is saved separately for each signed-in user.
    private fun bestRoundPrefsName(): String? {
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return null
        return "hanggman_best_round_prefs_$uid"
    }

    private fun bestRoundKey(category: GameConstants.Category): String {
        return "best_round_${category.name}"
    }

    private fun loadBestRound(): Int {
        val prefsName = bestRoundPrefsName() ?: return 1
        return getSharedPreferences(prefsName, MODE_PRIVATE)
            .getInt(bestRoundKey(currentCategory), 1)
    }

    private fun saveBestRound(value: Int) {
        val prefsName = bestRoundPrefsName() ?: return
        getSharedPreferences(prefsName, MODE_PRIVATE)
            .edit()
            .putInt(bestRoundKey(currentCategory), value)
            .apply()
    }

    // Copies GameManager values into Compose state so the UI refreshes.
    private fun syncState() {
        word = gameManager.word
        guessed = gameManager.guessed.toSet()
        wrongGuessed = gameManager.wrongGuessed.toSet()
        wrongGuesses = gameManager.tries
        gameState = gameManager.state
        hangmanDrawable = gameManager.getHangmanDrawable()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // The selected category decides which word list starts the round.
        val categoryName = intent.getStringExtra("CATEGORY") ?: "RANDOM"
        currentCategory = GameConstants.Category.valueOf(categoryName)
        bestRound = loadBestRound()

        // Start the first round before showing the game screen.
        gameManager.startGame(currentCategory)
        syncState()

        setContent {
            GameScreen(
                word = word,
                guessedLetters = guessed,
                wrongGuessedLetters = wrongGuessed,
                wrongGuesses = wrongGuesses,
                hangmanDrawable = hangmanDrawable,
                round = round,
                bestRound = bestRound,
                gameState = gameState,
                onLetterClick = { letter ->
                    // Each guess updates word progress, mistakes, and win/loss state.
                    gameManager.guess(letter)
                    syncState()
                },
                onHintClick = {
                    // Hints reveal hidden letters, limited to two per round.
                    if (gameManager.hintsUsed >= gameManager.maxHints) {
                        Toast.makeText(this, "No hints left", Toast.LENGTH_SHORT).show()
                    } else {
                        gameManager.useHint()
                        syncState()
                    }
                },
                onPlayAgainClick = {
                    // Play again restarts the same category from round one.
                    round = 1
                    gameManager.startGame(currentCategory)
                    syncState()
                },
                onNextRoundClick = {
                    // Winning can continue to the next round and save a new best round.
                    round++

                    if (round > bestRound) {
                        bestRound = round
                        saveBestRound(bestRound)
                    }

                    gameManager.startGame(currentCategory)
                    syncState()
                },
                onBackClick = {
                    finish()
                }
            )
        }
    }
}
