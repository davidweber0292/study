package org.springframework.samples.petclinic.visit

import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.core.ParameterizedTypeReference
import org.springframework.samples.petclinic.vet.VetClient
import org.springframework.stereotype.Component
import org.springframework.web.client.RestClient
import kotlin.Int
import kotlin.collections.emptyList
import kotlin.collections.forEach

@Component
@Qualifier("visit")
class VisitRestClient(
    @Qualifier("visit")
    private val restClient: RestClient, private val vetClient : VetClient) : VisitClient {


    override fun findByPetId(petId: Int): List<VisitDto> =
        restClient.get()
            .uri("/api/visits/{petId}", petId)
            .retrieve()
            .body(object : ParameterizedTypeReference<List<VisitDto>>() {})
            ?: emptyList()

    open fun getVisits(petIds: List<Int>): List<VisitDto> =
        restClient.get()
            .uri("/api/visits?petIds={ids}", petIds.joinToString(","))
            .retrieve()
            .body(object : ParameterizedTypeReference<List<VisitDto>>() {})
            ?: emptyList()

    override fun findByPetIds(petIds: List<Int>): List<VisitDto> {
        var visits = getVisits(petIds)
        val response = vetClient.findAll()
        val vets = response.content
        val vetMap = vets.associateBy { it.id }
        visits.forEach{
            val vet = vetMap[it.vetId]
            it.vetName = vet?.let { "${vet.firstName} ${vet.lastName}" } ?: ""
            it.specialties = vet?.specialties ?: emptyList()
        }

        return visits
    }

    override fun addVisit(petId: Int, visit: VisitDto) {
        restClient.post()
        .uri("/api/visits/{petId}", petId)
            .body(visit).retrieve().toBodilessEntity();
    }
}
