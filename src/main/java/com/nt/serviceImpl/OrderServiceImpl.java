package com.nt.serviceImpl;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.BooksModule;
import com.nt.entity.Orders;
import com.nt.entity.UserRegister;
import com.nt.model.OredreModuleDto;
import com.nt.repository.OrderModuleRepo;
import com.nt.repository.UserRegisterRepo;
import com.nt.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {

	@Autowired
	private OrderModuleRepo orderModuleRepo;
	
	@Autowired
	private UserRegisterRepo userRepo;
	
	@Override
	public String saveOrders(OredreModuleDto orderModuleDto) {
		// TODO Auto-generated method 

		if(orderModuleDto == null || orderModuleDto.getTitle() == null || orderModuleDto.getTitle().isEmpty()) {
			return "No books selected. Please select at least one book to proceed.";
		}
		
		Long customerId = orderModuleDto.getCustomerId();
		List<String> selectedBooks = orderModuleDto.getTitle();
		
		
		Boolean ifPrimeUser = checkPrimeUser(customerId);
		
		if(!ifPrimeUser) {
			if(selectedBooks.size() > 1) {
				return "Non-prime user can select only one book.";
			}
			
			List<Orders> anyLastweekPlaced = orderModuleRepo.findAnyLastweekPlaced(customerId);
			
			if(!anyLastweekPlaced.isEmpty()) {
				return "Non-prime user can place only one order per week.";
			}
		}
		
		for (String title : selectedBooks) {
			
			BooksModule bookName = orderModuleRepo.findByBookName(title);
			
			if(bookName == null) {
				return "No book found: "+title;
			}
			
			Orders order = new Orders();
			order.setBookId(bookName.getId());
			order.setCustmerId(customerId);
			order.setStatus(false);
			
			orderModuleRepo.save(order);
		}
		
		return "Order Placed successfully. Thank You..!";
	}
	
	

	private Boolean checkPrimeUser(Long customerId) {
		// TODO Auto-generated method stub
		Optional<UserRegister> user = userRepo.findById(customerId);
		
		return user.map(UserRegister::getPrime).orElse(false);
	}

}
