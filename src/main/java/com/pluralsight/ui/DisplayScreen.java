package com.pluralsight.ui;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.swing.SwingTerminalFontConfiguration;

import com.googlecode.lanterna.terminal.Terminal;
import com.pluralsight.models.*;
import com.pluralsight.util.ReceiptService;
import com.pluralsight.util.ReceiptWriter;

import java.awt.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Path;

public class DisplayScreen {

    //Method to start the terminal screen
    public void displayMenu() throws IOException {

        DefaultTerminalFactory factory = new DefaultTerminalFactory();

        factory.setTerminalEmulatorTitle("DELI-cious TUI");

        // Set font, font size, and anti-aliasing
        SwingTerminalFontConfiguration fontConfig =
                SwingTerminalFontConfiguration.newInstance(
                        new Font("Consolas", Font.PLAIN, 16)
                );

        factory.setTerminalEmulatorFontConfiguration(fontConfig);

        Terminal terminal = factory.createTerminalEmulator();

        Screen screen = new TerminalScreen(terminal);

        screen.startScreen();

        boolean running = true;

        try {

            while (running) {

                String[] options = {
                        "1) New Order",
                        "0) Exit"
                };

                int selected = showMenu(
                        screen,
                        options,
                        "Main Menu"
                );

                switch (selected) {
                    case 0 -> orderScreen(screen);
                    case 1, -1 -> running = false;
                    default -> {
                    }
                }
            }

        } finally {
            screen.stopScreen();
        }
    }

    //Method to menu Screen to the customer while creating a order
    private void orderScreen(Screen screen) throws IOException {

        //Create a new order
        Order order = new Order();

        //Create a new ReceiptService
        ReceiptService receiptService = new ReceiptWriter();

        boolean ordering = true;

        while (ordering) {

            String[] options = {
                    "Add Sandwich",
                    "Add Drink",
                    "Add Chips",
                    "View Order",
                    "Checkout",
                    "Cancel Order"
            };


            int selected = showMenu(screen, options, "New Order");

            switch (selected) {
                case 0 -> {
                    Sandwich sandwich = addSandwich(screen);

                    if (sandwich != null) {
                        order.addItem(sandwich);
                        showMessage(screen, "Sandwich added to your order");
                    }
                }

                case 1 -> addDrink(screen, order);

                case 2 -> addChips(screen, order);

                case 3 -> {
                    if (order.isEmpty()) {
                        showMessage(screen, "Order is empty!");
                    } else {
                        StringBuilder summary = new StringBuilder();

                        //Add each item description and price to the order summary
                        order.getSummaryLines().forEach(line -> {
                            summary.append(line).append("\n\n");
                        });

                        //Display the order total
                        summary.append("Total: $")
                                .append(order.getTotalPrice()
                                        .setScale(2, RoundingMode.HALF_UP)
                                        .toPlainString());

                        showMessage(screen, summary.toString());
                    }

                }

                case 4 -> {
                    if (!order.isValidCheckout()) {
                        showMessage(screen, "You order can't be checked out!\n" +
                                "Add a sandwich or a drink or chips");
                    } else {
                        try {
                            Path receiptPath = receiptService.saveReceipt(order);

                            showMessage(screen,
                                    "Checkout sucessfull!!\n\n"
                                            + "Your receipt has been saved successfully.\n"
                                            + receiptPath.toString());

                            //Ends the current ordering after checkout!
                            ordering = false;

                        } catch (IOException e) {
                            showMessage(screen,
                                    "Unable to save the receipt\n"
                                            + "Please try again later.");
                        }
                    }
                }

                case 5, -1 -> ordering = false;
            }
        }
    }

