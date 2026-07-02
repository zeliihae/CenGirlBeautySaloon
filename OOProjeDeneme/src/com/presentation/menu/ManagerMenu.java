package com.presentation.menu;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.application.ApplicationContext;
import com.application.payment.PaymentStrategy;
import com.domain.model.BeautyService;
import com.domain.model.Employee;
import com.domain.model.Payment;
import com.domain.model.User;
import com.domain.valueobject.WorkSchedule;
import com.infrastructure.util.DateTimeUtil;
import com.presentation.util.ConsoleIO;
import com.presentation.util.ConsoleUI;

public class ManagerMenu {
	
	private final ApplicationContext context;
	private final User user;
	private final Runnable onLogout;
	
	 public ManagerMenu(ApplicationContext context, User user) {
	        this(context, user, () -> {});
	    }

	    public ManagerMenu(ApplicationContext context, User user, Runnable onLogout) {
	        this.context = context;
	        this.user = user;
	        this.onLogout = onLogout;
	    }
	    
	    public boolean run() {
	    	ConsoleUI.printManagerDashboard(user.getFullName());
	    	int choice = ConsoleIO.readInt(null);
	    	switch(choice) {
	    	case 1 -> viewProfile();
	    	case 2 -> addService();
            case 3 -> updateService();
            case 4 -> deleteService();
            case 5 -> listServices();
            case 6 -> addEmployee();
            case 7 -> listEmployees();
            case 8 -> setWorkingHours();
            case 9 -> addDayOff();
            case 10 -> paySalary();
            case 0 -> onLogout.run();
            default -> ConsoleUI.printWarning("Invalid option. Please try again.");
	    	}
	    	return choice !=0;
	    }
	    
	    private void viewProfile() {
			ConsoleUI.printSection("View Profile");
			ConsoleUI.printRow("CENGIRL MANAGER","Username: "+user.getUserName(),
			"Full Name: "+user.getFullName(),"Email: "+user.getEmail(),
			"Phone: "+user.getPhone());	
		}
	    
	    private void addService() {
	    	ConsoleUI.printSection("Add Service");
	    	String name = ConsoleIO.readLine("Service name");
	    	int duration = ConsoleIO.readInt("Duration (minutes)");
	    	BigDecimal price = ConsoleIO.readBigDecimal("Price (TRY)");
	    	BeautyService service = context.getManagerService()
	    			.addService(user.getId(), name, duration, price);
	    	ConsoleUI.printSuccess("Service added: "+service.getId());
	    }
	    
	    private void updateService() {
	    	ConsoleUI.printSection("Update Service");
	    	listServices();
	    	String id = ConsoleIO.readLine("Service ID");
	    	String name = ConsoleIO.readLine("New name");
	    	int duration = ConsoleIO.readInt("New duration (minutes)");
	    	BigDecimal price = ConsoleIO.readBigDecimal("New price (TRY)");
	    	context.getManagerService().updateService(user.getId(), id, name, duration, price);
	    	ConsoleUI.printSuccess("Service updated.");
	    }
	    
	    private void deleteService() {
	    	ConsoleUI.printSection("Delete Service");
	    	listServices();
	    	String id = ConsoleIO.readLine("Service ID to delete");
	    	context.getManagerService().deleteService(user.getId(), id);
	    	ConsoleUI.printSuccess("Service deleted");
	    }
	    
	    private void listServices() {
	    	ConsoleUI.printTableHeader("ID","Service","Details");
	    	context.getManagerService().listServices()
	    	.forEach(s -> ConsoleUI.printRow(s.getId(),s.getName(),s.getDurationMinutes()+" min · "+s.getPrice()+" TRY"));
	    }
	      
	    private void addEmployee() {
	    	ConsoleUI.printSection("Add Employee");
	    	String username = ConsoleIO.readLine("Username");
	        String password = ConsoleIO.readLine("Password");
	        String fullName = ConsoleIO.readLine("Full name");
	        String email = ConsoleIO.readEmail(true);
	        String phone = ConsoleIO.readPhone(true);
	        BigDecimal salary = ConsoleIO.readBigDecimal("Monthly salary (TRY)");
	        WorkSchedule schedule = new WorkSchedule();
	        for(DayOfWeek day : DayOfWeek.values()) {
	        	if(day != DayOfWeek.SUNDAY) {
	        		schedule.setWorkingHours(day, LocalTime.of(9, 0), LocalTime.of(18, 0));
	        	}
	        }
	        Employee employee = context.getManagerService().addEmployee(
	        		user.getId(), username, password, fullName, email, phone, salary, schedule);
	        ConsoleUI.printSuccess("Employee added: "+employee.getId());
	    }
	    
	    private void listEmployees() {
	    	ConsoleUI.printTableHeader("ID","Name","Salary");
	    	context.getManagerService().listEmployees()
	    	.forEach(e -> ConsoleUI.printRow(e.getId(),e.getFullName(),
	    			e.getMonthlySalary() + " TRY"));
	    }
	    
	    private void setWorkingHours() {
	    	ConsoleUI.printSection("Set Working Hours");
	    	listEmployees();
	    	String employeeId=ConsoleIO.readLine("Employee ID");
	    	int dayNum = ConsoleIO.readInt("Day (1=Mon ... 7=Sun)");
	    	LocalTime open = LocalTime.parse(ConsoleIO.readLine("Open (HH:mm)"));
	    	LocalTime close = LocalTime.parse(ConsoleIO.readLine("Close (HH:mm)"));
	    	context.getManagerService().setWorkingHours(user.getId(), employeeId, DayOfWeek.of(dayNum), open, close);
	    	ConsoleUI.printSuccess("Working hours updated");
	    }
	    
	    private void addDayOff() {
	    	ConsoleUI.printSection("Add Day Off");
	    	listEmployees();
	    	String employeeId = ConsoleIO.readLine("Employee ID");
	    	LocalDate date = DateTimeUtil.parseDate(ConsoleIO.readLine("Day off (yyyy-MM-dd)"));
	    	context.getManagerService().addDayOff(user.getId(), employeeId, date);
	    	ConsoleUI.printSuccess("Day off recorded.");
	    }
	    
	    private void paySalary() {
	    	ConsoleUI.printSection("Pay Salary");
	        listEmployees();
	        String employeeId= ConsoleIO.readLine("Employee ID");
	        printPaymentMethods();
	        int method = ConsoleIO.readInt("Payment method");
	        Payment payment = context.getPaymentService().paySalary(user.getId(), employeeId, method);
	        ConsoleUI.printSuccess("Salary payment: "+payment.getStatus());
	    }
	    
	    private void printPaymentMethods() {
	    	ConsoleUI.printSection("Payment Methods");
	    	List<PaymentStrategy> strategies = context.getPaymentService().getAvailableStrategies();
	    	for(int i = 0; i < strategies.size();i++) {
	    		ConsoleUI.printRow(String.valueOf(i+1),strategies.get(i).getName());
	    	}
	    }    
}
