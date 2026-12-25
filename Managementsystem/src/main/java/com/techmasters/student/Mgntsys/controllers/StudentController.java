package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.Student;
import com.techmasters.student.Mgntsys.services.StudentService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_FACULTY')")
    @PostMapping("/create")
    public Student create(@RequestBody Student s) {
        return service.createStudent(s);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_FACULTY','ROLE_STUDENT')")
    @GetMapping("/{id}")
    public Student get(@PathVariable Long id) {
        return service.getById(id);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_FACULTY')")
    @GetMapping("/all")
    public List<Student> all() {
        return service.getAll();
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_FACULTY')")
    @GetMapping("/class/{classId}")
    public List<Student> getByClass(@PathVariable Long classId) {
        return service.getByClassId(classId);
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_FACULTY')")
    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody Student s) {
        return service.updateStudent(id, s);
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteStudent(id);
        return "Student with ID " + id + " deleted";
    }
}