    //Method to draw the menu and return the option selected
    private int showMenu(Screen screen, String[] options, String title) throws IOException {
        int selected = 0;
        while (true) {

            //Gets the terminal drawing tool
            TextGraphics textGraphics = screen.newTextGraphics();

            screen.clear();

            //Draw the application heading
            textGraphics.setForegroundColor(TextColor.ANSI.BLUE);
            textGraphics.putString(5, 6, "*****************");
            textGraphics.putString(5, 7, "    Welcome to DELI-cious   ");
            textGraphics.putString(5, 8, "*****************");

            //Display the instructions
            textGraphics.setForegroundColor(TextColor.ANSI.CYAN);
            textGraphics.putString(5, 2, "Use UP/DOWN arrows to navigate");
            textGraphics.putString(5, 3, "Press ENTER to select");
            textGraphics.putString(5, 4, "Press ESC to go back");

            //Draw the menu title
            textGraphics.setForegroundColor(TextColor.ANSI.GREEN);
            textGraphics.putString(5, 10, title);

            //Draw each menu options
            for (int i = 0; i < options.length; i++) {
                int y = 12 + i;

                if (i == selected) {
                    textGraphics.setForegroundColor(TextColor.ANSI.RED);
                    textGraphics.putString(5, y, "> " + options[i]);
                } else {
                    textGraphics.setForegroundColor(TextColor.ANSI.RED);
                    textGraphics.putString(5, y, " " + options[i]);
                }
            }

            //Refresh the terminal to show the updated menu
            screen.refresh();

            // Read the user's keyboard input
            KeyStroke key = screen.readInput();

            if (key.getKeyType() == KeyType.ArrowUp) {
                selected = (selected - 1 + options.length) % options.length;
            } else if (key.getKeyType() == KeyType.ArrowDown) {
                selected = (selected + 1) % options.length;
            } else if (key.getKeyType() == KeyType.Enter) {
                return selected;
            } else if (key.getKeyType() == KeyType.Escape) {
                return -1;
            }
        }
    }

    //Method to display a message and wait for the user to continue.
    private void showMessage(Screen screen, String message) throws IOException {
        screen.clear();

        TextGraphics textGraphics = screen.newTextGraphics();

        textGraphics.setForegroundColor(TextColor.ANSI.YELLOW);
        textGraphics.putString(5, 5, "Deli-cious");

        // Split the message at each newline and draw each line separately.
        String[] lines = message.split("\n");

        textGraphics.setForegroundColor(TextColor.ANSI.RED);

        for (int i = 0; i < lines.length; i++) {
            textGraphics.putString(5, 8 + i, lines[i]);
        }

        textGraphics.setForegroundColor(TextColor.ANSI.MAGENTA);
        textGraphics.putString(5, 20, "Press Any Key to Continue");

        screen.refresh();

        screen.readInput();
    }

    //Method to let customer chose their sandwich
    private Sandwich addSandwich(Screen screen) throws IOException {

        // Sandwich size options
        String[] sizeOptions = {
                "4 Inch",
                "8 Inch",
                "12 Inch"
        };

        int selectedSize = showMenu(screen, sizeOptions, "Choose Sandwich Size");

        //Return to the order menu if escape is pressed
        if (selectedSize == -1) {
            return null;
        }

        //Converts the selected menu option into a SandwichSize enum
        SandwichSize size = switch (selectedSize) {
            case 0 -> SandwichSize.FOUR_INCHES;
            case 1 -> SandwichSize.EIGHT_INCHES;
            case 2 -> SandwichSize.TWELVE_INCHES;
            default -> throw new IllegalStateException("Invalid sandwich size");
        };

        //Bread options
        String[] breadOptions = {
                "White",
                "Wheat",
                "Rye",
                "Wrap"
        };

        int selectedBread = showMenu(screen, breadOptions, "Choose Bread Size");

        //Return to the order menu if escape is pressed
        if (selectedBread == -1) {
            return null;
        }

        //Converts the selected menu to breadType enum
        BreadType bread = switch (selectedBread) {
            case 0 -> BreadType.WHITE;
            case 1 -> BreadType.WHITE_BREAD;
            case 2 -> BreadType.RYE;
            case 3 -> BreadType.WRAP;
            default -> throw new IllegalStateException("Invalid bread type");
        };

        String[] toastOptions = {
                "Yes",
                "NO"
        };
        int selectedToast = showMenu(screen, toastOptions, "Would you like your sandwich toasted?");

        //Return to the order menu if escape is pressed
        if (selectedToast == -1) {
            return null;
        }

        boolean toasted = switch (selectedToast) {
            case 0 -> true;
            case 1 -> false;
            default -> throw new IllegalStateException("Invalid toast type");
        };

        Sandwich sandwich = new Sandwich(bread, size, toasted);

        //customer choose meat
        addMeat(screen, sandwich);

        //customer choose cheese
        addCheese(screen, sandwich);

        //customer choose regularTopping
        addRegularToppings(screen, sandwich);

        return sandwich;
    }

