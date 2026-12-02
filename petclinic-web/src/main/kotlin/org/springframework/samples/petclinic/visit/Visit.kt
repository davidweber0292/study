package org.springframework.samples.petclinic.visit;

import org.springframework.samples.petclinic.model.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size
import org.springframework.format.annotation.DateTimeFormat
import java.time.LocalDate;

@Entity
@Table(name  = "visits")
class Visit (
    @Column(name = "visit_date")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    var date: LocalDate = LocalDate.now(),

    @NotBlank
    @Size(max = 255)
    var description: String = "",

    @Column(name = "vet_id")
    @NotNull(message = "Veterinarian is required")
    var vetId: Int? = null,

    @Column(name = "pet_id")
    @NotNull(message = "Pet is required")
    var petId: Int? = null,

) : BaseEntity()
