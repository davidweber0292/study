package org.springframework.samples.petclinic.vet

import org.springframework.stereotype.Service

@Service
class SpecialtiesServiceImpl(private val specialityRepository: SpecialityRepository) : SpecialtiesService {
    override fun findSpecialities(): MutableList<Specialty> {
        return specialityRepository.findSpecialities()
    }
}
