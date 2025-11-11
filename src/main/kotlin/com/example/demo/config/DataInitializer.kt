package com.example.demo.config

import com.example.demo.domain.Pais
import com.example.demo.repository.PaisRepository
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class DataInitializer {

    @Bean
    fun initData(paisRepo: PaisRepository) = CommandLineRunner {
        if (paisRepo.count() == 0L) {
            val paises = listOf(
                Pais(null, "España", "ESP", "Madrid", 48_000_000, 505_990.0, "Euro (EUR)", "Español", "Europa"),
                Pais(null, "Francia", "FRA", "París", 67_000_000, 551_695.0, "Euro (EUR)", "Francés", "Europa"),
                Pais(null, "Japón", "JPN", "Tokio", 125_000_000, 377_975.0, "Yen (JPY)", "Japonés", "Asia"),
                Pais(null, "Brasil", "BRA", "Brasilia", 214_000_000, 8_515_767.0, "Real (BRL)", "Portugués", "América"),
                Pais(null, "Australia", "AUS", "Canberra", 26_000_000, 7_692_024.0, "Dólar australiano (AUD)", "Inglés", "Oceanía")
            )
            paisRepo.saveAll(paises)
            println("🌎 Datos iniciales cargados correctamente (${paises.size} países).")
        }
    }
}
