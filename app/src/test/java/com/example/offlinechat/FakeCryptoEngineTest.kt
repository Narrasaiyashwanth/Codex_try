package com.example.offlinechat

import com.example.offlinechat.crypto.FakeCryptoEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class FakeCryptoEngineTest {
    @Test
    fun encrypt_returnsIvAndPlaintextCiphertextForScaffold() {
        val engine = FakeCryptoEngine()
        val input = "hello".encodeToByteArray()
        val result1 = engine.encrypt(input, "session-1")
        val result2 = engine.encrypt(input, "session-1")

        assertEquals(12, result1.iv.size)
        assertEquals("hello", result1.ciphertext.decodeToString())
        assertNotEquals(result1.iv.toList(), result2.iv.toList())
    }
}
