package com.techmasters.student.Mgntsys.repositories;

import com.techmasters.student.Mgntsys.models.ClassEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ClassEntityRepository extends JpaRepository<ClassEntity, Long> {
    boolean existsByClassName(String className);
    List<ClassEntity> findByFacultyId(Long facultyId);
    List<ClassEntity> findByActiveTrue();
}
