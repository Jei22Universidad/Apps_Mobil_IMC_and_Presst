package com.tuusuario.prestacionessociales.model

import android.R

data class PrestacionesResult(
    val prima: Double = 0.0,
    val cesantias: Double = 0.0,
    val interesesCesantias: Double = 0.0,
    val vacaciones: Double = 0.0,
    val total: Double = 0.0,
    val totalprest: Double = 0.0,

    val Notas: String = "",
    val color: Long = 0xFFFFFFFF // Color blanco por defecto

)