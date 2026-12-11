package org.springframework.samples.petclinic.owner

import org.springframework.data.domain.Pageable
import org.springframework.samples.petclinic.common.PageMapper.toResponse
import org.springframework.samples.petclinic.common.PageResponse
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.util.Optional

@RestController
@RequestMapping("/api/owners")
class OwnerRestController(private val ownerService : OwnerService) {
        @GetMapping("/{id}")
    fun findById(@PathVariable id: Int): Optional<OwnerDto> =
        ownerService.findById(id).map(OwnerMapper::toDto)

    @GetMapping
    fun findAll(): MutableList<OwnerDto> = ownerService.findAll().map(OwnerMapper::toDto).toMutableList()

    @PutMapping
    fun save(@RequestBody owner: Owner) {
        ownerService.save(owner)
    }

    @GetMapping("/search")
    fun findByLastNameStartingWith(@RequestParam lastName: String, pageable: Pageable): PageResponse<OwnerDto> =
        ownerService.findByLastNameStartingWith(lastName, pageable).map(OwnerMapper::toDto).toResponse()
}
