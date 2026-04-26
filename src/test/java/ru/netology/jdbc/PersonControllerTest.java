package ru.netology.jdbc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.netology.jdbc.controller.PersonController;
import ru.netology.jdbc.model.Person;
import ru.netology.jdbc.repository.PersonRepository;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PersonController.class)
class PersonControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private PersonRepository personRepository;

	@Test
	void byCityReturnsList() throws Exception {
		when(personRepository.getPersonsByCity("Moscow")).thenReturn(List.of(
				new Person(1L, "Ivan", "Petrov", 30, "+1", "Moscow")
		));

		mockMvc.perform(get("/persons/by-city").param("city", "Moscow"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].name").value("Ivan"))
				.andExpect(jsonPath("$[0].cityOfLiving").value("Moscow"));
	}
}
