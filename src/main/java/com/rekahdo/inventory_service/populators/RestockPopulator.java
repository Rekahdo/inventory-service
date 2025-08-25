package com.rekahdo.inventory_service.populators;

import com.rekahdo.inventory_service.controllers.RestockController;
import com.rekahdo.inventory_service.dtos.request.RestockRequest;
import com.rekahdo.inventory_service.enums.RestockStatus;
import com.rekahdo.inventory_service.repositories.RestockRepository;
import com.rekahdo.inventory_service.services.RestockService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
@RequiredArgsConstructor
public class RestockPopulator {

    private final RestockRepository repository;
    private final RestockService service;

    @PostConstruct
    private void insertIntoRepository() {
        if (!repository.findAll().isEmpty())
            return;

        service.addRestock(RestockRequest.builder()
                .productId(3L).branchId(1L).supplierId(1L).quantity(100)
                .price(200).discount(2.15).deliveryCost(100).build(),
                RestockStatus.VERIFIED);

        service.addRestock(RestockRequest.builder()
                .productId(3L).branchId(1L).supplierId(1L).quantity(200)
                .price(200).discount(2.5).deliveryCost(100).build(),
                RestockStatus.RECEIVED);

        service.addRestock(RestockRequest.builder()
                .productId(3L).branchId(1L).supplierId(1L).quantity(100)
                .price(200).discount(3).deliveryCost(100).build(),
                RestockStatus.ON_TRANSIT);

        service.addRestock(RestockRequest.builder()
                .productId(3L).branchId(1L).supplierId(1L).quantity(100)
                .price(200).discount(0).deliveryCost(100).build(),
                RestockStatus.ORDERED);

        service.addRestock(RestockRequest.builder()
                .productId(2L).branchId(1L).supplierId(1L).quantity(200)
                .price(500).discount(2.5).deliveryCost(100).build(),
                RestockStatus.ORDERED);
    }

}
