package org.springframework.samples.petclinic.visit

import org.springframework.samples.petclinic.vet.VetClient
import org.springframework.stereotype.Component

@Component
class VisitLocalClient(private val visitService: VisitService, private val vetClient: VetClient) : VisitClient  {

    public override fun findByPetId(petId: Int): List<VisitDto> {
        return visitService.findByPetId(petId);
    }

    override fun findByPetIds(petIds: List<Int>): List<VisitDto> {
        var visits = visitService.findByPetIds(petIds);
        val response = vetClient.findAll()
        val vets = response.content
        val vetMap = vets.associateBy { it.id }
        visits.forEach{
            val vet = vetMap[it.vetId]
            it.vetName = vet?.let { "${vet.firstName} ${vet.lastName}" } ?: ""
            it.specialties = vet?.specialties ?: emptyList()
        }

        return visits
    }

    override fun addVisit(petId: Int, visit: VisitDto) {
        visitService.addVisit(petId, VisitMapper.fromDto(visit));
    }
}
