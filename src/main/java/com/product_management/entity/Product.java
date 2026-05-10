package com.product_management.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {
	
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	 	private Long productId;

	 	private String customerName;
	    private String productName;
	    private int quantity;
	    private double price;
	    private LocalDate createdDate;
	    private LocalDate updatedDate;
	    
	    
	    public Product() {}
		public Product(Long productId, String productName,String customerName, int quantity, double price) {
			super();
			this.productId = productId;
			this.productName = productName;
			this.customerName=customerName;
			this.quantity = quantity;
			this.price = price;
		}
		public Long getProductId() {
			return productId;
		}
		public void setProductId(Long productId) {
			this.productId = productId;
		}
		public String getCustomerName() {
			return customerName;
		}
		public void setCustomerName(String customerName) {
			this.customerName = customerName;
		}
		public String getProductName() {
			return productName;
		}
		public void setProductName(String productName) {
			this.productName = productName;
		}
		public int getQuantity() {
			return quantity;
		}
		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}
		public double getPrice() {
			return price;
		}
		public void setPrice(double price) {
			this.price = price;
		}
		public LocalDate getCreatedDate() {
			return createdDate;
		}
		public void setCreatedDate(LocalDate createdDate) {
			this.createdDate = createdDate;
		}
		public LocalDate getUpdatedDate() {
			return updatedDate;
		}
		public void setUpdatedDate(LocalDate updatedDate) {
			this.updatedDate = updatedDate;
		}
		@Override
		public String toString() {
			return "Product [productId=" + productId + ", customerName=" + customerName + ", productName=" + productName
					+ ", quantity=" + quantity + ", price=" + price + ", createdDate=" + createdDate + ", updatedDate="
					+ updatedDate + "]";
		}
		
		
	    
	    

}
