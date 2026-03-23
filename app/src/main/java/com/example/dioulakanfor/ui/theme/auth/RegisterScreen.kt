package com.example.dioulakanfor.ui.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dioulakanfor.R
import com.example.dioulakanfor.navigation.Routes

val Orange = Color(0xFFF07820)

@Composable
fun RegisterScreen(navController: NavController) {
    var nom              by remember { mutableStateOf("") }
    var email            by remember { mutableStateOf("") }
    var motDePasse       by remember { mutableStateOf("") }
    var confirmerMdp     by remember { mutableStateOf("") }
    var mdpVisible       by remember { mutableStateOf(false) }
    var confirmerVisible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 32.dp, vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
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
        Text(
            text = "Créer un compte",
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(28.dp))

        AuthTextField(
            value = nom,
            onValueChange = { nom = it },
            placeholder = "Nom",
            leadingIcon = { Icon(Icons.Outlined.Person, null, tint = Orange) }
        )
        Spacer(modifier = Modifier.height(14.dp))
        AuthTextField(
            value = email,
            onValueChange = { email = it },
            placeholder = "Email",
            keyboardType = KeyboardType.Email,
            leadingIcon = { Icon(Icons.Outlined.Person, null, tint = Orange) }
        )
        Spacer(modifier = Modifier.height(14.dp))
        AuthTextField(
            value = motDePasse,
            onValueChange = { motDePasse = it },
            placeholder = "Mot de passe",
            isPassword = true,
            passwordVisible = mdpVisible,
            onTogglePassword = { mdpVisible = !mdpVisible },
            leadingIcon = { Icon(Icons.Outlined.MailOutline, null, tint = Orange) }
        )
        Spacer(modifier = Modifier.height(14.dp))
        AuthTextField(
            value = confirmerMdp,
            onValueChange = { confirmerMdp = it },
            placeholder = "Confirmer le mot de passe",
            isPassword = true,
            passwordVisible = confirmerVisible,
            onTogglePassword = { confirmerVisible = !confirmerVisible },
            leadingIcon = { Icon(Icons.Outlined.Lock, null, tint = Orange) }
        )
        Spacer(modifier = Modifier.height(28.dp))

        Button(
            onClick = { navController.navigate(Routes.ONBOARDING) },
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = Orange)
        ) {
            Text("S'inscrire", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }
        Spacer(modifier = Modifier.height(20.dp))

        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            HorizontalDivider(modifier = Modifier.weight(1f), color = Color.LightGray)
            Text("  ou  ", color = Color.Gray, fontSize = 13.sp)
            HorizontalDivider(modifier = Modifier.weight(1f), color = Color.LightGray)
        }
        Spacer(modifier = Modifier.height(20.dp))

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

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Déjà un compte ? ", color = Color.Gray, fontSize = 13.sp)
            TextButton(
                onClick = { navController.navigate(Routes.LOGIN) },
                contentPadding = PaddingValues(0.dp)
            ) {
                Text("Se connecter", color = Orange, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun AuthTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    leadingIcon: @Composable (() -> Unit)? = null,
    isPassword: Boolean = false,
    passwordVisible: Boolean = false,
    onTogglePassword: (() -> Unit)? = null,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = Color.LightGray) },
        leadingIcon = leadingIcon,
        trailingIcon = if (isPassword) {
            {
                IconButton(onClick = { onTogglePassword?.invoke() }) {
                    Icon(
                        imageVector = if (passwordVisible)
                            Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                        contentDescription = null,
                        tint = Orange
                    )
                }
            }
        } else null,
        visualTransformation = if (isPassword && !passwordVisible)
            PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedBorderColor = Orange.copy(alpha = 0.5f),
            focusedBorderColor = Orange,
            cursorColor = Orange
        ),
        singleLine = true
    )
}