package com.waymore.api.errors;

public class TaskNotFoundException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public TaskNotFoundException(Long id) {
		super("Task with ID " + id + " not found.");
	}
}
