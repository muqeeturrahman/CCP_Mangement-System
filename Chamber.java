package com;

public class Chamber {
    private int number; // UML Attribute
    private ChamberCategory type;
    private Visitor inhabitant; // UML Association 0..1

    public Chamber(int number, ChamberCategory type) {
        if (number <= 0) throw new IllegalArgumentException("Invalid chamber number.");
        if (type == null) throw new IllegalArgumentException("Chamber type cannot be null.");
        this.number = number;
        this.type = type;
    }

    // UML Operation: createVisitor()
    public void createVisitor(String name, String address) {
        this.inhabitant = new Visitor(name, address);
    }

    public int getNumber() { return number; }
    public ChamberCategory getType() { return type; }
    public Visitor getInhabitant() { return inhabitant; }
}
