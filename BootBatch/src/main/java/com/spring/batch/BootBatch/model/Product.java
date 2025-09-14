package com.spring.batch.BootBatch.model;

public class Product {

    private String productID;
    private String title;
    private String description;
    private String price;
    private String discount;
    private Double discountedPrice;

    public Product(String productID, String title, String description, String price, String discount) {
        this.productID = productID;
        this.title = title;
        this.description = description;
        this.price = price;
        this.discount = discount;
    }

    public Product() {
    }

    public String getProductID() {
        return productID;
    }

    public void setProductID(String productID) {
        this.productID = productID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getDiscount() {
        return discount;
    }

    public void setDiscount(String discount) {
        this.discount = discount;
    }
    public Double getDiscountedPrice() {
        return discountedPrice;
    }

    public void setDiscountedPrice(Double discountedPrice) {
        this.discountedPrice = discountedPrice;
    }
}
