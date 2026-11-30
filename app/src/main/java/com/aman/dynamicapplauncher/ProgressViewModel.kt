package com.aman.dynamicapplauncher

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProgressViewModel(
    private val iconManager: DynamicIconManager
): ViewModel(){

    companion object {
        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(
                modelClass: Class<T>,
                extras: CreationExtras
            ): T {
                val application = checkNotNull(extras[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY])
                return ProgressViewModel(DynamicIconManager(application.applicationContext)) as T
            }
        }
    }

    private val _uiState = MutableStateFlow(ProgressUiState())
    val uiState = _uiState.asStateFlow()

    fun updateStreak(streak:Int){
        val currentTheme = _uiState.value.iconTheme

        val newTheme = when{
            streak >= 7 -> IconTheme.STREAK_7
            streak >= 3 -> IconTheme.STREAK_3
            streak >= 1 -> IconTheme.STREAK_1
            else -> IconTheme.DEFAULT
        }

        _uiState.update {
            it.copy(
                streak = streak,
                iconTheme = newTheme
            )
        }

        // Only change icon if the theme has actually changed
        if (newTheme != currentTheme) {
            iconManager.changeIcon(newTheme)
        }
    }
}