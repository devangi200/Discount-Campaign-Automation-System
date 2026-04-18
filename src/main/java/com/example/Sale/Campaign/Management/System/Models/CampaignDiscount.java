
package com.example.Discount.Campaign.Automation.System.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name="campaign_discount")
public class CampaignDiscount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="campaign_discount_id")
    private int campaignDiscountId;
    @Column(name="discount")
    private double discount;

    @ManyToOne
    @JoinColumn(name="product_id")
    @JsonBackReference(value = "product-campaignDiscount")
    private Product product;

    @ManyToOne
    @JoinColumn(name="campaign_id")
    @JsonBackReference(value = "campaign-campaignDiscount")
    private Campaign campaign;

    public int getCampaignDiscountId() {
        return campaignDiscountId;
    }

    public void setCampaignDiscountId(int campaignDiscountId) {
        this.campaignDiscountId = campaignDiscountId;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Campaign getCampaign() {
        return campaign;
    }

    public void setCampaign(Campaign campaign) {
        this.campaign = campaign;
    }

    public CampaignDiscount() {
    }

    public CampaignDiscount(int campaignDiscountId, double discount, Product product, Campaign campaign) {
        this.campaignDiscountId = campaignDiscountId;
        this.discount = discount;
        this.product = product;
        this.campaign = campaign;
    }
}
