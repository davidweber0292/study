package org.springframework.samples.petclinic.pet;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.stream.Collectors;

@Component
@Qualifier("pet")
class RestPetClient implements PetClient {

	private final RestClient restClient;

	RestPetClient(@Qualifier("pet") RestClient restClient) {
		this.restClient = restClient;
	}

	@Override
	public List<PetTypeDto> getPetTypes() {
		return restClient.get()
			.uri("/api/pets/types")
			.retrieve()
			.body(new ParameterizedTypeReference<List<PetTypeDto>>() {
			});
	}

	@Override
	public PetDto findById(Integer id) {
		return restClient.get().uri("/api/pets/{id}", id).retrieve().body(PetDto.class);
	}

	@Override
	public List<PetDto> findByOwnerId(Integer ownerId) {
		List<PetDto> body = restClient.get()
			.uri("/api/pets/owner/{id}", ownerId)
			.retrieve()
			.body(new ParameterizedTypeReference<List<PetDto>>() {
			});
		return body;
	}

	@Override
	public List<PetDto> findByOwnerIds(@RequestParam List<Integer> ownerIds) {
		String ids = ownerIds.stream().map(String::valueOf).collect(Collectors.joining(","));

		return restClient.get()
			.uri("/api/pets/owner?ownerIds={ids}", ids)
			.retrieve()
			.body(new ParameterizedTypeReference<>() {
			});
	}

	@Override
	public PetDto findByOwnerIdAndPetId(Integer ownerId, Integer petId) {
		return restClient.get().uri("/api/pets/{ownerId}/{petId}", ownerId, petId).retrieve().body(PetDto.class);
	}

	@Override
	public void addPet(int ownerId, PetDto pet) {
		restClient.post().uri("/api/pets/add/{ownerId}", ownerId).body(pet).retrieve().toBodilessEntity();
	}

	@Override
	public void updatePetDetails(int ownerId, PetDto pet) throws DuplicatePetNameException {
		restClient.put().uri("/api/pets/update/{ownerId}", ownerId).body(pet).retrieve().toBodilessEntity();
	}

	@Override
	public int countByOwnerIdAndName(Integer ownerId, String name) {
		return restClient.get()
			.uri("/api/pets/count?ownerId={ownerId}&name={name}", ownerId, name)
			.retrieve()
			.body(Integer.class);
	}

	@Override
	public int countByOwnerIdAndNameExcludingPetId(Integer ownerId, Integer id, String name) {
		return restClient.get()
			.uri("/api/pets/count/exclude?ownerId={ownerId}&petId={id}&name={name}", ownerId, id, name)
			.retrieve()
			.body(Integer.class);
	}

}
