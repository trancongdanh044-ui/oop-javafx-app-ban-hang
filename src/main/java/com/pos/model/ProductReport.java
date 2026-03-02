package com.pos.model;

public class ProductReport {
    private int productId;
    private String productName;
    private int quantitySold;
    private double revenue;

    public ProductReport(int productId, String productName, int quantitySold, double revenue) {
        this.productId = productId;
        this.productName = productName;
        this.quantitySold = quantitySold;
        this.revenue = revenue;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantitySold() {
        return quantitySold;
    }

    public double getRevenue() {
        return revenue;
    }

    public void setQuantitySold(int quantitySold) {
        this.quantitySold = quantitySold;
    }

    public void setRevenue(double revenue) {
        this.revenue = revenue;
    }
}
