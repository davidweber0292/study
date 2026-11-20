package org.springframework.samples.petclinic.visit;

import java.util.List;

public interface VisitService {

	public List<VisitDto> findVisitsForPet(Integer petId);

	void addVisit(Integer petId, Visit visit);

}
