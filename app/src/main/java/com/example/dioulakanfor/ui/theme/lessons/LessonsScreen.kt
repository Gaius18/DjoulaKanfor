package com.example.dioulakanfor.ui.lessons

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dioulakanfor.ui.auth.Orange

data class Lesson(
    val id: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val color: Color,
    val progress: Float,
    val totalWords: Int,
    val level: String
)

val lessons = listOf(
    Lesson("salutations", "Salutations",  "Bonjour, merci, au revoir...", Icons.Outlined.WavingHand,    Color(0xFFF07820), 0.0f, 12, "Débutant"),
    Lesson("chiffres",    "Chiffres",     "De 1 à 100 en Dioula",         Icons.Outlined.Pin,            Color(0xFF009A44), 0.0f, 20, "Débutant"),
    Lesson("couleurs",    "Couleurs",     "Rouge, bleu, vert...",          Icons.Outlined.Palette,        Color(0xFF8E44AD), 0.0f, 10, "Débutant"),
    Lesson("famille",     "Famille",      "Père, mère, frère...",          Icons.Outlined.FamilyRestroom, Color(0xFF2980B9), 0.0f, 15, "Intermédiaire"),
    Lesson("nourriture",  "Nourriture",   "Manger, boire, cuisiner...",    Icons.Outlined.Restaurant,     Color(0xFFE74C3C), 0.0f, 18, "Intermédiaire"),
    Lesson("voyage",      "Voyage",       "Route, taxi, marché...",        Icons.Outlined.DirectionsBus,  Color(0xFFF39C12), 0.0f, 14, "Avancé"),
)

@Composable
fun LessonsScreen(navController: NavController) {

    val niveaux = listOf("Débutant", "Intermédiaire", "Avancé")
    var selectedNiveau by remember { mutableStateOf("Débutant") }

    val filteredLessons = lessons.filter { it.level == selectedNiveau }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFBF0))
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        listOf(Color(0xFFF07820), Color(0xFFE67E22))
                    )
                )
                .padding(24.dp)
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Outlined.ArrowBack, null, tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Leçons",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Apprends le Dioula pas à pas 📚",
                    fontSize = 14.sp,
                    color = Color.White.copy(alpha = 0.9f),
                    modifier = Modifier.padding(start = 48.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Sélecteur de niveau
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            niveaux.forEach { niveau ->
                val isSelected = selectedNiveau == niveau
                val couleur = when (niveau) {
                    "Débutant"     -> Color(0xFF009A44)
                    "Intermédiaire"-> Color(0xFFF07820)
                    else           -> Color(0xFFE74C3C)
                }
                FilterChip(
                    selected = isSelected,
                    onClick = { selectedNiveau = niveau },
                    label = {
                        Text(
                            text = niveau,
                            fontSize = 13.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = couleur,
                        selectedLabelColor = Color.White,
                        containerColor = Color.White,
                        labelColor = Color.Gray
                    ),
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Stats du niveau
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StatItem(
                    value = "${filteredLessons.size}",
                    label = "Leçons",
                    color = Orange
                )
                StatItem(
                    value = "${filteredLessons.sumOf { it.totalWords }}",
                    label = "Mots",
                    color = Color(0xFF009A44)
                )
                StatItem(
                    value = "${(filteredLessons.count { it.progress > 0 })}",
                    label = "Complétées",
                    color = Color(0xFF2980B9)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Niveau $selectedNiveau",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF6B3A2A),
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filteredLessons) { lesson ->
                LessonCard(
                    lesson = lesson,
                    onClick = { navController.navigate("lesson_detail/${lesson.id}") }
                )
            }
        }
    }
}

@Composable
fun StatItem(value: String, label: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            color = color
        )
        Text(
            text = label,
            fontSize = 12.sp,
            color = Color.Gray
        )
    }
}

@Composable
fun LessonCard(lesson: Lesson, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(lesson.color.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = lesson.icon,
                    contentDescription = lesson.title,
                    tint = lesson.color,
                    modifier = Modifier.size(28.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = lesson.title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF6B3A2A)
                    )
                    // Badge niveau
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(lesson.color.copy(alpha = 0.15f))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = lesson.level,
                            fontSize = 10.sp,
                            color = lesson.color,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = lesson.subtitle,
                    fontSize = 13.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { lesson.progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = lesson.color,
                    trackColor = lesson.color.copy(alpha = 0.2f)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${lesson.totalWords} mots",
                        fontSize = 11.sp,
                        color = Color.Gray
                    )
                    Text(
                        text = "${(lesson.progress * 100).toInt()}%",
                        fontSize = 11.sp,
                        color = lesson.color,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                imageVector = Icons.Outlined.ChevronRight,
                contentDescription = null,
                tint = lesson.color
            )
        }
    }
}