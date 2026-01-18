package com;

public class Quantity {
    private int number; // UML Attribute

    public Quantity(int number) {
        // Defensive: Kam se kam 1 chamber hona chahiye
        if (number <= 0) throw new IllegalArgumentException("Number of chambers must be at least 1.");
        this.number = number;
    }

    public int getNumber() { return number; }
}
