package org.springframework.samples.petclinic.pet;

public class PetTypeMapper {

	public static PetTypeDto toDto(PetType petType) {
		return new PetTypeDto(petType.getId(), petType.getName());
	}

}
