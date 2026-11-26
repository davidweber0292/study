package org.springframework.samples.petclinic.pet;

public class PetMapper {

	public static PetDto toDto(Pet pet) {
		return new PetDto(pet.getId(), pet.getOwnerId(), pet.getName(), pet.getBirthDate(),
				new PetTypeDto(pet.getType().getId(), pet.getType().getName()));
	}

	public static Pet toEntity(PetDto dto) {
		Pet pet = new Pet();
		pet.setId(dto.id());
		pet.setOwnerId(dto.ownerId());
		pet.setName(dto.name());
		pet.setBirthDate(dto.birthDate());

		if (dto.type() != null) {
			PetType petType = new PetType();
			petType.setId(dto.type().id());
			petType.setName(dto.type().name());
			pet.setType(petType);
		}

		return pet;
	}

}
