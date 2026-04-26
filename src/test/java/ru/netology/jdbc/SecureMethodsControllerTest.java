package ru.netology.jdbc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.web.servlet.MockMvc;
import ru.netology.jdbc.config.SecurityConfig;
import ru.netology.jdbc.controller.SecureMethodsController;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SecureMethodsController.class)
@Import(SecurityConfig.class)
class SecureMethodsControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void readData_okForReader() throws Exception {
		mockMvc.perform(get("/secure/methods/read-data")
						.with(user("reader").authorities(new SimpleGrantedAuthority("ROLE_READ"))))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("чтения")));
	}

	@Test
	void readData_forbiddenForWriterWithoutRead() throws Exception {
		mockMvc.perform(get("/secure/methods/read-data")
						.with(user("writer").authorities(new SimpleGrantedAuthority("ROLE_WRITE"))))
				.andExpect(status().isForbidden());
	}

	@Test
	void writeData_okForWriter() throws Exception {
		mockMvc.perform(get("/secure/methods/write-data")
						.with(user("writer").authorities(new SimpleGrantedAuthority("ROLE_WRITE"))))
				.andExpect(status().isOk());
	}

	@Test
	void writeData_forbiddenForReader() throws Exception {
		mockMvc.perform(get("/secure/methods/write-data")
						.with(user("reader").authorities(new SimpleGrantedAuthority("ROLE_READ"))))
				.andExpect(status().isForbidden());
	}

	@Test
	void writeOrDelete_okForModerator() throws Exception {
		mockMvc.perform(get("/secure/methods/write-or-delete-data")
						.with(user("moderator").authorities(
								new SimpleGrantedAuthority("ROLE_WRITE"),
								new SimpleGrantedAuthority("ROLE_DELETE"))))
				.andExpect(status().isOk());
	}

	@Test
	void writeOrDelete_okForDeleter() throws Exception {
		mockMvc.perform(get("/secure/methods/write-or-delete-data")
						.with(user("deleter").authorities(new SimpleGrantedAuthority("ROLE_DELETE"))))
				.andExpect(status().isOk());
	}

	@Test
	void writeOrDelete_forbiddenForReader() throws Exception {
		mockMvc.perform(get("/secure/methods/write-or-delete-data")
						.with(user("reader").authorities(new SimpleGrantedAuthority("ROLE_READ"))))
				.andExpect(status().isForbidden());
	}

	@Test
	void greeting_okWhenUsernameMatchesPrincipal() throws Exception {
		mockMvc.perform(get("/secure/methods/greeting")
						.param("username", "reader")
						.with(user("reader").authorities(new SimpleGrantedAuthority("ROLE_READ"))))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("reader")));
	}

	@Test
	void greeting_forbiddenWhenUsernameDiffers() throws Exception {
		mockMvc.perform(get("/secure/methods/greeting")
						.param("username", "other")
						.with(user("reader").authorities(new SimpleGrantedAuthority("ROLE_READ"))))
				.andExpect(status().isForbidden());
	}
}
