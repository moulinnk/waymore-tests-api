package com.waymore.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.waymore.api.domain.Task;
import com.waymore.api.repository.TasksRepository;

@RestController
@RequestMapping("/api/tasks")
public class TasksController {
	
	@Autowired
	TasksRepository tasksRepository;

	
	@GetMapping
	public List<Task> getTasks() {
		return tasksRepository.findAll();
	}
	
	@PostMapping
	public ResponseEntity<Task> createTask(@RequestBody Task task) {
		Task savedTask = tasksRepository.save(task);
		return ResponseEntity.ok(savedTask);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Task> updateTask(@PathVariable Long id) {
		return tasksRepository.findById(id)
				.map(task -> {
					task.setTitle(task.getTitle());
					task.setDescription(task.getDescription());
					task.setStatus(task.getStatus());
					Task updatedTask = tasksRepository.save(task);
					return ResponseEntity.ok(updatedTask);
				})
				.orElseGet(() -> ResponseEntity.notFound().build());
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
		return tasksRepository.findById(id)
				.map(task -> {
					tasksRepository.delete(task);
					return ResponseEntity.noContent().<Void>build();
				})
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

}
