package com.example.worker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Arrays;

@RestController
public class WorkflowController {

    @GetMapping("/workflows")
    public List<Workflow> getWorkflows() {
        return Arrays.asList(
            new Workflow(1, "Workflow A", "PENDING"),
            new Workflow(2, "Workflow B", "DONE")
        );
    }

    static class Workflow {
        public int id;
        public String name;
        public String status;

        public Workflow(int id, String name, String status) {
            this.id = id;
            this.name = name;
            this.status = status;
        }
    }
}