    //Method to let the customer choose meat for their sandwich
    private void addMeat(Screen screen, Sandwich sandwich) throws IOException {
        String[] MeatOptions = {
                "Steak",
                "Ham",
                "Salami",
                "Roast Beef",
                "Chicken",
                "Bacon",
                "No Meat"
        };
        int selectedMeat = showMenu(screen, MeatOptions, "Choose Meat");

        if (selectedMeat == -1) {
            return;
        }

        //convert the selected option int into a meat name
        String meat = switch (selectedMeat) {
            case 0 -> "Steak";
            case 1 -> "Ham";
            case 2 -> "Salami";
            case 3 -> "Roast Beef";
            case 4 -> "Chicken";
            case 5 -> "Bacon";
            case 6 -> "No Meat";
            default -> throw new IllegalStateException("Invalid meat");
        };

        //if statement to add the selected meat to the sandwich
        if (!meat.equals("No Meat")) {

            Topping topping = new Topping(
                    meat,
                    ToppingCategory.PREMIUM,
                    getMeatPrice(sandwich.getSize()),
                    getExtraMeatPrice(sandwich.getSize()),
                    1
            );

            sandwich.addTopping(topping);

            //Ask the customer if they want extra meat
            String[] extraMeatOptions = {"NO", "YES"};

            int extraSelectedMeat = showMenu(screen,
                    extraMeatOptions,
                    "Would you like extra meat?" + meat + "?");

            if (extraSelectedMeat == 1) {
                topping.addExtra();
            }

            showMessage(screen, meat + "Added to your sandwich");
        }
    }

    //Method to get the first meat price based on sandwich size
    private BigDecimal getMeatPrice(SandwichSize size) {
        return switch (size) {
            case FOUR_INCHES -> new BigDecimal("1.00");
            case EIGHT_INCHES -> new BigDecimal("2.00");
            case TWELVE_INCHES -> new BigDecimal("3.00");
        };
    }

    //Method to get the Extra meat price based on sandwich size
    private BigDecimal getExtraMeatPrice(SandwichSize size) {
        return switch (size) {
            case FOUR_INCHES -> new BigDecimal("0.50");
            case EIGHT_INCHES -> new BigDecimal("1.00");
            case TWELVE_INCHES -> new BigDecimal("1.50");
        };
    }

    //Method to add cheese to the customer order
    private void addCheese(Screen screen, Sandwich sandwich) throws IOException {
        String[] Options = {
                "American",
                "Provolone",
                "Swiss",
                "Cheddar",
                "Pepper Jack",
                "No Cheese"
        };
        int selectedCheese = showMenu(screen, Options, "Choose Cheese");

        if (selectedCheese == -1 || selectedCheese == 5) {
            return;
        }

        String cheese = switch (selectedCheese) {
            case 0 -> "American";
            case 1 -> "Provolone";
            case 2 -> "Swiss";
            case 3 -> "Cheddar";
            case 4 -> "Pepper Jack";
            default -> null;
        };

        if (cheese != null) {
            Topping topping = new Topping(
                    cheese,
                    ToppingCategory.PREMIUM,
                    getCheesePrice(sandwich.getSize()),
                    getExtraCheesePrice(sandwich.getSize()),
                    1
            );

            sandwich.addTopping(topping);
            //Ask the customer if they want extra meat
            String[] extraCheeseOptions = {"NO", "YES"};

            int extraSelectedCheese = showMenu(screen,
                    extraCheeseOptions,
                    "Would you like extra " + cheese + "?");

            if (extraSelectedCheese == 1) {
                topping.addExtra();
            }

            showMessage(screen, cheese + "Added to your sandwich");
        }
    }

    //Method to get the first cheese price based on sandwich size
    private BigDecimal getCheesePrice(SandwichSize size) {
        return switch (size) {
            case FOUR_INCHES -> new BigDecimal("0.75");
            case EIGHT_INCHES -> new BigDecimal("1.50");
            case TWELVE_INCHES -> new BigDecimal("2.25");
        };
    }

    //Method to get the first cheese price based on sandwich size
    private BigDecimal getExtraCheesePrice(SandwichSize size) {
        return switch (size) {
            case FOUR_INCHES -> new BigDecimal("0.30");
            case EIGHT_INCHES -> new BigDecimal("0.60");
            case TWELVE_INCHES -> new BigDecimal("0.90");
        };
    }

