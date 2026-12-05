package org.springframework.samples.petclinic.vet

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import java.util.Optional

interface VetClient {
    fun findAll(): MutableList<VetDto>

    fun findAll(pageable: Pageable): Page<VetDto>

    fun findById(id: Int): Optional<VetDto>

    fun save(vet: VetDto)

    fun findSpecialities(): MutableList<String>?
}

