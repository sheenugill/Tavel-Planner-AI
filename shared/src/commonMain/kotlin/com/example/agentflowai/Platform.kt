package com.example.agentflowai

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform