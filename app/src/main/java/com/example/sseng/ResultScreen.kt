package com.example.sseng

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(

    navController: NavController,
    score: Int,
    total: Int,
) {

    val percentage = (score * 100) / total

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Quiz Result", color = Color(0xFF0D47A1))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE3F2FD)
                )
            )
        }
    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center

        ) {

            Text(
                text = "🎉 Quiz Completed",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1565C0)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Score",
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = "$score / $total",
                style = MaterialTheme.typography.displaySmall,
                color = Color(0xFF0D47A1)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Accuracy : $percentage%",
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(40.dp))

            Button(

                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1565C0)),
                onClick = {

                    navController.navigate(Screen.VocabularyQuiz.route) {
                        popUpTo(Screen.Quiz.route) { inclusive = false }
                    }

                }

            ) {

                Icon(Icons.Default.Refresh, null)

                Spacer(modifier = Modifier.width(8.dp))

                Text("Play Again")

            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(

                modifier = Modifier.fillMaxWidth(),

                onClick = {

                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }

                }

            ) {

                Icon(Icons.Default.Home, null)

                Spacer(modifier = Modifier.width(8.dp))

                Text("Home")

            }

        }
    }
}
