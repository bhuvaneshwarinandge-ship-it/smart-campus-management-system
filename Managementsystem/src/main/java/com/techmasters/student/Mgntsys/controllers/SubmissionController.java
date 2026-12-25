package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.Submission;
import com.techmasters.student.Mgntsys.services.SubmissionService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/submissions")
@CrossOrigin(origins = "*")
public class SubmissionController {

    private final SubmissionService submissionService;

    public SubmissionController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    // ✅ Upload submission (student)
    @PostMapping("/upload")
    public Submission upload(
            @RequestParam Long assignmentId,
            @RequestParam Long studentId,
            @RequestParam("file") MultipartFile file
    ) throws IOException {
        return submissionService.uploadSubmission(assignmentId, studentId, file);
    }

    // ✅ Get submissions by assignment
    @GetMapping("/assignment/{assignmentId}")
    public List<Submission> getByAssignment(@PathVariable Long assignmentId) {
        return submissionService.getByAssignment(assignmentId);
    }

    // ✅ Get submissions by student
    @GetMapping("/student/{studentId}")
    public List<Submission> getByStudent(@PathVariable Long studentId) {
        return submissionService.getByStudent(studentId);
    }

    // ✅ Add remarks (faculty)
    @PutMapping("/{id}/remarks")
    public Submission addRemarks(@PathVariable Long id, @RequestBody Submission updated) {
        return submissionService.updateRemarks(id, updated.getRemarks());
    }

    // ✅ Soft delete
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        submissionService.delete(id);
        return "Submission " + id + " deleted successfully.";
    }
}
