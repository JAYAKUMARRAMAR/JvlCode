package com.jvlcode.todo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jvlcode.todo.model.Task;
import com.jvlcode.todo.repository.TaskRepository;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/tasks")
public class TestController {
    
    @Autowired
    private TaskRepository taskRepository;
    
    @GetMapping("/hello-world")
    public String helloWorld() {
        return "Hello World from JVLCode";
    }

    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskRepository.save(task);   
    }
    
    @GetMapping
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task task) {
        Task existing = taskRepository.findById(id).orElseThrow();
        existing.setDescription(task.getDescription());
        existing.setCompleted(task.isCompleted());
        return taskRepository.save(existing);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskRepository.deleteById(id);
    }
}