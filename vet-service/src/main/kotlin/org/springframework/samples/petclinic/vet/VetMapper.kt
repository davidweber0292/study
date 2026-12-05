package org.springframework.samples.petclinic.vet

class VetMapper() {
    companion object {
        fun toDto(vet: Vet): VetDto {
            return VetDto(vet.id, vet.firstName, vet.lastName, vet.getSpecialties().map { it.name })
        }

        fun fromDto(dto: VetDto): Vet {
            var vet:Vet = Vet()
            vet.id = dto.id;
            vet.firstName = dto.firstName;
            vet.lastName = dto.lastName;
            dto.specialties.forEach { name ->
                val specialty = Specialty()
                specialty.name = name
                vet.addSpecialty(specialty)
            }
            return vet
        }
    }
}
