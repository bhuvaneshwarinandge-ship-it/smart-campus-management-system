package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.dtos.MessageRequest;
import com.techmasters.student.Mgntsys.models.Message;
import com.techmasters.student.Mgntsys.services.MessageService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final MessageService service;

    public MessageController(MessageService service) {
        this.service = service;
    }

    @PostMapping("/send")
    public Message send(@RequestBody MessageRequest req) {
        return service.send(req);
    }

    @GetMapping("/conversation/{user1}/{user2}")
    public List<Message> conversation(@PathVariable Long user1,
                                      @PathVariable Long user2) {
        return service.getConversation(user1, user2);
    }

    @GetMapping("/inbox/{userId}")
    public List<Message> inbox(@PathVariable Long userId) {
        return service.getInbox(userId);
    }

    @GetMapping("/unread/{userId}")
    public List<Message> unread(@PathVariable Long userId) {
        return service.getUnread(userId);
    }

    @PutMapping("/seen/{id}")
    public Message markSeen(@PathVariable Long id) {
        return service.markSeen(id);
    }
}
