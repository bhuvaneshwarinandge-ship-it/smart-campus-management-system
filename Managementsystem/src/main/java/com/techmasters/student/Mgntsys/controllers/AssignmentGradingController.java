package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.GradeSubmission;
import com.techmasters.student.Mgntsys.services.AssignmentGradingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/grading")
public class AssignmentGradingController {

    private final AssignmentGradingService service;

    public AssignmentGradingController(AssignmentGradingService service) {
        this.service = service;
    }

    @PostMapping("/evaluate")
    public GradeSubmission evaluate(
            @RequestParam Long assignmentId,
            @RequestParam Long studentId,
            @RequestBody String answerContent) {
        return service.evaluate(assignmentId, studentId, answerContent);
    }

    @PutMapping("/update/{id}")
    public GradeSubmission update(
            @PathVariable Long id,
            @RequestParam Double finalScore,
            @RequestParam String feedback) {
        return service.updateGrade(id, finalScore, feedback);
    }

    @GetMapping("/assignment/{assignmentId}")
    public List<GradeSubmission> getByAssignment(@PathVariable Long assignmentId) {
        return service.getByAssignment(assignmentId);
    }

    @GetMapping("/student/{studentId}")
    public List<GradeSubmission> getByStudent(@PathVariable Long studentId) {
        return service.getByStudent(studentId);
    }
}
