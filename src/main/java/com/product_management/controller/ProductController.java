package com.product_management.controller;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.product_management.ProductService;
import com.product_management.entity.Product;
import com.product_management.repository.ProductRepository;

@RestController
@RequestMapping("/api")
//@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173","http://192.168.0.100:3000"})
//@CrossOrigin(origins="http://localhost:5173")
//@CrossOrigin(origins = "*")
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	@PreAuthorize(
		    "hasAnyRole('ADMIN','USER')"
		)
	@GetMapping("/products")
    public List<Product> getAll() {
        return productService.findAll();
    }
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {
		System.out.println("Product::"+product);
        return productService.saveProduct(product);
    }
	
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	 @GetMapping("/products/search")
	    public ResponseEntity<?> searchProducts(
	            @RequestParam(required = false) String customerName,
	            @RequestParam(required = false) String fromDate,
	            @RequestParam(required = false) String toDate
	    ) {
	        try {

	            LocalDate start = (fromDate != null) ? LocalDate.parse(fromDate) : null;
	            LocalDate end = (toDate != null) ? LocalDate.parse(toDate) : null;

	            List<Product> result = productService.searchProducts(customerName, start, end);

	            return ResponseEntity.ok(result);

	        } catch (IllegalArgumentException e) {
	            return ResponseEntity.badRequest().body(e.getMessage());
	        } catch (Exception e) {
	            return ResponseEntity.badRequest().body("Invalid input");
	        }
	    }
	
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	 @GetMapping("/products/searchByCustomer")
	    public ResponseEntity<?> searchByCustomer(
	            @RequestParam(required = false) String customerName) {

	        if (customerName == null || customerName.trim().isEmpty()) {
	            return ResponseEntity.badRequest().body("Customer Name Required");
	        }

	        return ResponseEntity.ok(productService.searchByCustomer(customerName));
	    }
	 
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	 @GetMapping("/products/searchByDate")
	    public ResponseEntity<?> searchByDate(
	            @RequestParam(required = false) String fromDate,
	            @RequestParam(required = false) String toDate) {

	        try {
	            // ❌ No date
	            if (fromDate == null || toDate == null ||
	                fromDate.isEmpty() || toDate.isEmpty()) {
	                return ResponseEntity.badRequest().body("Select the date");
	            }

	            LocalDate start = LocalDate.parse(fromDate);
	            LocalDate end = LocalDate.parse(toDate);

	            // ❌ Invalid range
	            if (start.isAfter(end)) {
	                return ResponseEntity.badRequest().body("Invalid date choosed");
	            }

	            return ResponseEntity.ok(productService.searchByDate(start, end));

	        } catch (Exception e) {
	            return ResponseEntity.badRequest().body("Invalid date format");
	        }
	    
	 }
	
	
    

	
	
		

}
