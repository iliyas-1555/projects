package com.nt.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "customer_tbl")
public class CustomerEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;
	@Column(name = "email")
	private String email;
	@Column(name = "name")
	private String name;
	@CreationTimestamp()
	@Column(name = "createdDate",updatable = false)
	public LocalDateTime createdDate;
	@UpdateTimestamp
	@Column(name = "updetedDate")
	public LocalDateTime updetedDate;
	public CustomerEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CustomerEntity(Long id, String email, String name, LocalDateTime createdDate, LocalDateTime updetedDate) {
		super();
		this.id = id;
		this.email = email;
		this.name = name;
		this.createdDate = createdDate;
		this.updetedDate = updetedDate;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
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
	public void setUpdetedTime(LocalDateTime updetedDate) {
		this.updetedDate = updetedDate;
	}
	
	
}
