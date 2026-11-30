package com.pluralsight;

import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;

import java.awt.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;

public class DisplayScreen {

    //private ArrayList<Vehicle> vehicles = new ArrayList<>();

    public void displayMenu() throws IOException {

        // Create terminal
        Screen screen = new TerminalScreen(
                new DefaultTerminalFactory().createTerminal()
        );

        screen.startScreen();

        int selected = 0;

        String[] options = {
                "By price range",
                "By make/model",
                "By year range",
                "By color",
                "By mileage range",
                "By vehicle type",
                "list All vehicles",
                "Add Vehicle",
                "Remove Vehicle",
                "Exit"
        };

        boolean running = true;

        while (running) {

            screen.clear();

            TextGraphics graphics = screen.newTextGraphics();

            graphics.setForegroundColor(TextColor.ANSI.RED);
            graphics.putString(5, 1, " DEALERSHIP SYSTEM ");
            graphics.putString(5, 3, " Find your Vehicle: ");

            // Display menu
            for (int i = 0; i < options.length; i++) {

                if (i == selected) {
                    graphics.putString(5, 5 + i, "> " + options[i]);
                } else {
                    graphics.putString(5, 5 + i, "  " + options[i]);
                }
            }

            graphics.putString(4, 40, "Use UP/DOWN and ENTER");

            screen.refresh();

            // Get keyboard input
            KeyStroke key = screen.readInput();

            switch (key.getKeyType()) {

                case ArrowUp:
                    selected--;

                    if (selected < 0) {
                        selected = options.length - 1;
                    }
                    break;

                case ArrowDown:
                    selected++;

                    if (selected >= options.length) {
                        selected = 0;
                    }
                    break;

                case Enter:

                    switch (selected) {
                        case 0 -> searchVehicleByPrice(screen);
                        //case 1 -> // by make and mdle
                        //case 2 -> // year range
                        //case 3 -> // by color
                        //case 4 -> // byu milage range
                        //case 5 ->by vehicl type
                        //case 6 -> // list all vehicle
                        case 7 -> addVehicleScreen(screen);
                        //case 8 -> // remove vehicle
                        case 9 -> running = false;
                        default -> throw new IllegalStateException("Unexpected value: " + selected);
                    }

                    break;

                case Escape:
                    running = false;
                    break;
            }
        }

        screen.stopScreen();
    }

    private String getInput(Screen screen, TextGraphics graphics,
                            int x, int y) throws IOException {

        StringBuilder input = new StringBuilder();

        while (true) {

            // Clear previous input
            graphics.putString(x, y, "                    ");

            // Display current input
            graphics.putString(x, y, input.toString());

            // Position blinking cursor
            screen.setCursorPosition(
                    new com.googlecode.lanterna.TerminalPosition(
                            x + input.length(), y
                    )
            );

            screen.refresh();

            KeyStroke key = screen.readInput();

            if (key == null) {
                continue;
            }

            if (key.getKeyType() == KeyType.Enter) {
                return input.toString();

            } else if (key.getKeyType() == KeyType.Backspace) {

                if (input.length() > 0) {
                    input.deleteCharAt(input.length() - 1);
                }

            } else if (key.getKeyType() == KeyType.Character) {
                input.append(key.getCharacter());

            } else if (key.getKeyType() == KeyType.Escape) {
                return null;
            }
        }
    }

    private void addVehicleScreen(Screen screen) throws IOException {

        screen.clear();

        TextGraphics graphics = screen.newTextGraphics();

        graphics.putString(3, 2, " ADD VEHICLE ");

        // Display labels
        graphics.putString(5, 5, "VIN:");
        graphics.putString(5, 6, "Make:");
        graphics.putString(5, 7, "Model:");
        graphics.putString(5, 8, "Year:");
        graphics.putString(5, 9, "Price:");

        graphics.putString(5, 12, "Press ESC to return to menu");

        screen.refresh();

        // Get vehicle information
        String vin = getInput(screen, graphics, 9, 5);
        if (vin == null) return;

        String make = getInput(screen, graphics, 10, 6);
        if (make == null) return;

        String model = getInput(screen, graphics, 11, 7);
        if (model == null) return;

        String year = getInput(screen, graphics, 10, 8);
        if (year == null) return;

        String price = getInput(screen, graphics, 11, 9);
        if (price == null) return;


        // Display entered information
        screen.clear();

        graphics = screen.newTextGraphics();

        graphics.putString(5, 2, " VEHICLE INFORMATION ");

        graphics.putString(5, 5, "VIN: " + vin);
        graphics.putString(5, 6, "Make: " + make);
        graphics.putString(5, 7, "Model: " + model);
        graphics.putString(5, 8, "Year: " + year);
        graphics.putString(5, 9, "Price: " + price);

        graphics.putString(5, 12, "Press any key to return");

        screen.refresh();

        screen.readInput();

        screen.clear();
        screen.refresh();
    }


    private void searchVehicleByPrice(Screen screen) throws IOException {

        screen.clear();

        TextGraphics graphics = screen.newTextGraphics();

        graphics.putString(5, 2, " SEARCH VEHICLE BY PRICE ");

        graphics.putString(5, 5, "Enter your price range:");
        graphics.putString(5, 6, "MIN Price:");
        graphics.putString(5, 7, "MAX Price:");

        graphics.putString(5, 12, "Press ESC to return to menu");

        screen.refresh();

        // Get minimum price
        String minPriceInput = getInput(screen, graphics, 16, 6);
        if (minPriceInput == null) return;

        // Get maximum price
        String maxPriceInput = getInput(screen, graphics, 16, 7);
        if (maxPriceInput == null) return;

        double minPrice;
        double maxPrice;

        try {
            minPrice = Double.parseDouble(minPriceInput);
            maxPrice = Double.parseDouble(maxPriceInput);

            if (minPrice > maxPrice) {
                throw new IllegalArgumentException();
            }

        } catch (IllegalArgumentException e) {

            screen.clear();
            graphics = screen.newTextGraphics();

            graphics.putString(5, 5, "Invalid price range!");
            graphics.putString(5, 7, "Press any key to return.");

            screen.refresh();
            screen.readInput();
            return;
        }
    }
}