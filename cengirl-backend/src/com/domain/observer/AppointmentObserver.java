package com.domain.observer;

import com.domain.model.Appointment;

public interface AppointmentObserver {
	
	void onAppointmentCreated(Appointment appointment);
	
	void onAppointmentCancelled(Appointment appointment);

}
