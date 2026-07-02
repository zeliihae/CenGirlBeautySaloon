package com.domain.repository;

import java.util.List;
import java.util.Optional;

import com.domain.model.Payment;

public interface PaymentRepository {
	
	void save(Payment payment);
	
	Optional<Payment> findById(String id);
	
	List<Payment> findByReferenceId(String referenceId);
	
	List<Payment> findAll();
}
