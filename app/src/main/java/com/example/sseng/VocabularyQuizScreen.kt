package com.example.sseng

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VocabularyQuizScreen(
    navController: NavController,
) {

    val questions = QuizData.vocabularyQuestions

    var currentQuestion by remember {
        mutableIntStateOf(0)
    }

    var selectedOption by remember {
        mutableIntStateOf(-1)
    }

    var score by remember {
        mutableIntStateOf(0)
    }

    val question = questions[currentQuestion]

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Vocabulary Quiz", color = Color(0xFF0D47A1))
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

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp)
        ) {

            Text(
                text = "Question ${currentQuestion + 1} / ${questions.size}",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = question.question,
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(20.dp))

            question.options.forEachIndexed { index, option ->

                val buttonColor = if (selectedOption == index) {
                    ButtonDefaults.outlinedButtonColors(containerColor = Color(0xFFBBDEFB))
                } else {
                    ButtonDefaults.outlinedButtonColors()
                }

                OutlinedButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    colors = buttonColor,
                    onClick = {
                        if (selectedOption == -1) {
                            selectedOption = index
                        }
                    }

                ) {

                    Text(option)

                }

            }

            Spacer(modifier = Modifier.height(30.dp))

            Button(

                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1565C0)),
                enabled = selectedOption != -1,

                onClick = {

                    if (selectedOption == question.correctAnswerIndex) {
                        score++
                    }

                    if (currentQuestion < questions.lastIndex) {

                        currentQuestion++
                        selectedOption = -1

                    } else {

                        navController.navigate(Screen.Result.createRoute(score, questions.size)) {
                            popUpTo(Screen.Quiz.route) { inclusive = false }
                        }

                    }

                }

            ) {

                Text("Next", color = Color.White)

            }

        }
    }
}
