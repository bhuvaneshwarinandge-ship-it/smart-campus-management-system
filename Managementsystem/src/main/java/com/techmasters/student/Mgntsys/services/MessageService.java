package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.dtos.MessageRequest;
import com.techmasters.student.Mgntsys.exceptions.ResourceNotFoundException;
import com.techmasters.student.Mgntsys.models.Message;
import com.techmasters.student.Mgntsys.repositories.MessageRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {

    private final MessageRepository repo;

    public MessageService(MessageRepository repo) {
        this.repo = repo;
    }

    // SEND MESSAGE
    public Message send(MessageRequest req) {
        Message m = new Message();
        m.setSenderId(req.getSenderId());
        m.setReceiverId(req.getReceiverId());
        m.setSenderRole(req.getSenderRole());
        m.setReceiverRole(req.getReceiverRole());
        m.setContent(req.getContent());
        m.setSeen(false);

        return repo.save(m);
    }

    // Get conversation between two users
    public List<Message> getConversation(Long user1, Long user2) {
        return repo.findBySenderIdAndReceiverIdOrderBySentAtAsc(user1, user2);
    }

    // Get inbox of user
    public List<Message> getInbox(Long receiverId) {
        return repo.findByReceiverIdOrderBySentAtDesc(receiverId);
    }

    // Unread messages
    public List<Message> getUnread(Long receiverId) {
        return repo.findByReceiverIdAndSeen(receiverId, false);
    }

    // Mark message as seen
    public Message markSeen(Long id) {
        Message m = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Message not found: " + id));

        m.setSeen(true);
        return repo.save(m);
    }
}
