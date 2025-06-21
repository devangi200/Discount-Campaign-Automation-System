package com.example.Sale.Campaign.Management.System.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.sql.Date;
import java.util.List;

@Entity
@Table(name = "campaign")
public class Campaign {
    @Override
    public String toString() {
        return "Campaign{" +
                "campaignId=" + campaignId +
                ", title='" + title + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", campaignDiscounts=" + campaignDiscounts +
                '}';
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="campaign_id")
    private int campaignId;
    @Column(name="title")
    private String title;
    @Column(name="start_date")
    private Date startDate;
    @Column(name="end_date")
    private Date endDate;

    @OneToMany(mappedBy = "campaign", cascade =CascadeType.ALL,fetch = FetchType.EAGER)
    @JsonManagedReference(value = "campaign-campaignDiscount")
    private List<CampaignDiscount>campaignDiscounts;

    public int getCampaignId() {
        return campaignId;
    }

    public void setCampaignId(int campaignId) {
        this.campaignId = campaignId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public List<CampaignDiscount> getCampaignDiscounts() {
        return campaignDiscounts;
    }

    public void setCampaignDiscounts(List<CampaignDiscount> campaignDiscounts) {
        this.campaignDiscounts = campaignDiscounts;
    }

    public Campaign(int campaignId, String title, Date startDate, Date endDate, List<CampaignDiscount> campaignDiscounts) {
        this.campaignId = campaignId;
        this.title = title;
        this.startDate = startDate;
        this.endDate = endDate;
        this.campaignDiscounts = campaignDiscounts;
    }

    public Campaign() {
    }
}
