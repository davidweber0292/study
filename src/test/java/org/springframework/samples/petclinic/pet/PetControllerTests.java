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

package org.springframework.samples.petclinic.pet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.DisabledInNativeImage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.owner.OwnerRepository;
import org.springframework.samples.petclinic.owner.OwnerService;
import org.springframework.test.context.aot.DisabledInAotMode;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.validation.BindingResult;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.doThrow;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

/**
 * Test class for the {@link PetController}
 *
 * @author Colin But
 * @author Wick Dynex
 */
@WebMvcTest(value = PetController.class,
		includeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE))
@DisabledInNativeImage
@DisabledInAotMode
class PetControllerTests {

	private static final int TEST_OWNER_ID = 1;

	private static final int TEST_PET_ID = 1;

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private OwnerService ownersService;

	@MockitoBean
	private OwnerRepository owners;

	@MockitoBean
	private PetTypeService types;

	@MockitoBean
	private PetClient pets;

	@BeforeEach
	void setup() {
		PetTypeDto cat = new PetTypeDto(3, "hamster");

		Owner owner = new Owner();
		PetDto pet = new PetDto(TEST_PET_ID, TEST_OWNER_ID, "petty", null, new PetTypeDto(1, "hamster"));
		PetDto dog = new PetDto(TEST_PET_ID + 1, TEST_OWNER_ID, "doggy", null, new PetTypeDto(1, "dog"));
		given(this.ownersService.findById(TEST_OWNER_ID)).willReturn(Optional.of(owner));
		given(this.pets.findByOwnerId(TEST_OWNER_ID)).willReturn(List.of(pet, dog));
		given(this.pets.findByOwnerIdAndPetId(TEST_OWNER_ID, TEST_PET_ID)).willReturn(pet);
		given(this.pets.findByOwnerIdAndPetId(TEST_OWNER_ID, TEST_PET_ID + 1)).willReturn(dog);
		given(pets.countByOwnerIdAndName(TEST_OWNER_ID, "betty")).willReturn(1);
		given(pets.countByOwnerIdAndNameExcludingPetId(TEST_OWNER_ID, TEST_PET_ID, "betty")).willReturn(0);
		given(pets.countByOwnerIdAndNameExcludingPetId(TEST_OWNER_ID, TEST_PET_ID + 1, "petty")).willReturn(1);
		List<PetTypeDto> list = new ArrayList<PetTypeDto>();
		PetTypeDto pt = new PetTypeDto(1, "hamster");
		list.add(pt);
		given(pets.getPetTypes()).willReturn(list);
	}

	@Test
	void initCreationForm() throws Exception {
		mockMvc.perform(get("/owners/{ownerId}/pets/new", TEST_OWNER_ID).param("type.name", "hamster"))
			.andExpect(status().isOk())
			.andExpect(view().name("pets/createOrUpdatePetForm"))
			.andExpect(model().attributeExists("petDto"));
	}

	@Test
	void processCreationFormSuccess() throws Exception {
		mockMvc
			.perform(post("/owners/{ownerId}/pets/new", TEST_OWNER_ID).param("name", "Betty")
				.param("type.name", "hamster")
				.param("birthDate", "2015-02-12"))
			.andExpect(status().is3xxRedirection())
			.andExpect(view().name("redirect:/owners/{ownerId}"));
	}

	@Nested
	class ProcessCreationFormHasErrors {

		@Test
		void processCreationFormWithBlankName() throws Exception {
			mockMvc
				.perform(post("/owners/{ownerId}/pets/new", TEST_OWNER_ID).param("name", "\t \n")
					.param("birthDate", "2015-02-12"))
				.andExpect(model().attributeHasNoErrors("owner"))
				.andExpect(model().attributeHasErrors("petDto"))
				.andExpect(model().attributeHasFieldErrors("petDto", "name"))
				.andExpect(model().attributeHasFieldErrorCode("petDto", "name", "required"))
				.andExpect(status().isOk())
				.andExpect(view().name("pets/createOrUpdatePetForm"));
		}

		@Test
		void processCreationFormWithDuplicateName() throws Exception {
			given(pets.countByOwnerIdAndName(TEST_OWNER_ID, "petty")).willReturn(1);
			mockMvc
				.perform(post("/owners/{ownerId}/pets/new", TEST_OWNER_ID).param("name", "petty")
					.param("birthDate", "2015-02-12"))
				.andExpect(model().attributeHasNoErrors("owner"))
				.andExpect(model().attributeHasErrors("petDto"))
				.andExpect(model().attributeHasFieldErrors("petDto", "name"))
				.andExpect(model().attributeHasFieldErrorCode("petDto", "name", "duplicate"))
				.andExpect(status().isOk())
				.andExpect(view().name("pets/createOrUpdatePetForm"));
		}

		@Test
		void processCreationFormWithMissingPetType() throws Exception {
			mockMvc
				.perform(post("/owners/{ownerId}/pets/new", TEST_OWNER_ID)
					.param("name", "Betty")
					.param("birthDate", "2015-02-12"))
				.andExpect(model().attributeHasNoErrors("owner"))
				.andExpect(model().attributeHasErrors("petDto"))
				.andExpect(model().attributeHasFieldErrors("petDto", "type.name"))
				.andExpect(model().attributeHasFieldErrorCode("petDto", "type.name", "required"))
				.andExpect(status().isOk())
				.andExpect(view().name("pets/createOrUpdatePetForm"));
		}

