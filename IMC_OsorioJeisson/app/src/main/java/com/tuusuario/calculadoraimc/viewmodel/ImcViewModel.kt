package com.tuusuario.calculadoraimc.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.tuusuario.calculadoraimc.model.ImcResult

class ImcViewModel : ViewModel() {

    public var peso: String = ""
    public var altura: String = ""
    var resultado by mutableStateOf(ImcResult())

    var userGuess by mutableStateOf("")
        private  set

    // Función para calcular el IMC
    fun calcularImc() {
        val pesoDouble = peso.toDoubleOrNull()
        val alturaCm = altura.toDoubleOrNull()

        if (pesoDouble == null || alturaCm == null || pesoDouble <= 0 || alturaCm <= 0) {
            resultado = ImcResult(
                imc = 0.0,
                clasificacion = "Datos inválidos. Verifique los valores.",
                color = 0xFFFFCDD2 // rojo claro
            )
            return
        }

        val alturaM = alturaCm / 100
        val imc = pesoDouble / (alturaM * alturaM)
        val clasificacion: String
        val color: Long

        when {
            imc < 18.5 -> {
                clasificacion = "Bajo peso"
                color = 0xFFBBDEFB // azul claro
            }
            imc < 25.0 -> {
                clasificacion = "Peso normal"
                color = 0xFFC8E6C9 // verde claro
            }
            imc < 30.0 -> {
                clasificacion = "Sobrepeso"
                color = 0xFFFFF9C4 // amarillo claro
            }
            else -> {
                clasificacion = "Obesidad"
                color = 0xFFFFCDD2 // rojo claro
            }
        }

        resultado = ImcResult(
            imc = String.format("%.2f", imc).toDouble(),
            clasificacion = clasificacion,
            color = color
        )
    }

    // Función para limpiar los campos
    fun limpiarCampos() {
        peso = ""
        altura = ""
        resultado = ImcResult()
    }

    fun updateUserGuess(guessedWord: String){
        userGuess = guessedWord
    }
}
