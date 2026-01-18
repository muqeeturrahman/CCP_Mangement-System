package com;
import java.util.Date;

public class LodgingVerification {
    public static void main(String[] args) {
        System.out.println("--- Starting AAA Unit Tests ---");
        testInvalidDateBooking();
        testValidChamberCreation();
        System.out.println("--- All Tests Completed ---");
    }

    public static void testInvalidDateBooking() {
        // 1. ARRANGE (Setup data)
        Date start = new Date();
        Date invalidEnd = new Date(start.getTime() - 1000000); // Past date

        // 2. ACT & 3. ASSERT (Run and Verify)
        try {
            new Booking(101, start, invalidEnd);
            System.out.println("Test Date Validation: FAILED ❌");
        } catch (IllegalArgumentException e) {
            System.out.println("Test Date Validation: PASSED ✅ (Caught: " + e.getMessage() + ")");
        }
    }

    public static void testValidChamberCreation() {
        // ARRANGE
        ChamberCategory type = new ChamberCategory("Standard", 5000);
        // ACT
        Chamber chamber = new Chamber(101, type);
        // ASSERT
        if (chamber.getNumber() == 101) {
            System.out.println("Test Chamber Creation: PASSED ✅");
        }
    }
}
