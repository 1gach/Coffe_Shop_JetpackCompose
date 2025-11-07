package com.example.coffeshopjetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.coffeshopjetpackcompose.ui.navigation.NavGraph
import androidx.navigation.compose.rememberNavController
import com.example.coffeshopjetpackcompose.ui.screens.OrderScreen
import com.example.coffeshopjetpackcompose.ui.theme.CoffeShopJetpackComposeTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
                val navController = rememberNavController()
                CoffeShopJetpackComposeTheme {
                    NavGraph(navController= navController)
                }
            }
        }
    }



