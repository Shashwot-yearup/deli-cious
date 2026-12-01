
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

    public void displayMenu() throws IOException {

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

                    case 0:
                        orderScreen(screen);
                        break;

                    case 1:
                    case -1:
                        running = false;
                        break;
                }
            }

        } finally {
            screen.stopScreen();
        }
    }

    // --------------------------------
    // ORDER SCREEN
    // --------------------------------

    private void orderScreen(Screen screen) throws IOException {

        boolean ordering = true;

        String[] options = {
                "1) Add Sandwich",
                "2) Add Drink",
                "3) Add Chips",
                "4) Checkout",
                "0) Cancel Order"
        };

        while (ordering) {

            int selected = showOrderMenu(
                    screen,
                    "Order Screen",
                    options
            );

            switch (selected) {

                case 0:
                    showMessage(screen,
                            "Sandwich builder coming next!");
                    break;

                case 1:
                    showMessage(screen,
                            "Drink selection coming next!");
                    break;

                case 2:
                    showMessage(screen,
                            "Chips selection coming next!");
                    break;

                case 3:
                    showMessage(screen,
                            "Checkout screen coming next!");
                    break;

                case 4:
                case -1:
                    ordering = false;
                    break;
            }
        }
    }

    // --------------------------------
    // HOME MENU
    // --------------------------------

    private int showMenu(
            Screen screen,
            String title,
            String[] options
    ) throws IOException {

        int selected = 0;

        while (true) {

            screen.clear();

            TextGraphics graphics = screen.newTextGraphics();

            graphics.setForegroundColor(TextColor.ANSI.RED);

            graphics.putString(5, 2, "======================");
            graphics.putString(5, 3, "      DELI-cious");
            graphics.putString(5, 4, "======================");

            graphics.setForegroundColor(TextColor.ANSI.DEFAULT);

            graphics.putString(5, 6, title);

            for (int i = 0; i < options.length; i++) {

                String prefix = (i == selected) ? "> " : "  ";

                graphics.putString(
                        5,
                        9 + i,
                        prefix + options[i]
                );
            }

            graphics.putString(
                    5, 17, "Use UP/DOWN and ENTER"
            );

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
                    return selected;

                case Escape:
                    return -1;
            }
        }
    }

    // --------------------------------
    // ORDER MENU
    // --------------------------------

    private int showOrderMenu(
            Screen screen,
            String title,
            String[] options
    ) throws IOException {

        int selected = 0;

        while (true) {

            screen.clear();

            TextGraphics graphics = screen.newTextGraphics();

            graphics.setForegroundColor(TextColor.ANSI.RED);

            graphics.putString(5, 2, "======================");
            graphics.putString(5, 3, "      DELI-cious");
            graphics.putString(5, 4, "======================");

            graphics.setForegroundColor(TextColor.ANSI.DEFAULT);

            graphics.putString(5, 6, title);

            graphics.putString(5, 8, "Current Order:");
            graphics.putString(5, 9, "No items added yet.");

            for (int i = 0; i < options.length; i++) {

                String prefix = (i == selected) ? "> " : "  ";

                graphics.putString(
                        5,
                        12 + i,
                        prefix + options[i]
                );
            }

            graphics.putString(
                    5, 20, "Use UP/DOWN and ENTER"
            );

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
                    return selected;

                case Escape:
                    return -1;
            }
        }
    }

    // --------------------------------
    // MESSAGE SCREEN
    // --------------------------------

    private void showMessage(
            Screen screen,
            String message
    ) throws IOException {

        screen.clear();

        TextGraphics graphics = screen.newTextGraphics();

        graphics.putString(5, 5, message);

        graphics.putString(
                5, 8, "Press any key to continue"
        );

        screen.refresh();

        screen.readInput();
    }
}
