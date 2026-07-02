package com.domain.repository;

import java.util.List;
import java.util.Optional;

import com.domain.model.BeautyService;

public interface BeautyServiceRepository {
	
	void save(BeautyService service);
	
	Optional<BeautyService> findById(String id);
	
	List<BeautyService> findAll();
	
	void deleteById(String id);
}
