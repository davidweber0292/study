package org.springframework.samples.petclinic.owner

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size
import org.springframework.samples.petclinic.pet.PetDto

data class OwnerDto(var id: Int?=null,
                    @Size(max = 30) @NotBlank
                    var firstName: String="",
                    @field:Size(max = 30)
                    @field:NotBlank
                    var lastName: String="",
                    @field:NotBlank
                    @field:Size(max = 255)
                    var address: String?="",
                    @field:NotBlank
                    @field:Size(max = 80)
                    var city: String?="",
                    @field:NotBlank
                    @field:Pattern(regexp = "\\d{10}", message = "{telephone.invalid}")
                    var telephone: String?="",
                    val pets: List<PetDto> = emptyList()) {
    fun isNew() = null == id
}
