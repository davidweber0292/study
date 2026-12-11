package org.springframework.samples.petclinic.pet;

import java.util.List;
import java.util.Optional;

public interface PetService {

	public List<PetTypeDto> getPetTypes();

	public Optional<Pet> findById(Integer petId);

	Optional<Pet> findByOwnerIdAndPetId(int ownerId, int petId);

	List<Pet> findByOwnerId(int ownerId);

	int countByOwnerIdAndName(Integer ownerId, String name);

	public void addPet(int ownerId, Pet pet) throws DuplicatePetNameException;

	public void updatePetDetails(int ownerId, Pet pet) throws DuplicatePetNameException;

	public void save(Pet pet);

	long countByOwnerIdAndNameExcludingPetId(Integer ownerId, Integer petId, String name);

	List<Pet> findByOwnerIds(List<Integer> ownerIds);

}
