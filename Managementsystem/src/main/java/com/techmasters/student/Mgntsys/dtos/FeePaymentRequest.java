package com.techmasters.student.Mgntsys.dtos;

public class FeePaymentRequest {

    private Long feeRecordId;
    private Double amountPaid;
    private String paymentMode; // Cash, Card, UPI

    public Long getFeeRecordId() { return feeRecordId; }
    public void setFeeRecordId(Long feeRecordId) { this.feeRecordId = feeRecordId; }

    public Double getAmountPaid() { return amountPaid; }
    public void setAmountPaid(Double amountPaid) { this.amountPaid = amountPaid; }

    public String getPaymentMode() { return paymentMode; }
    public void setPaymentMode(String paymentMode) { this.paymentMode = paymentMode; }
}