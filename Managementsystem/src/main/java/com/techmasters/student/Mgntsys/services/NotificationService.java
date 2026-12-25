package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.dtos.NotificationRequest;
import com.techmasters.student.Mgntsys.exceptions.ResourceNotFoundException;
import com.techmasters.student.Mgntsys.models.Notification;
import com.techmasters.student.Mgntsys.repositories.NotificationRepository;
import com.techmasters.student.Mgntsys.repositories.UserRepository;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository repo;
    private final UserRepository userRepository;
    private final JavaMailSender mailSender;

    public NotificationService(NotificationRepository repo, UserRepository userRepository, JavaMailSender mailSender) {
        this.repo = repo;
        this.userRepository = userRepository;
        this.mailSender = mailSender;
    }

    // CREATE Notification + Email
    public Notification create(NotificationRequest req) {
        Notification n = new Notification();
        n.setUserId(req.getUserId()); // Ensure your DTO has this field, or logic to handle 'ALL'
        n.setTitle(req.getTitle());
        n.setMessage(req.getMessage());
        n.setType(req.getType());
        n.setReadStatus(false);
        n.setCreatedAt(LocalDateTime.now()); 

        Notification saved = repo.save(n);

        // Send email notification if user exists
        if (req.getUserId() != null) {
            userRepository.findById(req.getUserId()).ifPresent(user -> {
                sendNotificationEmail(user.getEmail(), n.getTitle(), n.getMessage());
            });
        }

        return saved;
    }

    private void sendNotificationEmail(String toEmail, String subject, String message) {
        try {
            SimpleMailMessage mail = new SimpleMailMessage();
            mail.setTo(toEmail);
            mail.setSubject(subject);
            mail.setText(message + "\n\nLogin to the portal for more details.");
            mailSender.send(mail);
        } catch (Exception e) {
            System.out.println("⚠ Email sending failed to " + toEmail + ": " + e.getMessage());
        }
    }

    // LIST user notifications
    public List<Notification> getUserNotifications(Long userId) {
        return repo.findByUserIdOrderByCreatedAtDesc(userId);
    }

    // ✅ NEW: Get Single Notification (Required for Edit Form)
    public Notification getNotificationById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found with id: " + id));
    }

    // ✅ NEW: Update Notification (Required for Edit Save)
    public Notification updateNotification(Long id, NotificationRequest req) {
        Notification existing = getNotificationById(id); // Reuse method above to check existence

        // Update fields
        existing.setTitle(req.getTitle());
        existing.setMessage(req.getMessage());
        existing.setType(req.getType());
        
        // Note: We usually preserve original 'createdAt' and 'userId' during edits
        
        return repo.save(existing);
    }

    // Mark a notification as READ
    public Notification markAsRead(Long id) {
        Notification n = getNotificationById(id); // Reuse helper
        n.setReadStatus(true);
        return repo.save(n);
    }

    // Mark ALL notifications of user as read
    public void markAllAsRead(Long userId) {
        List<Notification> list = repo.findByUserIdAndReadStatus(userId, false);
        for (Notification n : list) {
            n.setReadStatus(true);
        }
        repo.saveAll(list);
    }

    // DELETE notification
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Notification not found: " + id);
        }
        repo.deleteById(id);
    }
}