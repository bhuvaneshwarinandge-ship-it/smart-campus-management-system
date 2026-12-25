package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.dtos.LoginRequest;
import com.techmasters.student.Mgntsys.dtos.LoginResponse;
import com.techmasters.student.Mgntsys.dtos.RegisterRequest;
import com.techmasters.student.Mgntsys.exceptions.InvalidTokenException;
import com.techmasters.student.Mgntsys.models.User;
import com.techmasters.student.Mgntsys.services.AuthService;
import com.techmasters.student.Mgntsys.services.PasswordResetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;
    private final PasswordResetService passwordResetService;

    // Constructor injection for both services
    public AuthController(AuthService authService, PasswordResetService passwordResetService) {
        this.authService = authService;
        this.passwordResetService = passwordResetService;
    }

    // 1. Public Registration (Students/Faculty)
    @PostMapping("/public/register")
    public User publicRegister(@RequestBody RegisterRequest req) {
        return authService.register(req);
    }

    // 2. Admin Registration (Internal use)
    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest req) {
        return authService.register(req);
    }

    // 3. Login
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest req) {
        return authService.login(req);
    }

    // 4. Forgot Password - Sends the email link
    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestParam("email") String email) {
        authService.forgotPassword(email);
        return ResponseEntity.ok("Password reset link successfully sent to your email.");
    }

    // 5. Reset Password - Updates the password using the token
    // Accepts GET (link clicks) and POST (form submissions) to prevent 500 Method Not Supported errors
    @RequestMapping(value = "/reset-password", method = {RequestMethod.GET, RequestMethod.POST})
    public ResponseEntity<String> resetPassword(@RequestParam String token, @RequestParam String newPassword) {
        
        // Validation
        if (token == null || token.trim().isEmpty()) {
             return new ResponseEntity<>("Reset token is missing.", HttpStatus.BAD_REQUEST);
        }
        if (newPassword == null || newPassword.trim().isEmpty()) {
            return new ResponseEntity<>("New password cannot be empty.", HttpStatus.BAD_REQUEST);
        }

        try {
            passwordResetService.resetPassword(token, newPassword);
            return new ResponseEntity<>("Password reset successful. You can now log in.", HttpStatus.OK);
            
        } catch (InvalidTokenException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
            
        } catch (Exception e) {
            System.err.println("Error during password reset for token: " + token);
            e.printStackTrace();
            return new ResponseEntity<>("An internal error occurred. Please try again later.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}