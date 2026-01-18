package com.hotel;
import java.util.ArrayList;
import java.util.List;
public class Lodging {
    private String name;
    private List<Chambers> chambers = new ArrayList<>();
    public Lodging(String name) {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Name khali nahi ho sakta");
        this.name = name;
    }
    public void addChamber(Chambers chamber) { chambers.add(chamber); }
    public String getName() { return name; }
    public List<Chambers> getChambers() { return chambers; }
}
