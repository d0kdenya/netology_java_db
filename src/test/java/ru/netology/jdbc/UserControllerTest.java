package ru.netology.jdbc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.netology.jdbc.controller.UserController;
import ru.netology.jdbc.model.User;
import ru.netology.jdbc.repository.UserRepository;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
class UserControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private UserRepository userRepository;

	@Test
	void listAllReturnsOk() throws Exception {
		when(userRepository.findAll()).thenReturn(List.of());
		mockMvc.perform(get("/users"))
				.andExpect(status().isOk())
				.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON));
	}

	@Test
	void createValidUserReturnsCreated() throws Exception {
		User saved = new User("id1", "Ann", "ann@mail.test", 25);
		when(userRepository.save(any(User.class))).thenReturn(saved);

		mockMvc.perform(post("/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"name":"Ann","email":"ann@mail.test","age":25}
								"""))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.name").value("Ann"));
	}

	@Test
	void createInvalidUserReturnsBadRequest() throws Exception {
		mockMvc.perform(post("/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{"name":"","email":"bad","age":0}
								"""))
				.andExpect(status().isBadRequest());
	}
}
