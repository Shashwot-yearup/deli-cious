package com.pluralsight.models;

import java.math.BigDecimal;

public class Chips extends OrderItem {
    private ChipType type;

    public Chips(ChipType type) {

        super("Chips");

        if (type == null) {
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

    //Override method to return the description of the chips
    @Override
    public String getDescription() {

        String chipName = switch (type) {
            case ORIGINAL -> "Original";

            case BBQ -> "BBQ";

            case SOUR_CREAM_AND_ONION -> "Sour Cream and Onion";

            case SALT_AND_VINEGAR -> "Salt and Vinegar";

            case JALAPENO -> "Jalapeno";
        };

        return chipName + " Chips";
    }
}