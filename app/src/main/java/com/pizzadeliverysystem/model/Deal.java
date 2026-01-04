package com.pizzadeliverysystem.model;


public class Deal {
    private String title;
    private String description;
    private int price;


    public Deal(String title, String description, int price) {
        this.title = title;
        this.description = description;
        this.price = price;
    }


    public int getPrice() { return price; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
}