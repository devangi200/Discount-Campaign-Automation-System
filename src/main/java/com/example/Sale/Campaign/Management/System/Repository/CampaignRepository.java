package com.example.Sale.Campaign.Management.System.Repository;

import com.example.Sale.Campaign.Management.System.Models.Campaign;
import com.example.Sale.Campaign.Management.System.Models.CampaignDiscount;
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
