package com.jarvis.ai.ui

data class ChatMessage(
    val id: Long,
    val text: String,
)

data class ChatUiState(
    val messages: List<ChatMessage> = emptyList(),
)
