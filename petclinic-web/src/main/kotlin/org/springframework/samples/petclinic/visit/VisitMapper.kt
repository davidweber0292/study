package org.springframework.samples.petclinic.visit

import org.springframework.samples.petclinic.vet.VetService
import org.springframework.stereotype.Component

@Component
class VisitMapper(private val vetService: VetService) {

    fun toDto(visit: Visit): VisitDto {

        val vet = visit.vetId?.let {
            vetService.findById(it).orElse(null)
        }

        return VisitDto(
            id = visit.id,
            petId = visit.petId,
            vetId = vet?.id,
            vetName = vet?.let { "${it.firstName} ${it.lastName}" } ?: "",
            date = visit.date,
            description = visit.description,
            specialties = vet?.specialties?.map { it.name } ?: emptyList()
        )
    }

    companion object {
        fun fromDto(dto: VisitDto): Visit =
            Visit(dto.date, dto.description, dto.vetId, dto.petId).apply { id = dto.id };
    }
}
