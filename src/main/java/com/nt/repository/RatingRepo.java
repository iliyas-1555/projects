package com.nt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.Ratings;

public interface RatingRepo extends JpaRepository<Ratings, Long> {

}
