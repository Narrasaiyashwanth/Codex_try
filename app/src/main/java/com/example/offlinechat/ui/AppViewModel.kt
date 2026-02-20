package com.example.offlinechat.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.offlinechat.domain.model.Message
import com.example.offlinechat.domain.model.Peer
import com.example.offlinechat.domain.repo.ChatRepository
import com.example.offlinechat.domain.usecase.SendMessageUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AppViewModel(
    private val repository: ChatRepository,
    private val sendMessageUseCase: SendMessageUseCase
) : ViewModel() {

    private val selectedPeerId = MutableStateFlow<String?>(null)

    val peers: StateFlow<List<Peer>> = repository.observePeers()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val activeMessages: StateFlow<List<Message>> = selectedPeerId
        .flatMapLatest { peerId ->
            if (peerId == null) kotlinx.coroutines.flow.flowOf(emptyList()) else repository.observeMessages(peerId)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun selectPeer(peerId: String) {
        selectedPeerId.value = peerId
    }

    fun send(text: String) {
        val peerId = selectedPeerId.value ?: return
        viewModelScope.launch {
            sendMessageUseCase(peerId, text)
        }
    }

    class Factory(
        private val repository: ChatRepository,
        private val sendMessageUseCase: SendMessageUseCase
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return AppViewModel(repository, sendMessageUseCase) as T
        }
    }
}
