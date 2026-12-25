package com.techmasters.student.Mgntsys.repositories;

import com.techmasters.student.Mgntsys.models.CareerRoadmap;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CareerRoadmapRepository extends JpaRepository<CareerRoadmap, Long> {
    List<CareerRoadmap> findByStudentId(Long studentId);
}
