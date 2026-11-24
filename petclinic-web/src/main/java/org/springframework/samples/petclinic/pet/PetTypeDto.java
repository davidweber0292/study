package org.springframework.samples.petclinic.pet;

import jakarta.validation.constraints.NotBlank;

public class PetTypeDto {

	private Integer id;

	private @NotBlank(message = "Owner is required") String name;

	public Integer id() {
		return id;
	}

	public String name() {
		return name;
	}

	public Integer getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public PetTypeDto(Integer id, String name) {
		this.id = id;
		this.name = name;
	}

	public static PetTypeDto from(PetType petType) {
		return new PetTypeDto(petType.getId(), petType.getName());
	}

}
