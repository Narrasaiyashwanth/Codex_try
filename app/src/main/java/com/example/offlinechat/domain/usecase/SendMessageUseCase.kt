package com.example.offlinechat.domain.usecase

import com.example.offlinechat.domain.repo.ChatRepository

class SendMessageUseCase(private val repository: ChatRepository) {
    suspend operator fun invoke(peerId: String, text: String) {
        if (text.isBlank()) return
        repository.sendText(peerId, text)
    }
}
