package lk.freshmart.patterns.decorator;

public class K2703185DeliveryFeeDecorator
        extends K2703185BillDecorator {

    private double deliveryFee;

    public K2703185DeliveryFeeDecorator(
            K2703185BillComponent bill,
            double deliveryFee) {

        super(bill);
        this.deliveryFee = deliveryFee;
    }

    @Override
    public String getDescription() {
        return bill.getDescription() + " + Delivery Fee";
    }

    @Override
    public double getAmount() {
        return bill.getAmount() + deliveryFee;
    }
}