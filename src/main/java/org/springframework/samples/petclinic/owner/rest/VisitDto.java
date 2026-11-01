package org.springframework.samples.petclinic.owner.rest;

import java.time.LocalDate;
import java.util.List;

public record VisitDto(Integer id, String vetName, LocalDate date, String description, List<String> specialties) {
}
