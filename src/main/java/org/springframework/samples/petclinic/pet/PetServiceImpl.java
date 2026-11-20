package org.springframework.samples.petclinic.pet;

import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.owner.OwnerRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;

@Service
public class PetServiceImpl implements PetService {

	private final OwnerRepository owners;

	private final PetRepository petRepository;

	public PetServiceImpl(OwnerRepository owners, PetRepository petRepository) {
		this.owners = owners;
		this.petRepository = petRepository;
	}

	public Optional<Pet> findById(Integer petId) {
		return petRepository.findById(petId);
	}

	@Override
	public Optional<Pet> findByOwnerIdAndPetId(int ownerId, int petId) {
		return petRepository.findByOwnerIdAndPetId(ownerId, petId);
	}

	@Override
	public List<Pet> findByOwnerId(int ownerId) {
		return petRepository.findByOwnerId(ownerId);
	}

	@Override
	public long countByOwnerIdAndName(Integer ownerId, String name) {
		return petRepository.countByOwnerIdAndName(ownerId, name);
	}

	public void addPet(int ownerId, Pet pet) throws DuplicatePetNameException {
		if (StringUtils.hasText(pet.getName()) && countByOwnerIdAndName(ownerId, pet.getName()) > 0) {
			throw new DuplicatePetNameException();
		}
		pet.setOwnerId(ownerId);
		petRepository.save(pet);
	}

	public void updatePetDetails(int ownerId, Pet pet) throws DuplicatePetNameException {
		if (countByOwnerIdAndName(ownerId, pet.getName()) > 0) {
			throw new DuplicatePetNameException();
		}
		Owner owner = owners.findById(ownerId).orElseThrow();
		Integer id = pet.getId();
		Assert.state(id != null, "'pet.getId()' must not be null");
		Optional<Pet> optionalPet = petRepository.findByOwnerIdAndPetId(ownerId, id);
		if (optionalPet.isPresent()) {
			Pet existingPet = optionalPet.get();
			// Update existing pet's properties
			existingPet.setName(pet.getName());
			existingPet.setBirthDate(pet.getBirthDate());
			existingPet.setType(pet.getType());
		}
		else {
			pet.setOwnerId(ownerId);
		}
		this.petRepository.save(pet);
	}

	@Override
	public void save(Pet pet) {
		petRepository.save(pet);
	}

	@Override
	public long countByOwnerIdAndNameExcludingPetId(Integer ownerId, Integer petId, String name) {
		return petRepository.countByOwnerIdAndNameExcludingPetId(ownerId, petId, name);
	}

}
