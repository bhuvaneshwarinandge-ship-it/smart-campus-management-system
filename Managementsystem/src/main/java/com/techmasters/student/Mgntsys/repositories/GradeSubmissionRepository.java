package com.techmasters.student.Mgntsys.repositories;

import com.techmasters.student.Mgntsys.models.GradeSubmission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GradeSubmissionRepository extends JpaRepository<GradeSubmission, Long> {
    List<GradeSubmission> findByAssignmentId(Long assignmentId);
    List<GradeSubmission> findByStudentId(Long studentId);
}
