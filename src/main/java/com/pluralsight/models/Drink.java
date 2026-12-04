package com.pluralsight.models;

import java.math.BigDecimal;

public class Drink extends OrderItem {

    //Attributes
    private DrinkSize size;
    private DrinkFlavor flavor;

    //Constructor
    public Drink(DrinkSize size, DrinkFlavor flavor) {
        super("Drink");

        if (size == null || flavor == null) {
            throw new IllegalArgumentException("Drink size and flavor cannot be null");
        }
        this.size = size;
        this.flavor = flavor;
    }

    //Getters
    public DrinkFlavor getFlavor() {
        return flavor;
    }

    public DrinkSize getSize() {
        return size;
    }

    //Override method to calculate drink price
    @Override
    public BigDecimal getPrice() {
        return switch (size) {
            case SMALL -> new BigDecimal("2.00");

            case MEDIUM -> new BigDecimal("2.50");

            case LARGE -> new BigDecimal("3.00");
        };
    }

    //Override method to return the drink description
    @Override
    public String getDescription() {
        return size.name().replace("_", " ")
                + " "
                + flavor.name().replace("_", " ")
                + " Drink";
    }
}