package com.nt.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.nt.entity.CustomerEntity;

public interface CustomerService {
	public CustomerEntity inserNewCustomer(CustomerEntity customer);
	
	public CustomerEntity updateCustomer(CustomerEntity customer);
	
	public CustomerEntity updateORcreateCustomer(CustomerEntity customer);
	
	public CustomerEntity getByCustomeId(Long id);
	
	public List<CustomerEntity> getByAllCustomers();
	
	public Page<CustomerEntity> getAllCustomerWithPagination(int page, int size, String field,String sortedOrder);

}
