package com.user.task.service;

import java.util.List;

import com.user.task.dto.TaskDto;

public interface TaskService {

	void createTask(TaskDto taskDto);
	List<TaskDto> getAllTask();
	TaskDto getTaskById(Long id);
	void updateTask(TaskDto taskDto);
	void removeTask(Long id);
}
