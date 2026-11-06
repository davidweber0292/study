package org.springframework.samples.petclinic.unit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.samples.petclinic.pet.Pet;
import org.springframework.samples.petclinic.pet.PetRepository;
import org.springframework.samples.petclinic.pet.PetService;
import org.springframework.samples.petclinic.visit.Visit;
import org.springframework.samples.petclinic.visit.VisitDto;
import org.springframework.samples.petclinic.visit.VisitMapper;
import org.springframework.samples.petclinic.visit.VisitServiceImpl;
import org.springframework.samples.petclinic.vet.Specialty;
import org.springframework.samples.petclinic.vet.Vet;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class VisitServiceTests {

	@Mock
	private PetRepository petRepository;

	@Spy
	private VisitMapper visitMapper = new VisitMapper();

	;

	@InjectMocks
	private VisitServiceImpl visitService;

	@Mock
	private PetService petService;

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
		visit.setVet(vet);
		Pet pet = new Pet();
		pet.addVisit(visit);

		when(petService.findById(1)).thenReturn(Optional.of(pet));

		List<VisitDto> list = visitService.findVisitsForPet(1);
		assertThat(list.size()).isEqualTo(1);
		VisitDto dto = list.get(0);
		assertThat(dto.description()).isEqualTo("TestDescription");
		assertThat(dto.vetName()).isEqualTo("John Doe");
		assertThat(dto.specialties()).containsExactly("Radiology");
	}

}
