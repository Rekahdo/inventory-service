package com.rekahdo.inventory_service.controllers;

import com.rekahdo.inventory_service.dtos.paginations.TransactionPageRequestDto;
import com.rekahdo.inventory_service.dtos.request.TransactionRequest;
import com.rekahdo.inventory_service.services.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

	private final TransactionService service;

	@GetMapping("")
	@ResponseStatus(HttpStatus.OK)
	public MappingJacksonValue getTransactions(@ModelAttribute TransactionPageRequestDto request){
		return service.getTransactions(request);
	}

	@GetMapping("/{transactionId}")
	@ResponseStatus(HttpStatus.OK)
	public MappingJacksonValue getTransaction(@PathVariable Long transactionId){
		return service.getTransaction(transactionId);
	}

	@DeleteMapping("")
	@ResponseStatus(HttpStatus.OK)
	public void deleteTransactions(@RequestBody List<Long> transactionIds){
		service.deleteTransactions(transactionIds);
	}

	@DeleteMapping("/{transactionId}")
	@ResponseStatus(HttpStatus.OK)
	public void deleteTransaction(@PathVariable Long transactionId){
		service.deleteTransaction(transactionId);
	}

}
