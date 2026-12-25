package com.techmasters.student.Mgntsys.repositories;

import com.techmasters.student.Mgntsys.models.ClassPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ClassPostRepository extends JpaRepository<ClassPost, Long> {
    List<ClassPost> findByClassIdOrderByCreatedAtDesc(Long classId);
}
