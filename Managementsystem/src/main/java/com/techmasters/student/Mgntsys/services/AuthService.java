package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.config.JwtService;
import com.techmasters.student.Mgntsys.dtos.LoginRequest;
import com.techmasters.student.Mgntsys.dtos.LoginResponse;
import com.techmasters.student.Mgntsys.dtos.RegisterRequest;
import com.techmasters.student.Mgntsys.models.Role;
import com.techmasters.student.Mgntsys.models.User;
import com.techmasters.student.Mgntsys.repositories.RoleRepository;
import com.techmasters.student.Mgntsys.repositories.UserRepository;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final JavaMailSender mailSender;

    public AuthService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService,
                       JavaMailSender mailSender) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.mailSender = mailSender;
    }

    // ... (Existing register and login methods)

    // ✅ Registration
    public User register(RegisterRequest req) {
        Role role = roleRepository.findByName(req.getRoleName())
                .orElseThrow(() -> new RuntimeException("Invalid role"));

        User user = new User();
        user.setFullName(req.getFullName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(role);
        user.setActive(true);

        if ("ROLE_ADMIN".equals(role.getName())) {
            user.setApproved(true);
        } else {
            user.setApproved(false);
            sendApprovalEmail(user);
        }

        return userRepository.save(user);
    }

    // ✅ Login
    public LoginResponse login(LoginRequest req) {
        User user = userRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!Boolean.TRUE.equals(user.getApproved())) {
            throw new RuntimeException("Your account is awaiting admin approval.");
        }

        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtService.generateToken(user);
        return new LoginResponse(token, user.getRole().getName(), user.getId());
    }

    // ✅ NEW: Initiate Password Reset
    public void forgotPassword(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found for password reset."));

        // 1. Generate a unique token
        String token = UUID.randomUUID().toString();
        // 2. Set expiry (e.g., 1 hour from now)
        Instant expiryDate = Instant.now().plus(1, ChronoUnit.HOURS);

        // 3. Save the token and expiry to the user record
        user.setResetToken(token);
        user.setResetTokenExpiry(expiryDate);
        userRepository.save(user);

        // 4. Send the reset link
        sendResetEmail(user, token);
    }

    // ✅ NEW: Send Password Reset Email
    private void sendResetEmail(User user, String token) {
        // NOTE: Replace 'YOUR_FRONTEND_URL' with the actual URL of your frontend
        // where the user can enter a new password along with the token.
        final String frontendUrl = "http://localhost:3000"; 
        String resetLink = frontendUrl + "/reset-password?token=" + token + "&email=" + user.getEmail();

        String subject = "Password Reset Request";
        String message = "Hello " + user.getFullName() + ",\n\n" +
                "You have requested a password reset for your account. " +
                "Please click the link below to reset your password. This link will expire in 1 hour.\n\n" +
                resetLink + "\n\n" +
                "If you did not request a password reset, please ignore this email.\n\n" +
                "Regards,\nTechMasters Student Management System";

        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(user.getEmail()); // Send to the user's email
        mail.setSubject(subject);
        mail.setText(message);

        try {
            mailSender.send(mail);
            System.out.println("✅ Password reset email sent successfully to: " + user.getEmail());
        } catch (Exception e) {
            // It's important to log this error but let the user know the server accepted the request.
            System.out.println("⚠️ Password Reset Email sending failed: " + e.getMessage());
            // If the email fails, we might want to throw a custom exception or just log it.
            // Since the user record was updated, we proceed.
        }
    }

    // ✅ Send approval email to Admin (Existing method)
    private void sendApprovalEmail(User newUser) {
        String subject = "New " + newUser.getRole().getName() + " registration pending approval";
        String message = "Hello Admin,\n\nA new user has registered and is awaiting your approval.\n\n" +
                "Name: " + newUser.getFullName() + "\n" +
                "Email: " + newUser.getEmail() + "\n" +
                "Role: " + newUser.getRole().getName() + "\n\n" +
                "Please log in to your admin dashboard to approve this user.\n\n" +
                "Regards,\nTechMasters Student Management System";

        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo("Techmasterstrainings@gmail.com");
        mail.setSubject(subject);
        mail.setText(message);

        try {
            mailSender.send(mail);
            System.out.println("✅ Approval email sent successfully.");
        } catch (Exception e) {
            System.out.println("⚠️ Email sending failed: " + e.getMessage());
        }
    }
}