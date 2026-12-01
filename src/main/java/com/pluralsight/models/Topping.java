package com.pluralsight.models;

import java.math.BigDecimal;

public class Topping {

    //Attributes
    private String name;
    private ToppingCategory category;
    private BigDecimal price;
    private BigDecimal extraPrice;
    private int quantity;

    //Constructor
    public Topping(String name, ToppingCategory category, BigDecimal price, BigDecimal extraPrice, int quantity) {

        this.name = name;
        this.category = category;

        if (category == ToppingCategory.REGULAR) {
            this.price = BigDecimal.ZERO;
            this.extraPrice = BigDecimal.ZERO;
        } else {
            this.price = price;
            this.extraPrice = extraPrice;
        }

        this.quantity = quantity;
    }

    //Getters
    public ToppingCategory getCategory() {
        return category;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    //Method to add extra portion
    public void addExtra() {
        quantity++;
    }

    //Method to calculate topping price
    public BigDecimal getPrice() {
        if (category == ToppingCategory.REGULAR) {
            return BigDecimal.ZERO;
        }

        BigDecimal extraCost = extraPrice.multiply(
                BigDecimal.valueOf(quantity - 1));

        return price.add(extraCost);
    }
}