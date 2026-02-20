package com.example.offlinechat.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.offlinechat.domain.model.Message
import com.example.offlinechat.domain.model.MessageStatus
import com.example.offlinechat.domain.model.Peer
import com.example.offlinechat.domain.model.SessionKey
import kotlinx.coroutines.flow.Flow

@Dao
interface PeerDao {
    @Query("SELECT * FROM peers ORDER BY isActive DESC, lastSeen DESC")
    fun observePeers(): Flow<List<Peer>>

    @Query("SELECT * FROM peers WHERE id = :id LIMIT 1")
    fun observePeer(id: String): Flow<Peer?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(peer: Peer)

    @Query("UPDATE peers SET isActive = :isActive, lastSeen = :lastSeen WHERE id = :id")
    suspend fun setActive(id: String, isActive: Boolean, lastSeen: Long)
}

@Dao
interface MessageDao {
    @Query("SELECT * FROM messages WHERE peerId = :peerId ORDER BY timestamp ASC")
    fun observeMessages(peerId: String): Flow<List<Message>>

    @Insert
    suspend fun insert(message: Message): Long

    @Query("UPDATE messages SET status = :status WHERE uid = :uid")
    suspend fun updateStatus(uid: Long, status: MessageStatus)

    @Query("SELECT * FROM messages WHERE peerId = :peerId AND status = 'PENDING' ORDER BY timestamp ASC")
    suspend fun pendingMessages(peerId: String): List<Message>
}

@Dao
interface SessionKeyDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(key: SessionKey)

    @Query("SELECT * FROM session_keys WHERE peerId = :peerId AND expiresAt > :now LIMIT 1")
    suspend fun findValidKey(peerId: String, now: Long): SessionKey?
}
