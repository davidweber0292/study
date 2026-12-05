package org.springframework.samples.petclinic.vet

import java.time.LocalDate

data class VetDto (
    var id: Int? = null,
    var  firstName: String = "",
    var  lastName: String = "",
    var  specialties : List<String> = emptyList()
){
    fun setId(id: Int){
        this.id = id
    }

    fun isNew() : Boolean = id == null

    fun getNrOfSpecialties(): Int = specialties.size
}
