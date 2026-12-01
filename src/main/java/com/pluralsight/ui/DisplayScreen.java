package com.pluralsight.ui;

import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;

import java.io.IOException;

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
                "New Order",
                "Exit"
        };

        boolean running = true;

        while (running) {

            screen.clear();

            TextGraphics graphics = screen.newTextGraphics();

            graphics.setForegroundColor(TextColor.ANSI.RED);
            graphics.putString(5, 1, " SandWhich System ");
            graphics.putString(5, 3 , " Home Screen ");

            // Display menu
            for (int i = 0; i < options.length; i++) {

                if (i == selected) {
                    graphics.putString(5, 5 + i, "> " + options[i]);
                } else {
                    graphics.putString(5, 5 + i, "  " + options[i]);
                }
            }

            graphics.putString(4, 20, "Use UP/DOWN and ENTER");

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
                        case 0 -> addSandWhich(screen);
                        case 1 -> running = false;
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


    private void addSandWhich(Screen screen) throws IOException {

        String[] options = {
                "1) Add Sandwich",
                "2) Add Drink",
                "3) Add Chips",
                "4) Checkout",
                "0) Cancel Order"
        };

        java.util.ArrayList<String> order = new java.util.ArrayList<>();

        int selected = 0;
        boolean ordering = true;

        while (ordering) {

            screen.clear();

            TextGraphics graphics = screen.newTextGraphics();

            graphics.setForegroundColor(TextColor.ANSI.RED);
            graphics.putString(5, 2, "Order Screen");

            graphics.setForegroundColor(TextColor.ANSI.DEFAULT);

            // Display items already added to the order
            graphics.putString(5, 4, "Current Order:");

            for (int i = 0; i < order.size(); i++) {
                graphics.putString(5, 5 + i, order.get(i));
            }

            // Display menu below the current order
            int menuStart = 7 + order.size();

            for (int i = 0; i < options.length; i++) {

                if (i == selected) {
                    graphics.putString(5, menuStart + i, "> " + options[i]);
                } else {
                    graphics.putString(5, menuStart + i, "  " + options[i]);
                }
            }

            graphics.putString(5, 20, "Use UP/DOWN and ENTER");

            screen.refresh();

            KeyStroke key = screen.readInput();

            if (key == null) {
                continue;
            }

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

                        case 0:
                            order.add("Sandwich");
                            break;

                        case 1:
                            order.add("Drink");
                            break;

                        case 2:
                            order.add("Chips");
                            break;

                        case 3:
                            //checkout(screen, order);
                            ordering = false;
                            break;

                        case 4:
                            order.clear();
                            ordering = false;
                            break;
                    }

                    break;

                case Escape:
                    ordering = false;
                    break;
            }
        }

        screen.clear();
        screen.refresh();
    }
}