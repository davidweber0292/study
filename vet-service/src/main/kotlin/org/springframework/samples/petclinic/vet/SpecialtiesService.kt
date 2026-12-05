package org.springframework.samples.petclinic.vet

interface SpecialtiesService {
    fun findSpecialities(): MutableList<Specialty>
}
