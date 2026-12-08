package org.springframework.samples.petclinic.owner

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import java.util.*

interface OwnerService {
    fun findById(id: Int): Optional<Owner>

    fun findAll(): MutableList<Owner>

    fun save(owner: Owner)

    fun findByLastNameStartingWith(lastName: String, pageable: Pageable): Page<Owner>
}
