package org.springframework.samples.petclinic.system;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalControllerAdvice {

	@ModelAttribute("user")
	public String user(Authentication authentication) {

		if (authentication == null) {
			return null;
		}

		return authentication.getName();
	}

}
