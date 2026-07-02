package com.domain.exception;

public class EntityNotFoundException extends DomainException{
	/**
	 * 
	 */
	private static final long serialVersionUID = 5509827339881939953L;

	public EntityNotFoundException(String entityName , String id) {
		super(entityName + " not found: "+id);
	}

}
