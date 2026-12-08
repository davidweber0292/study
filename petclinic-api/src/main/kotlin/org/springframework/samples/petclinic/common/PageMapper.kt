package org.springframework.samples.petclinic.common

import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.PageRequest

object PageMapper {
    fun <T : Any> Page<T>.toResponse(): PageResponse<T> =
        PageResponse(
            content = content,
            pageNumber = number,
            pageSize = size,
            totalElements = totalElements,
            totalPages = totalPages,
            first = isFirst,
            last = isLast,
            hasNext = hasNext(),
            hasPrevious = hasPrevious()
        )
    @JvmStatic
    fun <T : Any> PageResponse<T>.fromResponse(): Page<T> =
        PageImpl(
            content,
            PageRequest.of(pageNumber, maxOf(1, pageSize)),
            totalElements
        )
}
