package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.AssignmentSubmission;
import com.techmasters.student.Mgntsys.repositories.AssignmentSubmissionRepository;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.web.multipart.MultipartFile;

@Service
public class AssignmentSubmissionService {

    private final AssignmentSubmissionRepository submissionRepository;

    public AssignmentSubmissionService(AssignmentSubmissionRepository submissionRepository) {
        this.submissionRepository = submissionRepository;
    }

    public AssignmentSubmission submitAssignment(Long assignmentId, Long studentId, MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new RuntimeException("No file uploaded.");
        }

        String uploadDir = "uploads/submissions/";
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        String filePath = uploadDir + file.getOriginalFilename();
        file.transferTo(new File(filePath));

        AssignmentSubmission submission = new AssignmentSubmission();
        submission.setAssignmentId(assignmentId);
        submission.setStudentId(studentId);
        submission.setFilePath(filePath);
        submission.setSubmittedAt(LocalDateTime.now());

        return submissionRepository.save(submission);
    }
    
    // Handles updating remarks (or grading)
    public AssignmentSubmission updateSubmissionDetails(Long id, String remarks) {
        Optional<AssignmentSubmission> submissionOptional = submissionRepository.findById(id);

        if (submissionOptional.isEmpty()) {
            throw new RuntimeException("Assignment submission not found with ID: " + id);
        }

        AssignmentSubmission submission = submissionOptional.get();
        if (remarks != null) {
            submission.setRemarks(remarks);
        }
        
        return submissionRepository.save(submission);
    }

    public List<AssignmentSubmission> getSubmissionsByAssignment(Long assignmentId) {
        return submissionRepository.findByAssignmentId(assignmentId);
    }

    public List<AssignmentSubmission> getSubmissionsByStudent(Long studentId) {
        return submissionRepository.findByStudentId(studentId);
    }
}