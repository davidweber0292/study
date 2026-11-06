package org.springframework.samples.petclinic.visit;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
class PetVisitRestController {

	private final VisitService visitService;

	PetVisitRestController(VisitService visitService) {
		this.visitService = visitService;
	}

	@GetMapping("/{petId}/visits")
	List<VisitDto> visits(@PathVariable Integer petId) {
		return visitService.findVisitsForPet(petId);
	}

}
