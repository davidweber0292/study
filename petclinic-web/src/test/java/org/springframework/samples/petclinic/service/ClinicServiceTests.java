/*
 * Copyright 2012-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.springframework.samples.petclinic.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.samples.petclinic.PetClinicApplication;
import org.springframework.samples.petclinic.config.LocalPetClientConfig;
import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.owner.OwnerRepository;
import org.springframework.samples.petclinic.pet.*;
import org.springframework.samples.petclinic.vet.*;
import org.springframework.samples.petclinic.visit.*;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.Collections.emptyList;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Integration test of the Service and the Repository layer.
 * <p>
 * ClinicServiceSpringDataJpaTests subclasses benefit from the following services provided
 * by the Spring TestContext Framework:
 * </p>
 * <ul>
 * <li><strong>Spring IoC container caching</strong> which spares us unnecessary set up
 * time between test execution.</li>
 * <li><strong>Dependency Injection</strong> of test fixture instances, meaning that we
 * don't need to perform application context lookups. See the use of
 * {@link Autowired @Autowired} on the <code> </code> instance variable, which uses
 * autowiring <em>by type</em>.
 * <li><strong>Transaction management</strong>, meaning each test method is executed in
 * its own transaction, which is automatically rolled back by default. Thus, even if tests
 * insert or otherwise change database state, there is no need for a teardown or cleanup
 * script.
 * <li>An {@link org.springframework.context.ApplicationContext ApplicationContext} is
 * also inherited and can be used for explicit bean lookup if necessary.</li>
 * </ul>
 *
 * @author Ken Krebs
 * @author Rod Johnson
 * @author Juergen Hoeller
 * @author Sam Brannen
 * @author Michael Isvy
 * @author Dave Syer
 */
@DataJpaTest
@ContextConfiguration(classes = PetClinicApplication.class)
@Import({ LocalPetClientConfig.class, PetServiceImpl.class, PetTypeServiceImpl.class, VisitService.class,
		VisitMapper.class, VetServiceImpl.class, LocalVetClient.class })
@ActiveProfiles("test")
@AutoConfigureTestDatabase(replace = Replace.NONE)
class ClinicServiceTests {

	@Autowired
	protected OwnerRepository owners;

	@Autowired
	protected VetRepository vets;

	@Autowired
	protected VetClient vetClient;

	@Autowired
	protected PetClient petClient;

	@Autowired
	protected VisitService visitService;

	private final Pageable pageable = Pageable.unpaged();

	@Test
	void shouldFindOwnersByLastName() {
		Page<Owner> owners = this.owners.findByLastNameStartingWith("Davis", pageable);
		assertThat(owners).hasSize(2);

		owners = this.owners.findByLastNameStartingWith("Daviss", pageable);
		assertThat(owners).isEmpty();
	}

	@Test
	void shouldFindSingleOwnerWithPet() {
		Optional<Owner> optionalOwner = this.owners.findById(1);
		assertThat(optionalOwner).isPresent();
		Owner owner = optionalOwner.get();
		assertThat(owner.getLastName()).startsWith("Franklin");
		List<PetDto> pets = petClient.findByOwnerId(1);
		assertThat(pets).hasSize(1);
		assertThat(pets.get(0).getType()).isNotNull();
		assertThat(pets.get(0).getType().getName()).isEqualTo("cat");
	}

	@Test
	@Transactional
	void shouldInsertOwner() {
		Page<Owner> owners = this.owners.findByLastNameStartingWith("Schultz", pageable);
		int found = (int) owners.getTotalElements();

		Owner owner = new Owner();
		owner.setFirstName("Sam");
		owner.setLastName("Schultz");
		owner.setAddress("4, Evans Street");
		owner.setCity("Wollongong");
		owner.setTelephone("4444444444");
		this.owners.save(owner);
		assertThat(owner.getId()).isNotZero();

		owners = this.owners.findByLastNameStartingWith("Schultz", pageable);
		assertThat(owners.getTotalElements()).isEqualTo(found + 1);
	}

	@Test
	@Transactional
	void shouldUpdateOwner() {
		Optional<Owner> optionalOwner = this.owners.findById(1);
		assertThat(optionalOwner).isPresent();
		Owner owner = optionalOwner.get();
		String oldLastName = owner.getLastName();
		String newLastName = oldLastName + "X";

		owner.setLastName(newLastName);
		this.owners.save(owner);

		// retrieving new name from database
		optionalOwner = this.owners.findById(1);
		assertThat(optionalOwner).isPresent();
		owner = optionalOwner.get();
		assertThat(owner.getLastName()).isEqualTo(newLastName);
	}

