package com.techmasters.student.Mgntsys.repositories;

import com.techmasters.student.Mgntsys.models.Parent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface ParentRepository extends JpaRepository<Parent, Long> {

    Optional<Parent> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Parent> findByStudentId(Long studentId);
}
