package com.pluralsight.models;

import java.math.BigDecimal;

public class Chips extends OrderItem{
    private ChipType type;

    public Chips(ChipType type){

        super("Chips");

        if(type == null){
            throw new IllegalArgumentException("Chips type cannot be null");
        }

        this.type = type;
    }

    //Getter
    public ChipType getType() {
        return type;
    }

    //Override method to return the price of the chips
    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("1.50");
    }


}