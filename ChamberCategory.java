package com;

public class ChamberCategory {
    private String category; // UML: RoomKind
    private double price; // UML: Money

    public ChamberCategory(String category, double price) {
        // Defensive: Price validation
        if (price <= 0) throw new IllegalArgumentException("Price must be a positive value.");
        if (category == null || category.trim().isEmpty()) throw new IllegalArgumentException("Chamber category is required.");
        
        this.category = category;
        this.price = price;
    }

    public String getCategory() { return category; }
    public double getPrice() { return price; }
}
