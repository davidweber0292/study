package org.springframework.samples.petclinic.visit

import org.springframework.samples.petclinic.vet.VetClient
import org.springframework.stereotype.Component

@Component
class VisitDtoAssembler(private val vetClient: VetClient)
{
    fun toDto(visit: VisitDto): VisitDto {

        val vet = visit.vetId?.let {
            vetClient.findById(it).orElse(null)
        }

        return VisitDto(
            id = visit.id,
            petId = visit.petId,
            vetId = vet?.id,
            vetName = vet?.let { "${it.firstName} ${it.lastName}" } ?: "",
            date = visit.date,
            description = visit.description,
            specialties = vet?.specialties ?: emptyList()
        )
    }
}
