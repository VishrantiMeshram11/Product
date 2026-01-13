package com.example.product.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "productid", "name", "cost", "type" })
public class Product {

    @JsonProperty("productid")
    private  int productid;
    private String name;
    private double cost;
    private String type;

    public Product(int productid, String name, double cost, String type) {
        this.productid = productid;
        this.name = name;
        this.cost = cost;
        this.type = type;
    }

    public int getProductid() {
        return productid;
    }

    public void setProductid(int productid) {
        this.productid = productid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
