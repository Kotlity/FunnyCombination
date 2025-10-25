package com.funnycombination.viewmodel.privacypolicy.events

sealed interface PrivacyPolicyEvent {
    data object NavigateBack: PrivacyPolicyEvent
}