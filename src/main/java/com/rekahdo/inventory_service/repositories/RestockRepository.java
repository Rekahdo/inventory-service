package com.rekahdo.inventory_service.repositories;

import com.rekahdo.inventory_service.entities.Restock;
import com.rekahdo.inventory_service.entities.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RestockRepository extends JpaRepository<Restock, Long> {

    Optional<Restock> findByProductId(Long productId);

    boolean existsByProductId(Long productId);

}