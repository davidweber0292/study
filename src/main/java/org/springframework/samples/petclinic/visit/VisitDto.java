package org.springframework.samples.petclinic.visit;

import java.time.LocalDate;
import java.util.List;

public record VisitDto(Integer id, String vetName, LocalDate date, String description, List<String> specialties) {
}
