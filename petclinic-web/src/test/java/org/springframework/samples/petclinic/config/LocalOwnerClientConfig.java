package org.springframework.samples.petclinic.config;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.samples.petclinic.owner.LocalOwnerClient;
import org.springframework.samples.petclinic.owner.OwnerClient;

@TestConfiguration
public class LocalOwnerClientConfig {

	@Bean
	@Primary
	OwnerClient ownerClient(org.springframework.samples.petclinic.owner.OwnerService ownerService) {
		return new LocalOwnerClient(ownerService);
	}

}
