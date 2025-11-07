package com.tuusuario.prestacionessociales.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.KeyboardType.Companion.Text
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tuusuario.prestacionessociales.viewmodel.PrestacionesViewModel
import androidx.compose.runtime.getValue

@Composable
fun PrestacionScreem(prestacionesViewModel: PrestacionesViewModel = viewModel()) {
    //val salario = prestacionesViewModel.Salario
    val salario by remember { derivedStateOf { prestacionesViewModel.Salario } }

    //val diasTrabajados = prestacionesViewModel.DiasTrabajados
    val diasTrabajados by remember { derivedStateOf { prestacionesViewModel.DiasTrabajados } }

    val tieneAuxilioTransporte = prestacionesViewModel.TieneAuxilioTransporte
    val Total = prestacionesViewModel.total
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "CALCULADORA DE PRESTACIONES SOCIALES",
            fontWeight = FontWeight.Bold,
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Salario Mensual (\$)"
        )
        //Spacer(modifier = Modifier.height(20.dp))

        //Campo Salrio
        OutlinedTextField(
            value = salario,
            onValueChange = { prestacionesViewModel.Salario = it},
            label = {Text("[Ingrese salario]")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            //modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        )
        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Días Trabajados (máx 360)"
        )

        //Campo Salrio
        OutlinedTextField(
            value = diasTrabajados,
            onValueChange = { prestacionesViewModel.DiasTrabajados = it },
            label = {Text("[Ingrese días]")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)

        )
        Spacer(modifier = Modifier.height(20.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 8.dp)
        ) {
            Checkbox(
                checked = tieneAuxilioTransporte,
                onCheckedChange = { prestacionesViewModel.TieneAuxilioTransporte = it }
            )
            Text(
                text = "Recibe Auxilio de Transporte",
                modifier = Modifier.padding(start = 8.dp)
            )
        }
        Spacer(modifier = Modifier.height(30.dp))

        Row {
            Button(
                onClick = {prestacionesViewModel.calcularPrestaciones()}

                // onClick = TODO(),
                // modifier = TODO(),
                // enabled = TODO(),
                // shape = TODO(),
                // colors = TODO(),
                // elevation = TODO(),
                // border = TODO(),
                //contentPadding = TODO(),
                // interactionSource = TODO()
            ) {
                Text("CALCULAR")
            }
            Button(
                onClick = {prestacionesViewModel.limpiarCampos()})
            {
              Text("LIMPIAR")
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // mostrar Tatles
        if (Total.totalprest > 0) {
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
                    Text("Prima de Servicios: ${Total.prima}")
                    Text("Cesantías: ${Total.cesantias}")
                    Text("Intereses s/Cesantías: ${Total.interesesCesantias}")
                    Text("Vacaciones: ${Total.vacaciones}")

                    Spacer(modifier = Modifier.height(30.dp))


                    Text("TOTAL PRESTACIONES: ${Total.totalprest}")

                    Spacer(modifier = Modifier.height(30.dp))

                    Text("Observaciones: ${Total.Notas}")


                }
            }
        } else if (Total.Notas.isNotEmpty()) {
            // Mensaje de error
            Text(
                text = Total.Notas,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

private fun RowScope.Checkbox(checked: () -> Boolean, onCheckedChange: (Boolean) -> Unit) {}

