package ru.netology.jdbc.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserRequest(
		@NotBlank(message = "Имя обязательно")
		String name,
		@NotBlank(message = "Email обязателен")
		@Email(message = "Некорректный email")
		String email,
		@NotNull(message = "Возраст обязателен")
		@Min(value = 1, message = "Возраст не меньше 1")
		@Max(value = 150, message = "Возраст не больше 150")
		Integer age
) {
}
