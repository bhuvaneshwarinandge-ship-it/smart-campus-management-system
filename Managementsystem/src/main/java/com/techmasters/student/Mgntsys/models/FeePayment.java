package com.techmasters.student.Mgntsys.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "fee_payments")
public class FeePayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long feeRecordId; // Links back to the main FeeRecord

    @Column(nullable = false)
    private Double amountPaid;

    @Column(nullable = false)
    private LocalDateTime paymentTime;

    private String paymentMode; // CASH, CARD, ONLINE, UPI

    public FeePayment() {}

    public FeePayment(Long id, Long feeRecordId, Double amountPaid,
                      LocalDateTime paymentTime, String paymentMode) {
        this.id = id;
        this.feeRecordId = feeRecordId;
        this.amountPaid = amountPaid;
        this.paymentTime = paymentTime;
        this.paymentMode = paymentMode;
    }

    // GETTERS & SETTERS (Standard)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getFeeRecordId() { return feeRecordId; }
    public void setFeeRecordId(Long feeRecordId) { this.feeRecordId = feeRecordId; }

    public Double getAmountPaid() { return amountPaid; }
    public void setAmountPaid(Double amountPaid) { this.amountPaid = amountPaid; }

    public LocalDateTime getPaymentTime() { return paymentTime; }
    public void setPaymentTime(LocalDateTime paymentTime) { this.paymentTime = paymentTime; }

    public String getPaymentMode() { return paymentMode; }
    public void setPaymentMode(String paymentMode) { this.paymentMode = paymentMode; }
}