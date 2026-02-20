package com.example.offlinechat.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.offlinechat.domain.model.Message
import com.example.offlinechat.domain.model.Peer
import com.example.offlinechat.domain.model.SessionKey

@Database(entities = [Peer::class, Message::class, SessionKey::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun peerDao(): PeerDao
    abstract fun messageDao(): MessageDao
    abstract fun sessionKeyDao(): SessionKeyDao
}
