package org.springframework.samples.petclinic.vet

import org.springframework.cache.annotation.CacheEvict
import org.springframework.cache.annotation.Cacheable
import org.springframework.dao.DataAccessException
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.transaction.annotation.Transactional

interface VetRepository : JpaRepository<Vet, Int> {
    /**
     * Retrieve all `Vet`s from the data store.
     * @return a `Collection` of `Vet`s
     */
    @Transactional(readOnly = true)
    @Cacheable("vets")
    @Throws(DataAccessException::class)
    override fun findAll(): List<Vet>

    /**
     * Retrieve all `Vet`s from data store in Pages
     * @param pageable
     * @return
     * @throws DataAccessException
     */
    @Transactional(readOnly = true)
    @Cacheable("vets")
    @Throws(DataAccessException::class)
    override fun findAll(pageable: Pageable): Page<Vet>

    @CacheEvict(value = ["vets"], allEntries = true)
    override fun <S : Vet> save(entity: S): S
}
