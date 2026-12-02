package org.springframework.samples.petclinic.visit

import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.core.ParameterizedTypeReference
import org.springframework.stereotype.Component
import org.springframework.web.client.RestClient

@Component
@Qualifier("visit")
class VisitRestClient(
    @Qualifier("visit")
    private val restClient: RestClient
) : VisitClient {

    override fun findByPetId(
        petId: Int
    ): List<VisitDto> {

        return restClient.get()
            .uri("/api/visits/{petId}", petId)
            .retrieve()
            .body(object : ParameterizedTypeReference<List<VisitDto>>() {})
            ?: emptyList()
    }

    override fun addVisit(petId: Int, visit: VisitDto) {
        restClient.post()
        .uri("/api/visits/{petId}", petId)
            .body(visit).retrieve().toBodilessEntity();
    }
}
