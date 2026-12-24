package com.jarvis.ai.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ChatViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState = _uiState.asStateFlow()
    private var nextMessageId = 0L

    fun sendMessage(text: String) {
        val message = text.trim()
        if (message.isEmpty()) return

        _uiState.value = _uiState.value.copy(
            messages = _uiState.value.messages + ChatMessage(
                id = nextMessageId++,
                text = message,
            ),
        )
    }

    fun startNewChat() {
        _uiState.value = ChatUiState()
    }
}
