package com.example.offlinechat.data.local

import androidx.room.TypeConverter
import com.example.offlinechat.domain.model.Direction
import com.example.offlinechat.domain.model.MessageStatus
import com.example.offlinechat.domain.model.MessageType

class Converters {
    @TypeConverter
    fun toMessageType(raw: String): MessageType = MessageType.valueOf(raw)

    @TypeConverter
    fun fromMessageType(type: MessageType): String = type.name

    @TypeConverter
    fun toDirection(raw: String): Direction = Direction.valueOf(raw)

    @TypeConverter
    fun fromDirection(direction: Direction): String = direction.name

    @TypeConverter
    fun toMessageStatus(raw: String): MessageStatus = MessageStatus.valueOf(raw)

    @TypeConverter
    fun fromMessageStatus(status: MessageStatus): String = status.name
}
