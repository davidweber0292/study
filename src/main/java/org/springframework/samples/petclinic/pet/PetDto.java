package org.springframework.samples.petclinic.pet;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public final class PetDto {

	private Integer id;

	private Integer ownerId;

	private @NotBlank String name;

	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private LocalDate birthDate;

	private @Valid PetTypeDto type;

	public void setOwnerId(Integer ownerId) {
		this.ownerId = ownerId;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setBirthDate(LocalDate birthDate) {
		this.birthDate = birthDate;
	}

	public void setType(PetTypeDto type) {
		this.type = type;
	}

	public PetDto() {
		this(null);
	}

	public PetDto(Integer ownerId) {
		this.id = null;
		this.ownerId = ownerId;
		this.name = "";
		this.birthDate = null;
		this.type = new PetTypeDto(null, "");
	}

	public PetDto(Integer id, Integer ownerId, @NotBlank String name,
			@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate birthDate, PetTypeDto type) {
		this.id = id;
		this.ownerId = ownerId;
		this.name = name;
		this.birthDate = birthDate;
		this.type = type;
	}

	public static PetDto from(Pet pet) {
		return new PetDto(pet.getId(), pet.getOwnerId(), pet.getName(), pet.getBirthDate(),
				new PetTypeDto(pet.getType().getId(), pet.getType().getName()));
	}

	public Pet toPet() {
		Pet pet = new Pet();
		pet.setId(id);
		pet.setOwnerId(ownerId);
		pet.setName(name);
		pet.setBirthDate(birthDate);

		if (type != null) {
			PetType petType = new PetType();
			petType.setName(type.name());
			petType.setId(type.id());
			pet.setType(petType);
		}

		return pet;
	}

	public boolean isNew() {
		return id == null;
	}

	public Integer getId() {
		return id;
	}

	public Integer id() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getOwnerId() {
		return ownerId;
	}

	public String getName() {
		return name;
	}

	public LocalDate getBirthDate() {
		return birthDate;
	}

	public PetTypeDto getType() {
		return type;
	}

	public Integer ownerId() {
		return ownerId;
	}

	public @NotBlank String name() {
		return name;
	}

	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	public LocalDate birthDate() {
		return birthDate;
	}

	public PetTypeDto type() {
		return type;
	}

}
