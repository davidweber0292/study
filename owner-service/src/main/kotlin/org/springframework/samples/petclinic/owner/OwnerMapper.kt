package org.springframework.samples.petclinic.owner

class OwnerMapper {
    companion object {
        fun toDto(owner: Owner): OwnerDto  =
            OwnerDto(owner.id, owner.firstName, owner.lastName, owner.address, owner.city, owner.telephone, emptyList())

        fun fromDto(owner: OwnerDto) : Owner {
            var domain = Owner()
            domain.id = owner.id
            domain.firstName = owner.firstName
            domain.lastName = owner.lastName
            domain.city = owner.city
            domain.telephone = owner.telephone
            domain.address = owner.address
            return domain
        }
    }
}
