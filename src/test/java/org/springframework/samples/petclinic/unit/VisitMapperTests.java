package org.springframework.samples.petclinic.unit;

import org.junit.jupiter.api.Test;
import org.springframework.samples.petclinic.visit.Visit;
import org.springframework.samples.petclinic.visit.VisitDto;
import org.springframework.samples.petclinic.visit.VisitMapper;
import org.springframework.samples.petclinic.vet.Specialty;
import org.springframework.samples.petclinic.vet.Vet;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class VisitMapperTests {

	@Test
	void shouldMapVisitToDto() {
		Visit visit = new Visit();
		Vet vet = new Vet();
		Specialty spec = new Specialty();
		spec.setName("Radiology");
		List<Specialty> specs = new ArrayList<Specialty>();
		specs.add(spec);
		vet.setSpecialties(specs);
		vet.setFirstName("John");
		vet.setLastName("Doe");
		visit.setDescription("TestDescription");
		visit.setDate(LocalDate.now());
		visit.setId(1);
		visit.setVet(vet);
		VisitMapper mapper = new VisitMapper();
		VisitDto dto = mapper.toDto(visit);
		assertThat(dto.description()).isEqualTo("TestDescription");
		assertThat(dto.vetName()).isEqualTo("John Doe");
		assertThat(dto.specialties()).containsExactly("Radiology");
	}

}
