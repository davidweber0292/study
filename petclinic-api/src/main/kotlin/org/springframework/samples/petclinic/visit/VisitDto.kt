package org.springframework.samples.petclinic.visit

import java.time.LocalDate

data class VisitDto(
    var id: Int? = null,
    var petId: Int? = null,
    var vetId: Int? = null,
    var  vetName: String = "",
    var  date: LocalDate = LocalDate.now(),
    var  description : String = "",
    var  specialties : List<String> = emptyList()
) {
    fun isNew(): Boolean = id == null
}
