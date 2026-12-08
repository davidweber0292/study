package org.springframework.samples.petclinic.owner

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.util.*

@Service
class OwnerServiceImpl(private val ownerRepository: OwnerRepository) : OwnerService {
    public override fun findById(id: Int): Optional<Owner> {
        return ownerRepository.findById(id)
    }

    override fun findAll(): MutableList<Owner> {
        return ownerRepository.findAll()
    }

    override fun save(owner: Owner) {
        ownerRepository.save<Owner>(owner)
    }

    override fun findByLastNameStartingWith(lastName: String, pageable: Pageable): Page<Owner> {
        return ownerRepository.findByLastNameStartingWith(lastName, pageable)
    }
}
