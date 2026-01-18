package com;

public class BookerPayee {
    private String paymentCardDetails; // UML Attribute
    private String id; // UML Attribute

    public BookerPayee(String id, String card) {
        // Defensive: Identity aur card details null nahi honi chahiye
        if (id == null || card == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Booker ID and Payment Card details are required.");
        }
        this.id = id;
        this.paymentCardDetails = card;
    }

    public String getId() { return id; }
}
