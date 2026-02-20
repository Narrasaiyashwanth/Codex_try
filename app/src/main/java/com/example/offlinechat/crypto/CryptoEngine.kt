package com.example.offlinechat.crypto

import java.security.SecureRandom

interface CryptoEngine {
    fun encrypt(plaintext: ByteArray, sessionKeyId: String): EncryptedPayload
}

data class EncryptedPayload(
    val iv: ByteArray,
    val ciphertext: ByteArray,
    val sessionKeyId: String
)

class FakeCryptoEngine : CryptoEngine {
    private val random = SecureRandom()

    override fun encrypt(plaintext: ByteArray, sessionKeyId: String): EncryptedPayload {
        val iv = ByteArray(12).also { random.nextBytes(it) }
        return EncryptedPayload(
            iv = iv,
            ciphertext = plaintext,
            sessionKeyId = sessionKeyId
        )
    }
}
