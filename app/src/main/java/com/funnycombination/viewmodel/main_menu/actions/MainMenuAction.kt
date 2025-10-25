package com.funnycombination.viewmodel.main_menu.actions

sealed interface MainMenuAction {
    data object PlayClicked: MainMenuAction
    data object HighScoreClicked: MainMenuAction
    data object PrivacyPolicyClicked: MainMenuAction
    data object ExitClicked: MainMenuAction
}