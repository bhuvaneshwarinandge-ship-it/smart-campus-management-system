package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.GradeSubmission;
import com.techmasters.student.Mgntsys.repositories.GradeSubmissionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class AssignmentGradingService {

    private final GradeSubmissionRepository gradeRepo;

    public AssignmentGradingService(GradeSubmissionRepository gradeRepo) {
        this.gradeRepo = gradeRepo;
    }

    // Auto-grading mock logic (AI placeholder)
    private double autoGrade(String answerContent) {
        // Simulate an AI-based evaluation
        Random random = new Random();
        return 60 + (random.nextDouble() * 40); // Random score between 60–100
    }

    // Grade a submission
    public GradeSubmission evaluate(Long assignmentId, Long studentId, String content) {
        double aiScore = autoGrade(content);

        GradeSubmission submission = new GradeSubmission();
        submission.setAssignmentId(assignmentId);
        submission.setStudentId(studentId);
        submission.setAiScore(aiScore);
        submission.setFinalScore(aiScore);
        submission.setFeedback("AI-evaluated: Good attempt! Review for clarity and structure.");
        submission.setReviewedByFaculty(false);

        return gradeRepo.save(submission);
    }

    // Manual faculty override
    public GradeSubmission updateGrade(Long id, Double finalScore, String feedback) {
        GradeSubmission existing = gradeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Grade record not found"));
        existing.setFinalScore(finalScore);
        existing.setFeedback(feedback);
        existing.setReviewedByFaculty(true);
        return gradeRepo.save(existing);
    }

    public List<GradeSubmission> getByAssignment(Long assignmentId) {
        return gradeRepo.findByAssignmentId(assignmentId);
    }

    public List<GradeSubmission> getByStudent(Long studentId) {
        return gradeRepo.findByStudentId(studentId);
    }
}
