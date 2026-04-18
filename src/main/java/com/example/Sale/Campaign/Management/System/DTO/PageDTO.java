
package com.example.Discount.Campaign.Automation.System.DTO;

import com.example.Discount.Campaign.Automation.System.Models.Product;

import java.util.List;

public class PageDTO {
    private List<Product> products;
    private int totalpages;
    private int size;
    private int pagenumber;

    public List<Product> getProducts() {
        return products;
    }
    public void setProducts(List<Product> products) {
        this.products = products;
    }
    public int getTotalpages() {
        return totalpages;
    }
    public void setTotalpages(int totalpages) {
        this.totalpages = totalpages;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public int getPagenumber() {
        return pagenumber;
    }

    public void setPagenumber(int pagenumber) {
        this.pagenumber = pagenumber;
    }
}
