package com.example.sseng

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import android.speech.tts.TextToSpeech
import java.util.*

data class Word(
    val english: String,
    val meaning: String,
    val hindi: String,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VocabularyScreen() {
    val context = LocalContext.current
    val tts = remember {
        TextToSpeech(context) { _ ->
        }.apply {
            language = Locale.US
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            tts.stop()
            tts.shutdown()
        }
    }

    val words = listOf(
        Word("Apple", "A round fruit", "सेब"),
        Word("Book", "A collection of pages", "किताब"),
        Word("Water", "A transparent liquid", "पानी"),
        Word("School", "A place to study", "विद्यालय"),
        Word("Teacher", "A person who teaches", "शिक्षक"),
        Word("Student", "A person who learns", "छात्र"),
        Word("Dog", "A domestic animal", "कुत्ता"),
        Word("Cat", "A small domestic animal", "बिल्ली"),
        Word("Lion", "The king of the jungle", "शेर"),
        Word("Flower", "The colorful part of a plant", "फूल"),

        // New Useful Words
        Word("Opportunity", "A set of circumstances that makes it possible to do something", "अवसर"),
        Word("Persistent", "Continuing firmly in a course of action", "दृढ़"),
        Word("Knowledge", "Facts, information, and skills acquired through experience", "ज्ञान"),
        Word("Challenge", "A task or situation that tests someone's abilities", "चुनौती"),
        Word("Success", "The accomplishment of an aim or purpose", "सफलता"),
        Word("Imagine", "Form a mental image or concept", "कल्पना करना"),
        Word("Improve", "Make or become better", "सुधारना"),
        Word("Believe", "Accept that something is true", "विश्वास करना"),
        Word("Experience", "Practical contact with and observation of facts or events", "अनुभव"),
        Word("Education", "The process of receiving or giving systematic instruction", "शिक्षा"),
        Word("Community", "A group of people living in the same place", "समुदाय"),
        Word("Creativity", "The use of imagination or original ideas", "रचनात्मकता"),
        Word("Determined", "Having made a firm decision and being resolved not to change it", "दृढ़निश्चयी"),
        Word("Environment", "The surroundings or conditions in which a person lives", "पर्यावरण"),
        Word("Growth", "The process of increasing in size or importance", "विकास"),

        Word("Abandon", "To leave behind", "छोड़ देना"),
        Word("Ability", "Skill or power", "क्षमता"),
        Word("Able", "Having the power to do", "सक्षम"),
        Word("Abroad", "In another country", "विदेश में"),
        Word("Absolute", "Complete", "पूर्ण"),
        Word("Absorb", "To take in", "अवशोषित करना"),
        Word("Abstract", "Existing in thought", "अमूर्त"),
        Word("Abuse", "To treat badly", "दुर्व्यवहार"),
        Word("Academic", "Related to education", "शैक्षणिक"),
        Word("Accept", "To receive willingly", "स्वीकार करना"),
        Word("Access", "Permission to enter", "प्रवेश"),
        Word("Accident", "An unexpected event", "दुर्घटना"),
        Word("Accompany", "To go with", "साथ जाना"),
        Word("Accomplish", "To complete successfully", "पूरा करना"),
        Word("According", "As stated by", "के अनुसार"),
        Word("Account", "A record or report", "खाता / विवरण"),
        Word("Accurate", "Correct", "सटीक"),
        Word("Accuse", "To blame", "आरोप लगाना"),
        Word("Achieve", "To succeed", "प्राप्त करना"),
        Word("Achievement", "Success", "उपलब्धि"),
        Word("Acknowledge", "To admit", "स्वीकार करना"),
        Word("Acquire", "To obtain", "प्राप्त करना"),
        Word("Across", "From one side to another", "पार"),
        Word("Act", "To do something", "कार्य करना"),
        Word("Action", "Something done", "कार्य"),
        Word("Active", "Busy and energetic", "सक्रिय"),
        Word("Activity", "Something you do", "गतिविधि"),
        Word("Actor", "A person who acts", "अभिनेता"),
        Word("Actress", "A female actor", "अभिनेत्री"),
        Word("Actual", "Real", "वास्तविक"),
        Word("Adapt", "To adjust", "अनुकूल बनाना"),
        Word("Add", "To join", "जोड़ना"),
        Word("Addition", "The act of adding", "जोड़"),
        Word("Address", "Place where someone lives", "पता"),
        Word("Adequate", "Enough", "पर्याप्त"),
        Word("Admire", "To respect", "प्रशंसा करना"),
        Word("Admit", "To allow or confess", "स्वीकार करना"),
        Word("Adopt", "To take as one's own", "गोद लेना / अपनाना"),
        Word("Adult", "A grown-up person", "वयस्क"),
        Word("Advance", "To move forward", "आगे बढ़ना"),
        Word("Advantage", "Benefit", "लाभ"),
        Word("Adventure", "An exciting experience", "रोमांच"),
        Word("Advice", "Suggestion", "सलाह"),
        Word("Advise", "To give advice", "सलाह देना"),
        Word("Affair", "Matter or event", "मामला"),
        Word("Affect", "To influence", "प्रभावित करना"),
        Word("Afford", "To have enough money for", "वहन करना"),
        Word("Afraid", "Feeling fear", "डरा हुआ"),
        Word("Again", "One more time", "फिर से"),
        Word("Accredit", "In opposition to", "के विरुद्ध"),
        Word("Acquest", "In opposition to", "के विरुद्ध"),
        Word("Adipose", "In opposition to", "के विरुद्ध"),
        Word("Adjudge", "In opposition to", "के विरुद्ध"),
        Word("Adjourn", "In opposition to", "के विरुद्ध"),
        Word("Adjuration", "In opposition to", "के विरुद्ध"),
        Word("Adrad", "In opposition to", "के विरुद्ध"),
        Word("adroit", "In opposition to", "के विरुद्ध"),
        Word("Adore", "In opposition to", "के विरुद्ध"),
        Word("", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),
        Word("Against", "In opposition to", "के विरुद्ध"),

    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Vocabulary", color = Color.White)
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
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            items(words) { word ->

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(
                                text = word.english,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.primary
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = word.meaning,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = word.hindi,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }

                        IconButton(
                            onClick = {
                                tts.speak(word.english, TextToSpeech.QUEUE_FLUSH, null, null)
                            }
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Pronounce",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    }
}
