package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.models.User;
import com.techmasters.student.Mgntsys.repositories.UserRepository;
import com.techmasters.student.Mgntsys.services.AuthService;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "*")
//@PreAuthorize("hasRole('ADMIN')") // Disable temporarily until login confirmed
public class AdminController {

    private final UserRepository userRepository;
    private final JavaMailSender mailSender;
    private final AuthService authService;

    public AdminController(UserRepository userRepository, JavaMailSender mailSender, AuthService authService) {
        this.userRepository = userRepository;
        this.mailSender = mailSender;
        this.authService = authService;
    }

    @GetMapping("/pending-approvals")
    public List<User> getPendingApprovals() {
        return userRepository.findByApprovedFalse();
    }

    @PutMapping("/approve/{id}")
    public String approveUser(@PathVariable Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setApproved(true);
        userRepository.save(user);

        sendEmailToUser(user.getEmail(), user.getFullName());
        return "User " + user.getFullName() + " approved successfully.";
    }

    @DeleteMapping("/reject/{id}")
    public String rejectUser(@PathVariable Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        userRepository.delete(user);
        sendRejectionEmail(user.getEmail(), user.getFullName());
        return "User " + user.getFullName() + " rejected successfully.";
    }

    private void sendEmailToUser(String toEmail, String fullName) {
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(toEmail);
        mail.setSubject("Account Approved - TechMasters Student Management System");
        mail.setText("Dear " + fullName + ",\n\nYour account has been approved by the Admin.\nYou can now log in.\n\nBest Regards,\nTechMasters Team");
        mailSender.send(mail);
    }

    private void sendRejectionEmail(String toEmail, String fullName) {
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(toEmail);
        mail.setSubject("Account Registration Rejected");
        mail.setText("Dear " + fullName + ",\n\nWe regret to inform you that your registration was not approved.\n\nRegards,\nTechMasters Team");
        mailSender.send(mail);
    }
}
