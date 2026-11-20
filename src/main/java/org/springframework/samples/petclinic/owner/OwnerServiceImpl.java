package org.springframework.samples.petclinic.owner;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.samples.petclinic.pet.Pet;
import org.springframework.samples.petclinic.pet.PetService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OwnerServiceImpl implements OwnerService {

	private final OwnerRepository ownerRepository;

	private final PetService petService;

	public OwnerServiceImpl(OwnerRepository ownerRepository, PetService petService) {
		this.ownerRepository = ownerRepository;
		this.petService = petService;
	}

	@Override
	public Optional<Owner> findById(Integer id) {
		return ownerRepository.findById(id);
	}

	@Override
	public List<Owner> findAll() {
		return ownerRepository.findAll();
	}

	@Override
	public void save(Owner owner) {
		ownerRepository.save(owner);
	}

	@Override
	public void addPet(Integer ownerId, Pet pet) {
		pet.setOwnerId(ownerId);
		petService.save(pet);
	}

	@Override
	public Page<Owner> findByLastNameStartingWith(String lastName, Pageable pageable) {
		return ownerRepository.findByLastNameStartingWith(lastName, pageable);
	}

}
