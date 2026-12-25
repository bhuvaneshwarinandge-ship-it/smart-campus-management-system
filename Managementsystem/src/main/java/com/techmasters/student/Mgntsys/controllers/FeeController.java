package com.techmasters.student.Mgntsys.controllers;

import com.techmasters.student.Mgntsys.dtos.FeeRecordRequest;
import com.techmasters.student.Mgntsys.dtos.FeePaymentRequest;
import com.techmasters.student.Mgntsys.models.FeeRecord;
import com.techmasters.student.Mgntsys.models.FeePayment;
import com.techmasters.student.Mgntsys.services.FeeService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/fees")
@CrossOrigin(origins = "http://localhost:3000")
public class FeeController {

    private final FeeService feeService;

    public FeeController(FeeService feeService) {
        this.feeService = feeService;
    }

    @PostMapping("/create")
    public FeeRecord create(@RequestBody FeeRecordRequest req) {
        return feeService.createFeeRecord(req);
    }

    // ✅ ADDED: This handles the Edit Form (PUT request)
    @PutMapping("/update/{id}")
    public FeeRecord update(@PathVariable Long id, @RequestBody FeeRecordRequest req) {
        return feeService.updateFeeRecord(id, req);
    }

    @PostMapping("/pay")
    public FeePayment pay(@RequestBody FeePaymentRequest req) {
        return feeService.payFee(req);
    }

    @GetMapping("/{id}")
    public FeeRecord get(@PathVariable Long id) {
        return feeService.getRecord(id);
    }

    @GetMapping("/student/{id}")
    public List<FeeRecord> getByStudent(@PathVariable Long id) {
        return feeService.getByStudent(id);
    }

    // Note: If you implement security later, use Principal to get "my-fees"
    @GetMapping("/all")
    public List<FeeRecord> all() {
        return feeService.getAll();
    }
    
    @GetMapping("/payments/{feeId}")
    public List<FeePayment> getPayments(@PathVariable Long feeId) {
        return feeService.getPayments(feeId);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        feeService.delete(id);
    }
}