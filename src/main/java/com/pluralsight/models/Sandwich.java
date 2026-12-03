package com.pluralsight.models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Sandwich extends OrderItem {

    //Attributes
    private BreadType bread;
    private SandwichSize size;
    private List<Topping> toppings;
    private boolean toasted;

    //Constructor
    public Sandwich(BreadType bread, SandwichSize size) {
        this(bread,
                size,
                false);
    }

    //Overload constructor
    public Sandwich(BreadType bread, SandwichSize size, boolean toasted) {
        super("sandwich");

        if (bread == null || size == null || toasted) {
            throw new IllegalArgumentException("bread and sandwich size cannot be null");
        }

        this.bread = bread;
        this.size = size;
        this.toasted = toasted;
        this.toppings = new ArrayList<>();

    }

    //Getters
    public BreadType getBread() {
        return bread;
    }

    public SandwichSize getSize() {
        return size;
    }

    public List<Topping> getTopping() {
        return Collections.unmodifiableList(toppings); //Method to make sure that other can not change toppings later
    }

    public boolean isToasted() {
        return toasted;
    }


    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    public void addTopping(Topping topping) {

        if (topping == null) {
            throw new IllegalArgumentException("topping cannot be null");
        }

        toppings.add(topping);
    }

    //Method to return the basePrice of the sandwich by its selected size
    private BigDecimal getBasePrice() {
        return switch (size) {
            case FOUR_INCHES -> new BigDecimal("5.50");

            case EIGHT_INCHES -> new BigDecimal("7.00");

            case TWELVE_INCHES -> new BigDecimal("8.50");
        };
    }

    //Override method to calculate price
    @Override
    public BigDecimal getPrice() {
        return toppings.stream()
                .map(Topping::getPrice) //Gets the price of each topping
                .reduce(getBasePrice(), //.reduce() combines all the prices into one BigDecimal
                        (total, toppingsPrice) -> total.add(toppingsPrice)); //adds the topping price to the total price.
    }


    @Override
    public String getDescription() {

        String toppingDescription = toppings.stream()
                .map(topping -> {
                    String name = topping.getName();

                    //Displays the quantity if its > 1
                    if (topping.getQuantity() > 1) {
                        name += " x " + topping.getQuantity();
                    }
                    return name;
                })
                .collect(Collectors.joining(", ")); //combines all the topping and separate by comma

        //Displays none if the user does not select anything
        if (toppingDescription.isEmpty()) {
            toppingDescription = "None";
        }

        //return sandwich information as a formatted string.
        return size.name().replace("_", " ")
                + " "
                + bread.name()
                + " Sandwich"
                + "\nToppings: " + toppingDescription
                + "\nToasted: " + (toasted ? "Yes" : "No");
    }
}