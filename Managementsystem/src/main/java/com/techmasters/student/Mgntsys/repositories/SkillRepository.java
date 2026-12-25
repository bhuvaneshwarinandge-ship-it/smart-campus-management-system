package com.techmasters.student.Mgntsys.repositories;

import com.techmasters.student.Mgntsys.models.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SkillRepository extends JpaRepository<Skill, Long> {
    List<Skill> findByStudentId(Long studentId);
    List<Skill> findByCategory(String category);
}
