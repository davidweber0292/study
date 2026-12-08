package org.springframework.samples.petclinic.common

data class PageResponse<T>(
    val content: List<T>,
    val pageNumber: Int = 0,
    val pageSize: Int = content.size,
    val totalElements: Long = content.size.toLong(),
    val totalPages: Int = 1,
    val first: Boolean = true,
    val last: Boolean = true,
    val hasNext: Boolean = false,
    val hasPrevious: Boolean = false,
) {
    companion object {
        @JvmStatic
        fun <T> of(content: List<T>) = PageResponse(content)
    }
}
