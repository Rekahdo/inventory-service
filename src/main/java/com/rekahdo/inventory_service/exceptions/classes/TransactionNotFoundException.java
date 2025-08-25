package com.rekahdo.inventory_service.exceptions.classes;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Getter
public class TransactionNotFoundException extends ResponseStatusException {

	public TransactionNotFoundException() {
		super(HttpStatus.NOT_FOUND, "Inventory Transaction not found");
	}

	public TransactionNotFoundException(Long id) {
		super(HttpStatus.NOT_FOUND, String.format("Inventory Transaction '%d' not found", id));
	}

	public TransactionNotFoundException(String name) {
		super(HttpStatus.NOT_FOUND, String.format("Inventory Transaction '%s' not found", name));
	}
}