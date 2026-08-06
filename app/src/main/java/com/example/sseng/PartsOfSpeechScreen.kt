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

data class GrammarTopic(
    val title: String,
    val hindiTitle: String,
    val definition: String,
    val examples: List<String>,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PartsOfSpeechScreen(navController: NavController) {

    val topics = listOf(
        GrammarTopic(
            "Noun",
            "संज्ञा",
            "A Noun is the name of a person, place, animal, or thing.",
            listOf("Ram is a good boy.", "Delhi is a big city.", "The pen is on the table.")
        ),
        GrammarTopic(
            "Pronoun",
            "सर्वनाम",
            "A Pronoun is a word used in place of a Noun.",
            listOf("He is my friend.", "She is singing.", "They are playing.")
        ),
        GrammarTopic(
            "Verb",
            "क्रिया",
            "A Verb is a word that expresses an action or state.",
            listOf("I am eating.", "He runs fast.", "She wrote a letter.")
        ),
        GrammarTopic(
            "Adjective",
            "विशेषण",
            "An Adjective is a word that describes or qualifies a Noun or Pronoun.",
            listOf("He is a brave boy.", "This is a red rose.", "The water is cold.")
        ),
        GrammarTopic(
            "Adverb",
            "क्रिया विशेषण",
            "An Adverb is a word that modifies a Verb, an Adjective, or another Adverb.",
            listOf("He runs slowly.", "She spoke very loudly.", "The train is moving fast.")
        ),
        GrammarTopic(
            "Preposition",
            "सम्बन्ध सूचक अव्यय",
            "A Preposition is a word placed before a Noun or Pronoun to show its relation to some other word.",
            listOf("The book is on the table.", "The cat is under the chair.", "He is in the room.")
        ),
        GrammarTopic(
            "Conjunction",
            "समुच्चय बोधक अव्यय",
            "A Conjunction is a word used to join words or sentences together.",
            listOf("Ram and Shyam are brothers.", "He is poor but honest.", "Run fast or you will miss the train.")
        ),
        GrammarTopic(
            "Interjection",
            "विस्मयादिबोधक अव्यय",
            "An Interjection is a word which expresses some sudden feeling or emotion.",
            listOf("Alas! He is dead.", "Hurrah! We won the match.", "Wow! What a beautiful flower.")
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Parts of Speech", color = Color(0xFF0D47A1))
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
                    text = "There are 8 parts of speech in English grammar.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            items(topics) { topic ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = topic.title,
                                style = MaterialTheme.typography.titleLarge,
                                color = Color(0xFF1565C0),
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = topic.hindiTitle,
                                style = MaterialTheme.typography.titleMedium,
                                color = Color(0xFF0D47A1)
                            )
                        }

                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), thickness = 0.5.dp)

                        Text(
                            text = "Definition:",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color(0xFF0D47A1)
                        )
                        Text(
                            text = topic.definition,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Examples:",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color(0xFF1565C0)
                        )
                        topic.examples.forEach { example ->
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
