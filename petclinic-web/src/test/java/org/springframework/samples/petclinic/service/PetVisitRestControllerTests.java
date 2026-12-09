package org.springframework.samples.petclinic.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.samples.petclinic.PetServiceApplication;
import org.springframework.samples.petclinic.config.LocalOwnerClientConfig;
import org.springframework.samples.petclinic.config.LocalVetClientConfig;
import org.springframework.samples.petclinic.config.LocalVisitClientConfig;
import org.springframework.samples.petclinic.visit.VisitClient;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = PetServiceApplication.class)
@Import({ LocalVisitClientConfig.class, LocalVetClientConfig.class, LocalOwnerClientConfig.class })
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PetVisitRestControllerTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void shouldReturnVisitsForPet() throws Exception {
		mockMvc.perform(get("/api/visits/7/visits"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.length()").value(2))
			.andExpect(jsonPath("$[0].vetName").value("James Carter"))
			.andExpect(jsonPath("$[1].vetName").value("Rafael Ortega"))
			.andExpect(jsonPath("$[1].specialties[0]").value("surgery"));
	}

}
