package com.example.sseng

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

data class QuizCategory(
    val title: String,
    val description: String,
    val emoji: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    navController: NavController
) {

    val categories = listOf(
        QuizCategory(
            "Vocabulary Quiz",
            "Practice English word meanings",
            "📖"
        ),
        QuizCategory(
            "Verbs Quiz",
            "Learn V1, V2 & V3",
            "📝"
        ),
        QuizCategory(
            "Tenses Quiz",
            "Master all 12 tenses",
            "⏳"
        ),
        QuizCategory(
            "Grammar Quiz",
            "Practice English grammar",
            "📚"
        ),
        QuizCategory(
            "Mixed Quiz",
            "Questions from every topic",
            "🧠"
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Quiz", color = Color(0xFF0D47A1))
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            item {

                Text(
                    text = "Choose a Quiz Category",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Select a category and start practicing your English.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            items(categories) { category ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {

                            when (category.title) {

                                "Vocabulary Quiz" -> {
                                    navController.navigate(Screen.VocabularyQuiz.route)
                                }

                                // Baaki categories baad me add karenge
                            }

                        },
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 6.dp
                    )
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = category.emoji,
                            style = MaterialTheme.typography.headlineMedium
                        )

                        Spacer(modifier = Modifier.width(16.dp))

                        Column {

                            Text(
                                text = category.title,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = category.description,
                                style = MaterialTheme.typography.bodyMedium
                            )

                        }

                    }

                }

            }

        }

    }

}