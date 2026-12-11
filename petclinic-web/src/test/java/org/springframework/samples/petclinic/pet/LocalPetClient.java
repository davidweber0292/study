package org.springframework.samples.petclinic.pet;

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
		return PetMapper.toDto(petService.findById(id).orElseThrow());
	}

	@Override
	public List<PetDto> findByOwnerId(Integer ownerId) {
		return petService.findByOwnerId(ownerId).stream().map(PetMapper::toDto).toList();
	}

	@Override
	public List<PetDto> findByOwnerIds(List<Integer> ownerIds) {
		return petService.findByOwnerIds(ownerIds).stream().map(PetMapper::toDto).toList();
	}

	@Override
	public PetDto findByOwnerIdAndPetId(Integer ownerId, Integer petId) {
		return PetMapper.toDto(petService.findByOwnerIdAndPetId(ownerId, petId)
			.orElseThrow(() -> new IllegalArgumentException(
					"Pet with id " + petId + " not found for owner with id " + ownerId + ".")));
	}

	@Override
	public void addPet(int ownerId, PetDto pet) throws DuplicatePetNameException {
		petService.addPet(ownerId, PetMapper.toEntity(pet));
	}

	@Override
	public void updatePetDetails(int ownerId, PetDto pet) throws DuplicatePetNameException {
		petService.updatePetDetails(ownerId, PetMapper.toEntity(pet));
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
