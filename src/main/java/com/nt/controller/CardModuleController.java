package com.nt.controller;

import java.net.HttpURLConnection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.CardModule;
import com.nt.model.ResponseMessage;
import com.nt.service.CardModuleService;
import com.nt.utility.Constants;

@RestController
public class CardModuleController {

	@Autowired
	private CardModuleService cardModuleService;
	
	@PostMapping("/addCard")
	public ResponseEntity<ResponseMessage> createCustomerCard(@RequestParam Long customerId,@RequestParam Long bookId,@RequestParam int quantity){
		try {
			CardModule toCard = cardModuleService.addToCard(customerId, bookId, quantity);
			
			if(toCard !=null) {
				 return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "Card Added successfully", toCard));
			}else {
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "Card not added", toCard));
				
			}
		} catch (Exception e) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}
	}
	
	@DeleteMapping("/deleteCard/{id}")
	public ResponseEntity<ResponseMessage> deleteCard(@PathVariable Long id){
		cardModuleService.deleteToCard(id);
		return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "Card Deleted successfully"));
	}
}
