package com.pluralsight.models;

import java.math.BigDecimal;

public class Drink extends OrderItem{

    //Attributes
    private DrinkSize size;
    private DrinkFlavor flavor;

    //Constructor
    public Drink(DrinkSize size, DrinkFlavor flavor) {
        super("Drink");

        if(size == null || flavor == null){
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


    @Override
    public BigDecimal getPrice() {
        return null;
    }

    @Override
    public String getDescription(){
        return  null;
    }
}
