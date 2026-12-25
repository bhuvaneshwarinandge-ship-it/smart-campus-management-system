package com.techmasters.student.Mgntsys.repositories;

import com.techmasters.student.Mgntsys.models.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
    List<Assignment> findByFacultyId(Long facultyId);
    List<Assignment> findByClassId(Long classId);
}