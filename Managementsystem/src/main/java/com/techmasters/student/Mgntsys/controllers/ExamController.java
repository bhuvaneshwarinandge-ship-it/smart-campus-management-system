package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.Exam;
import com.techmasters.student.Mgntsys.services.ExamService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exams")
public class ExamController {

    private final ExamService examService;

    public ExamController(ExamService examService) {
        this.examService = examService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY','STUDENT')")
    @GetMapping("/all")
    public List<Exam> getAll() {
        return examService.getAll();
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY')")
    @PostMapping("/create")
    public Exam create(@RequestBody Exam exam) {
        return examService.create(exam);
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY','STUDENT')")
    @GetMapping("/{id}")
    public Exam get(@PathVariable Long id) {
        return examService.get(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY')")
    @PutMapping("/{id}")
    public Exam update(@PathVariable Long id, @RequestBody Exam exam) {
        return examService.update(id, exam);
    }

    @PreAuthorize("hasAnyRole('ADMIN','FACULTY')")
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        examService.delete(id);
        return "Exam with ID " + id + " deleted.";
    }
}
