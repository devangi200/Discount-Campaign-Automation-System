package com.example.Sale.Campaign.Management.System.Services;

import com.example.Sale.Campaign.Management.System.Models.Campaign;
import com.example.Sale.Campaign.Management.System.Models.CampaignDiscount;
import com.example.Sale.Campaign.Management.System.Models.Product;
import com.example.Sale.Campaign.Management.System.Models.ProductPriceHistory;
import com.example.Sale.Campaign.Management.System.Repository.CampaignRepository;
import com.example.Sale.Campaign.Management.System.Repository.ProductPriceRepository;
import com.example.Sale.Campaign.Management.System.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RemoveCampaignDiscount {

    @Autowired
    CampaignRepository campaignRepository;
    @Autowired
    ProductPriceRepository productPriceRepository;
    @Autowired
    ProductRepository productRepository;

    public void removeCampaign(){
        List<Object[]> objectList =campaignRepository.endCampaignDiscountList();
        List<Campaign>campaigns=new ArrayList<>();
            for(Object[] object:objectList)
            {
                int campaignId= (int) object[0];
                Optional<Campaign>optional=campaignRepository.findById(campaignId);
                if(optional.isPresent()){
                   campaigns.add(optional.get());
                }
            }
            for(Campaign campaign:campaigns)
            {
                for(CampaignDiscount campaignDiscount: campaign.getCampaignDiscounts())
                {
                    Product product=campaignDiscount.getProduct();

                    ProductPriceHistory oldpricehistory=productPriceRepository.getPriceHistory(campaign.getStartDate(),campaignDiscount.getProduct().getProductId());
                    
                    ProductPriceHistory newPriceHistory = new ProductPriceHistory();
                    newPriceHistory.setDate(new Date(System.currentTimeMillis()));
                    newPriceHistory.setProduct(product);
                    newPriceHistory.setDiscount(product.getDiscount());
                    newPriceHistory.setPrice(product.getCurrentprice());

                    product.setDiscount(oldpricehistory.getDiscount());
                    product.setCurrentprice(oldpricehistory.getPrice());

                    this.productRepository.save(product);
                    this.productPriceRepository.save(newPriceHistory);

                }
            }
    }
}
