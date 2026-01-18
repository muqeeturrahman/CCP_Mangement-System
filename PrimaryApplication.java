package com;
import java.util.Date;

public class PrimaryApplication {
    public static void main(String[] args) {
        try {
            System.out.println("--- Lodging Management System Demonstration ---");

            // 1. Objects Creation (UML Use Case)
            LodgingChain network = new LodgingChain("Star Group");
            Lodging pc = new Lodging("PC Karachi");
            network.addLodging(pc);

            ChamberCategory lux = new ChamberCategory("Luxury Suite", 25000);
            Chamber r1 = new Chamber(501, lux);
            pc.addChamber(r1);

            // 2. Interaction (UML Use Case)
            network.makeBooking();
            r1.createVisitor("Anus Khan", "Karachi, Pakistan");
            network.checkInVisitor();

            System.out.println("System Execution: Successful ✅");

        } catch (Exception e) {
            System.out.println("Defensive Error caught: " + e.getMessage());
        }
    }
}
