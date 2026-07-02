package com.application.service;

import java.util.ArrayList;
import java.util.List;

import com.domain.model.Appointment;
import com.domain.observer.AppointmentObserver;


public class NotificationService implements AppointmentObserver{
	
	private final List<String> notificationLog = new ArrayList<>();
	
	@Override 
	public void onAppointmentCreated(Appointment appointment) {
		String message ="[NOTIFICATION] Booking confirmed for appointment " + appointment.getId()
        + " | customer=" + appointment.getCustomerId()
        + ", employee=" + appointment.getEmployeeId()
        + ", slot=" + appointment.getTimeSlot();
		notificationLog.add(message);
		System.out.println(message);
	}
	
	@Override
	public void onAppointmentCancelled(Appointment appointment) {
		String message = "[NOTIFICATION] Appointment " + appointment.getId()
        + " cancelled. Slot released: " + appointment.getTimeSlot();
		notificationLog.add(message);
		System.out.println(message);
	}

	public List<String> getNotificationLog(){
		return List.copyOf(notificationLog);
	}
}
