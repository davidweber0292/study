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
package org.springframework.samples.petclinic.owner

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Size
import org.springframework.core.style.ToStringCreator
import org.springframework.samples.petclinic.model.Person

/**
 * Simple JavaBean domain object representing an owner.
 *
 * @author Ken Krebs
 * @author Juergen Hoeller
 * @author Sam Brannen
 * @author Michael Isvy
 * @author Oliver Drotbohm
 * @author Wick Dynex
 */
@Entity
@Table(name = "owners")
class Owner : Person() {
    @Column
    @NotBlank
    @Size(max = 255)
    var address: @NotBlank @Size(max = 255) String? = null

    @Column
    @NotBlank
    @Size(max = 80)
    var city: @NotBlank @Size(max = 80) String? = null

    @Column
    @NotBlank
    @Pattern(regexp = "\\d{10}", message = "{telephone.invalid}")
    var telephone: @NotBlank @Pattern(regexp = "\\d{10}", message = "{telephone.invalid}") String? = null

    override fun toString(): String {
        return ToStringCreator(this).append("id", this.getId())
            .append("new", this.isNew())
            .append("lastName", this.getLastName())
            .append("firstName", this.getFirstName())
            .append("address", this.address)
            .append("city", this.city)
            .append("telephone", this.telephone)
            .toString()
    }
}
