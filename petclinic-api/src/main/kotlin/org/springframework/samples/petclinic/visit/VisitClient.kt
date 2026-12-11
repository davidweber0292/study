package org.springframework.samples.petclinic.visit

interface VisitClient {

    fun findByPetId(petId: Int): List<VisitDto>
    fun findByPetIds(petIds: List<Int>): List<VisitDto>
    fun addVisit(petId: Int, visit: VisitDto)

}