		@Test
		void processCreationFormWithInvalidBirthDate() throws Exception {
			LocalDate currentDate = LocalDate.now();
			String futureBirthDate = currentDate.plusMonths(1).toString();

			mockMvc
				.perform(post("/owners/{ownerId}/pets/new", TEST_OWNER_ID).param("name", "Betty")
					.param("birthDate", futureBirthDate))
				.andExpect(model().attributeHasNoErrors("owner"))
				.andExpect(model().attributeHasErrors("petDto"))
				.andExpect(model().attributeHasFieldErrors("petDto", "birthDate"))
				.andExpect(model().attributeHasFieldErrorCode("petDto", "birthDate", "typeMismatch.birthDate"))
				.andExpect(status().isOk())
				.andExpect(view().name("pets/createOrUpdatePetForm"));
		}

		@Test
		void processCreationFormWithDataIntegrityViolation() throws Exception, DuplicatePetNameException {
			doThrow(new DuplicatePetNameException()).when(pets).addPet(anyInt(), any(PetDto.class));
			mockMvc
				.perform(post("/owners/{ownerId}/pets/new", TEST_OWNER_ID)
					.param("name", "betty")
					.param("type.name", "hamster")
					.param("birthDate", "2015-02-12"))
				.andExpect(model().attributeHasErrors("petDto"))
				.andExpect(model().attributeHasFieldErrors("petDto", "name"))
				.andExpect(model().attributeHasFieldErrorCode("petDto", "name", "duplicate"))
				.andExpect(status().isOk())
				.andExpect(view().name("pets/createOrUpdatePetForm"));
		}

		@Test
		void initUpdateForm() throws Exception {
			mockMvc.perform(get("/owners/{ownerId}/pets/{petId}/edit", TEST_OWNER_ID, TEST_PET_ID))
				.andExpect(status().isOk())
				.andExpect(model().attributeExists("petDto"))
				.andExpect(view().name("pets/createOrUpdatePetForm"));
		}

	}

	@Test
	void processUpdateFormSuccess() throws Exception {

		mockMvc
			.perform(post("/owners/{ownerId}/pets/{petId}/edit", TEST_OWNER_ID, TEST_PET_ID).param("name", "Betty")
				.param("type.name", "hamster")
				.param("birthDate", "2015-02-12"))
			.andExpect(status().is3xxRedirection())
			.andExpect(view().name("redirect:/owners/{ownerId}"));
	}

	@Test
	void processUpdateFormWithSameName() throws Exception {
		mockMvc.perform(post("/owners/{ownerId}/pets/{petId}/edit", TEST_OWNER_ID, TEST_PET_ID).param("name", "petty") // same
																														// name
																														// as
																														// existing
																														// pet
			.param("type.name", "hamster")
			.param("birthDate", "2015-02-12"))
			.andExpect(status().is3xxRedirection())
			.andExpect(view().name("redirect:/owners/{ownerId}"));
	}

	@Nested
	class ProcessUpdateFormHasErrors {

		@Test
		void processUpdateFormWithDuplicateName() throws Exception, DuplicatePetNameException {
			doThrow(new DuplicatePetNameException()).when(pets).updatePetDetails(anyInt(), any(PetDto.class));
			mockMvc
				.perform(post("/owners/{ownerId}/pets/{petId}/edit", TEST_OWNER_ID, TEST_PET_ID + 1)
					.param("id", "2")
					.param("name", "petty")
					.param("type.name", "hamster")
					.param("birthDate", "2015-02-12"))
				.andExpect(model().attributeHasNoErrors("owner"))
				.andExpect(model().attributeHasErrors("petDto"))
				.andExpect(model().attributeHasFieldErrors("petDto", "name"))
				.andExpect(model().attributeHasFieldErrorCode("petDto", "name", "duplicate"))
				.andExpect(status().isOk())
				.andExpect(view().name("pets/createOrUpdatePetForm"));
		}

		@Test
		void processUpdateFormWithInvalidBirthDate() throws Exception {
			mockMvc
				.perform(post("/owners/{ownerId}/pets/{petId}/edit", TEST_OWNER_ID, TEST_PET_ID)
					.param("id", "2")
					.param("name", " ")
					.param("birthDate", "2015/02/12"))
				.andExpect(model().attributeHasNoErrors("owner"))
				.andExpect(model().attributeHasErrors("petDto"))
				.andExpect(model().attributeHasFieldErrors("petDto", "birthDate"))
				.andExpect(model().attributeHasFieldErrorCode("petDto", "birthDate", "typeMismatch"))
				.andExpect(view().name("pets/createOrUpdatePetForm"));
		}

		@Test
		void processUpdateFormWithBlankName() throws Exception {
			mockMvc
				.perform(post("/owners/{ownerId}/pets/{petId}/edit", TEST_OWNER_ID, TEST_PET_ID)
				.param("name", "  ")
				.param("birthDate", "2015-02-12"))


				.andExpect(model().attributeHasNoErrors("owner"))
				.andExpect(model().attributeHasErrors("petDto"))
				.andExpect(model().attributeHasFieldErrors("petDto", "name"))
				.andExpect(model().attributeHasFieldErrorCode("petDto", "name", "required"))
				.andExpect(view().name("pets/createOrUpdatePetForm"));
		}

		@Test
		void processUpdateFormWithDataIntegrityViolation() throws Exception, DuplicatePetNameException {
			doThrow(new DuplicatePetNameException()).when(pets).updatePetDetails(anyInt(), any(PetDto.class));
			mockMvc
				.perform(post("/owners/{ownerId}/pets/{petId}/edit", TEST_OWNER_ID, TEST_PET_ID).param("name", "Betty")
					.param("type.name", "hamster")
					.param("birthDate", "2015-02-12"))
				.andExpect(model().attributeHasErrors("petDto"))
				.andExpect(model().attributeHasFieldErrors("petDto", "name"))
				.andExpect(model().attributeHasFieldErrorCode("petDto", "name", "duplicate"))
				.andExpect(status().isOk())
				.andExpect(view().name("pets/createOrUpdatePetForm"));
		}

	}

}
