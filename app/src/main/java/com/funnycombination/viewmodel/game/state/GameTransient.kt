package com.funnycombination.viewmodel.game.state

import android.content.Context
import com.funnycombination.R

enum class GameTransient {
    LevelUp,
    Wrong
}

fun GameTransient.toString(context: Context): String = when(this) {
    GameTransient.LevelUp -> context.getString(R.string.level_up)
    GameTransient.Wrong -> context.getString(R.string.wrong_combination)
}