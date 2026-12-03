package org.springframework.samples.petclinic.visit;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class VisitWebRestController {

	private final VisitClient visitClient;

	private final VisitDtoAssembler visitDtoAssembler;

	public VisitWebRestController(VisitClient visitClient, VisitDtoAssembler visitDtoAssembler) {
		this.visitClient = visitClient;
		this.visitDtoAssembler = visitDtoAssembler;
	}

	@GetMapping("/api/visits/{petId}/visits")
	List<VisitDto> getVisits(@PathVariable Integer petId) {
		List<VisitDto> visits = visitClient.findByPetId(petId);
		return visits.stream().map(visitDtoAssembler::toDto).toList();
	}

}
