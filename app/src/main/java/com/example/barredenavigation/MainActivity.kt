
package com.example.barredenavigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.barredenavigation.ui.theme.BarreDeNavigationTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            BarreDeNavigationTheme {

                var selectedItem by remember {
                    mutableIntStateOf(0)
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),

                    bottomBar = {
                        navbar(selectedItem) { nouvellePage ->
                            selectedItem = nouvellePage
                        }
                    }

                ) { innerPadding ->

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {

                        when (selectedItem) {

                            0 -> Text("Bienvenue dans mon application")

                            1 -> Text("Page Recherche")

                            2 -> Text("Page Notification")

                            3 -> Text("Page Profil")

                            4 -> formulaire()

                        }
                    }
                }
            }
        }
    }
}


// FONCTION NAVBAR

@Composable
fun navbar(selectedItem: Int, onItemSelected: (Int) -> Unit) {

    NavigationBar {

        NavigationBarItem(
            selected = selectedItem == 0,
            onClick = { onItemSelected(0) },
            icon = {},
            label = { Text("Accueil") }
        )

        NavigationBarItem(
            selected = selectedItem == 1,
            onClick = { onItemSelected(1) },
            icon = {},
            label = { Text("Recherche") }
        )

        NavigationBarItem(
            selected = selectedItem == 2,
            onClick = { onItemSelected(2) },
            icon = {},
            label = { Text("Notification") }
        )

        NavigationBarItem(
            selected = selectedItem == 3,
            onClick = { onItemSelected(3) },
            icon = {},
            label = { Text("Profil") }
        )

        NavigationBarItem(
            selected = selectedItem == 4,
            onClick = { onItemSelected(4) },
            icon = {},
            label = { Text("Formulaire") }
        )
    }
}


// FONCTION FORMULAIRE

@Composable
fun formulaire() {

    var nom by remember { mutableStateOf("") }

    var email by remember { mutableStateOf("") }

    var motDePasse by remember { mutableStateOf("") }

    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Formulaire d'inscription",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(25.dp))

        OutlinedTextField(
            value = nom,
            onValueChange = { nom = it },
            label = { Text("Nom complet") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Adresse email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = motDePasse,
            onValueChange = { motDePasse = it },
            label = { Text("Mot de passe") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(25.dp))

        Button(
            onClick = {

                if (nom.isEmpty() || email.isEmpty() || motDePasse.isEmpty()) {

                    message = "Veuillez remplir tous les champs"

                } else {

                    message = "Formulaire rempli avec succès !"

                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("S'inscrire")
        }

        Spacer(modifier = Modifier.height(15.dp))

        Text(text = message)
    }
}
