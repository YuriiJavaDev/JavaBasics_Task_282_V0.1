package com.yurii.pavlenko;

/**
 * Entry point for demonstrating generic DataPair operations.
 */
public class PairLauncherApp {

    public static void main(String[] args) {
        // Create a pair specifically for Strings
        DataPair<String> pair = new DataPair<>("Hello", "World");

        // Retrieve and print both elements separated by a space
        System.out.println(pair.getFirst() + " " + pair.getSecond());
    }
}