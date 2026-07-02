package com.domain.exception;

import com.domain.enums.AppointmentStatus;
import com.domain.enums.PaymentStatus;

public class InvalidStateTransitionException extends DomainException{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1605367043393520377L;
	public InvalidStateTransitionException(String entity,String from,String to) {
		super("Invalid "+entity + " transition: "+from+" -> "+to);
		
	}
	public static InvalidStateTransitionException forAppointment(AppointmentStatus from , AppointmentStatus to) 
	{
		return new InvalidStateTransitionException("appointment",from.name(),to.name());
	}
	public static InvalidStateTransitionException forPayment(PaymentStatus from, PaymentStatus to)
	{
		return new InvalidStateTransitionException("payment",from.name(),to.name());
		
	}
}
