package com.rekahdo.inventory_service.dtos.paginations;

import com.rekahdo.inventory_service.dtos.entities.TransactionDto;
import com.rekahdo.inventory_service.entities.Transaction;

public final class TransactionPageRequestDto extends PageRequestDto<Transaction, TransactionDto>{

	public TransactionPageRequestDto() {
		setSize(10);
	}

}