package com.smm.types;

public class GroceryItem extends Item {
    private String type;

    public GroceryItem(String name, double pricePerUnit, int quantity, int costPerUnit, String type) {
        this.name = name;
        this.category = "Grocery";
        this.pricePerUnit = pricePerUnit;
        this.quantity = quantity;
        this.isInStock = checkiSInStock();
        this.costPerUnit = costPerUnit;
        this.type = type;
    }

    @Override
    public String toString() {
        String stringRepresentation = name + " | " + category + " | " +
                " | " + quantity + " " + isInStock + " | " + pricePerUnit;
        return stringRepresentation;
    }
}
