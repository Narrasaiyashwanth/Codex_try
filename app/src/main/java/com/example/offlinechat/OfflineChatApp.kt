package com.example.offlinechat

import android.app.Application
import androidx.room.Room
import com.example.offlinechat.crypto.FakeCryptoEngine
import com.example.offlinechat.data.local.AppDatabase
import com.example.offlinechat.domain.repo.ChatRepository
import com.example.offlinechat.domain.usecase.SendMessageUseCase
import com.example.offlinechat.network.FakeNearbyService

class OfflineChatApp : Application() {
    lateinit var repository: ChatRepository
        private set

    lateinit var sendMessageUseCase: SendMessageUseCase
        private set

    override fun onCreate() {
        super.onCreate()
        val db = Room.databaseBuilder(this, AppDatabase::class.java, "offline-chat.db").build()
        repository = ChatRepository(
            peerDao = db.peerDao(),
            messageDao = db.messageDao(),
            sessionKeyDao = db.sessionKeyDao(),
            nearbyService = FakeNearbyService(),
            cryptoEngine = FakeCryptoEngine()
        )
        sendMessageUseCase = SendMessageUseCase(repository)
    }
}
