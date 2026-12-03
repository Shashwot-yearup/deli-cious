package com.pluralsight.ui;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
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
                    case 1,-1 -> running = false;
                    default -> {}
                }
            }

        } finally {
            screen.stopScreen();
        }
    }

}
