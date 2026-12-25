package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.Parent;
import com.techmasters.student.Mgntsys.services.ParentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parent")
public class ParentController {

    private final ParentService parentService;

    public ParentController(ParentService parentService) {
        this.parentService = parentService;
    }

    @PostMapping("/create")
    public Parent createParent(@RequestBody Parent parent) {
        return parentService.createParent(parent);
    }

    @GetMapping("/{id}")
    public Parent getParent(@PathVariable Long id) {
        return parentService.getParentById(id);
    }

    @GetMapping("/all")
    public List<Parent> getAllParents() {
        return parentService.getAllParents();
    }

    @GetMapping("/student/{studentId}")
    public List<Parent> getParentsByStudent(@PathVariable Long studentId) {
        return parentService.getParentsByStudentId(studentId);
    }

    @PutMapping("/{id}")
    public Parent updateParent(@PathVariable Long id, @RequestBody Parent parent) {
        return parentService.updateParent(id, parent);
    }

    @DeleteMapping("/{id}")
    public String deleteParent(@PathVariable Long id) {
        parentService.deleteParent(id);
        return "Parent with ID " + id + " deactivated.";
    }
}
