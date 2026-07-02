package com.presentation.menu;

import java.util.List;

import com.application.ApplicationContext;
import com.domain.enums.AppointmentStatus;
import com.domain.exception.ValidationException;
import com.domain.model.Appointment;
import com.domain.model.Employee;
import com.domain.model.Payment;
import com.domain.model.User;
import com.presentation.util.ConsoleIO;
import com.presentation.util.ConsoleUI;

public class EmployeeMenu {
	
	private final ApplicationContext context;
	private final User user;
	private final Runnable onLogout;
	
	public EmployeeMenu(ApplicationContext context,User user) {
		this(context,user,() -> {});
	}
	public EmployeeMenu(ApplicationContext context,User user,Runnable onLogout) {
		this.context = context;
		this.user = user;
		this.onLogout = onLogout;
	}
	
	public boolean run() {
		ConsoleUI.printEmployeeDashboard(user.getFullName());
		int choice = ConsoleIO.readInt(null);
		switch(choice) {
		case 1-> viewProfile();
		case 2 -> viewCalendar();
		case 3-> updateStatus();
		case 0-> onLogout.run();
		default -> ConsoleUI.printWarning("Invalid option. Please try again");
		}
		return choice !=0;
	}
	
	private void viewProfile() {
		ConsoleUI.printSection("View Profile");
		if (!(user instanceof Employee employee)) {
            throw new ValidationException("User is not an employee.");
        }
		ConsoleUI.printRow("EMPLOYEE","Username: "+user.getUserName(),"Password: "+user.getPassword()
		,"Full Name: "+user.getFullName(),"Email: "+user.getEmail(),
		"Phone: "+user.getPhone(),"Salary: "+employee.getMonthlySalary().toString()+" TL");
		
	}
	private void viewCalendar() {
		ConsoleUI.printTableHeader("ID","Status","Time Slot");
		List<Appointment> appointments = context.getAppointmentService()
				.getEmployeeAppointments(user.getId());
		if(appointments.isEmpty()) {
			ConsoleUI.printInfo("Your calendar is empty");
		}
		else {
			appointments.forEach(a->
			ConsoleUI.printRow(a.getId(),a.getStatus().name(),a.getTimeSlot().toString()));
		}
	}
	
	private void updateStatus() {
		ConsoleUI.printSection("Update Appointment Status");
		viewCalendar();
		String appointmentId= ConsoleIO.readLine("Appointment ID");
		ConsoleUI.printInfo("1 = Completed | 2 = No-Show | 3 = Cancelled");
		int statusChoice = ConsoleIO.readInt("Status choice");
		AppointmentStatus target = switch(statusChoice) {
		case 1 -> AppointmentStatus.COMPLETED;
		case 2 -> AppointmentStatus.NO_SHOW;
		case 3 -> AppointmentStatus.CANCELLED;
		default -> throw new ValidationException("Invalid status.");
		};
		context.getAppointmentService().updateStatusByEmployee(user.getId(), appointmentId, target);
	    if(target == AppointmentStatus.COMPLETED) {
	    	Payment pending = context.getPaymentService()
	    			.createPendingPaymentForAppointment(appointmentId);
	    	ConsoleUI.printInfo("Pending payment: "+pending.getId()+" · "+pending.getAmount()+" TRY");
	    }
	    ConsoleUI.printSuccess("Status updated to "+target.name());
	}

}
