package org.springframework.samples.petclinic.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ClientConfiguration {

	private RestClient createClient(String url) {
		return RestClient.builder()
			.baseUrl(url)
			.defaultHeaders(headers -> headers.setBasicAuth("admin", "admin"))
			.build();
	}

	@Bean
	@Qualifier("pet")
	public RestClient petRestClient(@Value("${services.pet.url}") String url) {
		return createClient(url);
	}

	@Bean
	@Qualifier("visit")
	public RestClient visitApiClient(@Value("${services.visit.url}") String url) {
		return createClient(url);
	}

	@Bean
	@Qualifier("vet")
	public RestClient vetApiClient(@Value("${services.vet.url}") String url) {
		return createClient(url);
	}

	@Bean
	@Qualifier("owner")
	public RestClient ownerApiClient(@Value("${services.owner.url}") String url) {
		return createClient(url);
	}

}
