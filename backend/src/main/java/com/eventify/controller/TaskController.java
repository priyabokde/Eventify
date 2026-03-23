package com.eventify.controller;

import com.eventify.model.EventTask;
import com.eventify.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @GetMapping
    public List<EventTask> getAllTasks() {
        return taskRepository.findAll();
    }

    @PostMapping
    public EventTask createTask(@RequestBody EventTask task) {
        return taskRepository.save(task);
    }
    
    @PutMapping("/{id}/status")
    public EventTask updateTaskStatus(@PathVariable Long id, @RequestBody String newStatus) {
        EventTask task = taskRepository.findById(id).orElseThrow();
        task.setStatus(newStatus.replace("\"", ""));
        return taskRepository.save(task);
    }
}
