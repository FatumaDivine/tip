// Conservez juste votre 1ère ligne "package com.example..." si elle est différente
package com.example.tipcalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

// ==========================================
// 1. PORTE D'ENTRÉE DU TÉLÉPHONE (Obligatoire !)
// ==========================================
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    TipCalculatorScreen() // Lancement de notre écran
                }
            }
        }
    }
}

// ==========================================
// 2. LOGIQUE DE CALCUL (Séparée de l'UI)
// ==========================================
fun calculateTip(amount: Double, percentage: Int): Double {
    return amount * percentage / 100.0
}

fun calculateTotal(amount: Double, tip: Double): Double {
    return amount + tip
}

// ==========================================
// 3. COMPOSANTS RÉUTILISABLES SIMPLES
// ==========================================
@Composable
fun SimpleTextInput(value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text("Entrez le montant de la facture") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun SimplePercentageButton(percentage: Int, onClick: () -> Unit) {
    Button(onClick = onClick) {
        Text("$percentage %")
    }
}

@Composable
fun SimpleResultText(label: String, value: Double) {
    Text(text = "$label : $value FC", style = MaterialTheme.typography.titleLarge)
}

// ==========================================
// 4. ÉCRAN PRINCIPAL
// ==========================================
@Composable
fun TipCalculatorScreen() {
    // Les valeurs du formulaire que l'on tape / sélectionne
    var amountInput by remember { mutableStateOf("") }
    var tipPercentage by remember { mutableStateOf(15) }

    // Les résultats affichés (ils restent à 0.0 FC tant qu'on ne clique pas)
    var finalTip by remember { mutableStateOf(0.0) }
    var finalTotal by remember { mutableStateOf(0.0) }

    Column(modifier = Modifier.padding(16.dp)) {

        SimpleTextInput(value = amountInput, onValueChange = { amountInput = it })

        Spacer(modifier = Modifier.height(16.dp))

        // Défi Compose : Row de boutons pour choisir le pourcentage
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceEvenly
        ) {
            SimplePercentageButton(percentage = 10, onClick = { tipPercentage = 10 })
            SimplePercentageButton(percentage = 15, onClick = { tipPercentage = 15 })
            SimplePercentageButton(percentage = 20, onClick = { tipPercentage = 20 })
        }

        Spacer(modifier = Modifier.height(24.dp))

        // LE BOUTON DE VALIDATION !
        Button(
            onClick = {
                // Seulement lors du clic, on récupère le montant et on met à jour les résultats !
                val amount = amountInput.toDoubleOrNull() ?: 0.0
                finalTip = calculateTip(amount, tipPercentage)
                finalTotal = calculateTotal(amount, finalTip)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("CALCULER")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Zones d'affichage finale
        SimpleResultText(label = "Pourboire", value = finalTip)
        SimpleResultText(label = "Total à payer", value = finalTotal)
    }
}
