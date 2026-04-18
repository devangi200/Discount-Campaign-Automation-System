
package com.example.Discount.Campaign.Automation.System.Models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="product_id")
    private int productId;
    private String title;
    private double mrp;
    private double currentprice;
    private double discount;
    private int inventory;
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<ProductPriceHistory> priceHistories;

    public List<ProductPriceHistory> getPriceHistories() {
        return priceHistories;
    }

    public void setPriceHistories(List<ProductPriceHistory> priceHistories) {
        this.priceHistories = priceHistories;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getMrp() {
        return mrp;
    }

    public void setMrp(double mrp) {
        this.mrp = mrp;
    }

    public double getCurrentprice() {
        return currentprice;
    }

    public void setCurrentprice(double currentprice) {
        this.currentprice = currentprice;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public int getInventory() {
        return inventory;
    }

    public void setInventory(int inventory) {
        this.inventory = inventory;
    }

    public Product() {
    }

    public Product(int productId, String title, double mrp, double currentprice, double discount, int inventory, List<ProductPriceHistory> priceHistories) {
        this.productId = productId;
        this.title = title;
        this.mrp = mrp;
        this.currentprice = currentprice;
        this.discount = discount;
        this.inventory = inventory;
        this.priceHistories = priceHistories;
    }
}
