package org.springframework.samples.petclinic.vet;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpecialtiesServiceImpl implements SpecialtiesService {

	private final SpecialityRepository specialityRepository;

	public SpecialtiesServiceImpl(SpecialityRepository specialityRepository) {
		this.specialityRepository = specialityRepository;
	}

	@Override
	public List<Specialty> findSpecialities() {
		return specialityRepository.findSpecialities();
	}

}
