package org.springframework.samples.petclinic.pet;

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

	private final PetTypeRepository petTypeRepository;

	private List<PetTypeDto> petTypes;

	public PetServiceImpl(OwnerRepository owners, PetRepository petRepository, PetTypeService petTypeService,
			PetTypeRepository petTypeRepository) {
		this.owners = owners;
		this.petRepository = petRepository;
		this.petTypeRepository = petTypeRepository;
	}

	public Optional<Pet> findById(Integer petId) {
		return petRepository.findById(petId);
	}

	@Override
	public List<PetTypeDto> getPetTypes() {
		if (petTypes == null) {
			petTypes = petTypeRepository.findPetTypes().stream().map(PetTypeDto::from).toList();
		}
		return petTypes;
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
	public int countByOwnerIdAndName(Integer ownerId, String name) {
		return (int) petRepository.countByOwnerIdAndName(ownerId, name);
	}

	public void addPet(int ownerId, Pet pet) throws DuplicatePetNameException {
		if (StringUtils.hasText(pet.getName()) && countByOwnerIdAndName(ownerId, pet.getName()) > 0) {
			throw new DuplicatePetNameException();
		}
		pet.setOwnerId(ownerId);
		fixType(pet);
		petRepository.save(pet);
	}

	public void updatePetDetails(int ownerId, Pet pet) throws DuplicatePetNameException {
		if (countByOwnerIdAndNameExcludingPetId(ownerId, pet.getId(), pet.getName()) > 0) {
			throw new DuplicatePetNameException();
		}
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
		fixType(pet);
		this.petRepository.save(pet);
	}

	@Override
	public void save(Pet pet) {
		petRepository.save(pet);
	}

	@Override
	public long countByOwnerIdAndNameExcludingPetId(Integer ownerId, Integer petId, String name) {
		long l = petRepository.countByOwnerIdAndNameExcludingPetId(ownerId, petId, name);
		return l;
	}

	private void fixType(Pet pet) {
		pet.getType()
			.setId(getPetTypes().stream().filter(t -> t.name().equals(pet.getType().getName())).toList().get(0).id());
	}

}
