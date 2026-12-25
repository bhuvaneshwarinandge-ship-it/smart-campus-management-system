package com.techmasters.student.Mgntsys.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "fee_records")
public class FeeRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long studentId;

    // --- NEW: Detailed Fee Breakdown (VTU Structure) ---
    private Double tuitionFee = 0.0;
    private Double universityFee = 0.0;    // VTU Consortium/Exam fees
    private Double developmentFee = 0.0;   // Building/Lab Maintenance
    private Double otherFee = 0.0;         // Uniform, ID, etc.

    @Column(nullable = false)
    private Double totalAmount = 0.0;      // Sum of above 4

    // --- NEW: Payment Tracking on the Record ---
    private Double amountPaid = 0.0;
    private Double pendingAmount = 0.0;

    @Column(nullable = false)
    private String status; // Pending, Partial, Paid

    @Column(nullable = false)
    private LocalDate dueDate;

    private String remarks;

    @Column(nullable = false)
    private Boolean active = true;

    // Default Constructor
    public FeeRecord() {}

    // Constructor with new fields
    public FeeRecord(Long id, Long studentId, Double tuitionFee, Double universityFee,
                     Double developmentFee, Double otherFee, Double totalAmount,
                     Double amountPaid, Double pendingAmount, String status,
                     LocalDate dueDate, String remarks, Boolean active) {
        this.id = id;
        this.studentId = studentId;
        this.tuitionFee = tuitionFee;
        this.universityFee = universityFee;
        this.developmentFee = developmentFee;
        this.otherFee = otherFee;
        this.totalAmount = totalAmount;
        this.amountPaid = amountPaid;
        this.pendingAmount = pendingAmount;
        this.status = status;
        this.dueDate = dueDate;
        this.remarks = remarks;
        this.active = active;
    }

    // --- GETTERS & SETTERS ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public Double getTuitionFee() { return tuitionFee; }
    public void setTuitionFee(Double tuitionFee) { this.tuitionFee = tuitionFee; }

    public Double getUniversityFee() { return universityFee; }
    public void setUniversityFee(Double universityFee) { this.universityFee = universityFee; }

    public Double getDevelopmentFee() { return developmentFee; }
    public void setDevelopmentFee(Double developmentFee) { this.developmentFee = developmentFee; }

    public Double getOtherFee() { return otherFee; }
    public void setOtherFee(Double otherFee) { this.otherFee = otherFee; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

    public Double getAmountPaid() { return amountPaid; }
    public void setAmountPaid(Double amountPaid) { this.amountPaid = amountPaid; }

    public Double getPendingAmount() { return pendingAmount; }
    public void setPendingAmount(Double pendingAmount) { this.pendingAmount = pendingAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}