package org.springframework.samples.petclinic.owner

import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.core.ParameterizedTypeReference
import org.springframework.data.domain.Pageable
import org.springframework.samples.petclinic.common.PageResponse
import org.springframework.samples.petclinic.pet.PetClient
import org.springframework.samples.petclinic.visit.VisitClient
import org.springframework.stereotype.Component
import org.springframework.web.client.RestClient
import org.springframework.web.client.body
import java.util.Optional

@Component
@Qualifier("owner")
class OwnerRestClient(@Qualifier("owner") private val restClient: RestClient,
                      private val petClient: PetClient,
                      private val visitClient: VisitClient) : OwnerClient {
    open fun getOwner(id: Int): OwnerDto? =
        restClient.get()
            .uri("/api/owners/{id}", id)
            .retrieve()
            .body<OwnerDto>()

    override fun findById(id: Int): Optional<OwnerDto> {
        var owner = getOwner(id)

        val pets = petClient.findByOwnerId(id)
        val visits = visitClient.findByPetIds(pets.mapNotNull { it.id })
        val visitMap = visits.groupBy { it.petId }
        pets.forEach { pet ->
            pet.visits = visitMap[pet.id] ?: emptyList()
        }

        return Optional.ofNullable(
            owner?.copy(pets = pets)
        )
    }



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
    ): PageResponse<OwnerDto> {
        val owners = restClient.get()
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

        val ownerIds = owners.content.mapNotNull { it.id }

        if (ownerIds.isEmpty()) {
            return owners
        }

        val petsByOwner = petClient.findByOwnerIds(ownerIds)
            .groupBy { it.ownerId }

        return owners.copy(
            content = owners.content.map { owner ->
                owner.copy(
                    pets = petsByOwner[owner.id]?.take(2)
                        ?: emptyList()
                )
            }
        )
    }
}
