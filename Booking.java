package com;
import java.util.Date;

public class Booking {
    private Date bookingDate; // UML Attribute
    private Date commencementDate;
    private Date conclusionDate;
    private int number; // Booking Number

    public Booking(int number, Date start, Date end) {
        // Defensive: Dates validation
        if (start == null || end == null) throw new IllegalArgumentException("Start and End dates cannot be null.");
        if (end.before(start)) throw new IllegalArgumentException("End date cannot be before Start date."); // Illegal state prevention
        
        this.number = number;
        this.bookingDate = new Date(); // Current date
        this.commencementDate = start;
        this.conclusionDate = end;
    }

    // UML Operation
    public void create() { 
        System.out.println("Booking #" + number + " has been created successfully."); 
    }
}
