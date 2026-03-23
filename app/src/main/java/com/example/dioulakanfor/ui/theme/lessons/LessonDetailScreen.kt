package com.example.dioulakanfor.ui.lessons

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dioulakanfor.ui.auth.Orange

data class Word(
    val french: String,
    val dioula: String,
    val pronunciation: String,
    val emoji: String = "📖"
)

val lessonContent = mapOf(
    "salutations" to listOf(
        Word("Bonjour",        "I ni ce",       "i-ni-sé",      "👋"),
        Word("Bonsoir",        "I ni wula",     "i-ni-woula",   "🌙"),
        Word("Merci",          "I ni baara",    "i-ni-bâra",    "🙏"),
        Word("S'il te plaît",  "Hali",          "ha-li",        "😊"),
        Word("Au revoir",      "Kana kɛnɛ",     "ka-na-kè-nè",  "👋"),
        Word("Comment ça va?", "I ka kɛnɛ wa?", "i-ka-kè-nè-wa","🤝"),
        Word("Ça va bien",     "N ka kɛnɛ",     "n-ka-kè-nè",   "😄"),
        Word("Oui",            "Awo",           "a-wo",         "✅"),
        Word("Non",            "Ayi",           "a-yi",         "❌"),
        Word("Excuse-moi",     "Hakɛto",        "ha-kè-to",     "🙇"),
        Word("De rien",        "Wali",          "wa-li",        "😌"),
        Word("Bienvenue",      "Bisimila",      "bi-si-mi-la",  "🎉"),
    ),
    "chiffres" to listOf(
        Word("Un",    "Kelen",     "ke-len",       "1️⃣"),
        Word("Deux",  "Fila",      "fi-la",        "2️⃣"),
        Word("Trois", "Saba",      "sa-ba",        "3️⃣"),
        Word("Quatre","Naani",     "nâ-ni",        "4️⃣"),
        Word("Cinq",  "Duuru",     "dû-rou",       "5️⃣"),
        Word("Six",   "Wɔɔrɔ",    "wô-rô",        "6️⃣"),
        Word("Sept",  "Wolonwula", "wo-lon-wou-la","7️⃣"),
        Word("Huit",  "Seegi",     "sê-gui",       "8️⃣"),
        Word("Neuf",  "Kononton",  "ko-non-ton",   "9️⃣"),
        Word("Dix",   "Tan",       "tan",          "🔟"),
        Word("Vingt", "Mugan",     "mou-gan",      "2️⃣0️⃣"),
        Word("Cent",  "Kɛmɛ",      "kè-mè",        "💯"),
    ),
    "couleurs" to listOf(
        Word("Rouge",  "Jɛnba",    "djèn-ba",   "🔴"),
        Word("Bleu",   "Buluw",    "bou-lou",   "🔵"),
        Word("Vert",   "Gwɛlɛnin", "gwè-lè-nin","🟢"),
        Word("Blanc",  "Jɛ",       "djè",       "⚪"),
        Word("Noir",   "Fin",      "fin",       "⚫"),
        Word("Jaune",  "Nɔgɔnin",  "nô-gô-nin", "🟡"),
        Word("Orange", "Oransi",   "o-ran-si",  "🟠"),
        Word("Violet", "Viyolɛ",   "vi-yo-lè",  "🟣"),
        Word("Rose",   "Rɔsi",     "rô-si",     "🌸"),
        Word("Marron", "Marɔn",    "ma-rôn",    "🟤"),
    ),
    "famille" to listOf(
        Word("Père",      "Fa",         "fa",           "👨"),
        Word("Mère",      "Ba",         "ba",           "👩"),
        Word("Fils",      "Dɛnkɛ",      "dèn-kè",       "👦"),
        Word("Fille",     "Dɛnmuso",    "dèn-mou-so",   "👧"),
        Word("Frère",     "Kɔrɔ",       "kô-rô",        "👱"),
        Word("Sœur",      "Fa denmuso", "fa-dèn-mou-so","👱‍♀️"),
        Word("Grand-père","Kɔkɔ",       "kô-kô",        "👴"),
        Word("Grand-mère","Mama",       "ma-ma",        "👵"),
        Word("Oncle",     "Tonton",     "ton-ton",      "🧔"),
        Word("Tante",     "Tantɛ",      "tan-tè",       "👩‍🦱"),
        Word("Enfant",    "Dɛnmisɛn",  "dèn-mi-sèn",   "👶"),
        Word("Famille",   "Somɔgɔ",    "so-mô-gô",     "👨‍👩‍👧‍👦"),
    ),
    "nourriture" to listOf(
        Word("Manger",  "Dumuni",  "dou-mou-ni", "🍽️"),
        Word("Boire",   "Minɛ",    "mi-nè",      "🥤"),
        Word("Eau",     "Jii",     "dji",        "💧"),
        Word("Pain",    "Buru",    "bou-rou",    "🍞"),
        Word("Riz",     "Malo",    "ma-lo",      "🍚"),
        Word("Viande",  "Sogo",    "so-go",      "🥩"),
        Word("Poisson", "Jɛgɛ",    "djè-gè",     "🐟"),
        Word("Fruit",   "Furu",    "fou-rou",    "🍎"),
        Word("Légume",  "Fɛn",     "fèn",        "🥦"),
        Word("Sucre",   "Sukaro",  "sou-ka-ro",  "🍬"),
        Word("Sel",     "Kɔgɔ",    "kô-gô",      "🧂"),
        Word("Lait",    "Nɔnɔ",    "nô-nô",      "🥛"),
    ),
    "voyage" to listOf(
        Word("Route",    "Sira",     "si-ra",      "🛣️"),
        Word("Taxi",     "Takisi",   "ta-ki-si",   "🚕"),
        Word("Marché",   "Lujɛ",     "lou-djè",    "🏪"),
        Word("Hôtel",    "Otɛli",    "o-tè-li",    "🏨"),
        Word("Aéroport", "Aviyɔ so", "a-vi-yô-so", "✈️"),
        Word("Bagages",  "Jakɔrɔ",   "dja-kô-rô",  "🧳"),
        Word("Billet",   "Bilɛ",     "bi-lè",      "🎫"),
        Word("Gauche",   "Numankun", "nou-man-koun","⬅️"),
        Word("Droite",   "Nɔfɛ",     "nô-fè",      "➡️"),
        Word("Tout droit","Kɔrɔta",  "kô-rô-ta",   "⬆️"),
        Word("Arrêt",    "Jɔ",       "djô",        "🛑"),
        Word("Partir",   "Taa",      "tâ",         "🚶"),
    )
)

