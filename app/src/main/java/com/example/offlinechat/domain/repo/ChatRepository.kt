package com.example.offlinechat.domain.repo

import com.example.offlinechat.crypto.CryptoEngine
import com.example.offlinechat.data.local.MessageDao
import com.example.offlinechat.data.local.PeerDao
import com.example.offlinechat.data.local.SessionKeyDao
import com.example.offlinechat.domain.model.Direction
import com.example.offlinechat.domain.model.Message
import com.example.offlinechat.domain.model.MessageStatus
import com.example.offlinechat.domain.model.MessageType
import com.example.offlinechat.domain.model.Peer
import com.example.offlinechat.domain.model.SessionKey
import com.example.offlinechat.network.NearbyService
import kotlinx.coroutines.flow.Flow

class ChatRepository(
    private val peerDao: PeerDao,
    private val messageDao: MessageDao,
    private val sessionKeyDao: SessionKeyDao,
    private val nearbyService: NearbyService,
    private val cryptoEngine: CryptoEngine
) {
    fun observePeers(): Flow<List<Peer>> = peerDao.observePeers()
    fun observeMessages(peerId: String): Flow<List<Message>> = messageDao.observeMessages(peerId)

    suspend fun upsertPeer(peer: Peer) = peerDao.upsert(peer)

    suspend fun sendText(peerId: String, content: String) {
        val now = System.currentTimeMillis()
        val key = sessionKeyDao.findValidKey(peerId, now) ?: SessionKey(
            id = "session-$peerId",
            peerId = peerId,
            encryptedKey = ByteArray(32),
            createdAt = now,
            expiresAt = now + ONE_DAY_MS
        ).also { sessionKeyDao.upsert(it) }

        val encrypted = cryptoEngine.encrypt(content.encodeToByteArray(), key.id)
        val pendingId = messageDao.insert(
            Message(
                peerId = peerId,
                content = encrypted.ciphertext,
                iv = encrypted.iv,
                type = MessageType.TEXT,
                direction = Direction.SENT,
                timestamp = now,
                status = MessageStatus.PENDING,
                sessionKeyId = key.id
            )
        )

        val delivered = nearbyService.sendPayload(peerId, encrypted.ciphertext)
        val status = if (delivered) MessageStatus.SENT else MessageStatus.FAILED
        messageDao.updateStatus(pendingId, status)
    }

    companion object {
        private const val ONE_DAY_MS = 24 * 60 * 60 * 1000L
    }
}
