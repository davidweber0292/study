package org.springframework.samples.petclinic.visit;

import org.springframework.samples.petclinic.pet.Pet;
import org.springframework.samples.petclinic.pet.PetService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VisitServiceImpl implements VisitService {

	private final PetService petService;

	private final VisitMapper visitMapper;

	private final VisitRepository visitRepository;

	public VisitServiceImpl(PetService petService, VisitMapper visitMapper, VisitRepository visitRepository) {
		this.petService = petService;
		this.visitMapper = visitMapper;
		this.visitRepository = visitRepository;
	}

	public List<VisitDto> findVisitsForPet(Integer petId) {

		Optional<Pet> pet = petService.findById(petId);

		return visitRepository.findByPetId(petId).stream().map(visitMapper::toDto).toList();
	}

	@Override
	public void addVisit(Integer petId, Visit visit) {
		visit.setPetId(petId);
		visitRepository.save(visit);
	}

}
