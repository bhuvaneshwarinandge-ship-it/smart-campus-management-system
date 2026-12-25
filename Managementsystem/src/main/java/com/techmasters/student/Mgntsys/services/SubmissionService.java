package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.Submission;
import com.techmasters.student.Mgntsys.repositories.SubmissionRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class SubmissionService {

    private final SubmissionRepository submissionRepository;

    public SubmissionService(SubmissionRepository submissionRepository) {
        this.submissionRepository = submissionRepository;
    }

    // ✅ Upload and Save
    public Submission uploadSubmission(Long assignmentId, Long studentId, MultipartFile file) throws IOException {
        String uploadDir = "uploads/submissions/";
        File directory = new File(uploadDir);
        if (!directory.exists()) directory.mkdirs();

        String filePath = uploadDir + System.currentTimeMillis() + "_" + file.getOriginalFilename();
        file.transferTo(new File(filePath));

        Submission sub = new Submission();
        sub.setAssignmentId(assignmentId);
        sub.setStudentId(studentId);
        sub.setFilePath(filePath);
        sub.setActive(true);

        return submissionRepository.save(sub);
    }

    // ✅ Get by assignment
    public List<Submission> getByAssignment(Long assignmentId) {
        return submissionRepository.findByAssignmentId(assignmentId);
    }

    // ✅ Get by student
    public List<Submission> getByStudent(Long studentId) {
        return submissionRepository.findByStudentId(studentId);
    }

    // ✅ Add remarks
    public Submission updateRemarks(Long id, String remarks) {
        Optional<Submission> opt = submissionRepository.findById(id);
        if (opt.isEmpty()) throw new RuntimeException("Submission not found with ID: " + id);

        Submission sub = opt.get();
        sub.setRemarks(remarks);
        return submissionRepository.save(sub);
    }

    // ✅ Soft delete
    public void delete(Long id) {
        Submission sub = submissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
        sub.setActive(false);
        submissionRepository.save(sub);
    }
}
