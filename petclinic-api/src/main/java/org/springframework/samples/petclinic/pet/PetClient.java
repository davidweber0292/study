package org.springframework.samples.petclinic.pet;

import jakarta.validation.Valid;

import java.util.List;

public interface PetClient {

	List<PetTypeDto> getPetTypes();

	PetDto findById(Integer id);

	List<PetDto> findByOwnerId(Integer ownerId);

	List<PetDto> findByOwnerIds(List<Integer> ownerIds);

	PetDto findByOwnerIdAndPetId(Integer ownerId, Integer petId);

	void addPet(int ownerId, @Valid PetDto pet) throws DuplicatePetNameException;

	void updatePetDetails(int ownerId, @Valid PetDto pet) throws DuplicatePetNameException;

	int countByOwnerIdAndName(Integer ownerId, String name);

	int countByOwnerIdAndNameExcludingPetId(Integer ownerId, Integer id, String name);

}
