package org.springframework.samples.petclinic.visit;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VisitRepository extends JpaRepository<Visit, Integer> {

	List<Visit> findByPetId(Integer petId);

	List<Visit> findByVetId(Integer vetId);

}
