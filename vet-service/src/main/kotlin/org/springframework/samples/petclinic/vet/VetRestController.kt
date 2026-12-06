package org.springframework.samples.petclinic.vet

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.http.ResponseEntity
import org.springframework.samples.petclinic.common.PageMapper.toResponse
import org.springframework.samples.petclinic.common.PageResponse
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/vets")
class VetRestController(private val vetService: VetService) {
    @GetMapping("/specialties")
    fun getSpecialties(): MutableList<String> {
        return vetService.getSpecialties().map { it.name }.toMutableList()
    }

    @GetMapping
    fun findAll(pageable: Pageable): PageResponse<VetDto> =
        vetService.findAll(pageable).map(VetMapper::toDto ).toResponse()

    @Suppress("TYPE_MISMATCH_BASED_ON_JAVA_ANNOTATIONS")
    @GetMapping("/{vetId}")
    fun findById(@PathVariable vetId: Int): ResponseEntity<VetDto> =
        vetService.findById(vetId).map(VetMapper::toDto )
            .map{dto->ResponseEntity.ok(dto)}.
            orElse(ResponseEntity.notFound().build())


    @PutMapping
    fun save(@RequestBody vet: VetDto) =
        vetService.save(VetMapper.fromDto(vet))
}