    //Method to add regular topping
    private void addRegularToppings(Screen screen, Sandwich sandwich) throws IOException {
        String[] Options = {
                "Lettuce",
                "Tomatoes",
                "Onions",
                "Peppers",
                "Cucumbers",
                "Pickles",
                "Jalapenos",
                "Mayonnaise",
                "Mustard",
                "Ranch",
                "Oil and Vinegar",
                "Finish Adding Toppings"
        };

        boolean addToppings = true;

        while (addToppings) {
            int selectedTopping = showMenu(screen, Options, "Choose Regular Topping");

            switch (selectedTopping) {
                case 0 -> {
                    addRegularTopping(sandwich, "Lettuce");
                    showMessage(screen, "Lettuce added!");
                }
                case 1 -> {
                    addRegularTopping(sandwich, "Tomatoes");
                    showMessage(screen, "Tomatoes added!");
                }
                case 2 -> {
                    addRegularTopping(sandwich, "Onions");
                    showMessage(screen, "Onions added!");
                }
                case 3 -> {
                    addRegularTopping(sandwich, "Peppers");
                    showMessage(screen, "Peppers added!");
                }
                case 4 -> {
                    addRegularTopping(sandwich, "Cucumbers");
                    showMessage(screen, "Cucumbers added!");
                }
                case 5 -> {
                    addRegularTopping(sandwich, "Pickles");
                    showMessage(screen, "Pickles added!");
                }
                case 6 -> {
                    addRegularTopping(sandwich, "Jalapenos");
                    showMessage(screen, "Jalapenos added!");
                }
                case 7 -> {
                    addRegularTopping(sandwich, "Mayonnaise");
                    showMessage(screen, "Mayonnaise added!");
                }
                case 8 -> {
                    addRegularTopping(sandwich, "Mustard");
                    showMessage(screen, "Mustard added!");
                }
                case 9 -> {
                    addRegularTopping(sandwich, "Ranch");
                    showMessage(screen, "Ranch added!");
                }
                case 10 -> {
                    addRegularTopping(sandwich, "Oil and Vinegar");
                    showMessage(screen, "Oil and Vinegar added!");
                }
                case 11, -1 -> addToppings = false;
            }
        }
    }

    //Method to create topping with no price
    private void addRegularTopping(Sandwich sandwich, String name) throws IOException {
        Topping topping = new Topping(
                name,
                ToppingCategory.REGULAR,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                1
        );
        sandwich.addTopping(topping);
    }

    //Method to addDrink
    private void addDrink(Screen screen, Order order) throws IOException {
        String[] sizeOptions = {
                "Small - $2.00",
                "Medium - $2.50",
                "Large - $3.00",
        };

        int sizeSelected = showMenu(screen, sizeOptions, "Choose Drink Size");

        if (sizeSelected == -1) {
            return;
        }

        DrinkSize size = switch (sizeSelected) {
            case 0 -> DrinkSize.SMALL;
            case 1 -> DrinkSize.MEDIUM;
            case 2 -> DrinkSize.LARGE;
            default -> null;
        };

        //Ask the customer to choose a drink flavor
        String[] flavorOptions = {
                "Coke",
                "Dr Pepper",
                "Sprite",
                "Fanta",
                "Lemonade",
                "Water"
        };

        int flavorSelected = showMenu(screen, flavorOptions, "Choose Drink Flavor");

        if (flavorSelected == -1) {
            return;
        }

        //Convert the menu selection into DrinkFlavor enum
        DrinkFlavor flavor = switch (flavorSelected) {
            case 0 -> DrinkFlavor.COKE;
            case 1 -> DrinkFlavor.DR_PEPPER;
            case 2 -> DrinkFlavor.SPRITE;
            case 3 -> DrinkFlavor.FANTA;
            case 4 -> DrinkFlavor.LEMONADE;
            case 5 -> DrinkFlavor.WATER;
            default -> null;
        };

        //Create the drink and add it to the order
        Drink drink = new Drink(size, flavor);
        order.addItem(drink);

        //confirm message that the drink was added
        showMessage(screen, drink.getDescription()
                + "\nPrice: $" + drink.getPrice().toPlainString()
                + "\n\nDrink added to your order!");
    }

    //Method to add chips
    private void addChips(Screen screen, Order order) throws IOException {
        String[] chipsOptions = {
                "Original",
                "BBQ",
                "Sour Cream and Onion",
                "Salt and Vinegar",
                "Jalapeno"
        };

        int selected = showMenu(screen, chipsOptions, "Choose chip flavor");

        if (selected == -1) {
            return;
        }

        ChipType type = switch (selected) {
            case 0 -> ChipType.ORIGINAL;
            case 1 -> ChipType.BBQ;
            case 2 -> ChipType.SOUR_CREAM_AND_ONION;
            case 3 -> ChipType.SALT_AND_VINEGAR;
            case 4 -> ChipType.JALAPENO;
            default -> null;
        };

        //Create the drink and add it to the order
        Chips chip = new Chips(type);
        order.addItem(chip);

        //confirm message that the drink was added
        showMessage(screen, chip.getDescription()
                + "\nPrice: $" + chip.getPrice().toPlainString()
                + "\n\nDrink added to your order!");
    }
}