	@Test
	void shouldFindAllPetTypes() {
		Collection<PetTypeDto> petTypes = petClient.getPetTypes();

		PetTypeDto petType1 = EntityUtils.getById(petTypes, PetTypeDto.class, PetTypeDto::id, 1);
		assertThat(petType1.getName()).isEqualTo("cat");
		PetTypeDto petType4 = EntityUtils.getById(petTypes, PetTypeDto.class, PetTypeDto::id, 4);
		assertThat(petType4.getName()).isEqualTo("snake");
	}

	@Test
	@Transactional
	void shouldInsertPetIntoDatabaseAndGenerateId() throws DuplicatePetNameException {
		Optional<Owner> optionalOwner = this.owners.findById(6);
		assertThat(optionalOwner).isPresent();
		Owner owner6 = optionalOwner.get();

		int found = petClient.findByOwnerId(6).size();

		PetDto pet = new PetDto(6);
		pet.setName("bowser");
		Collection<PetTypeDto> types = petClient.getPetTypes();
		pet.setType(EntityUtils.getById(types, PetTypeDto.class, PetTypeDto::id, 2));
		pet.setBirthDate(LocalDate.now());
		petClient.addPet(6, pet);
		assertThat(petClient.findByOwnerId(6)).hasSize(found + 1);

		this.owners.save(owner6);

		optionalOwner = this.owners.findById(6);
		assertThat(optionalOwner).isPresent();
		owner6 = optionalOwner.get();
		List<PetDto> pets = petClient.findByOwnerId(6);
		assertThat(pets).hasSize(found + 1);
		// checks that id has been generated
		List<PetDto> ps = pets.stream().filter(p -> p.getName().equals("bowser")).toList();
		assertThat(ps.size()).isNotZero();
	}

	@Test
	@Transactional
	void shouldUpdatePetName() throws DuplicatePetNameException {
		Optional<Owner> optionalOwner = this.owners.findById(6);
		assertThat(optionalOwner).isPresent();
		Owner owner6 = optionalOwner.get();

		PetDto pet7 = petClient.findByOwnerIdAndPetId(6, 7);
		String oldName = pet7.getName();

		String newName = oldName + "X";
		pet7.setName(newName);
		petClient.updatePetDetails(6, pet7);

		pet7 = petClient.findByOwnerIdAndPetId(6, 7);
		assertThat(pet7.getName()).isEqualTo(newName);
	}

	@Test
	void shouldFindVets() {
		Collection<Vet> vets = this.vets.findAll();

		Vet vet = this.vets.findById(3).get();
		assertThat(vet.getLastName()).isEqualTo("Douglas");
		assertThat(vet.getNrOfSpecialties()).isEqualTo(2);
		assertThat(vet.getSpecialties().get(0).getName()).isEqualTo("dentistry");
		assertThat(vet.getSpecialties().get(1).getName()).isEqualTo("surgery");
	}

	@Test
	@Transactional
	void shouldAddNewVisitForPet() {
		Optional<Owner> optionalOwner = this.owners.findById(6);
		assertThat(optionalOwner).isPresent();
		Optional<Vet> optionalVet = this.vets.findById(1);
		assertThat(optionalVet).isPresent();
		Owner owner6 = optionalOwner.get();

		PetDto pet7 = petClient.findByOwnerIdAndPetId(6, 7);
		int found = visitService.findByPetId(7).size();
		Visit visit = new Visit(LocalDate.now(), "test", 1, 1);
		visit.setVetId(optionalVet.get().getId());

		visitService.addVisit(pet7.getId(), visit);

		assertThat(visitService.findByPetId(7)) //
			.hasSize(found + 1) //
			.allMatch(value -> value.getId() != null);
	}

	@Test
	void shouldFindVisitsByPetId() {
		Optional<Owner> optionalOwner = this.owners.findById(6);
		assertThat(optionalOwner).isPresent();
		Owner owner6 = optionalOwner.get();

		PetDto pet7 = petClient.findByOwnerIdAndPetId(6, 7);
		Collection<VisitDto> visits = visitService.findByPetId(7);

		assertThat(visits) //
			.hasSize(2) //
			.element(0)
			.extracting(VisitDto::getDate)
			.isNotNull();
	}

