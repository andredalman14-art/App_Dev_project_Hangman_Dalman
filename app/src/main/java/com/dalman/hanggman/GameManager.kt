package com.dalman.hanggman

class GameManager {

    internal var word = ""
    internal val guessed = mutableSetOf<Char>()
    internal val wrongGuessed = mutableSetOf<Char>()
    internal var tries = 0
    internal val maxTries = 7
    internal var hintsUsed = 0
    internal val maxHints = 1
    internal var state = GameState.State.PLAYING

    // Starts a round by choosing a word and clearing previous progress.
    fun startGame(category: GameConstants.Category) {
        word = GameConstants.getRandomWord(category)
        guessed.clear()
        wrongGuessed.clear()
        tries = 0
        hintsUsed = 0
        state = GameState.State.PLAYING
    }

    // Records a guess, adds mistakes for wrong letters, then checks the result.
    fun guess(letter: Char) {
        if (letter in guessed) return
        guessed.add(letter)
        if (letter !in word) {
            tries++
            wrongGuessed.add(letter)
        }
        updateState()
    }

    // Reveals one hidden letter while the round is still active.
    fun useHint(): Boolean {
        if (state != GameState.State.PLAYING || hintsUsed >= maxHints) return false

        val hiddenLetters = word.filter { it !in guessed }.toSet().toList()
        if (hiddenLetters.isEmpty()) return false

        guessed.add(hiddenLetters.random())
        hintsUsed++
        updateState()
        return true
    }

    // The round ends when the word is complete or the mistake limit is reached.
    fun updateState() {
        state = when {
            word.all { it in guessed } -> GameState.State.WON
            tries >= maxTries -> GameState.State.LOST
            else -> GameState.State.PLAYING
        }
    }

    // The hangman image advances with each wrong guess.
    fun getHangmanDrawable(): Int {
        return when (tries) {
            0 -> R.drawable.game0
            1 -> R.drawable.game1
            2 -> R.drawable.game2
            3 -> R.drawable.game3
            4 -> R.drawable.game4
            5 -> R.drawable.game5
            6 -> R.drawable.game6
            7 -> R.drawable.game7
            else -> R.drawable.game7
        }
    }

    fun isPlaying(): Boolean = state == GameState.State.PLAYING

    fun checkState(): Boolean = state == GameState.State.PLAYING

    fun showProgress() {
        val display = word.map { if (it in guessed) it else '_' }
        println("Word: ${display.joinToString(" ")}")
        println("Tries left: ${maxTries - tries}")
    }

    fun chooseCategory() {
        println("1. Animals  2. Country  3. Food  4. Random")
        val choice = when (readln().trim()) {
            "1" -> GameConstants.Category.ANIMALS
            "2" -> GameConstants.Category.COUNTRY
            "3" -> GameConstants.Category.FOOD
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
