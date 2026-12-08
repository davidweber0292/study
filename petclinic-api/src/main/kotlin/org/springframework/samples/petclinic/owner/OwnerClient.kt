package org.springframework.samples.petclinic.owner

import org.springframework.data.domain.Pageable
import org.springframework.samples.petclinic.common.PageResponse
import java.util.Optional

interface OwnerClient {
    fun findById(id: Int): Optional<OwnerDto>

    fun findAll(): List<OwnerDto>

    fun save(owner: OwnerDto)

    fun findByLastNameStartingWith(lastName: String, pageable: Pageable): PageResponse<OwnerDto>
}
