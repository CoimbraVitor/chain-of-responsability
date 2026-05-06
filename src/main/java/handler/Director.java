package handler;

import model.Order;

public class Director extends Approver {

    private final double limit;

    public Director(double limit) {
        this.limit = limit;
    }

    @Override
    public String approve(Order order) {
        if (order.getAmount() <= limit) {
            return "Director";
        }
        return forward(order);
    }
}