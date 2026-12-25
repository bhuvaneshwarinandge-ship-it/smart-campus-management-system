package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.dtos.NotificationRequest;
import com.techmasters.student.Mgntsys.models.Notification;
import com.techmasters.student.Mgntsys.services.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@CrossOrigin("*")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Notification create(@RequestBody NotificationRequest req) {
        return service.create(req);
    }

    @GetMapping("/user/{userId}")
    public List<Notification> getUserNotifications(@PathVariable Long userId) {
        return service.getUserNotifications(userId);
    }

    // ✅ NEW: Required to load the specific data into the Edit Form
    @GetMapping("/{id}")
    public Notification getNotificationById(@PathVariable Long id) {
        return service.getNotificationById(id); 
    }

    // ✅ NEW: Required to save the changes from the Edit Form
    @PutMapping("/{id}")
    public Notification updateNotification(@PathVariable Long id, @RequestBody NotificationRequest req) {
        return service.updateNotification(id, req);
    }

    @PutMapping("/read/{id}")
    public Notification markAsRead(@PathVariable Long id) {
        return service.markAsRead(id);
    }

    @PutMapping("/read-all/{userId}")
    public String markAll(@PathVariable Long userId) {
        service.markAllAsRead(userId);
        return "All notifications marked as read for user " + userId;
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Notification " + id + " deleted.";
    }
}