package handler;

import model.Order;

public abstract class Approver {
    protected Approver next;

    public Approver setNext(Approver next) {
        this.next = next;
        return next;
    }

    public abstract String approve(Order order);

    protected String forward(Order order) {
        if (next != null) {
            return next.approve(order);
        }
        throw new IllegalStateException("No approver available for this order");
    }
}