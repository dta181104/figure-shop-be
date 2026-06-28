package com.example.shopmohinh.repository;

import com.example.shopmohinh.entity.Bill;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BillRepository extends JpaRepository<Bill, Long> {
    Page<Bill> findByCustomerId(Long customerId, Pageable pageable);
    
    @Query(value = "select * from bill order by id desc limit 1", nativeQuery = true)
    Bill getTop1();
}
