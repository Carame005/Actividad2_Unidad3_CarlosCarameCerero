package com.example.demo.service

import com.example.demo.domain.Pais
import com.example.demo.repository.PaisRepository
import com.example.demo.web.dto.PaisRequest
import com.example.demo.web.mapper.PaisMapper
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class PaisService(
    private val repo: PaisRepository
) {
    @Transactional(readOnly = true)
    fun list(): List<Pais> = repo.findAll().sortedBy { it.id }

    @Transactional(readOnly = true)
    fun get(id: Long): Pais =
        repo.findById(id).orElseThrow { NotFoundException("País id=$id no encontrado") }

    @Transactional
    fun create(req: PaisRequest): Pais {
        if (repo.existsByNombreIgnoreCase(req.nombre))
            throw IllegalArgumentException("Ya existe un país llamado '${req.nombre}'")
        return repo.save(PaisMapper.toEntity(req))
    }

    @Transactional
    fun update(id: Long, req: PaisRequest): Pais {
        val current = get(id)
        val updated = PaisMapper.merge(current, req)
        return repo.save(updated.copy(id = id))
    }

    @Transactional
    fun delete(id: Long) {
        if (!repo.existsById(id)) throw NotFoundException("País id=$id no encontrado")
        repo.deleteById(id)
    }
}
