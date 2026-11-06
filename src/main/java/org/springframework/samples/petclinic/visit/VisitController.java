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
package org.springframework.samples.petclinic.visit;

import java.time.LocalDate;
import java.util.Map;

import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.owner.OwnerService;
import org.springframework.samples.petclinic.pet.Pet;
import org.springframework.samples.petclinic.pet.PetService;
import org.springframework.samples.petclinic.vet.VetService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * @author Juergen Hoeller
 * @author Ken Krebs
 * @author Arjen Poutsma
 * @author Michael Isvy
 * @author Dave Syer
 * @author Wick Dynex
 */
@Controller
class VisitController {

	private final OwnerService ownerService;

	private final PetService petService;

	private final VetService vetService;

	private final VisitService visitService;

	VisitController(OwnerService ownerService, PetService petService, VetService vetService,
			VisitService visitService) {
		this.ownerService = ownerService;
		this.petService = petService;
		this.vetService = vetService;
		this.visitService = visitService;
	}

	@InitBinder("visit")
	public void initVisitBinder(WebDataBinder binder) {
		binder.addValidators(new VisitValidator());
	}

	@InitBinder
	public void setAllowedFields(WebDataBinder dataBinder) {
		dataBinder.setDisallowedFields("id", "*.id");
	}

	/**
	 * Called before each and every @RequestMapping annotated method. 2 goals: - Make sure
	 * we always have fresh data - Since we do not use the session scope, make sure that
	 * Pet object always has an id (Even though id is not part of the form fields)
	 * @param petId
	 * @return Pet
	 */
	@ModelAttribute("visit")
	public Visit loadPetWithVisit(@PathVariable("ownerId") int ownerId, @PathVariable("petId") int petId,
			Map<String, Object> model) {

		Pet pet = petService.findByOwnerIdAndPetId(ownerId, petId)
			.orElseThrow(() -> new IllegalArgumentException(
					"Pet with id " + petId + " not found for owner with id " + ownerId + "."));

		model.put("pet", pet);

		return visitService.initializeVisit(pet.getId());
	}

	@ModelAttribute("owner")
	public Owner loadOwner(@PathVariable("ownerId") int ownerId, Map<String, Object> model) {
		return ownerService.findById(ownerId)
			.orElseThrow(() -> new IllegalArgumentException("Owner with id " + ownerId + " not found."));
	}

	@ModelAttribute("minVisitDate")
	public LocalDate minVisitDate() {
		return LocalDate.now().plusDays(1);
	}

	// Spring MVC calls method loadPetWithVisit(...) before initNewVisitForm is
	// called
	@GetMapping("/owners/{ownerId}/pets/{petId}/visits/new")
	public String initNewVisitForm(Map<String, Object> model) {
		model.put("vets", vetService.findAll());
		return "pets/createOrUpdateVisitForm";
	}

	// Spring MVC calls method loadPetWithVisit(...) before processNewVisitForm is
	// called
	@PostMapping("/owners/{ownerId}/pets/{petId}/visits/new")
	@PreAuthorize("hasAnyRole('OWNER', 'VET')")
	public String processNewVisitForm(@ModelAttribute Pet pet, @PathVariable int petId,
			@ModelAttribute @Valid Visit visit, BindingResult result, RedirectAttributes redirectAttributes,
			Map<String, Object> model) {

		if (result.hasErrors()) {
			model.put("vets", vetService.findAll());
			return "pets/createOrUpdateVisitForm";
		}

		visitService.addVisit(pet.getId(), visit);
		redirectAttributes.addFlashAttribute("message", "Your visit has been booked");
		return "redirect:/owners/{ownerId}";
	}

}
