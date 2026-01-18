package com.hotel;
public class Chambers {
    private int number;
    private ChamberCategory type;
    public Chambers(int number, ChamberCategory type) {
        if (number <= 0) throw new IllegalArgumentException("Chamber number 0 se bara hona chahiye");
        this.number = number; this.type = type;
    }
    public int getNumber() { return number; }
    public ChamberCategory getType() { return type; }
}
