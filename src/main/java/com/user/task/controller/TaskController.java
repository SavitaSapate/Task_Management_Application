package com.user.task.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.user.task.dto.TaskDto;
import com.user.task.service.TaskService;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class TaskController {

	private TaskService taskService;
	
	@GetMapping("/tasks")
	public String getAllTaskList(Model model) {
		List<TaskDto> tasks = taskService.getAllTask();
		model.addAttribute("tasks",tasks);
		return "tasks/tasklist";
	}
	
	@GetMapping("/createTask")
	public String createTaskForm(Model model) {
		TaskDto taskDto = new TaskDto();
		model.addAttribute("task",taskDto);
		return "tasks/createTask";
	}
	
	@PostMapping("/tasks")
	public String saveTask(@ModelAttribute("task") TaskDto taskDto) {
		taskService.createTask(taskDto);
		//redirectAttributes.addFlashAttribute("success","Task Created Successfully");
		return "redirect:/tasks?success";
	}
	
	@GetMapping("/tasks/delete/{id}")
	public String deleteTask(@PathVariable Long id) {
		taskService.removeTask(id);
		return "redirect:/tasks";
	}
	
	@GetMapping("/tasks/edit/{id}")
	public String editTask(@PathVariable Long id, Model model) {
		TaskDto taskDto = taskService.getTaskById(id);
		model.addAttribute("task",taskDto);
		return "tasks/editTask";
	}
	
	@PostMapping("/tasks/{id}")
	public String editedTask(@PathVariable Long id, @ModelAttribute("task") TaskDto taskDto) {
		taskDto.setId(id);
		taskService.updateTask(taskDto);
		return "redirect:/tasks?updated";
	}
}
