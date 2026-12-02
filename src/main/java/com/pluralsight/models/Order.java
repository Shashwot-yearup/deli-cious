package com.pluralsight.models;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Order {

    //Attribute to store all the product in a list
    private List<OrderItem> items;

    //Constructor
    public Order() {
        this.items = new ArrayList<>();
    }

    //Getter to make sure that other class can not change the list.
    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    //Method to add product to the order
    public void addItem(OrderItem item) {

        if (item == null) {
            throw new NullPointerException("item cannot be null");
        }

        items.add(item);
    }

    //Method calculate the total price
    public BigDecimal getTotalPrice() {

        return items.stream()
                .map(OrderItem::getPrice)
                .reduce(new BigDecimal("0.00"), BigDecimal::add)
                .setScale(2, RoundingMode.HALF_EVEN);
    }

    //Method to count how many sandwich are in the order
    public long getSandwichCount() {

        return items.stream()
                .filter(Sandwich.class::isInstance) //Search for only Sandwich objects
                .count();
    }

    //Method to check the order contains a drink or chip
    public boolean hasDrinkOrChips() {
        return items.stream()
                .anyMatch(item -> item instanceof Drink || item instanceof Chips);//Checks if the item is chips or drink
    }

    //Method to check if it is valid to checkout
    public boolean isValidCheckout() {
        return getSandwichCount() > 0 || hasDrinkOrChips();//Checks if order has any of this item
    }

    //Method to check if the order is empty
    public boolean isEmpty() {
        return items.isEmpty();
    }

    //Method to return the number of product in the order
    public int getItemCount() {
        return items.size();
    }

    //Method to create a list of order descriptions for checkout
    public List<String> getSummaryLines() {
        return items.stream()
                .map(item ->
                        item.getDescription()
                                + "\nPrice: $"
                                + item.getPrice()
                                .setScale(2, RoundingMode.HALF_UP)
                                .toPlainString() //Converts the BigDecimal into a normal String
                ).collect(Collectors.toList()); //Collects the description into a list
    }

    //Method to remove all the product from the list
    public void clear() {
        items.clear();
    }
}