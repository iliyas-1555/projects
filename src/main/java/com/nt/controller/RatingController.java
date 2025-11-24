package com.nt.controller;

import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Ratings;
import com.nt.model.RatingDto;
import com.nt.model.ResponseMessage;
import com.nt.service.RatingService;
import com.nt.utility.Constants;

import java.net.HttpURLConnection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
public class RatingController {
	
	@Autowired
	private RatingService ratingService;
	
	@PostMapping("/ratings")
	public ResponseEntity<ResponseMessage> saveRatings(@RequestBody RatingDto ratingDto) {
		//TODO: process POST request
		try {
		Ratings ratings = ratingService.SaveRatingsAndReviews(ratingDto);
		
		if(ratings !=null) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "Ratings and Reviews Saved Successfull", ratings));
		}else {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "Ratings and Reviews Not Saved ", ratings));
			
		}
		
		}catch (Exception e) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILURE, "Internal Server Error "));
			// TODO: handle exception
		}
	}
	
	@GetMapping("/getAllRatings")
	public ResponseEntity<ResponseMessage> getAllRatings() {
		
	try {
		
	
		List<Ratings> allRatingsAndReviews = ratingService.getAllRatingsAndReviews();
		
		if(allRatingsAndReviews !=null) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "Ratings and Reviews GettingAll Successfull", allRatingsAndReviews));
	}else {
		return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "Ratings and Reviews Not Getting ", allRatingsAndReviews));
		
	}
		
	}catch (Exception e) {
		e.printStackTrace();
		return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILURE, "Internal Server Error "));
	}
	
	}
	@GetMapping("/getByRatings/{id}")
	public ResponseEntity<ResponseMessage> getAllRatings(@PathVariable Long id) {
		
		try {
			
			
			  Ratings rAtingById = ratingService.findRAtingById(id);
			
			if(rAtingById !=null) {
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "Ratings and Reviews GettingAll Successfull", rAtingById));
			}else {
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "Ratings and Reviews Not Getting ", rAtingById));
				
			}
			
		}catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILURE, "Internal Server Error "));
		}
		
	}
	
	@PutMapping("/updatingRatings/{id}")
	public ResponseEntity<ResponseMessage> putMethodName(@PathVariable Long id, @RequestBody Ratings rating) {
		//TODO: process PUT request
		try {
		
		Ratings ratingsAndReviews = ratingService.updateRatingsAndReviews(id,rating);
		
		if(ratingsAndReviews !=null) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "Ratings and Reviews GettingAll Successfull", ratingsAndReviews));
		}else {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "Ratings and Reviews Not Getting ", ratingsAndReviews));
			
		}
	} catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
		return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILURE, "Internal Server Error "));
	}
	
		
	}
	
	@DeleteMapping("/deletingRating/{id}")
	public ResponseEntity<ResponseMessage> deleteRatings(@PathVariable Long id){
		try {
			
			Ratings deleteRatings = ratingService.deleteRatings(id);
			
			if(deleteRatings !=null) {
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "Ratings and Reviews Deleting Successfull", deleteRatings));
			}else {
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "Ratings and Reviews Not delete ", deleteRatings));
				
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILURE, "Internal Server Error "));
		}
		
	}
	

}
