package com.nt.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.nt.entity.BooksModule;
import com.nt.exception.BooksIdNotFoundException;
import com.nt.repository.BooksModuleRepo;
import com.nt.service.BooksService;

@Service
public class BooksServiceImpl implements BooksService {

	@Autowired
	BooksModuleRepo booksRepo;
	
	@Override
	public BooksModule custmerSaveBooks(BooksModule booksModule) {
		
		/*
		 * if(booksModule.getId() ==null) { booksRepo.save(booksModule); }else {
		 * Optional<BooksModule> byId = booksRepo.findById(booksModule.getId());
		 * if(byId.isPresent()) { BooksModule exitsData = byId.get();
		 * exitsData.setName(booksModule.getName());
		 * exitsData.setTitle(booksModule.getTitle());
		 * exitsData.setAuthor(booksModule.getAuthor()); booksRepo.save(booksModule); }
		 * 
		 * }
		 */
		
		BooksModule save = booksRepo.save(booksModule);
		
		return save;
	}

	@Override
	@Cacheable(value = "getAllBooks")
	public List<BooksModule> custmergetAllBooks() {
		List<BooksModule> list = booksRepo.findAll();
		
		System.out.println("check the database how many Times get the Records");
		return list;
	}

	@Override
	public BooksModule getByCustmerBookid(Long id) {
		Optional<BooksModule> byId = booksRepo.findById(id);
		
		if(!byId.isPresent()) {
			throw new BooksIdNotFoundException("Book id Not Found");
		}
		return byId.get();
	}

}
