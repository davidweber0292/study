package org.springframework.samples.petclinic.owner;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.samples.petclinic.pet.Pet;

import java.util.List;
import java.util.Optional;

public interface OwnerService {

	Optional<Owner> findById(Integer id);

	List<Owner> findAll();

	void save(Owner owner);

	void addPet(Integer ownerId, Pet pet);

	Page<Owner> findByLastNameStartingWith(String lastName, Pageable pageable);

}
