package com.product_management;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.product_management.entity.Product;
import com.product_management.repository.ProductRepository;

@Service
public class ProductService {
	 @Autowired
	    private ProductRepository repository;
	 
	 public List<Product> findAll(){
		 return repository.findAll();
	 }

	    public Product saveProduct(Product product) {

	        LocalDate today = LocalDate.now();

	        product.setCreatedDate(today);
	        product.setUpdatedDate(today);
	        System.out.println("Product::"+product);
	        return repository.save(product);
	    }
	    
	    public List<Product> searchProducts(String customerName, LocalDate fromDate, LocalDate toDate) {

	        // ❌ customer missing
	        if (customerName == null || customerName.trim().isEmpty()) {
	            throw new IllegalArgumentException("Customer name is required");
	        }

	        // ❌ dates missing
	        if (fromDate == null || toDate == null) {
	            throw new IllegalArgumentException("Both start date and end date are required");
	        }

	        // ❌ invalid range
	        if (fromDate.isAfter(toDate)) {
	            throw new IllegalArgumentException("Start date cannot be after end date");
	        }

	        return repository
	                .findByCustomerNameContainingIgnoreCaseAndCreatedDateBetween(
	                        customerName, fromDate, toDate
	                );
	    }
	    
	    public List<Product> searchByCustomer(String customerName) {
	        return repository.findByCustomerNameContainingIgnoreCase(customerName);
	    }

	    public List<Product> searchByDate(LocalDate fromDate, LocalDate toDate) {
	        return repository.findByCreatedDateBetween(fromDate, toDate);
	    }
	    
	    
}
