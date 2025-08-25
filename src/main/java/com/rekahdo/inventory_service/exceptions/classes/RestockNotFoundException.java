package com.rekahdo.inventory_service.exceptions.classes;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Getter
public class RestockNotFoundException extends ResponseStatusException {

	public RestockNotFoundException() {
		super(HttpStatus.NOT_FOUND, "Restock not found");
	}

	public RestockNotFoundException(Long id) {
		super(HttpStatus.NOT_FOUND, String.format("Restock '%d' not found", id));
	}

	public RestockNotFoundException(String name) {
		super(HttpStatus.NOT_FOUND, String.format("Restock '%s' not found", name));
	}
}