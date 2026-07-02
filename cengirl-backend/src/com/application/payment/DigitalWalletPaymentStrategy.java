package com.application.payment;

import com.domain.model.Payment;

public class DigitalWalletPaymentStrategy implements PaymentStrategy {

	@Override
	public String getName() {
		return "Digital Wallet";
	}

	@Override
	public boolean process(Payment payment) {
		return payment.getAmount().signum() > 0;
	}

}
