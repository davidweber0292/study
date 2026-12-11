package org.springframework.samples.petclinic.pet;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface PetRepository extends JpaRepository<Pet, Integer> {

	Optional<Pet> findById(Integer id);

	@Query(value = """
			select *
			from pets
			where owner_id = :ownerId
			order by name
			""", nativeQuery = true)
	List<Pet> findByOwnerId(Integer ownerId);

	@Query(value = """
			SELECT COUNT(*)
			FROM pets
			WHERE owner_id = ?
			AND lower(name) = lower(?)
			  """, nativeQuery = true)
	long countByOwnerIdAndName(Integer ownerId, String name);

	@Query(value = """
			SELECT *
			FROM pets
			WHERE owner_id = ?
			AND id = ?
			  """, nativeQuery = true)
	Optional<Pet> findByOwnerIdAndPetId(int ownerId, int petId);

	@Query(value = """
				SELECT COUNT(*)
				FROM pets
				WHERE owner_id = ?
				AND id <> ?
				AND lower(name) = lower(?)
			""", nativeQuery = true)
	long countByOwnerIdAndNameExcludingPetId(Integer ownerId, Integer petId, String name);

	List<Pet> findByOwnerIdInOrderByOwnerIdAscBirthDateAsc(List<Integer> ownerIds);

}
