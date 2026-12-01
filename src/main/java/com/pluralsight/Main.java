package com.pluralsight;

import com.pluralsight.ui.DisplayScreen;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {

        //Creates a new object
        DisplayScreen screen = new DisplayScreen();

        //Calls the method run in DisplayScreen();
        screen.displayMenu();
    }
}
