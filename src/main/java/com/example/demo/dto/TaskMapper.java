package com.example.demo.dto;

import org.springframework.stereotype.Component;
import com.example.demo.entity.Task;

@Component // Ye ab kaam karega kyunki ab ye CLASS hai
public class TaskMapper {

    public Task toEntity(TaskRequest request) {
        Task task = new Task();
        task.setTitle(request.title());
        task.setDescription(request.description());
        return task;
    }

    public TaskResponse toResponse(Task task) {
        return new TaskResponse(task.getId(), task.getTitle(), task.getDescription(),task.getStatus(),task.getCreatedAt());
    }
}