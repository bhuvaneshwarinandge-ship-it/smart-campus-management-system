package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.Grades;
import com.techmasters.student.Mgntsys.services.GradesService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/grades")
public class GradesController {

    private final GradesService gradesService;

    public GradesController(GradesService gradesService) {
        this.gradesService = gradesService;
    }

    @PostMapping("/create")
    public Grades create(@RequestBody Grades g) {
        return gradesService.createGrade(g);
    }

    @GetMapping("/{id}")
    public Grades get(@PathVariable Long id) {
        return gradesService.get(id);
    }

    @GetMapping("/all")
    public List<Grades> all() {
        return gradesService.all();
    }

    @GetMapping("/student/{studentId}")
    public List<Grades> getByStudent(@PathVariable Long studentId) {
        return gradesService.getByStudent(studentId);
    }

    @GetMapping("/student/{studentId}/subject/{subject}")
    public List<Grades> getByStudentAndSubject(
            @PathVariable Long studentId,
            @PathVariable String subject) {

        return gradesService.getByStudentAndSubject(studentId, subject);
    }

    @PutMapping("/{id}")
    public Grades update(@PathVariable Long id, @RequestBody Grades g) {
        return gradesService.update(id, g);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        gradesService.delete(id);
        return "Grade record " + id + " deactivated.";
    }
}
