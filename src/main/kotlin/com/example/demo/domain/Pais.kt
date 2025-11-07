package com.example.demo.domain

import jakarta.persistence.*

@Entity
@Table(name = "pais")
data class Pais(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false, unique = true)
    val nombre: String,

    @Column(name = "codigo_iso", nullable = false, unique = true, length = 3)
    val codigoIso: String,

    @Column(nullable = false)
    val capital: String,

    @Column(nullable = false)
    val poblacion: Long,  // en unidades reales

    @Column(name = "superficie_km2")
    val superficieKm2: Double,

    val moneda: String,
    @Column(name = "idioma_principal")
    val idiomaPrincipal: String,
    val continente: String
)
