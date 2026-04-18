package com.example.Discount.Campaign.Automation.System.Scheduller;


import com.example.Discount.Campaign.Automation.System.Services.ApplyCampaignDiscount;
import com.example.Discount.Campaign.Automation.System.Services.RemoveCampaignDiscount;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Scheduled;
@Configuration
public class CampaignScheduller {
    @Autowired
    ApplyCampaignDiscount applyCampaignDiscount;
    @Autowired
    RemoveCampaignDiscount removeCampaignDiscount;

    @Scheduled(cron = "0 20 16 * * *")
    public void setCampaignDiscount(){

        this.applyCampaignDiscount.startAndApplyDiscount();
    }

    @Scheduled(cron = "0 21 16 * * *")
    public void removeCampaignDiscount(){

        this.removeCampaignDiscount.removeCampaign();
    }

}
