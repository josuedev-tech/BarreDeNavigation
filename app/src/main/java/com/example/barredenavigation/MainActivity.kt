
package com.example.barredenavigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.barredenavigation.ui.theme.BarreDeNavigationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            BarreDeNavigationTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = { navbar() }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Bienvenue dans mon application")
                    }
                }
            }
        }
    }
}

@Composable
fun navbar() {

    var selectedItem by remember {
        mutableIntStateOf(0)
    }

    NavigationBar {

        NavigationBarItem(
            selected = selectedItem == 0,
            onClick = { selectedItem = 0 },
            icon = {},
            label = { Text("Accueil") }
        )

        NavigationBarItem(
            selected = selectedItem == 1,
            onClick = { selectedItem = 1 },
            icon = {},
            label = { Text("Recherche") }
        )

        NavigationBarItem(
            selected = selectedItem == 2,
            onClick = { selectedItem = 2 },
            icon = {},
            label = { Text("Notifications") }
        )

        NavigationBarItem(
            selected = selectedItem == 3,
            onClick = { selectedItem = 3 },
            icon = {},
            label = { Text("Profil") }
        )
    }
}
