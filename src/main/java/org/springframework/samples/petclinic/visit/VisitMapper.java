package org.springframework.samples.petclinic.visit;

import org.springframework.samples.petclinic.vet.Specialty;
import org.springframework.samples.petclinic.vet.Vet;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class VisitMapper {

	public VisitDto toDto(Visit visit) {

		Vet vet = visit.getVet();

		return new VisitDto(visit.getId(), vet != null ? vet.getFirstName() + " " + vet.getLastName() : "",
				visit.getDate(), visit.getDescription(),
				vet != null ? vet.getSpecialties().stream().map(Specialty::getName).toList() : List.of());
	}

}
