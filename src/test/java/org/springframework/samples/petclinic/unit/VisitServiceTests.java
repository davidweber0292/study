package org.springframework.samples.petclinic.unit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.samples.petclinic.pet.PetClient;
import org.springframework.samples.petclinic.pet.PetDto;
import org.springframework.samples.petclinic.vet.Specialty;
import org.springframework.samples.petclinic.vet.Vet;
import org.springframework.samples.petclinic.visit.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class VisitServiceTests {

	@Mock
	private VisitRepository visitRepository;

	@InjectMocks
	private VisitServiceImpl visitService;

	@Mock
	private VisitMapper visitMapper;

	@Test
	void shouldFindVisitsForPet() {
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
		visit.setVetId(1);

		VisitDto dto = new VisitDto(1, "John Doe", LocalDate.now(), "TestDescription", List.of("Radiology"));

		when(visitMapper.toDto(visit)).thenReturn(dto);

		PetDto pet = new PetDto(1, 1, "", null, null);
		visitService.addVisit(1, visit);

		when(visitRepository.findByPetId(1)).thenReturn(List.of(visit));

		List<VisitDto> list = visitService.findVisitsForPet(1);
		assertThat(list.size()).isEqualTo(1);
		dto = list.get(0);
		assertThat(dto.description()).isEqualTo("TestDescription");
		assertThat(dto.vetName()).isEqualTo("John Doe");
		assertThat(dto.specialties()).containsExactly("Radiology");
	}

}
