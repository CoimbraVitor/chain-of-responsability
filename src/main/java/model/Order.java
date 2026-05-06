package model;

public class Order {
    private final String description;
    private final double amount;

    public Order(String description, double amount) {
        this.description = description;
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }
}