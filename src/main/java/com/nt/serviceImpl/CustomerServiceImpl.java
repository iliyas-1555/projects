package com.nt.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.nt.entity.CustomerEntity;
import com.nt.exception.CustmerIDNotFoundException;

import com.nt.repository.CustomerRepo;
import com.nt.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    @Override
    public CustomerEntity inserNewCustomer(CustomerEntity customer) {

        CustomerEntity savedCustomer = customerRepo.save(customer);

        return savedCustomer;
    }

	@Override
	public CustomerEntity updateCustomer(CustomerEntity customer) {
		CustomerEntity update = customerRepo.save(customer);
		return update;
	}

	@Override
	public CustomerEntity updateORcreateCustomer(CustomerEntity customer) {
		if(customer.getId()==null) {
			customerRepo.save(customer);
		}else {
			Optional<CustomerEntity> byId = customerRepo.findById(customer.getId());
			if(byId.isPresent()) {
			CustomerEntity existsById = byId.get();
			existsById.setEmail(customer.getEmail());
			existsById.setName(customer.getName());
			customerRepo.save(customer);
		}else {
			throw new RuntimeException("Customer not found");
		}
	}
		return customer;
	}

	@Override
	public CustomerEntity getByCustomeId(Long id) {
		Optional<CustomerEntity> byId = customerRepo.findById(id);
		
		if(!byId.isPresent()) {
			 throw new CustmerIDNotFoundException("Customer not found");
		}
		return byId.get();
	}

	@Override
	public List<CustomerEntity> getByAllCustomers() {
		List<CustomerEntity> allUsers = customerRepo.findAll();
		
		return allUsers;
	}

	@Override
	public Page<CustomerEntity> getAllCustomerWithPagination(int page, int size, String field, String sortedOrder) {

		Sort sort = sortedOrder.equalsIgnoreCase("asc") ? Sort.by(field).ascending(): Sort.by(field).descending();
			
			PageRequest request = PageRequest.of(page, size);
			
			return customerRepo.findAll(request);
	}


}
