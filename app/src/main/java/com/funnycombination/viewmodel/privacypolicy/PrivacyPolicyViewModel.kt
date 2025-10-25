package com.funnycombination.viewmodel.privacypolicy

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.funnycombination.viewmodel.privacypolicy.actions.PrivacyPolicyAction
import com.funnycombination.viewmodel.privacypolicy.events.PrivacyPolicyEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

@HiltViewModel
class PrivacyPolicyViewModel @Inject constructor(): ViewModel() {

    private val eventsChannel: Channel<PrivacyPolicyEvent> = Channel(Channel.BUFFERED)
    val eventsFlow = eventsChannel.receiveAsFlow()

    fun onAction(action: PrivacyPolicyAction) {
        when(action) {
            PrivacyPolicyAction.BackClicked -> sendEvent(PrivacyPolicyEvent.NavigateBack)
        }
    }

    private fun sendEvent(event: PrivacyPolicyEvent) {
        viewModelScope.launch { eventsChannel.send(event) }
    }
}