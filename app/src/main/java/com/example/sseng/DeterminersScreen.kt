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

data class DeterminerRule(
    val word: String,
    val usage: String,
    val examples: List<String>,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeterminersScreen(navController: NavController) {

    val rules = listOf(
        DeterminerRule(
            "Articles (A, An, The)",
            "Used to define a noun as specific or unspecific.",
            listOf("I saw a doctor.", "He ate an apple.", "The Sun rises in the East.")
        ),
        DeterminerRule(
            "Some & Any",
            "Used to talk about indefinite numbers or amounts.",
            listOf("I have some water.", "Do you have any questions?", "I don't have any money.")
        ),
        DeterminerRule(
            "Much & Many",
            "Much is used for uncountable nouns, many for countable.",
            listOf("How much sugar?", "How many students are there?")
        ),
        DeterminerRule(
            "Little & Few",
            "Little is for uncountable, few is for countable (negatively).",
            listOf("There is a little milk.", "He has few friends.")
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Determiners", color = Color(0xFF0D47A1))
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
                    text = "Understanding Determiners",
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
                            text = rule.word,
                            style = MaterialTheme.typography.titleLarge,
                            color = Color(0xFF1565C0),
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = rule.usage,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )

                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), thickness = 0.5.dp)

                        Text(text = "Examples:", style = MaterialTheme.typography.labelLarge, color = Color(0xFF0D47A1))
                        rule.examples.forEach { example ->
                            Text(
                                text = "• $example",
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(start = 8.dp, top = 2.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
