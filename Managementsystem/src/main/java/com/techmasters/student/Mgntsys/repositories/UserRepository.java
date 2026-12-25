package com.techmasters.student.Mgntsys.repositories;

import com.techmasters.student.Mgntsys.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    
    List<User> findByApprovedFalse();
    
    // Custom finder method required by the PasswordResetService
    Optional<User> findByResetToken(String resetToken);

}
