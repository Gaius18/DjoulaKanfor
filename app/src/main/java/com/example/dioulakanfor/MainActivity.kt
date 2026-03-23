package com.example.dioulakanfor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.dioulakanfor.navigation.AppNavigation
import com.example.dioulakanfor.ui.theme.DioulakanforTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DioulakanforTheme {
                val navController = rememberNavController()
                AppNavigation(navController = navController)
            }
        }
    }
}