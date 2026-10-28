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
package org.springframework.samples.petclinic.vet;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.owner.PetType;
import org.springframework.samples.petclinic.owner.PetTypeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * @author Juergen Hoeller
 * @author Mark Fisher
 * @author Ken Krebs
 * @author Arjen Poutsma
 */
@Controller
class VetController {

	private static final String VIEWS_VET_CREATE_OR_UPDATE_FORM = "vets/createOrUpdateVetForm";


	private final VetRepository vetRepository;

	private final SpecialityRepository specialties;

	public VetController(VetRepository vetRepository, SpecialityRepository specialties) {
		this.vetRepository = vetRepository;
		this.specialties = specialties;
	}

	@InitBinder
	public void setAllowedFields(WebDataBinder dataBinder) {
		dataBinder.setDisallowedFields("id", "*.id");
	}

	@ModelAttribute("vet")
	public Vet findOwner(@PathVariable(name = "vetId", required = false) Integer vetId) {
		return vetId == null ? new Vet()
			: this.vetRepository.findById(vetId)
			.orElseThrow(() -> new IllegalArgumentException("Veterinarian not found with id: " + vetId
				+ ". Please ensure the ID is correct " + "and the owner exists in the database."));
	}

	@GetMapping("/vets.html")
	public String showVetList(@RequestParam(defaultValue = "1") int page, Model model,
			RedirectAttributes redirectAttributes) {
		Page<Vet> paginated = findPaginated(page);
		if (page < 1 || page > Math.max(paginated.getTotalPages(), 1)) {
			redirectAttributes.addAttribute("page", 1);
			return "redirect:/vets.html";
		}
		return addPaginationModel(page, paginated, model);
	}

	private String addPaginationModel(int page, Page<Vet> paginated, Model model) {
		List<Vet> listVets = paginated.getContent();
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", paginated.getTotalPages());
		model.addAttribute("totalItems", paginated.getTotalElements());
		model.addAttribute("listVets", listVets);
		return "vets/vetList";
	}

	private Page<Vet> findPaginated(int page) {
		int pageSize = 5;
		int safePage = Math.max(page, 1);
		Pageable pageable = PageRequest.of(safePage - 1, pageSize);
		return vetRepository.findAll(pageable);
	}

	@GetMapping("/api/vets")
	@ResponseBody
	public Collection<Vet> vets() {
		return vetRepository.findAll();
	}

	@GetMapping({ "/vets" })
	public @ResponseBody Vets showResourcesVetList() {
		// Here we are returning an object of type 'Vets' rather than a collection of Vet
		// objects so it is simpler for JSon/Object mapping
		Vets vets = new Vets();
		vets.getVetList().addAll(this.vetRepository.findAll());
		return vets;
	}

	@GetMapping("/vets/new")
	public String initCreationForm() {
		return VIEWS_VET_CREATE_OR_UPDATE_FORM;
	}

	@ModelAttribute("specialities")
	public Collection<Specialty> populateSpecialities() {
		return this.specialties.findSpecialities();
	}

	@PostMapping("/vets/new")
	public String processCreationForm(@Valid Vet vet, BindingResult result, RedirectAttributes redirectAttributes) {
		if (result.hasErrors()) {
			redirectAttributes.addFlashAttribute("error", "There was an error in creating the veterinarian.");
			return VIEWS_VET_CREATE_OR_UPDATE_FORM;
		}

		this.vetRepository.save(vet);
		redirectAttributes.addFlashAttribute("message", "New Veterinarian Created");
		return "redirect:/vets/" + vet.getId();
	}

	@PostMapping("/vets/{vetId}/edit")
	public String processUpdateOwnerForm(@Valid Vet vet, BindingResult result, @PathVariable("vetId") int vetId,
										 RedirectAttributes redirectAttributes) {
		if (result.hasErrors()) {
			redirectAttributes.addFlashAttribute("error", "There was an error in updating the veterinarian.");
			return VIEWS_VET_CREATE_OR_UPDATE_FORM;
		}

		if (!Objects.equals(vet.getId(), vetId)) {
			result.rejectValue("id", "mismatch", "The veterinarian ID in the form does not match the URL.");
			redirectAttributes.addFlashAttribute("error", "Veterinarian ID mismatch. Please try again.");
			return "redirect:/vets/{vetId}/edit";
		}

		vet.setId(vetId);
		this.vetRepository.save(vet);
		redirectAttributes.addFlashAttribute("message", "Veterinarian Values Updated");
		return "redirect:/vets/{vetId}";
	}

	@GetMapping("/vets/{vetId}/edit")
	public String initUpdateOwnerForm() {
		return VIEWS_VET_CREATE_OR_UPDATE_FORM;
	}


	/**
	 * Custom handler for displaying a vet.
	 * @param vetId the ID of the vet to display
	 * @return a ModelMap with the model attributes for the view
	 */
	@GetMapping("/vets/{vetId}")
	public ModelAndView showVet(@PathVariable("vetId") int vetId) {
		ModelAndView mav = new ModelAndView("vets/vetDetails");
		Optional<Vet> optionalVet = this.vetRepository.findById(vetId);
		Vet vet = optionalVet.orElseThrow(() -> new IllegalArgumentException(
			"Veterinarian not found with id: " + vetId + ". Please ensure the ID is correct "));
		mav.addObject(vet);
		return mav;
	}

}
