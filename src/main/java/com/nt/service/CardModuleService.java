package com.nt.service;

import com.nt.entity.CardModule;

public interface CardModuleService  {

	public CardModule addToCard(Long customerId, Long BooksId,int quantity);
	
	public void deleteToCard(Long id);
}
