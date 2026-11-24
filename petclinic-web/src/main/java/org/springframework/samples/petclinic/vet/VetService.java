package org.springframework.samples.petclinic.vet;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface VetService {

	List<Vet> findAll();

	Page<Vet> findAll(Pageable pageable);

	Optional<Vet> findById(Integer id);

	void save(Vet vet);

}
