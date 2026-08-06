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

data class SpeechRule(
    val category: String,
    val direct: String,
    val indirect: String,
    val rule: String,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportedSpeechScreen(navController: NavController) {

    val rules = listOf(
        SpeechRule(
            "Tense Change",
            "Present Simple",
            "Past Simple",
            "He said, 'I work' -> He said that he worked."
        ),
        SpeechRule(
            "Tense Change",
            "Present Continuous",
            "Past Continuous",
            "He said, 'I am working' -> He said that he was working."
        ),
        SpeechRule(
            "Tense Change",
            "Present Perfect",
            "Past Perfect",
            "He said, 'I have worked' -> He said that he had worked."
        ),
        SpeechRule(
            "Tense Change",
            "Past Simple",
            "Past Perfect",
            "He said, 'I worked' -> He said that he had worked."
        ),
        SpeechRule(
            "Modal Change",
            "Can",
            "Could",
            "He said, 'I can do it' -> He said that he could do it."
        ),
        SpeechRule(
            "Modal Change",
            "Will",
            "Would",
            "He said, 'I will go' -> He said that he would go."
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Reported Speech", color = Color(0xFF0D47A1))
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
                    text = "Direct & Indirect Speech",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color(0xFF1565C0),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Rules for changing direct speech into indirect speech.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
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
                            text = rule.category,
                            style = MaterialTheme.typography.labelLarge,
                            color = Color(0xFF1565C0)
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = rule.direct, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(text = "➜", color = Color.Gray)
                            Text(text = rule.indirect, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color(0xFF0D47A1))
                        }
                        
                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), thickness = 0.5.dp)
                        
                        Text(text = "Example:", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                        Text(text = rule.rule, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
