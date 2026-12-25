package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.Assignment;
import com.techmasters.student.Mgntsys.repositories.AssignmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;

    public AssignmentService(AssignmentRepository assignmentRepository) {
        this.assignmentRepository = assignmentRepository;
    }

    public Assignment createAssignment(
        Long classId, Long facultyId, String title, String description,
        LocalDateTime assignedDate, LocalDateTime dueDate, MultipartFile file
    ) throws IOException {
        
        Assignment assignment = new Assignment();
        assignment.setClassId(classId);
        assignment.setFacultyId(facultyId);
        assignment.setTitle(title);
        assignment.setDescription(description);
        assignment.setAssignedDate(assignedDate != null ? assignedDate : LocalDateTime.now());
        assignment.setDueDate(dueDate);

        if (file != null && !file.isEmpty()) {
            String uploadDir = "uploads/assignments/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            String filePath = uploadDir + file.getOriginalFilename();
            file.transferTo(new File(filePath));
            assignment.setAttachmentUrl(filePath);
        }

        return assignmentRepository.save(assignment);
    }

    public List<Assignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    public Optional<Assignment> getAssignmentById(Long id) {
        return assignmentRepository.findById(id);
    }
    
    public List<Assignment> getAssignmentsByFaculty(Long facultyId) {
        return assignmentRepository.findByFacultyId(facultyId);
    }
    
    public List<Assignment> getAssignmentsByClass(Long classId) {
        return assignmentRepository.findByClassId(classId);
    }

    public Assignment updateAssignment(Long id, Assignment updatedAssignment) {
        return assignmentRepository.findById(id).map(assignment -> {
            assignment.setClassId(updatedAssignment.getClassId());
            assignment.setFacultyId(updatedAssignment.getFacultyId());
            assignment.setTitle(updatedAssignment.getTitle());
            assignment.setDescription(updatedAssignment.getDescription());
            // Assuming assignedDate is not updated, only dueDate
            assignment.setDueDate(updatedAssignment.getDueDate()); 
            
            // Note: File attachment update logic is complex and skipped here for brevity/PUT method.
            
            return assignmentRepository.save(assignment);
        }).orElseThrow(() -> new RuntimeException("Assignment not found with id " + id));
    }

    public void deleteAssignment(Long id) {
        assignmentRepository.deleteById(id);
    }

}