package com.domain.repository;

import java.util.List;
import java.util.Optional;

import com.domain.enums.UserRole;
import com.domain.model.User;

public interface UserRepository {
	
	void save(User user);
	
	Optional<User> findById(String id);
	
	Optional<User> findByUsername(String username);
	
	boolean existsByUsername(String username);
	
	List<User> findByRole(UserRole role);
	
	List<User> findAll();
}
