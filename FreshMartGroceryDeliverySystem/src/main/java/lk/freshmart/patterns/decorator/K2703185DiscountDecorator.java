package lk.freshmart.patterns.decorator;

public class K2703185DiscountDecorator
        extends K2703185BillDecorator {

    private double discount;

    public K2703185DiscountDecorator(
            K2703185BillComponent bill,
            double discount) {

        super(bill);
        this.discount = discount;
    }

    @Override
    public String getDescription() {
        return bill.getDescription() + " - Discount";
    }

    @Override
    public double getAmount() {
        return bill.getAmount() - discount;
    }
}