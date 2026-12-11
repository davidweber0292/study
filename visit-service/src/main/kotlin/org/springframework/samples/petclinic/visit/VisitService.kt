package org.springframework.samples.petclinic.visit

import org.springframework.stereotype.Service

@Service
class VisitService(
    private val repository: VisitRepository, private val mapper: VisitMapper
) {

    fun findByPetId(petId: Int): List<VisitDto> =
        repository.findByPetId(petId).map(mapper::toDto);

    fun findByPetIds(petIds: List<Int>): List<VisitDto> =
        repository.findByPetIdInOrderByPetIdAscDateAsc(petIds).map(mapper::toDto);

    fun addVisit(petId: Int, visit: Visit) {
        visit.petId = petId;
        repository.save(visit);
    }
}
