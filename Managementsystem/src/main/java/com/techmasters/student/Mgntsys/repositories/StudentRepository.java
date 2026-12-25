package com.techmasters.student.Mgntsys.repositories;

import com.techmasters.student.Mgntsys.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    boolean existsByEmail(String email);
    boolean existsByRollNumber(String rollNumber);
    long countByActive(Boolean active);
    Optional<Student> findByEmail(String email);
    List<Student> findByClassId(Long classId);
}
