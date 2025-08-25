package com.rekahdo.inventory_service.mappingJV;

import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;
import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;
import org.springframework.stereotype.Component;

@Component
public final class TransactionMJV extends MJV{

	public TransactionMJV() {
		LIST_FILTER = new SimpleFilterProvider()
				.addFilter("transactionDtoFilter",
						SimpleBeanPropertyFilter.filterOutAllExcept("id", "productId", "transactionType", "_links"));

		SELF = new SimpleFilterProvider()
				.addFilter("transactionDtoFilter", SimpleBeanPropertyFilter.serializeAll());
	}

}
