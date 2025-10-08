package com.example.batchdemo.model;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Customer{
    @Id
    private int id;
    private String name;
    private String ordername;
    private int price;
    private String billingDate;
    private String city;
    private String state;
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getOrdername() {
        return ordername;
    }
    public void setOrdername(String ordername) {
        this.ordername = ordername;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public String getBillingDate() {
        return billingDate;
    }
    public void setBillingDate(String billingDate) {
        this.billingDate = billingDate;
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public String getState() {
        return state;
    }
    public void setState(String state) {
        this.state = state;
    }

    
}
