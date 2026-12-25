package com.techmasters.student.Mgntsys.models;

import jakarta.persistence.*;

@Entity
@Table(name = "parents")
public class Parent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    private String phone;

    private String address;

    private String relationship; // Mother / Father / Guardian

    @Column(nullable = false)
    private Long studentId; // Linked student

    private Boolean active = true;

    public Parent() {}

    public Parent(Long id, String fullName, String email, String phone,
                  String address, String relationship, Long studentId, Boolean active) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.relationship = relationship;
        this.studentId = studentId;
        this.active = active;
    }

    // === GETTERS & SETTERS ===

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getRelationship() { return relationship; }
    public void setRelationship(String relationship) { this.relationship = relationship; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}
