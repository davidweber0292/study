package org.springframework.samples.petclinic.visit;

import org.springframework.util.StringUtils;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import java.time.LocalDate;

public class VisitValidator implements Validator {

	@Override
	public boolean supports(Class<?> clazz) {
		return VisitDto.class.isAssignableFrom(clazz);
	}

	@Override
	public void validate(Object target, Errors errors) {
		VisitDto visit = (VisitDto) target;

		if (!StringUtils.hasText(visit.getDescription())) {
			errors.rejectValue("description", "required");
		}

		if (visit.getDescription() != null && visit.getDescription().length() > 255) {
			errors.rejectValue("description", "size");
		}

		if (visit.getDate() != null && !visit.getDate().isAfter(LocalDate.now())) {
			errors.rejectValue("date", "typeMismatch.visitDate");
		}
	}

}
