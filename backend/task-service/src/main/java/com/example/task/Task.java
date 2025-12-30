package com.example.task;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Task {

  @Id
  @GeneratedValue
  private Long id;

  private Long workflowId;
  private String name;
  private String status;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public Long getWorkflowId() { return workflowId; }
  public void setWorkflowId(Long workflowId) { this.workflowId = workflowId; }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public String getStatus() { return status; }
  public void setStatus(String status) { this.status = status; }
}
