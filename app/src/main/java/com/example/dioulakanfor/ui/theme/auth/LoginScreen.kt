package com.example.dioulakanfor.ui.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dioulakanfor.navigation.Routes
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import com.example.dioulakanfor.R
@Composable
fun LoginScreen(navController: NavController) {
    var email        by remember { mutableStateOf("") }
    var motDePasse   by remember { mutableStateOf("") }
    var mdpVisible   by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 32.dp, vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Logo
        Image(
            painter = painterResource(id = R.drawable.logo_dkf),
            contentDescription = "Logo DKF",
            modifier = Modifier.size(80.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Dioulakanfoh",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Orange
        )
        Spacer(modifier = Modifier.height(32.dp))

        // Titre
        Text(
            text = "Se connecter",
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Bon retour parmi nous ! 👋",
            fontSize = 14.sp,
            color = Color.Gray
        )
        Spacer(modifier = Modifier.height(32.dp))

        // Champ Email
        AuthTextField(
            value = email,
            onValueChange = { email = it },
            placeholder = "Email",
            keyboardType = KeyboardType.Email,
            leadingIcon = { Icon(Icons.Outlined.Email, null, tint = Orange) }
        )
        Spacer(modifier = Modifier.height(14.dp))

        // Champ Mot de passe
        AuthTextField(
            value = motDePasse,
            onValueChange = { motDePasse = it },
            placeholder = "Mot de passe",
            isPassword = true,
            passwordVisible = mdpVisible,
            onTogglePassword = { mdpVisible = !mdpVisible },
            leadingIcon = { Icon(Icons.Outlined.Lock, null, tint = Orange) }
        )

        // Mot de passe oublié
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            TextButton(onClick = { }) {
                Text(
                    text = "Mot de passe oublié ?",
                    color = Orange,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
        Spacer(modifier = Modifier.height(20.dp))

        // Bouton Se connecter
        Button(
            onClick = { navController.navigate(Routes.HOME) },
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = Orange)
        ) {
            Text(
                text = "Se connecter",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
        Spacer(modifier = Modifier.height(20.dp))

        // Séparateur
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            HorizontalDivider(modifier = Modifier.weight(1f), color = Color.LightGray)
            Text("  ou  ", color = Color.Gray, fontSize = 13.sp)
            HorizontalDivider(modifier = Modifier.weight(1f), color = Color.LightGray)
        }
        Spacer(modifier = Modifier.height(20.dp))

        // Bouton Google
        OutlinedButton(
            onClick = { },
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(50),
            border = BorderStroke(1.dp, Color.LightGray),
            colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White)
        ) {
            Text("G", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF4285F4))
            Spacer(modifier = Modifier.width(10.dp))
            Text("Continuer avec ", fontSize = 15.sp, color = Color.Black)
            Text("Google", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color(0xFF4285F4))
        }
        Spacer(modifier = Modifier.height(24.dp))

        // Lien S'inscrire
        Row {
            Text("Pas de compte ? ", color = Color.Gray, fontSize = 13.sp)
            TextButton(
                onClick = { navController.navigate(Routes.REGISTER) },
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(
                    text = "S'inscrire",
                    color = Orange,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}