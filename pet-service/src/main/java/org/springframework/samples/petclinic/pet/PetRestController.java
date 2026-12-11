package org.springframework.samples.petclinic.pet;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
class PetRestController {

	private final PetService petService;

	public PetRestController(PetService petService) {
		this.petService = petService;
	}

	@GetMapping("/types")
	public List<PetTypeDto> getPetTypes() {
		return petService.getPetTypes();
	}

	@GetMapping("/{petId}")
	public PetDto findById(@PathVariable Integer petId) {
		return petService.findById(petId).map(PetMapper::toDto).orElseThrow();
	}

	@GetMapping("/{ownerId}/{petId}")
	public PetDto findByOwnerIdAndPetId(@PathVariable Integer ownerId, @PathVariable Integer petId) {
		return petService.findByOwnerIdAndPetId(ownerId, petId).map(PetMapper::toDto).orElseThrow();
	}

	@GetMapping("/owner/{ownerId}")
	public List<PetDto> findByOwnerId(@PathVariable Integer ownerId) {
		return petService.findByOwnerId(ownerId).stream().map(PetMapper::toDto).toList();
	}

	@GetMapping("/owner")
	public List<PetDto> findByOwnerId(@RequestParam List<Integer> ownerIds) {
		return petService.findByOwnerIds(ownerIds).stream().map(PetMapper::toDto).toList();
	}

	@PostMapping("/add/{ownerId}")
	public void addPet(@PathVariable Integer ownerId, @RequestBody PetDto pet) throws DuplicatePetNameException {
		petService.addPet(ownerId, PetMapper.toEntity(pet));
	}

	@PutMapping("/update/{ownerId}")
	public void updatePetDetails(@PathVariable Integer ownerId, @RequestBody PetDto pet)
			throws DuplicatePetNameException {
		petService.updatePetDetails(ownerId, PetMapper.toEntity(pet));
	}

	@GetMapping("/count")
	public int countByOwnerIdAndName(@RequestParam Integer ownerId, @RequestParam String name) {
		return petService.countByOwnerIdAndName(ownerId, name);
	}

	@GetMapping("/count/exclude")
	public int countByOwnerIdAndNameExcludingPetId(@RequestParam Integer ownerId, @RequestParam Integer petId,
			@RequestParam String name) {
		return (int) petService.countByOwnerIdAndNameExcludingPetId(ownerId, petId, name);
	}

}
