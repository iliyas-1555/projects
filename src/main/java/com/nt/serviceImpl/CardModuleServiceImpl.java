package com.nt.serviceImpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.BooksModule;
import com.nt.entity.CardModule;
import com.nt.entity.CustomerEntity;
import com.nt.exception.BooksIdNotFoundException;
import com.nt.exception.CustmerIDNotFoundException;
import com.nt.repository.BooksModuleRepo;
import com.nt.repository.CardModuleRepo;
import com.nt.repository.CustomerRepo;
import com.nt.service.CardModuleService;

@Service
public class CardModuleServiceImpl implements CardModuleService {

	@Autowired
	CardModuleRepo cardRepo;
	
	@Autowired
	BooksModuleRepo booksRepo;
	
	@Autowired
	CustomerRepo customerRepo;
	
	
	@Override
	public CardModule addToCard(Long customerId, Long BooksId, int quantity) {
		
		 CustomerEntity customer = customerRepo.findById(customerId).orElseThrow(()-> new CustmerIDNotFoundException("Customer Id Not found"));
		 
		 BooksModule booksModule = booksRepo.findById(BooksId).orElseThrow(()-> new BooksIdNotFoundException("Books Id Not Found"));
		 
		 CardModule cardItem = cardRepo.findByCustomerAndBooksModule(customer,booksModule);
		 
		 if(cardItem !=null) {
			 cardItem.setQuantity(cardItem.getQuantity()+quantity);
		 }else {
			 cardItem = new CardModule(quantity, booksModule, customer);
		 }
		 
		 cardItem.setTotalPrice(cardItem.getQuantity()*booksModule.getPrice());
		return cardRepo.save(cardItem);
	}

	@Override
	public void deleteToCard(Long id) {
		cardRepo.deleteById(id);
		
	}

}
