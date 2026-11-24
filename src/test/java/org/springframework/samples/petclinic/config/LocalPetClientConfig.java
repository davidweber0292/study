package org.springframework.samples.petclinic.config;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.samples.petclinic.pet.LocalPetClient;
import org.springframework.samples.petclinic.pet.PetClient;
import org.springframework.samples.petclinic.pet.PetService;

@TestConfiguration
public class LocalPetClientConfig {

	@Bean
	@Primary
	PetClient petClient(PetService petService) {
		return new LocalPetClient(petService);
	}

}
