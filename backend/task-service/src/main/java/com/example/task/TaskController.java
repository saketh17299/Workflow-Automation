package com.example.task;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

  @Autowired
  private TaskRepository repo;

  @PostMapping
  public Task create(@RequestBody Task task) {
    task.setStatus("PENDING");
    return repo.save(task);
  }

  @GetMapping("/workflow/{workflowId}")
  public List<Task> byWorkflow(@PathVariable Long workflowId) {
    return repo.findByWorkflowId(workflowId);
  }
}
