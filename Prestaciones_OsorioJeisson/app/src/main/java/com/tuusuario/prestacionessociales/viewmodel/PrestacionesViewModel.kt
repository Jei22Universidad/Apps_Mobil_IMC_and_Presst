package com.tuusuario.prestacionessociales.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel
import com.tuusuario.prestacionessociales.model.PrestacionesResult

//Herencia!de!la!clase!ViewModel().!
class PrestacionesViewModel : ViewModel(){

    //Estados!para:!salario!(String),!diasTrabajados!(String),!tieneAuxilioTransporte!(Boolean),!
    //resultado!(PrestacionesResult).!
    //var Salario: String = ""
    var Salario by mutableStateOf("")
    var DiasTrabajados by mutableStateOf("")
    //var DiasTrabajados: String = ""
    var TieneAuxilioTransporte by mutableStateOf(false)
    //var TieneAuxilioTransporte: Boolean = false

    var mensajeError: String = ""

    var mostrarError: Boolean = false



    var total by mutableStateOf(PrestacionesResult())

   // Función!calcularPrestaciones()!que!implemente!toda!la!lógica!de!cálculo.

    fun calcularPrestaciones() {

        val AUXILIO_TRANSPORTE = 250000.0
        val SALARIO_MINIMO = 1600000.0
        val DIAS_ANIO = 360.0
        var Observacion = ""


        try {
            // Conversión segura
            val salarioDouble = Salario.toDoubleOrNull()
            val diasTrabDouble = DiasTrabajados.toDoubleOrNull()

            // Validaciones iniciales
            if (salarioDouble == null || diasTrabDouble == null) {
                total = PrestacionesResult(
                    Notas = "Debe ingresar valores numéricos válidos.",
                    color = 0xFFFFCDD2 // rojo claro
                )
                return
            }

            if (salarioDouble <= 0) {
                total = PrestacionesResult(
                    Notas = "El salario debe ser mayor a 0.",
                    color = 0xFFFFCDD2
                )
                return
            }

            if (diasTrabDouble !in 1.0..DIAS_ANIO) {
                total = PrestacionesResult(
                    Notas = "Los días trabajados deben estar entre 1 y 360.",
                    color = 0xFFFFCDD2
                )
                return
            }

            // Determinar si aplica auxilio
            val aplicaAuxilio = salarioDouble <= (2 * SALARIO_MINIMO) && TieneAuxilioTransporte
            val auxilio = if (aplicaAuxilio)
                AUXILIO_TRANSPORTE
             else 0.0
            //println("DEBUG → salarioDouble=$salarioDouble | TieneAuxilioTransporte=$TieneAuxilioTransporte | limite=${2 * SALARIO_MINIMO}")

            Observacion = if (aplicaAuxilio) {
                " Cumple con los requisitos para recibir auxilio de transporte."
            } else {
                " No cumple los requisitos para recibir auxilio de transporte."
            }


            // Cálculos
            val prima = ((salarioDouble + auxilio) * diasTrabDouble) / DIAS_ANIO
            val cesantias = (salarioDouble * diasTrabDouble) / DIAS_ANIO
            val interesesCesantias = ((cesantias * diasTrabDouble) * 0.12) / DIAS_ANIO
            val vacaciones = (salarioDouble * diasTrabDouble) / 720
            val totalPrestaciones = prima + cesantias + interesesCesantias + vacaciones

            // Resultado final
            total = PrestacionesResult(
                prima = prima,
                cesantias = cesantias,
                interesesCesantias = interesesCesantias,
                vacaciones = vacaciones,
                totalprest = totalPrestaciones,
                Notas = Observacion,
                color = 0xFFB2DFDB // verde claro
            )

        } catch (e: Exception) {
            mensajeError = e.message ?: "Error desconocido"
            mostrarError = true
        }
    }


    fun limpiarCampos(){
        Salario = ""
        DiasTrabajados = ""
        TieneAuxilioTransporte = false
        total = PrestacionesResult()
        mostrarError = false

    }
}