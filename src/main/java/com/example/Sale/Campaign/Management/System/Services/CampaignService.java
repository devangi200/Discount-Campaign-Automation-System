package com.example.Sale.Campaign.Management.System.Services;

import com.example.Sale.Campaign.Management.System.DTO.ResponseDTO;
import com.example.Sale.Campaign.Management.System.Models.Campaign;
import com.example.Sale.Campaign.Management.System.Models.CampaignDiscount;
import com.example.Sale.Campaign.Management.System.Repository.CampaignRepository;
import com.example.Sale.Campaign.Management.System.Repository.ProductPriceRepository;
import com.example.Sale.Campaign.Management.System.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CampaignService {

    @Autowired
    private CampaignRepository campaignRepository;

    @Transactional
    public ResponseDTO createCampaign(Campaign campaign) {
        System.out.println(campaign.toString());
        ResponseDTO responseDTO = new ResponseDTO();
        try {
            List<CampaignDiscount> campaignDiscountList = campaign.getCampaignDiscounts();
            if (campaignDiscountList != null) {
                for (CampaignDiscount campaignDiscount : campaignDiscountList) {
                    campaignDiscount.setCampaign(campaign);
                }
            }
            Campaign savedcampaign = campaignRepository.save(campaign);
            if (savedcampaign != null) {
                responseDTO.setMessage("Campaign saved successfully");
                responseDTO.setHttpStatus(HttpStatus.CREATED);
                responseDTO.setBody(savedcampaign);
            }
        } catch (Exception e) {
            responseDTO.setMessage("Failed to save");
            responseDTO.setHttpStatus(HttpStatus.BAD_REQUEST);
            responseDTO.setBody(e.getMessage());
            return responseDTO;
        }
        return responseDTO;
    }
}