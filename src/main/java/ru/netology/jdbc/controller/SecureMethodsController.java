package ru.netology.jdbc.controller;

import jakarta.annotation.security.RolesAllowed;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/secure/methods")
public class SecureMethodsController {

	@GetMapping("/read-data")
	@Secured("ROLE_READ")
	public String readData() {
		return "Данные для чтения (только READ)";
	}

	@GetMapping("/write-data")
	@RolesAllowed("WRITE")
	public String writeData() {
		return "Данные для записи (только WRITE)";
	}

	@GetMapping("/write-or-delete-data")
	@PreAuthorize("hasAnyRole('WRITE', 'DELETE')")
	public String writeOrDeleteData() {
		return "Данные при наличии WRITE или DELETE (pre/post)";
	}

	@GetMapping("/greeting")
	@PreAuthorize("#username == authentication.name")
	public String greeting(@RequestParam String username) {
		return "Привет, " + username;
	}
}
