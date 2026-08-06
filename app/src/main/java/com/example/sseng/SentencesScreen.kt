package com.example.sseng

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import android.speech.tts.TextToSpeech
import androidx.navigation.NavController
import java.util.*

data class DailySentence(
    val english: String,
    val hindi: String,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SentencesScreen(navController: NavController) {
    val context = LocalContext.current
    val tts = remember {
        TextToSpeech(context) {}.apply {
            language = Locale.US
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            tts.stop()
            tts.shutdown()
        }
    }

    val sentences = listOf(
        DailySentence("How are you?", "आप कैसे हैं?"),
        DailySentence("I am fine, thank you.", "मैं ठीक हूँ, धन्यवाद।"),
        DailySentence("What is your name?", "आपका नाम क्या है?"),
        DailySentence("My name is John.", "मेरा नाम जॉन है।"),
        DailySentence("Where do you live?", "आप कहाँ रहते हैं?"),
        DailySentence("I live in Delhi.", "मैं दिल्ली में रहता हूँ।"),
        DailySentence("Nice to meet you.", "आपसे मिलकर अच्छा लगा।"),
        DailySentence("What do you do?", "आप क्या करते हैं?"),
        DailySentence("I am a student.", "मैं एक छात्र हूँ।"),
        DailySentence("Can you help me?", "क्या आप मेरी मदद कर सकते हैं?"),
        DailySentence("Yes, of course.", "हाँ, बिल्कुल।"),
        DailySentence("I am sorry.", "मुझे खेद है / मुझे माफ़ करें।"),
        DailySentence("It's okay.", "कोई बात नहीं।"),
        DailySentence("Thank you very much.", "आपका बहुत-बहुत धन्यवाद।"),
        DailySentence("You are welcome.", "आपका स्वागत है।"),
        DailySentence("What time is it?", "कितने बजे हैं?"),
        DailySentence("It is five o'clock.", "पाँच बजे हैं।"),
        DailySentence("I am hungry.", "मुझे भूख लगी है।"),
        DailySentence("Let's go.", "चलो चलें।"),
        DailySentence("Wait a minute.", "एक मिनट रुकिए।"),
        // Present Perfect Tense Sentences
        DailySentence("She has written a letter.", "उसने एक पत्र लिखा है।"),
        DailySentence("They have completed the project.", "उन्होंने प्रोजेक्ट पूरा कर लिया है।"),
        DailySentence("He has washed the car.", "उसने कार धो ली है।"),
        DailySentence("I have finished my homework.", "मैंने अपना होमवर्क पूरा कर लिया है।"),
        DailySentence("The teacher has explained the lesson.", "शिक्षक ने पाठ समझा दिया है।"),
        DailySentence("We have planted many trees.", "हमने कई पेड़ लगाए हैं।"),
        DailySentence("My mother has cooked dinner.", "मेरी माँ ने रात का खाना बनाया है।"),
        DailySentence("The police have arrested the thief.", "पुलिस ने चोर को गिरफ्तार कर लिया है।"),
        DailySentence("The company has launched a new product.", "कंपनी ने एक नया उत्पाद लॉन्च किया है।"),
        DailySentence("The doctor has treated the patient.", "डॉक्टर ने मरीज का इलाज किया है।"),
        DailySentence("The students have cleaned the classroom.", "छात्रों ने कक्षा की सफाई की है।"),
        DailySentence("She has painted the wall.", "उसने दीवार पर पेंट किया है।"),
        DailySentence("They have repaired the road.", "उन्होंने सड़क की मरम्मत की है।"),
        DailySentence("I have bought a new bicycle.", "मैंने एक नई साइकिल खरीदी है।"),
        DailySentence("He has answered all the questions.", "उसने सभी सवालों के जवाब दिए हैं।"),
        DailySentence("The chef has prepared the meal.", "शेफ ने भोजन तैयार किया है।"),
        DailySentence("We have decorated the room.", "हमने कमरा सजाया है।"),
        DailySentence("The mechanic has fixed the bike.", "मैकेनिक ने बाइक ठीक कर दी है।"),
        DailySentence("My father has paid the bill.", "मेरे पिता ने बिल का भुगतान कर दिया है।"),
        DailySentence("The workers have built a bridge.", "मजदूरों ने एक पुल बनाया है।"),
        DailySentence("She has sent an email.", "उसने एक ईमेल भेजा है।"),
        DailySentence("They have opened a new shop.", "उन्होंने एक नई दुकान खोली है।"),
        DailySentence("I have read the book.", "मैंने किताब पढ़ ली है।"),
        DailySentence("He has broken the window.", "उसने खिड़की तोड़ दी है।"),
        DailySentence("The gardener has watered the plants.", "माली ने पौधों को पानी दिया है।"),
        DailySentence("The children have flown a kite.", "बच्चों ने पतंग उड़ाई है।"),
        DailySentence("My brother has cleaned the computer.", "मेरे भाई ने कंप्यूटर साफ किया है।"),
        DailySentence("The team has won the match.", "टीम ने मैच जीत लिया है।"),
        DailySentence("She has made a cake.", "उसने एक केक बनाया है।"),
        DailySentence("We have collected the money.", "हमने पैसे इकट्ठे किए हैं।"),
        DailySentence("The manager has approved the plan.", "मैनेजर ने योजना को मंजूरी दे दी है।"),
        DailySentence("They have invited many guests.", "उन्होंने कई मेहमानों को आमंत्रित किया है।"),
        DailySentence("I have solved the problem.", "मैंने समस्या का समाधान कर लिया है।"),
        DailySentence("He has caught the ball.", "उसने गेंद पकड़ ली है।"),
        DailySentence("The nurse has given the medicine.", "नर्स ने दवा दे दी है।"),
        DailySentence("The engineer has designed the building.", "इंजीनियर ने इमारत का डिजाइन तैयार किया है।"),
        DailySentence("She has organized the event.", "उसने कार्यक्रम का आयोजन किया है।"),
        DailySentence("They have finished the work.", "उन्होंने काम खत्म कर लिया है।"),
        DailySentence("We have watched the movie.", "हमने फिल्म देखी है।"),
        DailySentence("The boy has kicked the football.", "लड़के ने फुटबॉल को लात मारी है।")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Daily Use Sentences", color = Color(0xFF0D47A1))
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(sentences) { item ->

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = item.english,
                                style = MaterialTheme.typography.titleMedium,
                                color = Color(0xFF1565C0),
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = item.hindi,
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color(0xFF0D47A1)
                            )
                        }

                        IconButton(
                            onClick = {
                                tts.speak(item.english, TextToSpeech.QUEUE_FLUSH, null, null)
                            }
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Listen",
                                tint = Color(0xFF1565C0)
                            )
                        }
                    }
                }
            }
        }
    }
}
