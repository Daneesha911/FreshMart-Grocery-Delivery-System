package lk.freshmart.patterns.decorator;

import lk.freshmart.model.K2703185Order;

public class K2703185BasicBill implements K2703185BillComponent {

    private K2703185Order order;

    public K2703185BasicBill(K2703185Order order) {
        this.order = order;
    }

    @Override
    public String getDescription() {
        return "Order Bill";
    }

    @Override
    public double getAmount() {
        return order.getProductTotal();}
}
