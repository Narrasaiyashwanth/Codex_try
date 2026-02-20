package com.example.offlinechat.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.offlinechat.domain.model.Direction
import com.example.offlinechat.ui.AppViewModel

@Composable
fun OfflineChatAppScreen(viewModel: AppViewModel) {
    val peers by viewModel.peers.collectAsStateWithLifecycle()
    val messages by viewModel.activeMessages.collectAsStateWithLifecycle()
    var messageInput by remember { mutableStateOf("") }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Offline Chat MVP") }) }
    ) { padding ->
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            LazyColumn(
                modifier = Modifier
                    .weight(0.4f)
                    .fillMaxSize()
                    .padding(8.dp)
            ) {
                item {
                    Text(
                        text = "Peers",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                items(peers) { peer ->
                    Card(modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(peer.name, fontWeight = FontWeight.Bold)
                            Text("Code: ${peer.code}")
                            Text(if (peer.isActive) "Online" else "Offline")
                            Button(onClick = { viewModel.selectPeer(peer.id) }) { Text("Open") }
                        }
                    }
                }
            }

            Divider(modifier = Modifier.fillMaxSize().weight(0.01f))

            Column(
                modifier = Modifier
                    .weight(0.59f)
                    .fillMaxSize()
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Chat", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(messages) { msg ->
                        val direction = if (msg.direction == Direction.SENT) "You" else "Peer"
                        Text("$direction: ${msg.content.decodeToString()} (${msg.status})")
                    }
                }

                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = messageInput,
                    onValueChange = { messageInput = it },
                    label = { Text("Message") }
                )
                Button(
                    onClick = {
                        viewModel.send(messageInput)
                        messageInput = ""
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Send")
                }
            }
        }
    }
}
