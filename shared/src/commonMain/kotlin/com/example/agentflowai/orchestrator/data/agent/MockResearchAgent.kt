package com.example.agentflowai.orchestrator.data.agent

import com.example.agentflowai.orchestrator.domain.agent.Agent
import com.example.agentflowai.orchestrator.domain.model.AgentResult
import com.example.agentflowai.orchestrator.domain.model.AgentTask
import com.example.agentflowai.orchestrator.domain.model.AgentType
import kotlinx.coroutines.delay

class MockResearchAgent : Agent{

    override val type: AgentType = AgentType.RESEARCH

    override suspend fun execute(
        task: AgentTask,
        previousResults: List<AgentResult>
    ): AgentResult {
        delay(2000)

        val plannerResult = previousResults
            .firstOrNull{
                it.agentType == AgentType.PLANNER
            }?.output
            ?: "No execution plan available"

        val research = """
             Research topic: ${task.description} 
             
              Reference plan:
                 $plannerResult
                 
                 
              Simulated findings:
               - Relevant information identified.
               - Requirements analyzed.
               - Key considerations prepared.
            
        """.trimIndent()

        return AgentResult(
            agentType = type,
            output = research
        )
    }

}