package org.springframework.samples.petclinic.visit;

import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface VisitRepository {

	@Query(value = """
				SELECT *
				FROM visits
				WHERE pet_id = ?
				ORDER BY visit_date DESC
			""")
	List<Visit> findByPetId(Integer petId);

	@Query(value = """
			select *
			from pets
			where owner_id = :ownerId
			order by name
			""")
	List<Visit> findByVetId(Integer vetId);

}
