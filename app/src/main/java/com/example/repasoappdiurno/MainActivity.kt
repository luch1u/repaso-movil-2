package com.example.repasoappdiurno

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.repasoappdiurno.ui.theme.RepasoAppDiurnoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RepasoAppDiurnoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        AppNavigation(context = this@MainActivity)
                    }
                    // PantallaPrincipal(context = this@MainActivity, name = "Luis")
                }
            }
        }
    }
}

@Composable
fun PantallaPrincipal(context: Context, name: String, modifier: Modifier = Modifier) {
    var inputText by remember { mutableStateOf("") }
    var x: String = ""

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier.fillMaxSize()
    ) {
        Text(
            text = "Hello $name!",
            color = Color.Blue,
            fontSize = 24.sp,
            modifier = modifier
        )
        OutlinedTextField(
            value = inputText,
            onValueChange = { newText ->
                inputText = newText
            }
        )
        Text(
            text = "Adios $inputText!",
            color = Color.Red,
            fontSize = 24.sp,
            modifier = modifier
        )
        Button(
            onClick = {
                // console.log("Botón clickeado!!")
                Log.d("MyAPPRepaso", "Botón Clickeado!!")
                Toast.makeText(context, "Botón clickeado!", Toast.LENGTH_LONG).show()
            }
        ) {
            Text(
                text = "SUBIR"
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    RepasoAppDiurnoTheme {
        PantallaPrincipal(context = MainActivity(),"Juan")
    }
}