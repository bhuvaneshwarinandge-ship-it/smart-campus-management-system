package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.models.DiscussionMessage;
import com.techmasters.student.Mgntsys.repositories.DiscussionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DiscussionService {

    private final DiscussionRepository discussionRepo;

    public DiscussionService(DiscussionRepository discussionRepo) {
        this.discussionRepo = discussionRepo;
    }

    public DiscussionMessage postMessage(DiscussionMessage msg) {
        return discussionRepo.save(msg);
    }

    public List<DiscussionMessage> getMessagesByClass(Long classId) {
        return discussionRepo.findByClassIdAndActiveTrueOrderByTimestampAsc(classId);
    }

    public void deleteMessage(Long id) {
        DiscussionMessage msg = discussionRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found"));
        msg.setActive(false);
        discussionRepo.save(msg);
    }
}
