package com.domain.model;

import com.domain.enums.UserRole;


public class Manager extends User{
	
	public Manager(String id ,String username,String password,String fullName,
			String email,String phone) {
		super(id,UserRole.MANAGER, username,password,fullName,email,phone);
	}
}
