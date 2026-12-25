package com.techmasters.student.Mgntsys.models;

import java.time.Instant;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    @Column(unique = true, nullable = false)
    private String email;

    private String password; // jwt tokens 

    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role role;

    private Boolean active = true;

    // ✅ Field for Admin Approval
    private Boolean approved = false;
    
    // 🔑 Fields for Password Reset
    @Column(unique = true)
    private String resetToken;

    private Instant resetTokenExpiry;

    public User() {}

    // Updated all-args constructor including the new reset fields
    public User(String fullName, String email, String password, Role role, Boolean active, Boolean approved, String resetToken, Instant resetTokenExpiry) {
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.role = role;
        this.active = active;
        this.approved = approved;
        this.resetToken = resetToken;
        this.resetTokenExpiry = resetTokenExpiry;
    }

    // --- Getters and Setters for Existing Fields ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }

    public Boolean getApproved() { return approved; }
    public void setApproved(Boolean approved) { this.approved = approved; }
    
    // --- Getters and Setters for Password Reset Fields ---

    public String getResetToken() {
        return resetToken;
    }

	public void setResetToken(String token) {
		this.resetToken = token;
	}

    public Instant getResetTokenExpiry() {
        return resetTokenExpiry;
    }

	public void setResetTokenExpiry(Instant expiryDate) {
		this.resetTokenExpiry = expiryDate;
	}
}