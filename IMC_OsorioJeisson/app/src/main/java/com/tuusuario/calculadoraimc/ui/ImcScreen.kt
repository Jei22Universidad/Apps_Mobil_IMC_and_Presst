package com.tuusuario.calculadoraimc.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.materialIcon
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tuusuario.calculadoraimc.viewmodel.ImcViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.text.font.FontWeight

@Composable
fun ImcScreen(imcViewModel: ImcViewModel = viewModel()) {
     val resultado = imcViewModel.resultado

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "CALCULADORA DE IMC",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Campo Peso
        OutlinedTextField(
            value = imcViewModel.peso,
            onValueChange = { imcViewModel.peso = it },
            label = { Text("Peso (kg)") },
            modifier = Modifier.fillMaxWidth(),
            isError = false,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        
        Spacer(modifier = Modifier.height(16.dp))

        // Campo Altura
        OutlinedTextField(
            value = imcViewModel.altura,
            onValueChange = { imcViewModel.altura = it },
            label = { Text("Altura (cm)") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Botones
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { imcViewModel.calcularImc() }) {
                Text("CALCULAR")
            }
            OutlinedButton(onClick = { imcViewModel.limpiarCampos() }) {
                Text("LIMPIAR")
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Resultado
        if (resultado.imc > 0) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .padding(16.dp)
                    //.background(color = androidx.compose.ui.graphics.Color(resultado.color))
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()

                ) {
                    Text("Tu IMC es: ${resultado.imc}")
                    Text("Clasificación: ${resultado.clasificacion}")

                }
            }
        } else if (resultado.clasificacion.isNotEmpty()) {
            // Mensaje de error
            Text(
                text = resultado.clasificacion,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}
