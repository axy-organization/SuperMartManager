package com.smm.types;

public abstract class Item {
    protected String name;
    protected String category;
    protected double pricePerUnit;
    protected int quantity;
    protected boolean isInStock;
    protected int costPerUnit;

    public double getValue() {
        return pricePerUnit * quantity;
    }

    public double getProfit() {
        double totalCost = costPerUnit * quantity;
        double totalValue = pricePerUnit * quantity;
        return totalValue - totalCost;
    }

    protected boolean checkiSInStock() {
        return quantity > 0;
    }
}
