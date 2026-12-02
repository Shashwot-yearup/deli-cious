package com.pluralsight.models;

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


}