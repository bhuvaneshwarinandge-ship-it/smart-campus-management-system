package com.techmasters.student.Mgntsys.services;

import com.techmasters.student.Mgntsys.dtos.FeeRecordRequest;
import com.techmasters.student.Mgntsys.dtos.FeePaymentRequest;
import com.techmasters.student.Mgntsys.exceptions.ResourceNotFoundException;
import com.techmasters.student.Mgntsys.models.FeeRecord;
import com.techmasters.student.Mgntsys.models.FeePayment;
import com.techmasters.student.Mgntsys.repositories.FeeRecordRepository;
import com.techmasters.student.Mgntsys.repositories.FeePaymentRepository;

import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class FeeService {

    private final FeeRecordRepository feeRecordRepository;
    private final FeePaymentRepository feePaymentRepository;

    public FeeService(FeeRecordRepository feeRecordRepository,
                      FeePaymentRepository feePaymentRepository) {
        this.feeRecordRepository = feeRecordRepository;
        this.feePaymentRepository = feePaymentRepository;
    }

    // --- CREATE FEE RECORD (Detailed) ---
    public FeeRecord createFeeRecord(FeeRecordRequest req) {
        FeeRecord fr = new FeeRecord();

        fr.setStudentId(req.getStudentId());
        
        // Map Breakdown
        fr.setTuitionFee(req.getTuitionFee());
        fr.setUniversityFee(req.getUniversityFee());
        fr.setDevelopmentFee(req.getDevelopmentFee());
        fr.setOtherFee(req.getOtherFee());

        // Map Totals
        fr.setTotalAmount(req.getTotalAmount());
        fr.setAmountPaid(req.getAmountPaid());
        fr.setPendingAmount(req.getPendingAmount());
        
        fr.setDueDate(req.getDueDate());
        fr.setRemarks(req.getRemarks());
        fr.setStatus(req.getStatus()); // Uses status calculated by Frontend
        fr.setActive(true);

        return feeRecordRepository.save(fr);
    }

    // --- UPDATE FEE RECORD (Required for Edit) ---
    public FeeRecord updateFeeRecord(Long id, FeeRecordRequest req) {
        FeeRecord fr = getRecord(id);

        // Update amounts
        fr.setTuitionFee(req.getTuitionFee());
        fr.setUniversityFee(req.getUniversityFee());
        fr.setDevelopmentFee(req.getDevelopmentFee());
        fr.setOtherFee(req.getOtherFee());
        
        fr.setTotalAmount(req.getTotalAmount());
        fr.setAmountPaid(req.getAmountPaid());
        fr.setPendingAmount(req.getPendingAmount());
        fr.setStatus(req.getStatus());
        fr.setDueDate(req.getDueDate());

        return feeRecordRepository.save(fr);
    }

    // --- PAY FEE (Incremental Payment) ---
    public FeePayment payFee(FeePaymentRequest req) {
        FeeRecord fr = getRecord(req.getFeeRecordId());

        // 1. Create Transaction Log
        FeePayment payment = new FeePayment();
        payment.setFeeRecordId(req.getFeeRecordId());
        payment.setAmountPaid(req.getAmountPaid());
        payment.setPaymentMode(req.getPaymentMode());
        payment.setPaymentTime(LocalDateTime.now());
        feePaymentRepository.save(payment);

        // 2. Update Main Record Totals
        Double currentPaid = fr.getAmountPaid() == null ? 0.0 : fr.getAmountPaid();
        Double newPaidTotal = currentPaid + req.getAmountPaid();
        
        fr.setAmountPaid(newPaidTotal);
        
        // Recalculate Pending
        Double pending = fr.getTotalAmount() - newPaidTotal;
        fr.setPendingAmount(pending > 0 ? pending : 0.0);

        // Update Status automatically
        if (pending <= 0) {
            fr.setStatus("Paid");
        } else {
            fr.setStatus("Partial");
        }

        feeRecordRepository.save(fr);

        return payment;
    }

    // --- STANDARD GETTERS ---
    public FeeRecord getRecord(Long id) {
        return feeRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Fee record not found: " + id));
    }

    public List<FeeRecord> getByStudent(Long studentId) {
        return feeRecordRepository.findByStudentId(studentId);
    }

    public List<FeePayment> getPayments(Long feeRecordId) {
        return feePaymentRepository.findByFeeRecordId(feeRecordId);
    }

    public List<FeeRecord> getAll() {
        return feeRecordRepository.findAll();
    }

    // --- DELETE ---
    public void delete(Long id) {
        FeeRecord fr = getRecord(id);
        fr.setActive(false); // Soft Delete
        feeRecordRepository.save(fr);
    }
}