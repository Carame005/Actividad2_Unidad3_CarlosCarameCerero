package com.example.demo.web.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Positive

data class PaisRequest(
    @field:NotBlank val nombre: String,
    @field:NotBlank val codigoIso: String,
    @field:NotBlank val capital: String,
    @field:Positive val poblacionMillones: Double, // millones
    val superficieKm2: Double,
    val moneda: String,
    val idiomaPrincipal: String,
    val continente: String
)
