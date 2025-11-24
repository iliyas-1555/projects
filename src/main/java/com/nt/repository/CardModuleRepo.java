package com.nt.repository;

import javax.smartcardio.Card;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.BooksModule;
import com.nt.entity.CardModule;
import com.nt.entity.CustomerEntity;

public interface CardModuleRepo extends JpaRepository<CardModule, Long> {

	public CardModule findByCustomerAndBooksModule(CustomerEntity customer, BooksModule booksModule);

}
