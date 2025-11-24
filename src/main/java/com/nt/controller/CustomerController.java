package com.nt.controller;

import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.CustomerEntity;
import com.nt.model.ResponseMessage;
import com.nt.service.CustomerService;

import com.nt.utility.Constants;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.net.HttpURLConnection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@Tag(name = "CustmoerRegistrationController",description = "Customer Registration")
public class CustomerController {
	
	@Autowired
	CustomerService customerService;
	
	@Operation(summary = "create User Register ",description = "e commerce online books store register the user")
	@ApiResponses({
		@ApiResponse(responseCode = "200" , description = "User register successfully......"),
		@ApiResponse(responseCode = "400", description = "User register failed......."),
		@ApiResponse(responseCode = "500", description = "Interna server error....")
	})
	@PostMapping("/customerregister")
	public ResponseEntity<ResponseMessage> insertCustomer(@RequestBody CustomerEntity customer) {
	
		try {
		if(customer.getEmail()==null || customer.getEmail().isEmpty() || customer.getName()==null || customer.getName().isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "E-mail and Name can not be empty"));
		}
		CustomerEntity newCustomer = customerService.inserNewCustomer(customer);
		if(newCustomer !=null) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "Customer Registration Done Successfully", customer));
		}else {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "Custmoer Registration failed", customer));
		}
		
		}catch (Exception e) {
			return ResponseEntity.ok( new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}
	
	}
	
	@PutMapping("/customerdetailsupdate")
	public ResponseEntity<ResponseMessage> updateCustmerDetails(@RequestBody CustomerEntity customer){
		try {
			if(customer.getEmail()==null || customer.getEmail().isEmpty() || customer.getName()==null || customer.getName().isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "E-mail and name can not null"));
			}
			
			CustomerEntity updateCustomer = customerService.updateCustomer(customer);
			if(updateCustomer !=null) {
				return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "Custmer details update successfull", updateCustomer));
			}else{
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "Customer details not updated", updateCustomer));
			}
			
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR,Constants.FAILED, "Internal server error"));
		}
		
	}
	
	@PostMapping("/createorupdate")
	public ResponseEntity<ResponseMessage> createORUpdtesCustomer( @RequestBody CustomerEntity customer){
		
	 try {
		 
		if(customer.getEmail()==null || customer.getEmail().isEmpty() || customer.getName()==null || customer.getName().isEmpty()) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "E-mail and name can not empty"));
		}
		
		if(customer.getId() == null) {
			CustomerEntity customerSave = customerService.updateORcreateCustomer(customer);
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "Customer details are saved", customerSave));
		}else {
			CustomerEntity customerupdate = customerService.updateORcreateCustomer(customer);
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "Customer details updated successfull", customerupdate));
		}
		
	}catch (Exception e) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}
	}
	
	@GetMapping("/customergetbyid/{id}")
	public ResponseEntity<ResponseMessage> customerGetById(@PathVariable Long id){
		CustomerEntity byCustomeId = customerService.getByCustomeId(id);
		if(byCustomeId !=null) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "Customer details are getting successfull ", byCustomeId));
		}else {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED,"custmer id getting Failed" , byCustomeId));
		}
	}
	
   @GetMapping("/getAllCustomers") 
	public ResponseEntity<ResponseMessage> getAllCustomers(){
		
		List<CustomerEntity> allCustomers = customerService.getByAllCustomers();
		
		if(allCustomers !=null) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "getting all customers successfully", allCustomers));
		}else {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "getting all customers failed",allCustomers));
		}
	}
   
   @GetMapping("/getAllCustomersWithPagination")
   public ResponseEntity<ResponseMessage> getAllCustomerPagination(@RequestParam int pageNumber, @RequestParam int pagesize, @RequestParam String field ,@RequestParam String pageSorOrder){
	   Page<CustomerEntity> allCustomerWithPagination = customerService.getAllCustomerWithPagination( pageNumber, pagesize, field, pageSorOrder);
	   
	   if(allCustomerWithPagination !=null) {
		   return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "getting all Customers with pagination successfull", allCustomerWithPagination));
	   }else {
		   return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "getting all Customers with pagination failed", allCustomerWithPagination));
	   }
   }
   
   
}
