package org.springframework.samples.petclinic.visit

import org.springframework.data.jpa.repository.JpaRepository

interface VisitRepository : JpaRepository<Visit, Int> {

    fun findByPetId(petId: Int): List<Visit>

    fun findByPetIdInOrderByPetIdAscDateAsc(petIds: List<Int>): List<Visit>

    fun findByVetId(vetId : Int): List<Visit>
}
