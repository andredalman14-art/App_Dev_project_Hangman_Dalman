package com.dalman.hanggman

class GameManager {

    // ── internal so GameActivity (same module) can read directly ──────────────
    internal var word         = ""
    internal val guessed      = mutableSetOf<Char>() // ALL guessed — prevents re-guessing
    internal val wrongGuessed = mutableSetOf<Char>() // WRONG only — shown in "Letters used"
    internal var tries        = 0
    internal val maxTries     = 7
    internal var state        = GameState.State.PLAYING

    // ── Start a fresh game with the given category ────────────────────────────
    // Category is passed from CategoryScreen via Intent extra in GameActivity
    fun startGame(category: GameConstants.Category) {
        word  = GameConstants.getRandomWord(category) // pulls from correct word list
        guessed.clear()
        wrongGuessed.clear()
        tries = 0
        state = GameState.State.PLAYING
    }

    // ── Process a letter guess ────────────────────────────────────────────────
    fun guess(letter: Char) {
        if (letter in guessed) return
        guessed.add(letter)              // always add — blocks re-tapping
        if (letter !in word) {
            tries++
            wrongGuessed.add(letter)     // wrong only — shown in "Letters used"
        }
        updateState()
    }

    // ── Recalculate win / loss ────────────────────────────────────────────────
    fun updateState() {
        state = when {
            word.all { it in guessed } -> GameState.State.WON
            tries >= maxTries          -> GameState.State.LOST
            else                       -> GameState.State.PLAYING
        }
    }

    fun getHangmanDrawable(): Int {
        return when (tries) {
            0    -> R.drawable.game0
            1    -> R.drawable.game1
            2    -> R.drawable.game2
            3    -> R.drawable.game3
            4    -> R.drawable.game4
            5    -> R.drawable.game5
            6    -> R.drawable.game6
            7    -> R.drawable.game7
            else -> R.drawable.game7
        }
    }

    fun isPlaying(): Boolean  = state == GameState.State.PLAYING
    fun checkState(): Boolean = state == GameState.State.PLAYING

    // ── Legacy console helpers (kept for compatibility) ───────────────────────
    fun showProgress() {
        val display = word.map { if (it in guessed) it else '_' }
        println("Word: ${display.joinToString(" ")}")
        println("Tries left: ${maxTries - tries}")
    }

    fun chooseCategory() {
        println("1. Animals  2. Country  3. Food  4. Random")
        val choice = when (readln().trim()) {
            "1"  -> GameConstants.Category.ANIMALS
            "2"  -> GameConstants.Category.COUNTRY
            "3"  -> GameConstants.Category.FOOD
            else -> GameConstants.Category.RANDOM
        }
        word = GameConstants.getRandomWord(choice)
    }

    fun guessLetter() {
        print("Enter a letter: ")
        val letter = readln().uppercase().trim()[0]
        guess(letter)
    }
}