package model;

public class Ingredient {
    String name;
    int amount;

    public Ingredient(String name, int amount) {
        this.name = name;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return name + " " + amount;
    }
}
