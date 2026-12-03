package org.springframework.samples.petclinic.visit

import org.springframework.stereotype.Component

@Component
class VisitMapper() {

    fun toDto(visit: Visit): VisitDto {

        return VisitDto(
            id = visit.id,
            petId = visit.petId,
            vetId = visit.vetId,
            date = visit.date,
            description = visit.description,
        )
    }

    companion object {
        fun fromDto(dto: VisitDto): Visit =
            Visit(dto.date, dto.description, dto.vetId, dto.petId).apply { id = dto.id };
    }
}
