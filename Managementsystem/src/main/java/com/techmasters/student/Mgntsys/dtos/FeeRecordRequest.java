package com.techmasters.student.Mgntsys.dtos;

import java.time.LocalDate;

public class FeeRecordRequest {

    private Long studentId;
    
    // Detailed Fee Structure
    private Double tuitionFee;
    private Double universityFee;
    private Double developmentFee;
    private Double otherFee;
    
    // Totals
    private Double totalAmount;
    private Double amountPaid;
    private Double pendingAmount;
    
    private String status; // Paid, Pending, Partial
    private LocalDate dueDate;
    private String remarks;

    // --- Getters and Setters ---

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
}