package com.example.shopmohinh.repository;

import com.example.shopmohinh.entity.BillDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BillDetailRepository extends JpaRepository<BillDetailEntity, Long> {
    List<BillDetailEntity> findByBillId(Long billId);

    @Query(value = "SELECT * FROM bill_detail ORDER BY id DESC LIMIT 1", nativeQuery = true)
    BillDetailEntity getTop1();
}
