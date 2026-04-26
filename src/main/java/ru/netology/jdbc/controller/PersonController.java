package ru.netology.jdbc.controller;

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
import org.springframework.web.server.ResponseStatusException;
import ru.netology.jdbc.model.Person;
import ru.netology.jdbc.repository.PersonRepository;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {

	private final PersonRepository personRepository;

	public PersonController(PersonRepository personRepository) {
		this.personRepository = personRepository;
	}

	@GetMapping
	public List<Person> listAll() {
		return personRepository.findAll();
	}

	@GetMapping("/{id}")
	public Person getById(@PathVariable Long id) {
		return personRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Person not found: " + id));
	}

	@PostMapping
	public ResponseEntity<Person> create(@RequestBody Person person) {
		person.setId(null);
		Person saved = personRepository.save(person);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	@PutMapping("/{id}")
	public Person update(@PathVariable Long id, @RequestBody Person person) {
		if (!personRepository.existsById(id)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Person not found: " + id);
		}
		person.setId(id);
		return personRepository.save(person);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		if (!personRepository.existsById(id)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Person not found: " + id);
		}
		personRepository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/by-city")
	public List<Person> getByCity(@RequestParam String city) {
		return personRepository.findByCityOfLiving(city);
	}

	@GetMapping("/younger-than")
	public List<Person> getYoungerThan(@RequestParam Integer age) {
		return personRepository.findByAgeLessThanOrderByAgeAsc(age);
	}

	@GetMapping("/by-full-name")
	public ResponseEntity<Person> getByFullName(@RequestParam String name, @RequestParam String surname) {
		return personRepository.findByNameAndSurname(name, surname)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}
}
