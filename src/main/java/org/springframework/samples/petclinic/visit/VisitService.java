package org.springframework.samples.petclinic.visit;

import org.springframework.samples.petclinic.pet.Pet;

import java.util.List;

public interface VisitService {

	public List<VisitDto> findVisitsForPet(Integer petId);

	public Visit initializeVisit(Integer petId);

	void addVisit(Integer petId, Visit visit);

}
