package org.springframework.samples.petclinic.config;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.samples.petclinic.vet.VetClient;
import org.springframework.samples.petclinic.visit.VisitClient;
import org.springframework.samples.petclinic.visit.VisitLocalClient;

@TestConfiguration
public class LocalVisitClientConfig {

	@Bean
	@Primary
	VisitClient visitClient(org.springframework.samples.petclinic.visit.VisitService visitService,
			VetClient vetClient) {
		return new VisitLocalClient(visitService, vetClient);
	}

}
