package com.domain.repository;

import java.util.List;
import java.util.Optional;

import com.domain.model.Appointment;

public interface AppointmentRepository {
 
	void save(Appointment appointment);
	
	Optional<Appointment> findById(String id);
	
	List<Appointment> findByCustomerId(String customerId);
	
	List<Appointment> findByEmployeeId(String employeeId);
	
	List<Appointment> findAll();
}
