package org.springframework.samples.petclinic.pet;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.List;

public class LocalPetClient implements PetClient {

	private final PetService petService;

	public LocalPetClient(PetService petService) {
		this.petService = petService;
	}

	@Override
	public List<PetTypeDto> getPetTypes() {
		return petService.getPetTypes();
	}

	@Override
	public PetDto findById(Integer id) {
		return PetDto.from(petService.findById(id).orElseThrow());
	}

	@Override
	public List<PetDto> findByOwnerId(Integer ownerId) {
		return petService.findByOwnerId(ownerId).stream().map(PetDto::from).toList();
	}

	@Override
	public PetDto findByOwnerIdAndPetId(Integer ownerId, Integer petId) {
		return PetDto.from(petService.findByOwnerIdAndPetId(ownerId, petId)
			.orElseThrow(() -> new IllegalArgumentException(
					"Pet with id " + petId + " not found for owner with id " + ownerId + ".")));
	}

	@Override
	public void addPet(int ownerId, PetDto pet) throws DuplicatePetNameException {
		petService.addPet(ownerId, pet.toPet());
	}

	@Override
	public void updatePetDetails(int ownerId, PetDto pet) throws DuplicatePetNameException {
		petService.updatePetDetails(ownerId, pet.toPet());
	}

	@Override
	public int countByOwnerIdAndName(Integer ownerId, String name) {
		return petService.countByOwnerIdAndName(ownerId, name);
	}

	@Override
	public int countByOwnerIdAndNameExcludingPetId(Integer ownerId, Integer id, String name) {
		return (int) petService.countByOwnerIdAndNameExcludingPetId(ownerId, id, name);
	}

}
