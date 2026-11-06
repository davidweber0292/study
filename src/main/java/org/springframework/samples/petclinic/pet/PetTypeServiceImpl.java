package org.springframework.samples.petclinic.pet;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetTypeServiceImpl implements PetTypeService {

	private final PetTypeRepository petTypeRepository;

	public PetTypeServiceImpl(PetTypeRepository petTypeRepository) {
		this.petTypeRepository = petTypeRepository;
	}

	@Override
	public List<PetType> findPetTypes() {
		return petTypeRepository.findPetTypes();
	}

}
