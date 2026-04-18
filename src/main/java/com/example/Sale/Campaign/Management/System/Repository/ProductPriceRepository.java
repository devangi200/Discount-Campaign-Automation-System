package com.example.Discount.Campaign.Automation.System.Repository;

import com.example.Discount.Campaign.Automation.System.Models.ProductPriceHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;

@Repository
public interface ProductPriceRepository extends JpaRepository<ProductPriceHistory,Integer> {
    @Query(value = "select * from price_history where date = ?1 and product_id = ?2", nativeQuery = true)
    ProductPriceHistory getPriceHistory(Date startDate, int productId);
}
