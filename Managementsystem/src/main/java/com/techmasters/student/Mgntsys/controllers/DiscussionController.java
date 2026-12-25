package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.DiscussionMessage;
import com.techmasters.student.Mgntsys.services.DiscussionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/discussions")
public class DiscussionController {

    private final DiscussionService service;

    public DiscussionController(DiscussionService service) {
        this.service = service;
    }

    @PostMapping("/post")
    public DiscussionMessage postMessage(@RequestBody DiscussionMessage msg) {
        return service.postMessage(msg);
    }

    @GetMapping("/class/{classId}")
    public List<DiscussionMessage> getByClass(@PathVariable Long classId) {
        return service.getMessagesByClass(classId);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteMessage(id);
        return "Message deleted successfully.";
    }
}
