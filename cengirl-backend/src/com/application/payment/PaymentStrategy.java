package com.application.payment;

import com.domain.model.Payment;

public interface PaymentStrategy {
	
	String getName();
	
	boolean process(Payment payment);

}
