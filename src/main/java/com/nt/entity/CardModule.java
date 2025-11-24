package com.nt.entity;




import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class CardModule {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private int quantity;
	
	private double totalPrice;
	
	@ManyToOne
	@JoinColumn(name = "book_id",updatable = false)
	private BooksModule booksModule;
	
	@ManyToOne
	@JoinColumn(name = "customer_id",updatable = false)
	private CustomerEntity customer;
	
	@CreationTimestamp()
	@Column(name = "createdDate",updatable = false)
	public LocalDateTime createdDate;
	@UpdateTimestamp
	@Column(name = "updetedDate",updatable = false)
	public LocalDateTime updetedDate;
	
	
	public CardModule() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public CardModule(int quantity, BooksModule booksModule, CustomerEntity customer) {
		super();
		this.quantity = quantity;
		this.booksModule = booksModule;
		this.customer = customer;
	}


	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}
	public BooksModule getBooksModule() {
		return booksModule;
	}
	public void setBooksModule(BooksModule booksModule) {
		this.booksModule = booksModule;
	}
	public CustomerEntity getCustomer() {
		return customer;
	}
	public void setCustomer(CustomerEntity customer) {
		this.customer = customer;
	}
	public LocalDateTime getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}
	public LocalDateTime getUpdetedDate() {
		return updetedDate;
	}
	public void setUpdetedDate(LocalDateTime updetedDate) {
		this.updetedDate = updetedDate;
	}
	
	
}
