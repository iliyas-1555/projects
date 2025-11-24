package com.nt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.CustomerEntity;

public interface CustomerRepo extends JpaRepository<CustomerEntity, Long> {

}
