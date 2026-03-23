package com.example.dioulakanfor.ui.auth

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dioulakanfor.R
import com.example.dioulakanfor.navigation.Routes

@Composable
fun OnboardingScreen(navController: NavController) {
    var currentPage  by remember { mutableStateOf(0) }
    var prenom       by remember { mutableStateOf("") }
    var age          by remember { mutableStateOf("") }
    var objectif     by remember { mutableStateOf("") }
    var tempsParJour by remember { mutableStateOf("") }
    var pourquoi     by remember { mutableStateOf("") }

    val objectifs = listOf(
        "Parler avec ma famille",
        "Voyager en Côte d'Ivoire",
        "Raisons professionnelles",
        "Culture & curiosité"
    )
    val tempsOptions = listOf("5 min", "10 min", "15 min", "30 min+")
    val pourquoiOptions = listOf(
        "Mes parents parlent Dioula",
        "Je vis en Côte d'Ivoire",
        "J'ai des amis Dioula",
        "Par passion des langues"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Contenu animé
        AnimatedContent(
            targetState = currentPage,
            transitionSpec = {
                if (targetState > initialState) {
                    slideInHorizontally { it } + fadeIn() togetherWith
                            slideOutHorizontally { -it } + fadeOut()
                } else {
                    slideInHorizontally { -it } + fadeIn() togetherWith
                            slideOutHorizontally { it } + fadeOut()
                }
            },
            modifier = Modifier.weight(1f),
            label = "pageContent"
        ) { page ->
            when (page) {
                0 -> PageBienvenue()
                1 -> PageInfosPerso(
                    prenom = prenom,
                    onPrenomChange = { prenom = it },
                    age = age,
                    onAgeChange = { age = it },
                    pourquoiOptions = pourquoiOptions,
                    selectedPourquoi = pourquoi,
                    onPourquoiSelect = { pourquoi = it }
                )
                2 -> PageObjectifs(
                    objectifs = objectifs,
                    selectedObjectif = objectif,
                    onObjectifSelect = { objectif = it },
                    tempsOptions = tempsOptions,
                    selectedTemps = tempsParJour,
                    onTempsSelect = { tempsParJour = it }
                )
            }
        }

        // Indicateurs de pages
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(3) { index ->
                val width by animateDpAsState(
                    targetValue = if (currentPage == index) 24.dp else 8.dp,
                    animationSpec = spring(stiffness = Spring.StiffnessMedium),
                    label = "indicator"
                )
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .size(width, 8.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(
                            if (currentPage == index) Orange
                            else Orange.copy(alpha = 0.3f)
                        )
                )
            }
        }

        // Boutons navigation
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (currentPage > 0) {
                OutlinedButton(
                    onClick = { currentPage-- },
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(1.dp, Orange),
                    modifier = Modifier.height(52.dp)
                ) {
                    Icon(Icons.Outlined.ArrowBack, null, tint = Orange)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Retour", color = Orange, fontWeight = FontWeight.SemiBold)
                }
            } else {
                Spacer(modifier = Modifier.width(1.dp))
            }

            Button(
                onClick = {
                    if (currentPage < 2) currentPage++
                    else navController.navigate(Routes.HOME) {
                        popUpTo(Routes.REGISTER) { inclusive = true }
                    }
                },
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = Orange),
                modifier = Modifier.height(52.dp)
            ) {
                Text(
                    text = if (currentPage < 2) "Suivant" else "Commencer !",
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    if (currentPage < 2) Icons.Outlined.ArrowForward else Icons.Outlined.Check,
                    null, tint = Color.White
                )
            }
        }
    }
}

