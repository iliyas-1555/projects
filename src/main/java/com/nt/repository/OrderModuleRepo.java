package com.nt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nt.entity.BooksModule;
import com.nt.entity.Orders;

public interface OrderModuleRepo extends JpaRepository<Orders,Long>{
	
	@Query(value = "select * from orders o where o.custmer_id = :customerId and o.created_date > CURDATE() - INTERVAL 7 DAY",nativeQuery = true)
	public List<Orders> findAnyLastweekPlaced(Long customerId);
	
	@Query(value = "select b from BooksModule b where b.title = :title")
	public BooksModule findByBookName(String title);

}
