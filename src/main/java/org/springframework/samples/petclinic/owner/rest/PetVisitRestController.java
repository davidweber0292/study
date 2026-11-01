package org.springframework.samples.petclinic.owner.rest;

import org.springframework.samples.petclinic.owner.OwnerRepository;
import org.springframework.samples.petclinic.owner.Pet;
import org.springframework.samples.petclinic.vet.Specialty;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
class PetVisitRestController {

	private final OwnerRepository owners;

	PetVisitRestController(OwnerRepository owners) {
		this.owners = owners;
	}

	@GetMapping("/{petId}/visits")
	List<VisitDto> visits(@PathVariable Integer petId) {

		Pet pet = owners.findPetById(petId);

		return pet.getVisits()
			.stream()
			.map(v -> new VisitDto(v.getId(),
					v.getVet() != null ? v.getVet().getFirstName() + " " + v.getVet().getLastName() : "", v.getDate(),
					v.getDescription(),
					v.getVet() != null ? v.getVet().getSpecialties().stream().map(Specialty::getName).toList()
							: List.of()))
			.toList();
	}

}
