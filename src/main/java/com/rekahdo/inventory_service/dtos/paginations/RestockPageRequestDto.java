package com.rekahdo.inventory_service.dtos.paginations;

import com.rekahdo.inventory_service.dtos.entities.RestockDto;
import com.rekahdo.inventory_service.dtos.entities.TransactionDto;
import com.rekahdo.inventory_service.entities.Restock;
import com.rekahdo.inventory_service.entities.Transaction;

public final class RestockPageRequestDto extends PageRequestDto<Restock, RestockDto>{

	public RestockPageRequestDto() {
		setSize(10);
	}

}