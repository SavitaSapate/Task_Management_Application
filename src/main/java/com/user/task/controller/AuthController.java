package com.user.task.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.user.task.dto.UserDto;
import com.user.task.entity.User;
import com.user.task.service.UserService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class AuthController {

	private UserService userService;
	
	@GetMapping("/register")
	public String showRegistration(Model model) {
		model.addAttribute("user",new UserDto());
		return "users/register";
	}
	
	@PostMapping("/register/save")
	public String registration(@Valid  @ModelAttribute("user") UserDto userDto, 
			BindingResult bindingResult, Model model) {
		//check the duplicate user
		User existingUser = userService.findByEmail(userDto.getEmail());
		if(existingUser!=null && existingUser.getEmail()!=null && existingUser.getEmail().isEmpty()) {
			bindingResult.rejectValue("email", null,"There is an already an account registered with this user");
		}
		//form validation
		if(bindingResult.hasErrors()) {
			model.addAttribute("user",userDto);
			return "users/register";
		}
		userService.saveUser(userDto);
		return "redirect:/register?success";
	}
	
	@GetMapping("/login")
	public String showLogin() {
		return "users/login";
	}
	@PostMapping("/authenticate")
	public String login() {
		return " ";
	}
	
	@GetMapping("/users")
	public String showAllUsers(Model model) {
		List<UserDto> allUsers = userService.findAllUsers();
		model.addAttribute("users",allUsers);
		return "users/userList";
	}
}
