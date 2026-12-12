package com.example.agentflowai.feature.home.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.agentflowai.feature.home.components.AgentActionCard
import com.example.agentflowai.feature.home.components.TaskInputCard


@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onTaskChanged: (String) -> Unit,
    onStartTask : () -> Unit,
    modifier : Modifier = Modifier
){

    val agents = listOf(
        "Planner Agent",
        "Research Agent",
        "Action Agent",
        "Review Agent"
    )

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ){

        LazyColumn(
           modifier =  Modifier.fillMaxSize()
               .safeContentPadding(),
            contentPadding = PaddingValues(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ){
            item {
                Text(
                    text = "AgentFlowAI",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
            item{
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ){
                    Text(
                        text = "Turn complex goals into results with",
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Text(
                        text = "Multi-Agent AI",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = "Multiple specialized AI agents work together to complete your tasks.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            item{
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ){
                    AgentActionCard(
                        title = "Research",
                        symbol = "⌕",
                        onClick = { onTaskChanged("Research") },
                        modifier = Modifier.weight(1f)
                    )

                    AgentActionCard(
                        title = "Analyze",
                        symbol = "▥",
                        onClick = { onTaskChanged("Analyze") },
                        modifier = Modifier.weight(1f)
                    )

                }
            }

            item{
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ){
                    AgentActionCard(
                        title = "Create",
                        symbol = "</>",
                        onClick = { onTaskChanged("Create") },
                        modifier = Modifier.weight(1f)
                    )

                    AgentActionCard(
                        title = "Automate",
                        symbol = "⚙",
                        onClick = { onTaskChanged("Automate") },
                        modifier = Modifier.weight(1f)
                    )

                }
            }

            item{
                TaskInputCard(
                    task = uiState.task,
                    onTaskChange = onTaskChanged,
                    onStartTask = onStartTask,
                    canStartTask = uiState.canStartTask
                )
            }

            uiState.submittedTask?.let { submittedTask ->
                item {
                    Text(
                        text = "Task submitted: $submittedTask",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            item {
                Text(
                    text = "Available Agents",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            items(
                items = agents,
                key = { it }
            ){ agent ->

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ){
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ){
                        Text(text = agent)

                        Text(
                            text = "Ready",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }




        }

    }

}