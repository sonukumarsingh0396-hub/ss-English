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

data class Verb(
    val v1: String,
    val v2: String,
    val v3: String,
    val v4: String,
    val v5: String,
    val hindi: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VerbsScreen(navController: NavController) {

    val verbs = listOf(
        Verb("Arise", "Arose", "Arisen", "Arising", "Arises", "उठना"),
        Verb("Awake", "Awoke", "Awoken", "Awaking", "Awakes", "जागना"),
        Verb("Be", "Was/Were", "Been", "Being", "Is/Am/Are", "होना"),
        Verb("Beat", "Beat", "Beaten", "Beating", "Beats", "पीटना"),
        Verb("Become", "Became", "Become", "Becoming", "Becomes", "बनना"),
        Verb("Begin", "Began", "Begun", "Beginning", "Begins", "शुरू करना"),
        Verb("Bite", "Bit", "Bitten", "Biting", "Bites", "काटना"),
        Verb("Blow", "Blew", "Blown", "Blowing", "Blows", "हवा चलना"),
        Verb("Break", "Broke", "Broken", "Breaking", "Breaks", "तोड़ना"),
        Verb("Bring", "Brought", "Brought", "Bringing", "Brings", "लाना"),
        Verb("Build", "Built", "Built", "Building", "Builds", "बनाना"),
        Verb("Buy", "Bought", "Bought", "Buying", "Buys", "खरीदना"),
        Verb("Catch", "Caught", "Caught", "Catching", "Catches", "पकड़ना"),
        Verb("Choose", "Chose", "Chosen", "Choosing", "Chooses", "चुनना"),
        Verb("Come", "Came", "Come", "Coming", "Comes", "आना"),
        Verb("Cut", "Cut", "Cut", "Cutting", "Cuts", "काटना"),
        Verb("Do", "Did", "Done", "Doing", "Does", "करना"),
        Verb("Drink", "Drank", "Drunk", "Drinking", "Drinks", "पीना"),
        Verb("Drive", "Drove", "Driven", "Driving", "Drives", "गाड़ी चलाना"),
        Verb("Eat", "Ate", "Eaten", "Eating", "Eats", "खाना"),
        Verb("Fall", "Fell", "Fallen", "Falling", "Falls", "गिरना"),
        Verb("Find", "Found", "Found", "Finding", "Finds", "पाना"),
        Verb("Fly", "Flew", "Flown", "Flying", "Flies", "उड़ना"),
        Verb("Forget", "Forgot", "Forgotten", "Forgetting", "Forgets", "भूलना"),
        Verb("Get", "Got", "Got/Gotten", "Getting", "Gets", "पाना"),
        Verb("Give", "Gave", "Given", "Giving", "Gives", "देना"),
        Verb("Go", "Went", "Gone", "Going", "Goes", "जाना"),
        Verb("Grow", "Grew", "Grown", "Growing", "Grows", "बढ़ना"),
        Verb("Have", "Had", "Had", "Having", "Has", "पास होना"),
        Verb("Hear", "Heard", "Heard", "Hearing", "Hears", "सुनना"),
        Verb("Hide", "Hid", "Hidden", "Hiding", "Hides", "छिपाना"),
        Verb("Keep", "Kept", "Kept", "Keeping", "Keeps", "रखना"),
        Verb("Know", "Knew", "Known", "Knowing", "Knows", "जानना"),
        Verb("Learn", "Learnt", "Learnt", "Learning", "Learns", "सीखना"),
        Verb("Leave", "Left", "Left", "Leaving", "Leaves", "छोड़ना"),
        Verb("Make", "Made", "Made", "Making", "Makes", "बनाना"),
        Verb("Meet", "Met", "Met", "Meeting", "Meets", "मिलना")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Verb Forms", color = Color.White, fontWeight = FontWeight.Bold)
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(verbs) { verb ->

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
                                text = verb.v1,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = verb.hindi,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }

                        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), thickness = 0.5.dp)

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            VerbColumn("V2 (Past)", verb.v2)
                            VerbColumn("V3 (P.Participle)", verb.v3)
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            VerbColumn("V4 (ing)", verb.v4)
                            VerbColumn("V5 (s/es)", verb.v5)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun VerbColumn(label: String, value: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
