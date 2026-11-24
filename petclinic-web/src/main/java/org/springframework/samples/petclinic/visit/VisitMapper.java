package org.springframework.samples.petclinic.visit;

import org.springframework.samples.petclinic.vet.Specialty;
import org.springframework.samples.petclinic.vet.Vet;
import org.springframework.samples.petclinic.vet.VetService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class VisitMapper {

	private final VetService vetService;

	public VisitMapper(VetService vetService) {
		this.vetService = vetService;
	}

	public VisitDto toDto(Visit visit) {

		if (visit.getVetId() == null) {
			return new VisitDto(visit.getId(), "", visit.getDate(), visit.getDescription(), List.of());
		}

		Vet vet = vetService.findById(visit.getVetId()).orElse(null);

		return new VisitDto(visit.getId(), vet != null ? vet.getFirstName() + " " + vet.getLastName() : "",
				visit.getDate(), visit.getDescription(),
				vet != null ? vet.getSpecialties().stream().map(Specialty::getName).toList() : List.of());
	}

}