@Composable
fun PageBienvenue() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo_dkf),
            contentDescription = "Logo DKF",
            modifier = Modifier.size(120.dp)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Bienvenue sur\nDioulakanfoh",
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Orange,
            textAlign = TextAlign.Center,
            lineHeight = 38.sp
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Apprends le Dioula à ton rythme,\noù que tu sois ! 🇨🇮",
            fontSize = 16.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            lineHeight = 24.sp
        )
        Spacer(modifier = Modifier.height(32.dp))
        listOf(
            Pair(Icons.Outlined.MenuBook,    "Leçons structurées par niveau"),
            Pair(Icons.Outlined.Podcasts,    "Podcasts de locuteurs natifs"),
            Pair(Icons.Outlined.EmojiEvents, "Suivi de ta progression")
        ).forEach { (icon, text) ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Orange.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, null, tint = Orange, modifier = Modifier.size(20.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(text = text, fontSize = 15.sp, color = Color(0xFF6B3A2A))
            }
        }
    }
}

@Composable
fun PageInfosPerso(
    prenom: String,
    onPrenomChange: (String) -> Unit,
    age: String,
    onAgeChange: (String) -> Unit,
    pourquoiOptions: List<String>,
    selectedPourquoi: String,
    onPourquoiSelect: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Parle-nous de toi ! 👋",
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text("Pour personnaliser ton apprentissage", fontSize = 14.sp, color = Color.Gray)
        Spacer(modifier = Modifier.height(32.dp))
        OutlinedTextField(
            value = prenom,
            onValueChange = onPrenomChange,
            placeholder = { Text("Ton prénom", color = Color.LightGray) },
            leadingIcon = { Icon(Icons.Outlined.Person, null, tint = Orange) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Orange,
                unfocusedBorderColor = Orange.copy(alpha = 0.5f),
                cursorColor = Orange
            ),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = age,
            onValueChange = onAgeChange,
            placeholder = { Text("Ton âge", color = Color.LightGray) },
            leadingIcon = { Icon(Icons.Outlined.Cake, null, tint = Orange) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Orange,
                unfocusedBorderColor = Orange.copy(alpha = 0.5f),
                cursorColor = Orange
            ),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            "Pourquoi apprendre le Dioula ?",
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF6B3A2A),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))
        pourquoiOptions.forEach { option ->
            val isSelected = selectedPourquoi == option
            OutlinedButton(
                onClick = { onPourquoiSelect(option) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(
                    if (isSelected) 2.dp else 1.dp,
                    if (isSelected) Orange else Color.LightGray
                ),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = if (isSelected) Orange.copy(alpha = 0.1f) else Color.White
                )
            ) {
                Text(
                    option,
                    color = if (isSelected) Orange else Color.Gray,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun PageObjectifs(
    objectifs: List<String>,
    selectedObjectif: String,
    onObjectifSelect: (String) -> Unit,
    tempsOptions: List<String>,
    selectedTemps: String,
    onTempsSelect: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Ton objectif 🎯",
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text("On adaptera ton parcours selon tes buts", fontSize = 14.sp, color = Color.Gray)
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            "Mon objectif principal :",
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF6B3A2A),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))
        objectifs.forEach { option ->
            val isSelected = selectedObjectif == option
            OutlinedButton(
                onClick = { onObjectifSelect(option) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(
                    if (isSelected) 2.dp else 1.dp,
                    if (isSelected) Orange else Color.LightGray
                ),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = if (isSelected) Orange.copy(alpha = 0.1f) else Color.White
                )
            ) {
                Text(
                    option,
                    color = if (isSelected) Orange else Color.Gray,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                    fontSize = 14.sp
                )
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            "Temps d'apprentissage par jour :",
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF6B3A2A),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            tempsOptions.forEach { option ->
                val isSelected = selectedTemps == option
                OutlinedButton(
                    onClick = { onTempsSelect(option) },
                    modifier = Modifier.weight(1f).height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(
                        if (isSelected) 2.dp else 1.dp,
                        if (isSelected) Orange else Color.LightGray
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = if (isSelected) Orange.copy(alpha = 0.1f) else Color.White
                    )
                ) {
                    Text(
                        option,
                        color = if (isSelected) Orange else Color.Gray,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}