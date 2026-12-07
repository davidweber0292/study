package org.springframework.samples.petclinic.unit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.samples.petclinic.vet.*;
import org.springframework.samples.petclinic.visit.Visit;
import org.springframework.samples.petclinic.visit.VisitDto;
import org.springframework.samples.petclinic.visit.VisitDtoAssembler;
import org.springframework.samples.petclinic.visit.VisitMapper;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class VisitMapperTests {

	@Mock
	VetClient vetCient;

	@Test
	void shouldMapVisitToDto() {
		Visit visit = new Visit(LocalDate.now(), "TestDescription", 1, 1);
		Vet vet = new Vet();
		Specialty spec;
		spec = new Specialty();
		spec.setName("Radiology");
		List<Specialty> specs = new ArrayList<Specialty>();
		specs.add(spec);
		vet.setSpecialties(specs);
		vet.setFirstName("John");
		vet.setLastName("Doe");
		visit.setDate(LocalDate.now());
		visit.setId(1);
		visit.setVetId(1);

		when(vetCient.findById(1)).thenReturn(Optional.of(VetMapper.Companion.toDto(vet)));

		VisitMapper mapper = new VisitMapper();
		VisitDtoAssembler asm = new VisitDtoAssembler(vetCient);
		VisitDto dto = mapper.toDto(visit);
		dto = asm.toDto(dto);
		assertThat(dto.getDescription()).isEqualTo("TestDescription");
		assertThat(dto.getVetName()).isEqualTo("John Doe");
		assertThat(dto.getSpecialties()).containsExactly("Radiology");
	}

}
