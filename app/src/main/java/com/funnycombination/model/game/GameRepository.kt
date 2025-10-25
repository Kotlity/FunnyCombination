package com.funnycombination.model.game

interface GameRepository {

    fun getAvailableEmojis(): List<String>

    fun generateRandomEmoji(): String

    suspend fun saveIfBestAndReturnIsHighScore(finalComboLength: Int): Boolean
}