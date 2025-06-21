package com.example.Sale.Campaign.Management.System.Scheduller;

import com.example.Sale.Campaign.Management.System.Services.ApplyCampaignDiscount;
import com.example.Sale.Campaign.Management.System.Services.RemoveCampaignDiscount;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Scheduled;
@Configuration
public class CampaignScheduller {
    @Autowired
    ApplyCampaignDiscount applyCampaignDiscount;
    @Autowired
    RemoveCampaignDiscount removeCampaignDiscount;

    @Scheduled(cron = "0 40 15 * * *")
    public void setCampaignDiscount(){

        this.applyCampaignDiscount.startAndApplyDiscount();
    }

    @Scheduled(cron = "0 41 15 * * *")
    public void removeCampaignDiscount(){

        this.removeCampaignDiscount.removeCampaign();
    }

}
