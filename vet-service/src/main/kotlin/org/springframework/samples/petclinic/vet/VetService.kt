package org.springframework.samples.petclinic.vet

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import java.util.*

interface VetService {
    fun findAll(): MutableList<Vet>

    fun findAll(pageable: Pageable): Page<Vet>

    fun findById(id: Int): Optional<Vet>

    fun getSpecialties() : List<Specialty>

    fun save(vet: Vet)
}

