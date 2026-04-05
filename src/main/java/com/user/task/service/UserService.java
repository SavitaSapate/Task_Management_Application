package com.user.task.service;

import java.util.List;

import com.user.task.dto.UserDto;
import com.user.task.entity.User;

public interface UserService {

	void saveUser(UserDto userDto);

	User findByEmail(String email);
	
	List<UserDto> findAllUsers();
}
