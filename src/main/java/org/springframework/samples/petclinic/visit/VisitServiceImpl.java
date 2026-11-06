package org.springframework.samples.petclinic.visit;

import org.springframework.samples.petclinic.pet.Pet;
import org.springframework.samples.petclinic.pet.PetRepository;
import org.springframework.samples.petclinic.pet.PetService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class VisitServiceImpl implements VisitService {

	private final PetService petService;

	private final VisitMapper visitMapper;

	public VisitServiceImpl(PetService petService, VisitMapper visitMapper) {
		this.petService = petService;
		this.visitMapper = visitMapper;
	}

	public List<VisitDto> findVisitsForPet(Integer petId) {

		Optional<Pet> pet = petService.findById(petId);

		return pet.map(value -> value.getVisits().stream().map(visitMapper::toDto).toList()).orElseGet(ArrayList::new);
	}

	@Override
	public Visit initializeVisit(Integer petId) {
		Pet pet = petService.findById(petId).orElseThrow();
		Visit visit = new Visit();
		pet.addVisit(visit);
		return visit;
	}

	@Override
	public void addVisit(Integer petId, Visit visit) {
		Pet pet = petService.findById(petId).orElseThrow();
		pet.addVisit(visit);
		petService.save(pet);
	}

}
