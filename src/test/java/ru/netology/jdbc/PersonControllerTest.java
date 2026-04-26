package ru.netology.jdbc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.netology.jdbc.config.SecurityConfig;
import ru.netology.jdbc.controller.PersonController;
import ru.netology.jdbc.model.Person;
import ru.netology.jdbc.repository.PersonRepository;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PersonController.class)
@Import(SecurityConfig.class)
class PersonControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private PersonRepository personRepository;

	@Test
	void byCityReturnsList() throws Exception {
		when(personRepository.findByCityOfLiving("Moscow")).thenReturn(List.of(
				new Person(1L, "Ivan", "Petrov", 30, "+1", "Moscow")
		));

		mockMvc.perform(get("/persons/by-city").param("city", "Moscow"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].name").value("Ivan"))
				.andExpect(jsonPath("$[0].cityOfLiving").value("Moscow"));
	}

	@Test
	void youngerThanReturnsOrdered() throws Exception {
		when(personRepository.findByAgeLessThanOrderByAgeAsc(30)).thenReturn(List.of(
				new Person(2L, "Olga", "Ivanova", 22, "+2", "Kazan")
		));

		mockMvc.perform(get("/persons/younger-than").param("age", "30")
						.with(user("reader").authorities(new SimpleGrantedAuthority("ROLE_READ"))))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].age").value(22));
	}

	@Test
	void byFullNameReturnsPerson() throws Exception {
		when(personRepository.findByNameAndSurname("Ivan", "Petrov"))
				.thenReturn(Optional.of(new Person(1L, "Ivan", "Petrov", 30, "+1", "Moscow")));

		mockMvc.perform(get("/persons/by-full-name")
						.param("name", "Ivan")
						.param("surname", "Petrov")
						.with(user("reader").authorities(new SimpleGrantedAuthority("ROLE_READ"))))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.surname").value("Petrov"));
	}

	@Test
	void byFullNameNotFound() throws Exception {
		when(personRepository.findByNameAndSurname(any(), any())).thenReturn(Optional.empty());

		mockMvc.perform(get("/persons/by-full-name")
						.param("name", "X")
						.param("surname", "Y")
						.with(user("reader").authorities(new SimpleGrantedAuthority("ROLE_READ"))))
				.andExpect(status().isNotFound());
	}
}
