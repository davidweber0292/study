package org.springframework.samples.petclinic.owner

import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.core.ParameterizedTypeReference
import org.springframework.data.domain.Pageable
import org.springframework.samples.petclinic.common.PageResponse
import org.springframework.stereotype.Component
import org.springframework.web.client.RestClient
import org.springframework.web.client.body
import java.util.Optional

@Component
@Qualifier("owner")
class OwnerRestClient(@Qualifier("owner") private val restClient: RestClient) : OwnerClient {
    override fun findById(id: Int): Optional<OwnerDto> =
        Optional.ofNullable(restClient.get()
            .uri("/api/owners/{id}", id)
            .retrieve()
            .body<OwnerDto>())


    override fun findAll(): List<OwnerDto> =
        restClient.get()
            .uri("/api/owners")
            .retrieve()
            .body<List<OwnerDto>>()!!.toList()


    override fun save(owner: OwnerDto) {
        restClient.put().uri("/api/owners").body(owner).retrieve().toBodilessEntity()
    }

    override fun findByLastNameStartingWith(
        lastName: String,
        pageable: Pageable
    ): PageResponse<OwnerDto> =
        restClient.get()
            .uri { builder ->
                val uriBuilder = builder
                    .path("/api/owners/search")
                    .queryParam("lastName", lastName)
                    .queryParam("page", pageable.pageNumber)
                    .queryParam("size", pageable.pageSize)

                pageable.sort.forEach { order ->
                    uriBuilder.queryParam(
                        "sort",
                        "${order.property},${order.direction.name.lowercase()}"
                    )
                }

                uriBuilder.build()
            }
            .retrieve()
            .body(object : ParameterizedTypeReference<PageResponse<OwnerDto>>() {})!!
}
