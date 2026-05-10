package com.product_management.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.product_management.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{
	
	List<Product> findByCustomerNameContainingIgnoreCaseAndCreatedDateBetween(
            String customerName,
            LocalDate fromDate,
            LocalDate toDate
    );
	
	List<Product> findByCustomerNameContainingIgnoreCase(String customerName);

	List<Product> findByCreatedDateBetween(LocalDate fromDate, LocalDate toDate);

}
