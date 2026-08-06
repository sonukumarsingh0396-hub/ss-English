package com.example.sseng

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

data class VoiceRule(
    val tense: String,
    val active: String,
    val passive: String,
    val exampleActive: String,
    val examplePassive: String,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VoiceScreen(navController: NavController) {

    val rules = listOf(
        VoiceRule(
            "Present Simple",
            "Subject + V1 + Object",
            "Object + is/am/are + V3 + by + Subject",
            "He writes a letter.",
            "A letter is written by him."
        ),
        VoiceRule(
            "Present Continuous",
            "Subject + is/am/are + V1+ing + Object",
            "Object + is/am/are + being + V3 + by + Subject",
            "He is writing a letter.",
            "A letter is being written by him."
        ),
        VoiceRule(
            "Present Perfect",
            "Subject + has/have + V3 + Object",
            "Object + has/have + been + V3 + by + Subject",
            "He has written a letter.",
            "A letter has been written by him."
        ),
        VoiceRule(
            "Past Simple",
            "Subject + V2 + Object",
            "Object + was/were + V3 + by + Subject",
            "He wrote a letter.",
            "A letter was written by him."
        ),
        VoiceRule(
            "Past Continuous",
            "Subject + was/were + V1+ing + Object",
            "Object + was/were + being + V3 + by + Subject",
            "He was writing a letter.",
            "A letter was being written by him."
        ),
        VoiceRule(
            "Future Simple",
            "Subject + will + V1 + Object",
            "Object + will be + V3 + by + Subject",
            "He will write a letter.",
            "A letter will be written by him."
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Active & Passive Voice", color = Color(0xFF0D47A1))
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color(0xFF0D47A1)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE3F2FD)
                )
            )
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    text = "Voice Conversion Rules",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color(0xFF1565C0),
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            items(rules) { rule ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = rule.tense,
                            style = MaterialTheme.typography.titleLarge,
                            color = Color(0xFF1565C0),
                            fontWeight = FontWeight.Bold
                        )

                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), thickness = 0.5.dp)

                        Text(text = "Active: ${rule.active}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                        Text(text = "Passive: ${rule.passive}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium, color = Color(0xFF0D47A1))

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(text = "Example:", style = MaterialTheme.typography.labelLarge, color = Color.Gray)
                        Text(text = "A: ${rule.exampleActive}", style = MaterialTheme.typography.bodyMedium)
                        Text(text = "P: ${rule.examplePassive}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
