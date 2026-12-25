package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.Assignment;
import com.techmasters.student.Mgntsys.services.AssignmentService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/assignments")
public class AssignmentController {

    private final AssignmentService assignmentService;

    public AssignmentController(AssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Assignment> createAssignment(
            @RequestParam("classId") Long classId,
            @RequestParam("facultyId") Long facultyId,
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("assignedDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime assignedDate,
            @RequestParam("dueDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dueDate,
            @RequestPart(value = "file", required = false) MultipartFile file
    ) throws IOException {
        Assignment newAssignment = assignmentService.createAssignment(
            classId, facultyId, title, description, assignedDate, dueDate, file
        );
        return ResponseEntity.ok(newAssignment);
    }

    @GetMapping("/all")
    public List<Assignment> getAllAssignments() {
        return assignmentService.getAllAssignments();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Assignment> getAssignmentById(@PathVariable Long id) {
        return assignmentService.getAssignmentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/faculty/{facultyId}")
    public List<Assignment> getAssignmentsByFaculty(@PathVariable Long facultyId) {
        return assignmentService.getAssignmentsByFaculty(facultyId);
    }

    @GetMapping("/class/{classId}")
    public List<Assignment> getAssignmentsByClass(@PathVariable Long classId) {
        return assignmentService.getAssignmentsByClass(classId);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Assignment> updateAssignment(
            @PathVariable Long id, 
            @RequestBody Assignment assignmentDetails) {
        try {
            Assignment updatedAssignment = assignmentService.updateAssignment(id, assignmentDetails);
            return ResponseEntity.ok(updatedAssignment);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssignment(@PathVariable Long id) {
        assignmentService.deleteAssignment(id);
        return ResponseEntity.noContent().build();
    }
}