package com.dalman.hanggman

/**
 * Represents the various states the Hanggman game can be in.
 * - PLAYING: The game is currently in progress.
 * - WON: The user has successfully guessed the word.
 * - LOST: The user has run out of attempts.
 */
class GameState {
    enum class State {
        PLAYING,
        WON,
        LOST
    }
}
