package com.nt.controller;

import java.net.HttpURLConnection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.OredreModuleDto;
import com.nt.model.ResponseMessage;
import com.nt.service.OrderService;
import com.nt.utility.Constants;


@RestController
public class OrderController {

	@Autowired OrderService orderService;
	
	@PostMapping("/orderplaced")
	public ResponseEntity<ResponseMessage> orderCreate(@RequestBody OredreModuleDto orderModuleDto) {
		//TODO: process POST request
		
		try {
			
			String saveOrders = orderService.saveOrders(orderModuleDto);
			
			if(saveOrders.toLowerCase().contains("success")) {
				
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "order placed successfully", saveOrders));
			
			}else {
				
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "order placement failed", saveOrders));	
			}
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILURE, "Internal server error"));
		}
	}
	
}
