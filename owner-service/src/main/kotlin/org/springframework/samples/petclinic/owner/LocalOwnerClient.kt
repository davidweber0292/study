package org.springframework.samples.petclinic.owner

import org.springframework.data.domain.Pageable
import org.springframework.samples.petclinic.common.PageMapper.toResponse
import org.springframework.samples.petclinic.common.PageResponse
import org.springframework.stereotype.Component
import java.util.Optional

@Component
class LocalOwnerClient(val ownerService: OwnerService) : OwnerClient {
    override fun findById(id: Int): Optional<OwnerDto> =
        ownerService.findById(id).map { OwnerMapper.toDto(it)}

    override fun findAll(): List<OwnerDto> =
        ownerService.findAll().map(OwnerMapper::toDto).toList()

    override fun save(owner: OwnerDto) =
        ownerService.save(OwnerMapper.fromDto(owner))

    override fun findByLastNameStartingWith(
        lastName: String,
        pageable: Pageable
    ): PageResponse<OwnerDto> =
        ownerService.findByLastNameStartingWith(lastName, pageable).map(OwnerMapper::toDto).toResponse()

}
