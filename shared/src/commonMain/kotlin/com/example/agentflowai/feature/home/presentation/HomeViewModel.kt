package com.example.agentflowai.feature.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.agentflowai.feature.home.presentation.model.AgentUiState
import com.example.agentflowai.feature.home.presentation.model.TaskExecutionStatus
import com.example.agentflowai.orchestrator.domain.model.AgentExecutionEvent
import com.example.agentflowai.orchestrator.domain.model.AgentStatus
import com.example.agentflowai.orchestrator.domain.model.AgentTask
import com.example.agentflowai.orchestrator.domain.model.AgentType
import com.example.agentflowai.orchestrator.domain.usecases.ExecuteTaskUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random


class HomeViewModel(
    private val executeTaskUseCase: ExecuteTaskUseCase
) : ViewModel() {


    private val _uiState = MutableStateFlow(HomeUiState())

    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private var executionJob: Job? = null


    fun onAction(action: HomeUiAction) {

        when (action) {
            is HomeUiAction.TaskChanged -> {
                updateTask(action.task)
            }

            is HomeUiAction.StartTask -> {
                startTask()
            }

            is HomeUiAction.CancelTask -> {
                cancelTask()
            }

            is HomeUiAction.DismissError -> {
                _uiState.update {
                    it.copy(errorMessage = null)
                }
            }
        }
    }


    private fun updateTask(task: String) {

        _uiState.update { state ->

            if (state.isRunning) {
                state
            } else {
                state.copy(task = task)
            }

        }
    }


    private fun startTask() {
        if (executionJob?.isCompleted == false) return

        val currentState = _uiState.value

        if (!currentState.canStartTask) return

        val task = AgentTask(
            id = Random.nextLong().toString(),
            description = currentState.task.trim()
        )

        _uiState.update {
            it.copy(
                submittedTask = task.description,
                executionStatus = TaskExecutionStatus.RUNNING,
                agents = AgentType.entries.map { type ->
                    AgentUiState(type = type)
                },
                errorMessage = null

            )
        }


        executionJob = viewModelScope.launch {
            try {

                executeTaskUseCase.invoke(task)
                    .collect { event ->
                        handleExecutionEvent(event)
                    }

                if (_uiState.value.isRunning) {
                    handleFailure(
                        "Execution ended without a final result"
                    )
                }

            } catch (exception: CancellationException) {

                throw exception

            } catch (exception: Exception) {

                handleFailure(
                    "Unable to complete the task"
                )
            }
        }
    }

    private fun handleExecutionEvent(event: AgentExecutionEvent) {

        when (event) {
            is AgentExecutionEvent.TaskStarted -> {
                _uiState.update {
                    it.copy(
                        executionStatus = TaskExecutionStatus.RUNNING
                    )
                }
            }


            is AgentExecutionEvent.AgentStarted -> {
                updateAgent(event.agentType) {
                    it.copy(
                        status = AgentStatus.RUNNING,
                        message = "Starting agent..."
                    )
                }

            }

            is AgentExecutionEvent.AgentProgress -> {
                updateAgent(event.agentType) {
                    it.copy(message = event.message)
                }
            }

            is AgentExecutionEvent.AgentCompleted -> {
                updateAgent(event.result.agentType) {
                    it.copy(
                        status = AgentStatus.COMPLETED,
                        message = "Completed successfully",
                        output = event.result.output
                    )
                }
            }

            is AgentExecutionEvent.AgentFailed -> {
                updateAgent(event.agentType) {
                    it.copy(
                        status = AgentStatus.FAILED,
                        message = "Agent execution failed"
                    )
                }
            }

            is AgentExecutionEvent.TaskCompleted -> {
                _uiState.update {
                    it.copy(
                        executionStatus =
                            TaskExecutionStatus.COMPLETED
                    )
                }
            }

            is AgentExecutionEvent.TaskFailed -> {
                handleFailure(
                    "Task execution failed. Please try again."
                )
            }
        }

    }


    private fun updateAgent(
        agentType: AgentType,
        transform: (AgentUiState) -> AgentUiState
    ) {

        _uiState.update { state ->

            state.copy(
                agents = state.agents.map { agent ->

                    if (agent.type == agentType) {
                        transform(agent)
                    } else {
                        agent
                    }
                }
            )
        }

    }


    private fun cancelTask() {

        if (!_uiState.value.isRunning) return

        executionJob?.cancel()

        _uiState.update { state ->

            state.copy(
                executionStatus =
                    TaskExecutionStatus.CANCELLED,

                agents = state.agents.map { agent ->

                    when (agent.status) {

                        AgentStatus.RUNNING,
                        AgentStatus.IDLE -> {
                            agent.copy(
                                status = AgentStatus.CANCELLED,
                                message = "Execution cancelled"
                            )
                        }

                        else -> agent
                    }
                }
            )
        }
    }



    private fun handleFailure(message: String) {

        _uiState.update { state ->

            state.copy(
                executionStatus =
                    TaskExecutionStatus.FAILED,

                errorMessage = message,

                agents = state.agents.map { agent ->

                    if (agent.status == AgentStatus.RUNNING) {
                        agent.copy(
                            status = AgentStatus.FAILED,
                            message = message
                        )
                    } else {
                        agent
                    }
                }
            )
        }
    }




}