	@Test
	@Transactional
	void shouldFailToInsertDuplicatePetNameForSameOwner() throws DuplicatePetNameException {
		Optional<Owner> optionalOwner = this.owners.findById(1);
		assertThat(optionalOwner).isPresent();
		Owner owner = optionalOwner.get();

		PetDto pet1 = new PetDto(1);
		pet1.setName("DuplicatePetName");
		Collection<PetTypeDto> types = petClient.getPetTypes();
		pet1.setType(EntityUtils.getById(types, PetTypeDto.class, PetTypeDto::id, 1));
		pet1.setBirthDate(LocalDate.now());
		petClient.addPet(6, pet1);

		PetDto pet2 = new PetDto(1);
		pet2.setName("duplicatepetname"); // Case-insensitive duplicate name
		pet2.setType(EntityUtils.getById(types, PetTypeDto.class, PetTypeDto::id, 1));
		pet2.setBirthDate(LocalDate.now());

		assertThrows(DuplicatePetNameException.class, () -> {
			petClient.addPet(6, pet2);
		});
	}

	@Test
	@Transactional
	void shouldAssignVetToVisit() throws DuplicatePetNameException {
		Optional<Owner> optionalOwner = this.owners.findById(1);
		assertThat(optionalOwner).isPresent();
		Owner owner = optionalOwner.get();

		PetDto pet1 = new PetDto(1);
		pet1.setName("MyPetName");
		Collection<PetTypeDto> types = petClient.getPetTypes();
		pet1.setType(EntityUtils.getById(types, PetTypeDto.class, PetTypeDto::id, 1));
		pet1.setBirthDate(LocalDate.now());
		petClient.addPet(1, pet1);

		this.owners.saveAndFlush(owner);

		Optional<Vet> optionalVet = this.vets.findById(1);
		Vet vet = optionalVet.get();
		Visit visit = new Visit(LocalDate.now(), "Description for visit", 1, 1);
		visit.setVetId(vet.getId());
		visit.setDate(LocalDate.now());
		visit.setDescription("Description for visit");
		PetDto pet = petClient.findByOwnerId(1).get(0);
		assertThat(pet.getName().equals("MyPetName"));

		visitService.addVisit(pet.getId(), visit);
		owner = this.owners.findById(1).get();

		assertThat(pet).isNotNull();
		Collection<VisitDto> visits = visitService.findByPetId(pet.getId());
		var vets = vetClient.findAll().getContent();
		Map<Integer, VetDto> vetMap = vets.stream().collect(Collectors.toMap(VetDto::getId, Function.identity()));

		visits.forEach(vis -> {
			VetDto vet2 = vetMap.get(vis.getVetId());

			vis.setVetName(vet2 != null ? vet2.getFirstName() + " " + vet2.getLastName() : "");

			vis.setSpecialties(vet2 != null ? vet2.getSpecialties() : Collections.emptyList());
		});

		assertThat(visits).isNotEmpty();
		VisitDto visit2 = visits.iterator().next();
		assertThat(visit2.getVetName()).isNotNull();
		assertThat(visit2.getVetName()).isEqualTo(vet.getFirstName() + " " + vet.getLastName());
	}

	@Test
	@Transactional
	void shouldAllowSamePetNameForDifferentOwners() throws DuplicatePetNameException {
		Collection<PetTypeDto> types = petClient.getPetTypes();
		PetTypeDto catType = EntityUtils.getById(types, PetTypeDto.class, PetTypeDto::id, 1);

		Optional<Owner> owner1Opt = this.owners.findById(1);
		assertThat(owner1Opt).isPresent();
		Owner owner1 = owner1Opt.get();

		PetDto pet1 = new PetDto();
		pet1.setName("samepetname");
		pet1.setType(catType);
		pet1.setBirthDate(LocalDate.now());
		petClient.addPet(owner1.getId(), pet1);

		Optional<Owner> owner2Opt = this.owners.findById(2);
		assertThat(owner2Opt).isPresent();
		Owner owner2 = owner2Opt.get();

		PetDto pet2 = new PetDto();
		pet2.setName("samepetname"); // Case-insensitive duplicate name, but for a
										// different owner
		pet2.setType(catType);
		pet2.setBirthDate(LocalDate.now());
		petClient.addPet(owner2.getId(), pet2);

		// Verify both exist
		assertThat(petClient.findByOwnerId(owner1.getId())).extracting(PetDto::getName).contains("samepetname");

		assertThat(petClient.findByOwnerId(owner2.getId())).extracting(PetDto::getName).contains("samepetname");
	}

}
