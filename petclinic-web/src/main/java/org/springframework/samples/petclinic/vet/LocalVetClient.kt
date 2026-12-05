package org.springframework.samples.petclinic.vet

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Component
import java.util.Optional

@Component
class LocalVetClient(private val vetService : VetService) : VetClient {
    override fun findAll(): MutableList<VetDto> {
        return vetService.findAll().map(VetMapper::toDto).toMutableList()
    }

    override fun findAll(pageable: Pageable): Page<VetDto> {
        return vetService.findAll(pageable).map(VetMapper::toDto)
    }

    override fun findById(id: Int): Optional<VetDto> {
        return vetService.findById(id).map(VetMapper::toDto)
    }

    override fun save(vet: VetDto) {
        vetService.save(VetMapper.fromDto(vet))
    }

    override fun findSpecialities(): MutableList<String> {
        return vetService.getSpecialties().map{it -> it.name}.toMutableList()
    }
}
