package com.funnycombination.viewmodel.privacypolicy.actions

sealed interface PrivacyPolicyAction {
    data object BackClicked: PrivacyPolicyAction
}