package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.exceptions.InvalidTokenException;
import com.techmasters.student.Mgntsys.models.User;
import com.techmasters.student.Mgntsys.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;

@Service
public class PasswordResetService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Assuming PasswordEncoder is injected (configured in a SecurityConfig class)
    public PasswordResetService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Finds the user by the given token, validates it, resets the password, and cleans up the token fields.
     * @param token The reset token from the URL.
     * @param newPassword The new plain text password.
     * @throws InvalidTokenException if the token is invalid or expired.
     */
    @Transactional
    public void resetPassword(String token, String newPassword) throws InvalidTokenException {
        // 1. Find user by reset token
        Optional<User> userOptional = userRepository.findByResetToken(token);

        if (userOptional.isEmpty()) {
            throw new InvalidTokenException("Password reset token is invalid or user does not exist.");
        }

        User user = userOptional.get();
        Instant now = Instant.now();

        // 2. Validate token expiry
        if (user.getResetTokenExpiry() == null || user.getResetTokenExpiry().isBefore(now)) {
            // Clean up expired token to prevent future attempts
            user.setResetToken(null);
            user.setResetTokenExpiry(null);
            userRepository.save(user); 
            
            throw new InvalidTokenException("Password reset token has expired.");
        }

        // 3. Encode and set the new password
        String hashedPassword = passwordEncoder.encode(newPassword);
        user.setPassword(hashedPassword);

        // 4. Clear the reset token fields after a successful reset
        user.setResetToken(null);
        user.setResetTokenExpiry(null);

        // 5. Save the updated user to the database
        userRepository.save(user);
    }
}