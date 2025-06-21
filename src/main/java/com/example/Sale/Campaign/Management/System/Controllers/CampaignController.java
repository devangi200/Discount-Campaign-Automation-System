package com.example.Sale.Campaign.Management.System.Controllers;

import com.example.Sale.Campaign.Management.System.Models.Campaign;
import com.example.Sale.Campaign.Management.System.Services.CampaignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("campaign")
public class CampaignController {

    @Autowired
    private CampaignService campaignService;
    @PostMapping("add")
    public ResponseEntity<?> create(@RequestBody Campaign campaign)
    {
        System.out.println("Campaign Discount"+campaign.getCampaignDiscounts());
         return ResponseEntity.ok(this.campaignService.createCampaign(campaign));

    }

}

