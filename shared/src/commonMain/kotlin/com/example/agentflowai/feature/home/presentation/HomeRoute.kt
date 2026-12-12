package com.example.agentflowai.feature.home.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun HomeRoute(viewModel : HomeViewModel = viewModel {
    HomeViewModel() }
){

    val uiSate by viewModel.uiState.collectAsStateWithLifecycle()


    HomeScreen(
        uiState = uiSate,
        onTaskChanged = { task ->
            viewModel.onAction(HomeUiAction.TaskChanged(task))

        },
        onStartTask = {
            viewModel.onAction(HomeUiAction.StartTask)
        })
}