package com.example.task_manager;
import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tasks")
public class TaskController {
private Long nextId = 4L;
    private final List<Task> tasks = Arrays.asList(
            new Task(1L, "Learn Spring Boot", "Watch tutorials and code along", false),
            new Task(2L, "Build a Project", "Create task manager app", false),
            new Task(3L, "Deploy to Cloud", "Put it on the Internet", true)
    );
//Get-Get all tasks
    @GetMapping
    public List<Task> getAllTasks() {
        return tasks;
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {
        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                return task;
            }
        }
        return null;
    } 
//Post-Creates new task 
@PostMapping
public Task createTask(@RequestBody Task newTask) {
    System.out.println("Creating task:" +newTask.getTitle());
    newTask.setId(nextId++);
    tasks.add(newTask);
    return newTask;
}

}