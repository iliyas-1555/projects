package com.nt.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.BooksModule;
import com.nt.entity.CustomerEntity;
import com.nt.entity.Ratings;
import com.nt.exception.BooksIdNotFoundException;
import com.nt.exception.CustmerIDNotFoundException;
import com.nt.model.RatingDto;
import com.nt.repository.BooksModuleRepo;
import com.nt.repository.CustomerRepo;
import com.nt.repository.RatingRepo;
import com.nt.service.RatingService;

@Service
public class RatingServiceImpl implements RatingService {

	@Autowired 
	private CustomerRepo customerRepo;
	@Autowired
	private BooksModuleRepo booksRepo;
	@Autowired
	private RatingRepo ratingRepo;
	
	@Override
	public Ratings SaveRatingsAndReviews(RatingDto ratingDto) {
		
		CustomerEntity customerRecord = customerRepo.findById(ratingDto.getCustomerId())
				  .orElseThrow(() ->new CustmerIDNotFoundException("CustomerId Not Found"));
		BooksModule booksRecord = booksRepo.findById(ratingDto.getBookId())
				.orElseThrow(() -> new BooksIdNotFoundException("Books Id Not Found"));
		
		Ratings rating = new Ratings();
		rating.setBooksModule(booksRecord);
		rating.setCustomer(customerRecord);
		rating.setRate(ratingDto.getRate());
		rating.setReviewText(ratingDto.getReviewText());
		
		ratingRepo.save(rating);
		
		return rating;
	}

	@Override
	public Ratings findRAtingById(Long id) {
		// TODO Auto-generated method stub
		
		return ratingRepo.findById(id).orElseThrow(() -> new RuntimeException("Ratings Id Not Found"));
		 
	}

	@Override
	public Ratings deleteRatings(Long id) {
		// TODO Auto-generated method stub
		Ratings rating = ratingRepo.findById(id).orElseThrow(() -> new RuntimeException("Ratings Id Not Found"));
		ratingRepo.deleteById(id);
		return rating;
	}

	@Override
	public Ratings updateRatingsAndReviews(Long id,Ratings ratings) {
		// TODO Auto-generated method stub
		Ratings ratingOpt = ratingRepo.findById(id).orElseThrow(() -> new RuntimeException("Ratings Id Not Found"));
		Ratings rating = new Ratings();
		rating.setRate(ratings.getRate());
		rating.setReviewText(ratings.getReviewText());
		ratingRepo.save(rating);
		
		return rating;
	}

	@Override
	public List<Ratings> getAllRatingsAndReviews() {
		// TODO Auto-generated method stub
		return ratingRepo.findAll();
	}

}
