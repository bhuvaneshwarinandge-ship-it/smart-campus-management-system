package com.techmasters.student.Mgntsys.repositories;

import com.techmasters.student.Mgntsys.models.Grades;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GradesRepository extends JpaRepository<Grades, Long> {

    List<Grades> findByStudentId(Long studentId);

    List<Grades> findByStudentIdAndSubject(Long studentId, String subject);

    List<Grades> findByActiveTrue();
}
