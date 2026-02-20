package com.example.offlinechat.domain.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

enum class MessageType { TEXT, AUDIO }
enum class Direction { SENT, RECEIVED }
enum class MessageStatus { PENDING, SENT, DELIVERED, READ, FAILED }
enum class ConnectionState { NOT_CONNECTED, DISCOVERING, CONNECTING, CONNECTED, DISCONNECTING, SUSPENDED }

@Entity(tableName = "peers")
data class Peer(
    @PrimaryKey val id: String,
    val code: String,
    val name: String,
    val publicKey: ByteArray?,
    val lastSeen: Long,
    val isActive: Boolean,
    val connectionStrength: Int,
    val lastConnect: Long
)

@Entity(
    tableName = "messages",
    indices = [Index(value = ["peerId", "timestamp"])],
    foreignKeys = [
        ForeignKey(
            entity = Peer::class,
            parentColumns = ["id"],
            childColumns = ["peerId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Message(
    @PrimaryKey(autoGenerate = true) val uid: Long = 0,
    val peerId: String,
    val content: ByteArray,
    val iv: ByteArray,
    val type: MessageType,
    val direction: Direction,
    val timestamp: Long,
    val status: MessageStatus,
    val sessionKeyId: String
)

@Entity(
    tableName = "session_keys",
    foreignKeys = [
        ForeignKey(
            entity = Peer::class,
            parentColumns = ["id"],
            childColumns = ["peerId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class SessionKey(
    @PrimaryKey val id: String,
    val peerId: String,
    val encryptedKey: ByteArray,
    val createdAt: Long,
    val expiresAt: Long
)
