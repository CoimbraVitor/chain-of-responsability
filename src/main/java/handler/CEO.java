package handler;

import model.Order;

public class CEO extends Approver {

    @Override
    public String approve(Order order) {
        return "CEO";
    }
}