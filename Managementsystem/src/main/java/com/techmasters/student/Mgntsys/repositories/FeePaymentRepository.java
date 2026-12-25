package com.techmasters.student.Mgntsys.repositories;

import com.techmasters.student.Mgntsys.models.FeePayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeePaymentRepository extends JpaRepository<FeePayment, Long> {

    List<FeePayment> findByFeeRecordId(Long feeRecordId);
}
