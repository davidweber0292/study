package org.springframework.samples.petclinic.visit

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/visits")
class VisitRestController(
    private val visitService: VisitService
) {

    @GetMapping("/{petId}")
    fun findVisit(
        @PathVariable petId: Int
    ) = visitService.findByPetId(petId)

    @GetMapping
    fun findVisit(
        @RequestParam petIds: List<Int>
    ) = visitService.findByPetIds(petIds)

    @PostMapping("/{petId}")
    fun addVisit(
        @PathVariable petId: Int, @RequestBody  visit: VisitDto
    ) = visitService.addVisit(petId, VisitMapper.fromDto(visit));
}
