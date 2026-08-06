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

data class ModalInfo(
    val name: String,
    val use: String,
    val examples: List<String>,
    val hindi: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModalsScreen(navController: NavController) {

    val modals = listOf(
        ModalInfo(
            "Can",
            "Ability or Permission",
            listOf("I can swim.", "Can I come in?"),
            "सकता है (क्षमता/अनुमति)"
        ),
        ModalInfo(
            "Could",
            "Past Ability or Polite Request",
            listOf("I could run fast when I was young.", "Could you please help me?"),
            "सका / सकता था"
        ),
        ModalInfo(
            "May",
            "Possibility or Formal Permission",
            listOf("It may rain today.", "May I borrow your pen?"),
            "शायद / अनुमति"
        ),
        ModalInfo(
            "Might",
            "Weak Possibility",
            listOf("He might be at home.", "If I had money, I might buy a car."),
            "शायद ही"
        ),
        ModalInfo(
            "Should",
            "Advice or Suggestion",
            listOf("You should exercise daily.", "We should respect our elders."),
            "चाहिए (सलाह)"
        ),
        ModalInfo(
            "Must",
            "Strong Obligation or Necessity",
            listOf("You must follow the rules.", "We must stop at red light."),
            "ही चाहिए (ज़रूरी)"
        ),
        ModalInfo(
            "Would",
            "Past Habit or Polite Request",
            listOf("I would go to temple every day.", "Would you like some tea?"),
            "गा/गे/गी (विनम्र निवेदन)"
        ),
        ModalInfo(
            "Ought to",
            "Moral Obligation",
            listOf("We ought to love our country.", "You ought to help the poor."),
            "चाहिए (नैतिक कर्तव्य)"
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Modal Verbs", color = Color(0xFF0D47A1))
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

            items(modals) { modal ->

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
                                text = modal.name,
                                style = MaterialTheme.typography.titleLarge,
                                color = Color(0xFF1565C0),
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = modal.hindi,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.Gray
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Usage: ${modal.use}",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF0D47A1)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Examples:",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color(0xFF1565C0)
                        )

                        modal.examples.forEach { example ->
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
