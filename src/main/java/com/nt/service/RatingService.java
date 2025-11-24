package com.nt.service;

import java.util.List;

import com.nt.entity.Ratings;
import com.nt.model.RatingDto;

public interface RatingService {

	public Ratings SaveRatingsAndReviews(RatingDto ratingDto);
	
	public List<Ratings> getAllRatingsAndReviews();
	
	public Ratings findRAtingById(Long id);
	
	public Ratings deleteRatings(Long id);
	
	public Ratings updateRatingsAndReviews(Long id,Ratings ratings);
	
}
