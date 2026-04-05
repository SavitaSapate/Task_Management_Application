package com.user.task.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

	private Long id;
	@NotBlank(message = "First Name should not be empty")
	private String firstName;
	@NotBlank(message = "Last Name should not be empty")
	private String lastName;
	@NotBlank(message = "Email should not be empty")
	@Email
	private String email;
	@NotBlank(message = "Password should not be empty")
	private String password;
}
