package com.example.demo.web.mapper

import com.example.demo.domain.Pais
import com.example.demo.web.dto.PaisRequest
import com.example.demo.web.dto.PaisResponse

object PaisMapper {
    fun toEntity(req: PaisRequest): Pais = Pais(
        nombre = req.nombre.trim(),
        codigoIso = req.codigoIso.trim().uppercase(),
        capital = req.capital.trim(),
        poblacion = (req.poblacionMillones * 1_000_000).toLong(),
        superficieKm2 = req.superficieKm2,
        moneda = req.moneda,
        idiomaPrincipal = req.idiomaPrincipal,
        continente = req.continente
    )

    fun toResponse(pais: Pais): PaisResponse = PaisResponse(
        id = pais.id!!,
        nombre = pais.nombre,
        codigoIso = pais.codigoIso,
        capital = pais.capital,
        poblacionMillones = pais.poblacion / 1_000_000.0,
        superficieKm2 = pais.superficieKm2,
        moneda = pais.moneda,
        idiomaPrincipal = pais.idiomaPrincipal,
        continente = pais.continente
    )

    fun merge(entity: Pais, req: PaisRequest): Pais = entity.copy(
        nombre = req.nombre.trim(),
        codigoIso = req.codigoIso.trim().uppercase(),
        capital = req.capital.trim(),
        poblacion = (req.poblacionMillones * 1_000_000).toLong(),
        superficieKm2 = req.superficieKm2,
        moneda = req.moneda,
        idiomaPrincipal = req.idiomaPrincipal,
        continente = req.continente
    )
}
