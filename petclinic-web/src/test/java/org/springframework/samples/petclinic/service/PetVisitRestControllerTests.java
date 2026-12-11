package org.springframework.samples.petclinic.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.samples.petclinic.common.PageResponse;
import org.springframework.samples.petclinic.owner.OwnerDto;
import org.springframework.samples.petclinic.owner.OwnerRestClient;
import org.springframework.samples.petclinic.pet.PetClient;
import org.springframework.samples.petclinic.pet.PetDto;
import org.springframework.samples.petclinic.pet.PetTypeDto;
import org.springframework.samples.petclinic.vet.VetClient;
import org.springframework.samples.petclinic.vet.VetDto;
import org.springframework.samples.petclinic.visit.VisitDto;
import org.springframework.samples.petclinic.visit.VisitRestClient;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.client.RestClient;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@ActiveProfiles("test")
class PetVisitRestControllerTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void shouldReturnVisitsForPet() throws Exception {
		RestClient restClient = mock(RestClient.class);
		RestClient visitRestClient = mock(RestClient.class);
		PetClient petClient = mock(PetClient.class);
		VetClient vetClient = mock(VetClient.class);

		var visit1 = new VisitDto();
		visit1.setVetId(1);
		visit1.setPetId(1);
		var visit2 = new VisitDto();
		visit2.setVetId(2);
		visit2.setPetId(1);
		var visits = List.of(visit1, visit2);

		VisitRestClient visitClient = spy(new VisitRestClient(visitRestClient, vetClient));

		doReturn(visits).when(visitClient).getVisits(List.of(1));

		OwnerRestClient ownerClient = spy(new OwnerRestClient(restClient, petClient, visitClient));

		doReturn(new OwnerDto()).when(ownerClient).getOwner(1);

		var pets = List.of(new PetDto(1, 1, "", LocalDate.now(), new PetTypeDto(1, "")));
		when(petClient.findByOwnerId(1)).thenReturn(pets);
		var vet1 = new VetDto(1, "James", "Carter", List.of());
		var vet2 = new VetDto(2, "Rafael", "Ortega", List.of("surgery"));
		var pr = new PageResponse<>(List.of(vet1, vet2), 0, 2, 2, 1, true, true, false, false);
		when(vetClient.findAll()).thenReturn(pr);

		OwnerDto result = ownerClient.findById(1).orElseThrow();

		var validatedVisits = result.getPets().get(0).getVisits();
		assertThat(validatedVisits.size()).isEqualTo(2);
		assertThat(validatedVisits.get(0).getVetName()).isEqualTo("James Carter");
		assertThat(validatedVisits.get(1).getVetName()).isEqualTo("Rafael Ortega");
		assertThat(validatedVisits.get(1).getSpecialties()).isNotEmpty();
		assertThat(validatedVisits.get(1).getSpecialties().get(0)).isEqualTo("surgery");
	}

}
