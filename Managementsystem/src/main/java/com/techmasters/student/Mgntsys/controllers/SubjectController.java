package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.Subject;
import com.techmasters.student.Mgntsys.services.SubjectService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/subject")
@CrossOrigin(origins = "http://localhost:3000")
public class SubjectController {

    private final SubjectService service;

    public SubjectController(SubjectService service) {
        this.service = service;
    }

    // Get all
    @GetMapping("/all")
    public List<Subject> all() {
        return service.all();
    }

    // Get single
    @GetMapping("/{id}")
    public Subject get(@PathVariable Long id) {
        return service.get(id);
    }

    // Create
    @PostMapping("/create")
    public Subject create(@RequestBody Subject s) {
        return service.create(s);
    }

    // Update
    @PutMapping("/{id}")
    public Subject update(@PathVariable Long id, @RequestBody Subject s) {
        return service.update(id, s);
    }

    // Delete
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
