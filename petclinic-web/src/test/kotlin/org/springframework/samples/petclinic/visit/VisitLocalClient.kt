package org.springframework.samples.petclinic.visit

import org.springframework.stereotype.Component

@Component
class VisitLocalClient(private val visitService: VisitService) : VisitClient  {

    public override fun findByPetId(petId: Int): List<VisitDto> {
        return visitService.findByPetId(petId);
    }

    override fun addVisit(petId: Int, visit: VisitDto) {
        visitService.addVisit(petId, VisitMapper.fromDto(visit));
    }
}
