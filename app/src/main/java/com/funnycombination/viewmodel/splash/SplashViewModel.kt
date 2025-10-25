package com.funnycombination.viewmodel.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.funnycombination.model.splash.SplashRepository
import com.funnycombination.viewmodel.splash.actions.SplashAction
import com.funnycombination.viewmodel.splash.state.SplashUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class SplashViewModel @Inject constructor(private val repository: SplashRepository): ViewModel() {

    private val _uiState: MutableStateFlow<SplashUiState> = MutableStateFlow(SplashUiState())
    val uiState: StateFlow<SplashUiState> = _uiState.asStateFlow()

    fun onAction(action: SplashAction) {
        when(action) {
            SplashAction.Start -> startLoading()
            SplashAction.OnTimeout -> triggerNavigation()
            SplashAction.NavigationHandled -> _uiState.update { it.copy(navigateToMainMenu = false) }
        }
    }

    private fun startLoading() {
        if (!_uiState.value.isLoading) return
        viewModelScope.launch {
            repository.performStartupDelay()
            _uiState.update { it.copy(isLoading = false) }
            onAction(SplashAction.OnTimeout)
        }
    }

    private fun triggerNavigation() {
        _uiState.update { it.copy(navigateToMainMenu = true) }
    }
}