@Composable
fun LessonDetailScreen(navController: NavController, lessonId: String) {
    val lesson = lessons.find { it.id == lessonId }
    val words = lessonContent[lessonId] ?: emptyList()

    var currentIndex by remember { mutableStateOf(0) }
    var isFlipped by remember { mutableStateOf(false) }
    var showRecap by remember { mutableStateOf(false) }
    var learnedWords by remember { mutableStateOf(setOf<Int>()) }

    val progress = if (words.isNotEmpty()) (currentIndex.toFloat() / words.size) else 0f

    if (showRecap) {
        RecapScreen(
            lesson = lesson,
            words = words,
            learnedWords = learnedWords,
            onRestart = {
                currentIndex = 0
                isFlipped = false
                showRecap = false
                learnedWords = setOf()
            },
            onBack = { navController.popBackStack() }
        )
        return
    }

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
                        listOf(
                            lesson?.color ?: Orange,
                            (lesson?.color ?: Orange).copy(alpha = 0.7f)
                        )
                    )
                )
                .padding(16.dp)
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Outlined.ArrowBack, null, tint = Color.White)
                    }
                    lesson?.let {
                        Icon(it.icon, null, tint = Color.White, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(it.title, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = "${currentIndex + 1}/${words.size}",
                        fontSize = 14.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                // Barre de progression
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = Color.White,
                    trackColor = Color.White.copy(alpha = 0.3f)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Carte interactive
        if (words.isNotEmpty()) {
            val word = words[currentIndex]
            val color = lesson?.color ?: Orange

            // Flip animation
            val rotation by animateFloatAsState(
                targetValue = if (isFlipped) 180f else 0f,
                animationSpec = tween(400),
                label = "flip"
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .height(280.dp)
                    .graphicsLayer {
                        rotationY = rotation
                        cameraDistance = 12f * density
                    }
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        if (rotation <= 90f)
                            Brush.verticalGradient(listOf(color, color.copy(alpha = 0.7f)))
                        else
                            Brush.verticalGradient(listOf(Color.White, Color(0xFFFFFBF0)))
                    )
                    .clickable { isFlipped = !isFlipped },
                contentAlignment = Alignment.Center
            ) {
                if (rotation <= 90f) {
                    // Face avant — Français
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = word.emoji,
                            fontSize = 64.sp
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = word.french,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Touche pour voir en Dioula",
                            fontSize = 13.sp,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                } else {
                    // Face arrière — Dioula
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.graphicsLayer { rotationY = 180f }
                    ) {
                        Text(
                            text = word.dioula,
                            fontSize = 36.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = color,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(color.copy(alpha = 0.1f))
                                .padding(horizontal = 16.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = "🔊 ${word.pronunciation}",
                                fontSize = 16.sp,
                                color = color,
                                fontWeight = FontWeight.Medium
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Touche pour revenir",
                            fontSize = 13.sp,
                            color = Color.Gray
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Indicateurs de mots
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                words.forEachIndexed { index, _ ->
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 2.dp)
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(
                                when {
                                    index in learnedWords -> Color(0xFF009A44)
                                    index == currentIndex -> color
                                    else -> Color.LightGray
                                }
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Boutons navigation
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Bouton Précédent
                OutlinedButton(
                    onClick = {
                        if (currentIndex > 0) {
                            currentIndex--
                            isFlipped = false
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp),
                    shape = RoundedCornerShape(50),
                    border = ButtonDefaults.outlinedButtonBorder,
                    enabled = currentIndex > 0
                ) {
                    Icon(Icons.Outlined.ArrowBack, null)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Précédent")
                }

                // Bouton J'ai appris / Suivant
                Button(
                    onClick = {
                        learnedWords = learnedWords + currentIndex
                        if (currentIndex < words.size - 1) {
                            currentIndex++
                            isFlipped = false
                        } else {
                            showRecap = true
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp),
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(containerColor = color)
                ) {
                    Text(
                        text = if (currentIndex < words.size - 1) "J'ai appris ✓" else "Terminer 🎉",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Info conseil
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = (lesson?.color ?: Orange).copy(alpha = 0.1f)
                ),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Outlined.Lightbulb,
                        null,
                        tint = lesson?.color ?: Orange,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Touche la carte pour la retourner et voir la traduction en Dioula !",
                        fontSize = 12.sp,
                        color = Color(0xFF6B3A2A)
                    )
                }
            }
        }
    }
}

// ---- Écran Récapitulatif ----
@Composable
fun RecapScreen(
    lesson: Lesson?,
    words: List<Word>,
    learnedWords: Set<Int>,
    onRestart: () -> Unit,
    onBack: () -> Unit
) {
    val color = lesson?.color ?: Orange
    val score = learnedWords.size
    val total = words.size
    val percentage = if (total > 0) (score * 100) / total else 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Trophée
        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .background(color.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (percentage >= 80) "🏆" else if (percentage >= 50) "⭐" else "📚",
                fontSize = 48.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = if (percentage >= 80) "Excellent !" else if (percentage >= 50) "Bien joué !" else "Continue !",
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            color = color
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Tu as appris $score/$total mots",
            fontSize = 16.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Score circulaire
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(color.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "$percentage%",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = color
                )
                Text(
                    text = "Score",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Mots appris
        Text(
            text = "Mots appris :",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF6B3A2A),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        words.take(6).forEachIndexed { index, word ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = if (index in learnedWords) Icons.Outlined.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                    contentDescription = null,
                    tint = if (index in learnedWords) Color(0xFF009A44) else Color.LightGray,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "${word.french} → ${word.dioula}",
                    fontSize = 14.sp,
                    color = if (index in learnedWords) Color(0xFF6B3A2A) else Color.LightGray
                )
            }
        }

        if (words.size > 6) {
            Text(
                text = "... et ${words.size - 6} autres mots",
                fontSize = 13.sp,
                color = Color.Gray,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Boutons
        Button(
            onClick = onRestart,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = color)
        ) {
            Icon(Icons.Outlined.Refresh, null, tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Recommencer", color = Color.White, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(50)
        ) {
            Icon(Icons.Outlined.ArrowBack, null, tint = color)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Retour aux leçons", color = color, fontWeight = FontWeight.SemiBold)
        }
    }
}