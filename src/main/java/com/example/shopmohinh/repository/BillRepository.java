package com.example.shopmohinh.repository;

import com.example.shopmohinh.dto.projection.StatisticResult;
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

    @Query(value = """
        SELECT 
            DATE_FORMAT(MIN(created_date), '%Y-%m-%d') AS time,
            SUM(total_money) AS revenue,
            COUNT(id) AS totalBills
        FROM bill
        WHERE status = '5' 
          AND created_date >= DATE_SUB(CURDATE(), INTERVAL 90 DAY)
        GROUP BY DATE(created_date)
        ORDER BY DATE(created_date) ASC
        """, nativeQuery = true)
    List<StatisticResult> getStatistic90Days();

    @Query(value = """
        SELECT 
            DATE_FORMAT(MIN(created_date), '%m-%Y') AS time,
            SUM(total_money) AS revenue,
            COUNT(id) AS totalBills
        FROM bill
        WHERE status = '5' 
          AND created_date >= DATE_SUB(CURDATE(), INTERVAL 6 MONTH)
        GROUP BY YEAR(created_date), MONTH(created_date)
        ORDER BY YEAR(created_date) ASC, MONTH(created_date) ASC
        """, nativeQuery = true)
    List<StatisticResult> getStatistic6Months();

    @Query(value = """
        SELECT 
            DATE_FORMAT(MIN(created_date), '%Y') AS time,
            SUM(total_money) AS revenue,
            COUNT(id) AS totalBills
        FROM bill
        WHERE status = '5' 
          AND created_date >= DATE_SUB(CURDATE(), INTERVAL 3 YEAR)
        GROUP BY YEAR(created_date)
        ORDER BY YEAR(created_date) ASC
        """, nativeQuery = true)
    List<StatisticResult> getStatistic3Years();
}
