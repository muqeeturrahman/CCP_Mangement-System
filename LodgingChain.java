package com.hotel;
import java.util.*;

public class LodgingChain {
    private String id; // UML: id attribute
    private List<Lodging> lodgings = new ArrayList<>();

    public LodgingChain(String id) {
        // Defensive: ID khali nahi honi chahiye
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Chain ID cannot be empty!");
        }
        this.id = id;
    }

    // --- UML Operations Start ---
    
    public void makeBooking() {
        System.out.println("Making booking in network: " + id);
    }

    public void cancelBooking() {
        System.out.println("Cancelling booking...");
    }

    public void checkInVisitor() {
        System.out.println("Visitor checking in...");
    }

    public void checkOutVisitor() {
        System.out.println("Visitor checking out...");
    }

    public void createBookerPayee() {
        System.out.println("Creating new payee record...");
    }

    // UML mein kuch private helper methods bhi hain (- sign ke saath)
    private boolean canMakeBooking() { return true; }
    private boolean canCancelBooking() { return true; }
    private boolean canCheckInVisitor() { return true; }
    private boolean canCheckOutVisitor() { return true; }

    // --- UML Operations End ---

    public void addLodging(Lodging lodging) {
        if (lodging != null) {
            lodgings.add(lodging);
        }
    }
}
