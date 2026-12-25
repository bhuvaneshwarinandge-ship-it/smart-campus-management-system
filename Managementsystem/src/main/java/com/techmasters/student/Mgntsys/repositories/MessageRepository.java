package com.techmasters.student.Mgntsys.repositories;

import com.techmasters.student.Mgntsys.models.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {

    List<Message> findBySenderIdAndReceiverIdOrderBySentAtAsc(Long senderId, Long receiverId);

    List<Message> findByReceiverIdAndSeen(Long receiverId, Boolean seen);

    List<Message> findByReceiverIdOrderBySentAtDesc(Long receiverId);
}
