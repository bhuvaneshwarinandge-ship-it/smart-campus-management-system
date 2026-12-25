package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.AssignmentSubmission;
import com.techmasters.student.Mgntsys.services.AssignmentSubmissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/assignment-submissions")
public class AssignmentSubmissionController {

    private final AssignmentSubmissionService submissionService;

    public AssignmentSubmissionController(AssignmentSubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    @PostMapping("/submit/{assignmentId}/{studentId}")
    public AssignmentSubmission submit(
            @PathVariable Long assignmentId,
            @PathVariable Long studentId,
            @RequestPart("file") MultipartFile file
    ) throws IOException {
        return submissionService.submitAssignment(assignmentId, studentId, file);
    }

    @PutMapping("/{id}/grade")
    public ResponseEntity<AssignmentSubmission> updateRemarksAndGrade(
            @PathVariable Long id,
            @RequestBody AssignmentSubmission updateDetails
    ) {
        try {
            AssignmentSubmission updatedSubmission = submissionService.updateSubmissionDetails(id, updateDetails.getRemarks());
            return ResponseEntity.ok(updatedSubmission);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/assignment/{assignmentId}")
    public List<AssignmentSubmission> getByAssignment(@PathVariable Long assignmentId) {
        return submissionService.getSubmissionsByAssignment(assignmentId);
    }

    @GetMapping("/student/{studentId}")
    public List<AssignmentSubmission> getByStudent(@PathVariable Long studentId) {
        return submissionService.getSubmissionsByStudent(studentId);
    }
}