package org.springframework.samples.petclinic.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ClientConfiguration {

	@Bean
	public RestClient restClient(@Value("${services.pet.url}") String url) {
		return RestClient.builder()
			.baseUrl(url)
			.defaultHeaders(headers ->
				headers.setBasicAuth("admin", "admin"))
			.build();
	}
}
