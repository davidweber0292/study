package org.springframework.samples.petclinic.vet

import jakarta.persistence.*
import jakarta.xml.bind.annotation.XmlElement
import org.springframework.samples.petclinic.model.Person

@Entity
@Table(name  = "vets")
class Vet (
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "vet_specialties",
        joinColumns = [JoinColumn(name = "vet_id")],
        inverseJoinColumns = [JoinColumn(name = "specialty_id")]
    )
    var _specialties: MutableSet<Specialty> = HashSet(),
    ) : Person() {
    fun setSpecialties(specialties: Collection<Specialty>) {
        this._specialties.clear()
        this._specialties.addAll(specialties)
    }

    @XmlElement
    fun getSpecialties(): List<Specialty> =
        _specialties.sortedBy { it.name }

    fun getNrOfSpecialties(): Int =
        _specialties.size

    fun addSpecialty(specialty: Specialty) {
        _specialties.add(specialty)
    }
}
