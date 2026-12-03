package com.pluralsight.ui;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;

import java.io.IOException;

public class DisplayScreen {

    //Method to start the terminal screen
    public void displayMenu() throws IOException {

        //Creates the menu screen
        Screen screen = new TerminalScreen(
                new DefaultTerminalFactory().createTerminal()
        );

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
                        "DELI-cious",
                        options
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
        boolean ordering = true;

        while (ordering) {

            String[] options = {
                    "Add Sandwich",
                    "Add Drink",
                    "Add Chips",
                    "Checkout",
                    "Cancel Order"
            };

        }

        int selected = showMenu(screen, options, "New Order");

        switch (selected) {
            case 0 -> showMessage(screen, "Add Sandwich selected!");

            case 1 -> showMessage(screen, "Add Drink selected!");

            case 2 -> showMessage(screen, "Add Chips selected!");

            case 3 -> showMessage(screen, "Checkout selected!");

            case 4, -1 -> ordering = false;
        }
    }

    //Method to draw the menu and return the option selected
    private int showMessage(Screen screen, String[] options, String title) throws IOException {
        int selected = 0;
        while (true) {

            //Gets the terminal drawing tool
            TextGraphics textGraphics = screen.newTextGraphics();

            screen.clear();

            //Draw the application heading
            textGraphics.setForegroundColor(TextColor.ANSI.YELLOW);
            textGraphics.putString(5, 2, "*****************");
            textGraphics.putString(5, 3, "       DELI-cious");
            textGraphics.putString(5, 4, "*****************");

            //Draw the menu title
            textGraphics.setForegroundColor(TextColor.ANSI.WHITE);
            textGraphics.putString(5, 6, title);

            //Draw each menu options
            for (int i = 0; i < options.length; i++) {
                int y = 8 + i;

                if (i == 0) {
                    textGraphics.setForegroundColor(TextColor.ANSI.GREEN);
                    textGraphics.putString(5, y, "> " + options[i]);
                } else {
                    textGraphics.setForegroundColor(TextColor.ANSI.YELLOW);
                    textGraphics.putString(5, y, " " + options[i]);
                }
            }

            //Display the instructions
            textGraphics.setBackgroundColor(TextColor.ANSI.CYAN);
            textGraphics.putString(5, 16, "Use UP/DOWN arrows to navigate");
            textGraphics.putString(5, 17, "Press ENTER to select");
            textGraphics.putString(5, 18, "Press ESC to go back");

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
}