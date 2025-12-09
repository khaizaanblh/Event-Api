package com.example.eventappapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.eventappapi.model.Event
import com.example.eventappapi.ui.theme.EventAppApiTheme
import com.example.eventappapi.ui.theme.viewmodel.EventViewModel
import com.example.eventappapi.ui.theme.adapter.EventAdapter

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EventAppApiTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    EventScreen()
                }
            }
        }
    }
}

@Composable
fun EventScreen(eventViewModel: EventViewModel = viewModel()) {
    val events by eventViewModel.events.collectAsState()
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Daftar Event", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        if (events.isEmpty()) {
            Text("Loading...")
        } else {
            LazyColumn {
                items(events) { event ->
                    EventItem(event)
                }
            }
        }
    }
}

@Composable
fun EventItem(event: Event) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Text(text = event.title, style = MaterialTheme.typography.titleMedium)
            Text(text = "Tanggal: ${event.date} ${event.time}")
            Text(text = "Lokasi: ${event.location}")
            Text(text = "Status: ${event.status}")
        }
    }
}
