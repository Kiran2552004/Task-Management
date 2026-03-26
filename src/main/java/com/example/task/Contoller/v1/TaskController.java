package com.example.task.Contoller.v1;

import com.example.task.entity.Task;
import com.example.task.exception.ResourceNotFoundException;
import com.example.task.repository.TaskRepository;
import com.example.task.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    @Autowired
    private TaskRepository taskRepo;
    @Autowired
    private UserRepository userRepo;

    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskRepo.save(task);
    }

    @GetMapping("/user/{id}")
    public Task getTaskById(@PathVariable Long id) {
        return taskRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Task not found with id " + id));
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task t) {
        Task task = taskRepo.findById(id).orElseThrow();
        task.setTitle(t.getTitle());
        task.setDescription(t.getDescription());
        task.setStatus(t.getStatus());
        return taskRepo.save(task);
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskRepo.deleteById(id);
        return "Deleted";
    }
}
