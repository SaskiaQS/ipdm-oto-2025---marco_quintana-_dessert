package com.example.dessert

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private const val TAG = "DessertActivity"

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate llamado")

        setContent {
            DessertApp()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart llamado")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume llamado")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause llamado")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop llamado")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy llamado")
    }
}

@Composable
fun DessertApp() {
    var cantidadVendida by rememberSaveable { mutableIntStateOf(0) }
    var totalGanado by rememberSaveable { mutableIntStateOf(0) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Dessert App",
                fontSize = 28.sp
            )

            Text(
                text = "Toca el boton para vender postres",
                fontSize = 18.sp,
                modifier = Modifier.padding(top = 12.dp)
            )

            Card(
                modifier = Modifier.padding(top = 24.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Postres vendidos: $cantidadVendida",
                        fontSize = 20.sp
                    )

                    Text(
                        text = "Total ganado: Gs. $totalGanado",
                        fontSize = 20.sp,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }

            Button(
                onClick = {
                    cantidadVendida++
                    totalGanado += 5000
                    Log.d(TAG, "Se vendio un postre")
                },
                modifier = Modifier.padding(top = 24.dp)
            ) {
                Text("Vender postre")
            }
        }
    }
}