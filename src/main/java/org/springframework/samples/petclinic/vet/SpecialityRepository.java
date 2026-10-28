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

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * Repository class for <code>Specialty</code> domain objects.
 *
 * @author David Weber
 */

public interface SpecialityRepository extends JpaRepository<Specialty, Integer> {

	/**
	 * Retrieve all {@link Specialty}s from the data store.
	 * @return a Collection of {@link Specialty}s.
	 */
	@Query("SELECT spec FROM Specialty spec ORDER BY spec.name")
	List<Specialty> findSpecialities();

}
