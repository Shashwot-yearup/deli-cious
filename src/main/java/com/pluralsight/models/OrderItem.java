package com.pluralsight.models;

public abstract class OrderItem implements Priceable {

    //Attributes
    private String name;

    //Constructor
    public OrderItem(String name) {
        this.name = name;
    }

    //Getter
    public String getName() {
        return name;
    }

    //Abstract Method
    public abstract String getDescription();
}
