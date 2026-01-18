package com;

public class Visitor {
    private String name;
    private String locationDetails; // UML Attribute

    public Visitor(String name, String address) {
        // Defensive: Validation
        if (name == null || address == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Visitor name and address are required.");
        }
        this.name = name;
        this.locationDetails = address;
    }

    public String getName() { return name; }
    public String getLocationDetails() { return locationDetails; }
}
