package com.example.sseng

import androidx.compose.foundation.background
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

data class TenseInfo(
    val name: String,
    val structure: String,
    val examples: List<String>,
    val hindiMeaning: String,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TensesScreen(navController: NavController) {

    val tenses = listOf(
        // PRESENT TENSES
        TenseInfo(
            "Present Simple",
            "Subject + V1 (s/es) + Object",
            listOf("I eat an apple.", "She sings a song."),
            "वर्तमान काल (साधारण)"
        ),
        TenseInfo(
            "Present Continuous",
            "Subject + is/am/are + V1 + ing + Object",
            listOf("I am eating an apple.", "They are playing cricket."),
            "वर्तमान काल (जारी)"
        ),
        TenseInfo(
            "Present Perfect",
            "Subject + has/have + V3 + Object",
            listOf("I have eaten an apple.", "He has finished his work."),
            "वर्तमान काल (पूर्ण)"
        ),
        TenseInfo(
            "Present Perfect Continuous",
            "Subject + has/have + been + V1 + ing + since/for",
            listOf("I have been eating an apple for ten minutes.", "It has been raining since morning."),
            "वर्तमान काल (पूर्ण जारी)"
        ),

        // PAST TENSES
        TenseInfo(
            "Past Simple",
            "Subject + V2 + Object",
            listOf("I ate an apple.", "We went to school."),
            "भूतकाल (साधारण)"
        ),
        TenseInfo(
            "Past Continuous",
            "Subject + was/were + V1 + ing + Object",
            listOf("I was eating an apple.", "She was reading a book."),
            "भूतकाल (जारी)"
        ),
        TenseInfo(
            "Past Perfect",
            "Subject + had + V3 + Object",
            listOf("I had eaten an apple before you came.", "They had already left."),
            "भूतकाल (पूर्ण)"
        ),
        TenseInfo(
            "Past Perfect Continuous",
            "Subject + had + been + V1 + ing + since/for",
            listOf("I had been eating an apple for some time.", "He had been studying since morning."),
            "भूतकाल (पूर्ण जारी)"
        ),

        // FUTURE TENSES
        TenseInfo(
            "Future Simple",
            "Subject + will/shall + V1 + Object",
            listOf("I will eat an apple.", "They will come tomorrow."),
            "भविष्य काल (साधारण)"
        ),
        TenseInfo(
            "Future Continuous",
            "Subject + will be + V1 + ing + Object",
            listOf("I will be eating an apple.", "She will be dancing in the party."),
            "भविष्य काल (जारी)"
        ),
        TenseInfo(
            "Future Perfect",
            "Subject + will have + V3 + Object",
            listOf("I will have eaten an apple by then.", "He will have finished the work."),
            "भविष्य काल (पूर्ण)"
        ),
        TenseInfo(
            "Future Perfect Continuous",
            "Subject + will have been + V1 + ing + since/for",
            listOf("I will have been eating an apple for an hour.", "They will have been playing since 4 PM."),
            "भविष्य काल (पूर्ण जारी)"
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("English Tenses", color = Color.White, fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1565C0)
                )
            )
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            items(tenses) { tense ->

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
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
                                text = tense.name,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = tense.hindiMeaning,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Structure:",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.secondary
                        )

                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = MaterialTheme.shapes.small,
                            modifier = Modifier.padding(vertical = 4.dp)
                        ) {
                            Text(
                                text = tense.structure,
                                modifier = Modifier.padding(8.dp),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Examples:",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.secondary
                        )

                        tense.examples.forEach { example ->
                            Text(
                                text = "• $example",
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(start = 8.dp, top = 2.dp),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}
