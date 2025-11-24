package com.nt.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Ratings {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "rate")
	private int rate;
	@Column(name = "reviewText")
	private String reviewText;
	
	@ManyToOne
	@JoinColumn(name = "book_id")
	private BooksModule booksModule;
	
	@ManyToOne
	@JoinColumn(name = "customer_id")
	private CustomerEntity customer;

	public Ratings() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Ratings(Long id, int rate, String reviewText, BooksModule booksModule, CustomerEntity customer) {
		super();
		this.id = id;
		this.rate = rate;
		this.reviewText = reviewText;
		this.booksModule = booksModule;
		this.customer = customer;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public int getRate() {
		return rate;
	}

	public void setRate(int rate) {
		this.rate = rate;
	}

	public String getReviewText() {
		return reviewText;
	}

	public void setReviewText(String reviewText) {
		this.reviewText = reviewText;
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
	
	
}
