package org.springframework.samples.petclinic.vet

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface SpecialityRepository : JpaRepository<Specialty, Int> {
    /**
     * Retrieve all [Specialty]s from the data store.
     * @return a Collection of [Specialty]s.
     */
    @Query("SELECT spec FROM Specialty spec ORDER BY spec.name")
    fun findSpecialities(): MutableList<Specialty>
}
