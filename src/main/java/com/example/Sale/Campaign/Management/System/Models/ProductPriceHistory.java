package com.example.Discount.Campaign.Automation.System.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.sql.Date;
import java.time.LocalDate;

@Entity
@Table(name="price_history")
public class ProductPriceHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="product_history_id")
    private int productHistoryId;
    @ManyToOne
    @JoinColumn(name = "product_id")
    @JsonBackReference
    private Product product;
    @Column(name="date")
    private Date date;
    @Column(name = "discount")
    private double discount;

    @Column(name = "price")
    private double price;

    public ProductPriceHistory() {
    }

    public ProductPriceHistory(int productHistoryId, Product product, Date date, double discount, double price) {
        this.productHistoryId = productHistoryId;
        this.product = product;
        this.date = date;
        this.discount = discount;
        this.price = price;
    }

    public int getProductHistoryId() {
        return productHistoryId;
    }

    public void setProductHistoryId(int productHistoryId) {
        this.productHistoryId = productHistoryId;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
