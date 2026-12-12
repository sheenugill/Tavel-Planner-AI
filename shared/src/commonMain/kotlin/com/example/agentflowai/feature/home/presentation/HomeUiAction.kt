package com.example.agentflowai.feature.home.presentation


sealed interface HomeUiAction {
    data class TaskChanged(val task: String) : HomeUiAction
    data object StartTask : HomeUiAction
    data object CancelTask : HomeUiAction

    data object DismissError : HomeUiAction
}