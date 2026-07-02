package com.application;

import com.domain.repository.UserRepository;
import com.application.service.AppointmentService;
import com.application.service.AuthService;
import com.application.service.ManagerService;
import com.application.service.NotificationService;
import com.application.service.PaymentService;
import com.application.service.UserProfileService;
import com.domain.repository.AppointmentRepository;
import com.domain.repository.BeautyServiceRepository;
import com.domain.repository.PaymentRepository;
import com.infrastructure.repository.InMemoryAppointmentRepository;
import com.infrastructure.repository.InMemoryBeautyServiceRepository;
import com.infrastructure.repository.InMemoryPaymentRepository;
import com.infrastructure.repository.InMemoryUserRepository;

public final class ApplicationContext {

	private final UserRepository userRepository = new InMemoryUserRepository();
	private final AppointmentRepository appointmentRepository = new InMemoryAppointmentRepository();
	private final BeautyServiceRepository beautyServiceRepository = new InMemoryBeautyServiceRepository();
	private final PaymentRepository paymentRepository = new InMemoryPaymentRepository();
	
	private final NotificationService notificationService = new NotificationService();
	private final AuthService authService = new AuthService(userRepository);
	private final UserProfileService userProfileService = new UserProfileService(userRepository);
	private final AppointmentService appointmentService = new AppointmentService(
			appointmentRepository,beautyServiceRepository,userRepository,notificationService);
	private final PaymentService paymentService = new PaymentService(
			paymentRepository,appointmentRepository,beautyServiceRepository,userRepository);
	private final ManagerService managerService = new ManagerService(
			userRepository,beautyServiceRepository,authService);
	
	public ApplicationContext() {
		SampleDataBootstrap.seed(this);
	}
	
	public AuthService getAuthService() {
		return authService;
	}
	
	public UserProfileService getUserProfileService() {
		return userProfileService;
	}
	
	public AppointmentService getAppointmentService() {
		return appointmentService;
	}
	
	public PaymentService getPaymentService() {
		return paymentService;
	}
	
	public ManagerService getManagerService() {
		return managerService;
	}
	
	public UserRepository getUserRepository() {
		return userRepository;
	}
	
	public BeautyServiceRepository getBeautyServiceRepository() {
		return beautyServiceRepository;
	}
}
