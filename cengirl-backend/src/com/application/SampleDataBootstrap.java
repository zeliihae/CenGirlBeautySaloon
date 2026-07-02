package com.application;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalTime;

import com.domain.enums.UserRole;
import com.domain.factory.UserFactory;
import com.domain.model.BeautyService;
import com.domain.model.Employee;
import com.domain.valueobject.WorkSchedule;
import com.infrastructure.util.IdGenerator;
import com.infrastructure.util.InputValidator;

final class SampleDataBootstrap {

	private SampleDataBootstrap() {
	}

	static void seed(ApplicationContext context) {
		WorkSchedule schedule = new WorkSchedule();
		for (DayOfWeek day : DayOfWeek.values()) {
			if (day != DayOfWeek.SUNDAY) {
				schedule.setWorkingHours(day, LocalTime.of(9, 0), LocalTime.of(18, 0));
			}
		}

		context.getUserRepository()
				.save(UserFactory.create(UserRole.MANAGER, IdGenerator.next("USR"), "manager", "1234", "Salon Manager",
						"manager@cengirl.com", InputValidator.validateAndNormalizePhone("0532 000 00 01"), null, null));
		Employee emp1 = (Employee)UserFactory.create(UserRole.EMPLOYEE, IdGenerator.next("USR"), 
				"sengul","1234","Şengül Akkaya","sengul@cengirl.com",
				InputValidator.validateAndNormalizePhone("0532 111 00 01"), schedule,
				BigDecimal.valueOf(25000));
		
		Employee emp2 = (Employee)UserFactory.create(UserRole.EMPLOYEE, IdGenerator.next("USR"),
				"zeliha", "1234", "Zeliha Erdoğan","zeliha@cengirl.com",
				InputValidator.validateAndNormalizePhone("0532 111 00 02"), schedule,
				BigDecimal.valueOf(25000));
		Employee emp3 = (Employee)UserFactory.create(UserRole.EMPLOYEE, IdGenerator.next("USR"),
				"arzu", "1234", "Arzu Hamdioğlu","arzu@cengirl.com",
				InputValidator.validateAndNormalizePhone("0532 111 00 03"), schedule,
				BigDecimal.valueOf(25000));
		context.getUserRepository().save(emp1);
		context.getUserRepository().save(emp2);
		context.getUserRepository().save(emp3);
		
		context.getAuthService().registerCustomer("semih", "1234",
				"Semih Utku","semih@mail.com", "0532 222 00 01");
		
		context.getBeautyServiceRepository().save(
				new BeautyService(IdGenerator.next("SRV"),"Haircut",45,BigDecimal.valueOf(350)));
		context.getBeautyServiceRepository().save(
				new BeautyService(IdGenerator.next("SRV"),"Manicure",30,BigDecimal.valueOf(200)));
		context.getBeautyServiceRepository().save(
				new BeautyService(IdGenerator.next("SRV"),"Hair Coloring",90,BigDecimal.valueOf(900)));
		

	}
}
