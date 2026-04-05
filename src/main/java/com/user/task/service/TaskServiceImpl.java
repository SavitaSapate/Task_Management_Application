package com.user.task.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.user.task.UserTaskManagementSystemApplication;
import com.user.task.dto.TaskDto;
import com.user.task.entity.Task;
import com.user.task.repository.TaskRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TaskServiceImpl implements TaskService{

   

	private TaskRepository taskRepository;
	private ModelMapper modelMapper;
	
	@Override
	public void createTask(TaskDto taskDto) {
		Task task = modelMapper.map(taskDto, Task.class);
		taskRepository.save(task);
	}

	@Override
	public List<TaskDto> getAllTask() {
		List<Task> tasks = taskRepository.findAll();
		return tasks.stream().map((task)->modelMapper.map(task, TaskDto.class)).collect(Collectors.toList());
	}

	@Override
	public TaskDto getTaskById(Long id) {
		Task task = taskRepository.findById(id).get();
		TaskDto taskDto = modelMapper.map(task, TaskDto.class);
		return taskDto;
	}

	@Override
	public void updateTask(TaskDto taskDto) {
		Task task = modelMapper.map(taskDto, Task.class);
		taskRepository.save(task);
	}

	@Override
	public void removeTask(Long id) {
		taskRepository.deleteById(id);
	}

}
