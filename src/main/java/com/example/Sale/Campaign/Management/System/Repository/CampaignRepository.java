package com.example.Discount.Campaign.Automation.System.Repository;

import com.example.Discount.Campaign.Automation.System.Models.Campaign;
import com.example.Discount.Campaign.Automation.System.Models.CampaignDiscount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CampaignRepository extends JpaRepository<Campaign,Integer> {
    @Query(value = "select * from campaign where start_date = current_date()", nativeQuery = true)
    List<Object[]> startCampaignDiscountList();

    @Query(value = "select * from campaign where end_date = current_date()", nativeQuery = true)
    List<Object[]> endCampaignDiscountList();

}
