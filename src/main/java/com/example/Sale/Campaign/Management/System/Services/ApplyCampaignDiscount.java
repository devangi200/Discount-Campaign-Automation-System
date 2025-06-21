
package com.example.Sale.Campaign.Management.System.Services;

import com.example.Sale.Campaign.Management.System.Models.Campaign;
import com.example.Sale.Campaign.Management.System.Models.CampaignDiscount;
import com.example.Sale.Campaign.Management.System.Models.Product;
import com.example.Sale.Campaign.Management.System.Models.ProductPriceHistory;
import com.example.Sale.Campaign.Management.System.Repository.CampaignRepository;
import com.example.Sale.Campaign.Management.System.Repository.ProductPriceRepository;
import com.example.Sale.Campaign.Management.System.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class ApplyCampaignDiscount {

    @Autowired
    CampaignRepository campaignRepository;

    @Autowired
    ProductRepository productRepository;
    @Autowired
    ProductPriceRepository productPriceRepository;
    @Transactional
    public void startAndApplyDiscount() {
        List<Object[]> objectList = this.campaignRepository.startCampaignDiscountList();

        List<Campaign> campaigns = new ArrayList<>();

        for (Object[] objects : objectList) {
            int campaignId = (int) objects[0];

            Optional<Campaign> optional = campaignRepository.findById(campaignId);

            if (optional.isPresent()) {
                campaigns.add(optional.get());
            }
        }
            for(Campaign campaign:campaigns)
            {
                applyDiscount(campaign);
            }
    }

    public void applyDiscount(Campaign campaign){
        List<CampaignDiscount> campaignDiscounts = campaign.getCampaignDiscounts();
        List<ProductPriceHistory> historyList = new ArrayList<>();

        for (CampaignDiscount campaignDiscount : campaignDiscounts) {
            Product product = campaignDiscount.getProduct();

            ProductPriceHistory history = createHistory(campaign, product);
            historyList.add(history);

            applyDiscountOnProduct(campaignDiscount, product);
            productRepository.save(product);

        }
        productPriceRepository.saveAll(historyList);

    }
    public Product applyDiscountOnProduct(CampaignDiscount campaignDiscount,Product product)
    {
        double currentPrice= product.getCurrentprice();
        double discount= campaignDiscount.getDiscount();

        double updatedPrice=currentPrice-(currentPrice*discount/100);
        product.setCurrentprice(updatedPrice);
        product.setDiscount(product.getDiscount()+discount);

        return product;
    }
    public ProductPriceHistory createHistory(Campaign campaign,Product product){
        ProductPriceHistory productPriceHistory=new ProductPriceHistory();

        productPriceHistory.setDate(campaign.getStartDate());
        productPriceHistory.setDiscount(product.getDiscount());
        productPriceHistory.setPrice(product.getCurrentprice());
        productPriceHistory.setProduct(product);
        return productPriceHistory;
    }
}
