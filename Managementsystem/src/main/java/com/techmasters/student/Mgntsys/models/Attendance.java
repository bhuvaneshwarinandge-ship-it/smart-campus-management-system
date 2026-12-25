package com.techmasters.student.Mgntsys.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "attendance")
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Student ID this attendance belongs to
    @Column(nullable = false)
    private Long studentId;

    // Date of attendance
    @Column(nullable = false)
    private LocalDate date;

    // Present / Absent / Late
    @Column(nullable = false)
    private String status;

    // Optional remarks
    private String remarks;

    private Boolean active = true;

    public Attendance() {}

    public Attendance(Long studentId, LocalDate date, String status, String remarks, Boolean active) {
        this.studentId = studentId;
        this.date = date;
        this.status = status;
        this.remarks = remarks;
        this.active = active;
    }

    // === GETTERS & SETTERS ===
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }

    public boolean getPresent() {
        // Returns true only if status is exactly "Present" (case-insensitive)
        return this.status != null && this.status.equalsIgnoreCase("Present");
    }
}
