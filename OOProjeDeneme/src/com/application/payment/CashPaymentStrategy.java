package com.application.payment;

import com.domain.model.Payment;

public class CashPaymentStrategy implements PaymentStrategy{
	
	@Override
	public String getName() {
		return "Cash";
	}

	@Override
	public boolean process(Payment payment) {
		return true;
	}
}
