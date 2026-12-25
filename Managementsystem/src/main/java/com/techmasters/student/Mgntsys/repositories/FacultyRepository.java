package com.techmasters.student.Mgntsys.repositories;

import com.techmasters.student.Mgntsys.models.Faculty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface FacultyRepository extends JpaRepository<Faculty, Long> {

    Optional<Faculty> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Faculty> findByDepartment(String department);
    
    long countByActive(Boolean active);
}
