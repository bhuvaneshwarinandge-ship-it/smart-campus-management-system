package com.techmasters.student.Mgntsys.repositories;

import com.techmasters.student.Mgntsys.models.DiscussionMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DiscussionRepository extends JpaRepository<DiscussionMessage, Long> {
    List<DiscussionMessage> findByClassIdAndActiveTrueOrderByTimestampAsc(Long classId);
}
