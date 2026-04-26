package ru.netology.jdbc.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.jdbc.dto.UserRequest;
import ru.netology.jdbc.model.User;
import ru.netology.jdbc.repository.UserRepository;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/users")
public class UserController {

	private final UserRepository userRepository;

	public UserController(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@GetMapping
	public List<User> listAll() {
		return userRepository.findAll();
	}

	@GetMapping("/{id}")
	public User getById(@PathVariable String id) {
		return userRepository.findById(id)
				.orElseThrow(() -> new NoSuchElementException("Пользователь не найден: " + id));
	}

	@GetMapping("/by-name")
	public List<User> findByName(@RequestParam String name) {
		return userRepository.findByName(name);
	}

	@GetMapping("/by-age")
	public List<User> findByAge(@RequestParam int age) {
		return userRepository.findByAge(age);
	}

	@PostMapping
	public ResponseEntity<User> create(@Valid @RequestBody UserRequest request) {
		User user = new User(null, request.name(), request.email(), request.age());
		User saved = userRepository.save(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	@PutMapping("/{id}")
	public User update(@PathVariable String id, @Valid @RequestBody UserRequest request) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new NoSuchElementException("Пользователь не найден: " + id));
		user.setName(request.name());
		user.setEmail(request.email());
		user.setAge(request.age());
		return userRepository.save(user);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable String id) {
		if (!userRepository.existsById(id)) {
			throw new NoSuchElementException("Пользователь не найден: " + id);
		}
		userRepository.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
