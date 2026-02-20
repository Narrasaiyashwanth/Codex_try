package com.example.offlinechat.network

import com.example.offlinechat.domain.model.ConnectionState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

interface NearbyService {
    val connectionState: Flow<ConnectionState>
    suspend fun startDiscovery(code: String)
    suspend fun stopDiscovery()
    suspend fun sendPayload(endpointId: String, payload: ByteArray): Boolean
}

class FakeNearbyService : NearbyService {
    private val state = MutableStateFlow(ConnectionState.NOT_CONNECTED)
    override val connectionState: Flow<ConnectionState> = state.asStateFlow()

    override suspend fun startDiscovery(code: String) {
        state.value = ConnectionState.DISCOVERING
    }

    override suspend fun stopDiscovery() {
        state.value = ConnectionState.NOT_CONNECTED
    }

    override suspend fun sendPayload(endpointId: String, payload: ByteArray): Boolean {
        return endpointId.isNotBlank() && payload.isNotEmpty()
    }
}
