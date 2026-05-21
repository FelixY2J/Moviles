package com.example.parcial1felixrodrigo

class Solicitud(
    val curp: String,
    val nombre: String,
    val apellidos: String,
    val domicilio: String,
    val cantidadIngreso: Double,
    var tipoBeca: String = "Ninguna"
) {

    fun validarIngreso(): Boolean {
        return when (cantidadIngreso) {
            in 4000.0..6000.0 -> {
                tipoBeca = "Beca institucional"
                true
            }
            in 6001.0..8000.0 -> {
                tipoBeca = "Beca estatal"
                true
            }
            in 8001.0..12000.0 -> {
                tipoBeca = "Beca federal"
                true
            }
            else -> {
                tipoBeca = "No califica"
                false
            }
        }
    }
}