package com.application.service;

import java.math.BigDecimal;

import com.domain.enums.UserRole;
import com.domain.exception.AuthenticationException;
import com.domain.exception.ValidationException;
import com.domain.factory.UserFactory;
import com.domain.model.User;
import com.domain.repository.UserRepository;
import com.domain.valueobject.WorkSchedule;
import com.infrastructure.util.IdGenerator;
import com.infrastructure.util.InputValidator;

public class AuthService {

	public static final int LOCK_THRESHOLD = 3;
	
	private final UserRepository userRepository;
	
	public AuthService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	public User registerCustomer(String username,String password,String fullName,
			String email, String phone) {
		return register(UserRole.CUSTOMER,username,password,fullName,email,phone,null,null);
	}
	
	public User register(UserRole role ,String username,String password,String fullName,
			String email,String phone, WorkSchedule schedule,BigDecimal salary) {
		if(userRepository.existsByUsername(username)) {
			throw new ValidationException("Username already exists");
		}
		InputValidator.validateEmail(email);
		String normalizedPhone = InputValidator.validateAndNormalizePhone(phone);
		User user = UserFactory.create(role, IdGenerator.next("USR"), username, password,
				fullName, email.trim(), normalizedPhone, schedule, salary);
		userRepository.save(user);
		return user;
	}
	
	public User login(String username,String password) {
		User user = userRepository.findByUsername(username)
				.orElseThrow(() -> new AuthenticationException("Invalid username or password"));
		if(user.isLocked()) {
			throw new AuthenticationException("Account locked due to failed login attempts.");	
		}
		if(!user.verifyPassword(password)) {
			user.registerFailedLogin(LOCK_THRESHOLD);
			throw new AuthenticationException("Invalid username or password");
		}
		user.resetFailedLogins();
		return user;
	}
}
