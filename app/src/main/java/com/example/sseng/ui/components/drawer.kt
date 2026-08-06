package com.example.sseng.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.Help
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun AppDrawer(
    onHome: () -> Unit,
    onVocabulary: () -> Unit,
    onVerbs: () -> Unit = {},
    onSentences: () -> Unit = {},
    onModals: () -> Unit = {},
    onGrammar: () -> Unit = {},
    onTenses: () -> Unit = {},
    onQuiz: () -> Unit,
    onFavorites: () -> Unit = {},
    onSettings: () -> Unit = {},
    onShare: () -> Unit = {},
    onRate: () -> Unit = {},
) {

    ModalDrawerSheet(
        modifier = Modifier.fillMaxWidth(0.82f),
        drawerContainerColor = Color(0xFFF5F7FA)
    ) {
        // Header with Gradient
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF1565C0), Color(0xFF42A5F5))
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Surface(
                    modifier = Modifier.size(80.dp),
                    shape = RoundedCornerShape(20.dp),
                    color = Color.White.copy(alpha = 0.2f)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("📘", style = MaterialTheme.typography.displaySmall)
                    }
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    "SS English",
                    color = Color.White,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Master Your English",
                    color = Color.White.copy(alpha = 0.8f),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp)
        ) {
            item {
                DrawerItem("Home", Icons.Default.Home, Color(0xFF1565C0), onHome)
                DrawerItem("Vocabulary", Icons.AutoMirrored.Filled.MenuBook, Color(0xFF7B1FA2), onVocabulary)
                DrawerItem("Verbs", Icons.Default.Edit, Color(0xFF2E7D32), onVerbs)
                DrawerItem("Sentences", Icons.AutoMirrored.Filled.Chat, Color(0xFFEF6C00), onSentences)
                DrawerItem("Modals", Icons.Default.FlashOn, Color(0xFFD84315), onModals)
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp, horizontal = 12.dp), color = Color.LightGray.copy(alpha = 0.5f))
                DrawerItem("Grammar", Icons.Default.Book, Color(0xFF00838F), onGrammar)
                DrawerItem("Tenses", Icons.Default.Timer, Color(0xFFF9A825), onTenses)
                DrawerItem("Quiz", Icons.AutoMirrored.Filled.Help, Color(0xFFC62828), onQuiz)
                DrawerItem("Favorites", Icons.Default.Favorite, Color(0xFFE91E63), onFavorites)
                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp, horizontal = 12.dp), color = Color.LightGray.copy(alpha = 0.5f))
                DrawerItem("Share App", Icons.Default.Share, Color(0xFF4CAF50), onShare)
                DrawerItem("Rate App", Icons.Default.Star, Color(0xFFFFC107), onRate)
                DrawerItem("Settings", Icons.Default.Settings, Color(0xFF607D8B), onSettings)
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun DrawerItem(
    title: String,
    icon: ImageVector,
    color: Color,
    onClick: () -> Unit
) {
    Surface(
        color = Color.Transparent,
        modifier = Modifier
            .padding(vertical = 4.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(color.copy(alpha = 0.1f), RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = color,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(Modifier.width(16.dp))
            Text(
                text = title,
                color = Color(0xFF263238),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
