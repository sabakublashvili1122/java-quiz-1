package com.example.demo.dto;

public class ProductStats {

    private final String category;
    private final Double averagePrice;

    public ProductStats(String category, Double averagePrice) {
        this.category = category;
        this.averagePrice = averagePrice;
    }

    public String getCategory() {
        return category;
    }

    public Double getAveragePrice() {
        return averagePrice;
    }
}
