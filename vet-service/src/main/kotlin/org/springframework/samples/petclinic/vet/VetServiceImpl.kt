package org.springframework.samples.petclinic.vet

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.util.*
import java.util.stream.Collectors

@Service
class VetServiceImpl(private val vetRepository: VetRepository, private val vetTypeRepository: SpecialityRepository) : VetService {

    private val _specialties:List<Specialty>
        get() {
            return this.vetTypeRepository.findSpecialities();
        }

    override fun findAll(): MutableList<Vet> {
        return vetRepository.findAll().toMutableList()
    }

    override fun findAll(pageable: Pageable): Page<Vet> {
        return vetRepository.findAll(pageable)
    }

    override fun findById(id: Int): Optional<Vet> {
        return vetRepository.findById(id)
    }

    override fun getSpecialties(): List<Specialty> {
        return _specialties;
    }

    override fun save(vet: Vet) {
        fixSpecialties(vet)
        vetRepository.save<Vet>(vet)
    }

    private fun fixSpecialties(vet: Vet) {
        for (specialty in vet._specialties) {
            specialty.id = _specialties.stream().filter{ it.name.equals(specialty.name, true) }.findFirst().get().id
        }
    }
}
