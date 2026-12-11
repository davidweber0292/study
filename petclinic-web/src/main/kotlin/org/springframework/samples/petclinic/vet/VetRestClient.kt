package org.springframework.samples.petclinic.vet

import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.core.ParameterizedTypeReference
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import org.springframework.samples.petclinic.common.PageResponse
import org.springframework.stereotype.Component
import org.springframework.web.client.RestClient
import org.springframework.web.client.body
import java.util.Optional

@Component
@Qualifier("vet")
class VetRestClient(@Qualifier("vet") private val restClient: RestClient) : VetClient {
    override fun findAll(): PageResponse<VetDto> =
        restClient.get()
            .uri("/api/vets")
            .retrieve()
            .body(object : ParameterizedTypeReference<PageResponse<VetDto>>(){})!!

    override fun findAll(pageable: Pageable): PageResponse<VetDto> =
        restClient.get()
            .uri{
                it.path("/api/vets")
                    .queryParam("page", pageable.pageNumber)
                    .queryParam("size", pageable.pageSize)
                    .build()
            }
            .retrieve()
            .body(object : ParameterizedTypeReference<PageResponse<VetDto>>() {})!!

    override fun findById(id: Int): Optional<VetDto> =
        Optional.ofNullable(restClient.get()
            .uri("/api/vets/{id}", id)
            .retrieve()
            .body<VetDto>()!!)


    override fun save(vet: VetDto) {
        restClient.put().uri("/api/vets").body(vet).retrieve().toBodilessEntity()
    }


    override fun findSpecialities(): MutableList<String>? =
        restClient.get()
            .uri("/api/vets/specialties")
            .retrieve()
            .body<List<String>>()!!.toMutableList()
}
