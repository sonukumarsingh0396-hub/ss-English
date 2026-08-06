package com.example.sseng

import android.content.Intent
import android.net.Uri
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.sseng.ui.components.AppDrawer
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(
    isDarkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit,
) {
    val context = LocalContext.current
    val appPackageName = context.packageName
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = currentRoute != Screen.Splash.route,
        drawerContent = {
            AppDrawer(
                onHome = {
                    navController.navigate(Screen.Home.route)
                    scope.launch { drawerState.close() }
                },
                onVocabulary = {
                    navController.navigate(Screen.Vocabulary.route)
                    scope.launch { drawerState.close() }
                },
                onVerbs = {
                    navController.navigate(Screen.Verbs.route)
                    scope.launch { drawerState.close() }
                },
                onSentences = {
                    navController.navigate(Screen.Sentences.route)
                    scope.launch { drawerState.close() }
                },
                onModals = {
                    navController.navigate(Screen.Modals.route)
                    scope.launch { drawerState.close() }
                },
                onGrammar = {
                    navController.navigate(Screen.Grammar.route)
                    scope.launch { drawerState.close() }
                },
                onTenses = {
                    navController.navigate(Screen.Tenses.route)
                    scope.launch { drawerState.close() }
                },
                onQuiz = {
                    navController.navigate(Screen.Quiz.route)
                    scope.launch { drawerState.close() }
                },
                onSettings = {
                    navController.navigate(Screen.Settings.route)
                    scope.launch { drawerState.close() }
                },
                onShare = {
                    val sendIntent: Intent = Intent().apply {
                        action = Intent.ACTION_SEND
                        putExtra(Intent.EXTRA_TEXT, "Hey, check out this amazing English learning app: https://play.google.com/store/apps/details?id=$appPackageName")
                        type = "text/plain"
                    }
                    val shareIntent = Intent.createChooser(sendIntent, null)
                    context.startActivity(shareIntent)
                    scope.launch { drawerState.close() }
                },
                onRate = {
                    try {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$appPackageName")))
                    } catch (e: Exception) {
                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=$appPackageName")))
                    }
                    scope.launch { drawerState.close() }
                }
            )
        }
    ) {
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route
        ) {
            composable(Screen.Splash.route) {
                SplashScreen(navController)
            }

            composable(Screen.Home.route) {
                HomeScreen(
                    navController = navController,
                    onMenuClick = {
                        scope.launch {
                            drawerState.open()
                        }
                    }
                )
            }

            composable(Screen.Vocabulary.route) {
                VocabularyScreen()
            }

            composable(Screen.Verbs.route) {
                VerbsScreen(navController)
            }

            composable(Screen.Sentences.route) {
                SentencesScreen(navController)
            }

            composable(Screen.Modals.route) {
                ModalsScreen(navController)
            }

            composable(Screen.Grammar.route) {
                GrammarScreen(navController)
            }

            composable(Screen.PartsOfSpeech.route) {
                PartsOfSpeechScreen(navController)
            }

            composable(Screen.Voice.route) {
                VoiceScreen(navController)
            }

            composable(Screen.ReportedSpeech.route) {
                ReportedSpeechScreen(navController)
            }

            composable(Screen.Determiners.route) {
                DeterminersScreen(navController)
            }

            composable(Screen.Tenses.route) {
                TensesScreen(navController)
            }

            composable(Screen.Quiz.route) {
                QuizScreen(navController)
            }

            composable(Screen.VocabularyQuiz.route) {
                VocabularyQuizScreen(navController)
            }

            composable(Screen.Settings.route) {
                SettingsScreen(
                    navController = navController,
                    isDarkTheme = isDarkTheme,
                    onThemeChange = onThemeChange
                )
            }

            composable(
                route = Screen.Result.route,
                arguments = listOf(
                    navArgument("score") { type = NavType.IntType },
                    navArgument("total") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val score = backStackEntry.arguments?.getInt("score") ?: 0
                val total = backStackEntry.arguments?.getInt("total") ?: 0
                ResultScreen(navController, score, total)
            }
        }
    }
}
