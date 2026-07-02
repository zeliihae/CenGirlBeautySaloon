package com.domain.factory;

import java.math.BigDecimal;

import com.domain.enums.UserRole;
import com.domain.model.Customer;
import com.domain.model.Employee;
import com.domain.model.Manager;
import com.domain.model.User;
import com.domain.valueobject.WorkSchedule;

public final class UserFactory {
	
	private UserFactory() {
		
	}
	
	public static User create(UserRole role , String id, String username, String password,
			String fullName , String email, String phone,
			WorkSchedule schedule, BigDecimal salary) {
		return switch(role) {
	    case CUSTOMER -> new Customer(id,username,password,fullName,email,phone);
		case EMPLOYEE -> new Employee(id,username,password,fullName,email,phone,schedule,salary);
		case MANAGER -> new Manager(id,username,password,fullName,email,phone);
		};
	}

}
