package com.funnycombination.model.game

import com.funnycombination.model.highscore.db.HighScoreDao
import com.funnycombination.model.highscore.db.HighScoreEntity
import javax.inject.Inject
import org.threeten.bp.Instant

class DefaultGameRepository @Inject constructor(private val highScoreDao: HighScoreDao): GameRepository {

    private val emojiPool: List<String> = listOf("😎", "😅", "😁", "😟", "🤯")

    override fun getAvailableEmojis(): List<String> = emojiPool

    override fun generateRandomEmoji(): String = emojiPool.random()

    override suspend fun saveIfBestAndReturnIsHighScore(finalComboLength: Int): Boolean {
        val max = highScoreDao.getMaxCombo() ?: 0
        if (finalComboLength > max) {
            highScoreDao.insert(
                HighScoreEntity(
                    dateMillis = Instant.now().toEpochMilli(),
                    comboLength = finalComboLength
                )
            )
            return true
        }
        return false
    }
}