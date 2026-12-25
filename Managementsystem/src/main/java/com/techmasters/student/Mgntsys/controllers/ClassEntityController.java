package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.ClassEntity;
import com.techmasters.student.Mgntsys.services.ClassEntityService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/classes")
@CrossOrigin(origins = "http://localhost:3000")
public class ClassEntityController {

    private final ClassEntityService classService;

    public ClassEntityController(ClassEntityService classService) {
        this.classService = classService;
    }

    @PostMapping("/create")
    public ClassEntity create(@RequestBody ClassEntity c) {
        return classService.create(c);
    }

    @GetMapping("/all")
    public List<ClassEntity> getAll() {
        return classService.all();
    }

    @GetMapping("/{id}")
    public ClassEntity get(@PathVariable Long id) {
        return classService.get(id);
    }

    @GetMapping("/faculty/{facultyId}")
    public List<ClassEntity> getByFaculty(@PathVariable Long facultyId) {
        return classService.getByFaculty(facultyId);
    }

    @PutMapping("/{id}")
    public ClassEntity update(@PathVariable Long id, @RequestBody ClassEntity c) {
        return classService.update(id, c);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        classService.delete(id);
    }
}
