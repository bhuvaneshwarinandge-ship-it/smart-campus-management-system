package com.techmasters.student.Mgntsys.repositories;

import com.techmasters.student.Mgntsys.models.ClassEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClassRepository extends JpaRepository<ClassEntity, Long> {

    long countByActive(Boolean active);
}
