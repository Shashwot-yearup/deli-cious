package com.pluralsight.models;

import java.util.ArrayList;
import java.util.List;

public class Order {

    //Attribute to store all the product in a list
    private List<OrderItem> items;

    //Constructor
    public Order() {
        this.items = new ArrayList<>();
    }

    //Method to add product to the order
    public void addItem(OrderItem item) {
        if (item == null) {
            throw new NullPointerException("item cannot be null");
        }

        items.add(item);

    }
}