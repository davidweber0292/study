package org.springframework.samples.petclinic.vet

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.samples.petclinic.common.PageMapper.toResponse
import org.springframework.samples.petclinic.common.PageResponse
import org.springframework.stereotype.Component
import java.util.Optional

@Component
class LocalVetClient(private val vetService : VetService) : VetClient {
    override fun findAll(): PageResponse<VetDto> {
        val vets = vetService.findAll().map(VetMapper.Companion::toDto)

        return PageResponse(
            content = vets,
            pageNumber = 0,
            pageSize = vets.size,
            totalElements = vets.size.toLong(),
            totalPages = 1,
            first = true,
            last = true,
            hasNext = false,
            hasPrevious = false
        )
    }

    override fun findAll(pageable: Pageable): PageResponse<VetDto> {
        return vetService.findAll(pageable).map(VetMapper.Companion::toDto).toResponse()
    }

    override fun findById(id: Int): Optional<VetDto> {
        return vetService.findById(id).map(VetMapper.Companion::toDto)
    }

    override fun save(vet: VetDto) {
        vetService.save(VetMapper.fromDto(vet))
    }

    override fun findSpecialities(): MutableList<String> {
        return vetService.getSpecialties().map{it -> it.name}.toMutableList()
    }
}
