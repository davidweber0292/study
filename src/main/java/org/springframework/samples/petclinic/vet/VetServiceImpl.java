package org.springframework.samples.petclinic.vet;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VetServiceImpl implements VetService {

	private final VetRepository vetRepository;

	public VetServiceImpl(VetRepository vetRepository) {
		this.vetRepository = vetRepository;
	}

	@Override
	public List<Vet> findAll() {
		return vetRepository.findAll();
	}

	@Override
	public Page<Vet> findAll(Pageable pageable) {
		return vetRepository.findAll(pageable);
	}

	@Override
	public Optional<Vet> findById(Integer id) {
		return vetRepository.findById(id);
	}

	@Override
	public void save(Vet vet) {
		vetRepository.save(vet);
	}

}
