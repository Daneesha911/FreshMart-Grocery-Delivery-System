package lk.freshmart.patterns.decorator;

public class K2703185GiftPackagingDecorator
        extends K2703185BillDecorator {

    private static final double GIFT_PACKAGING_FEE = 250.00;

    public K2703185GiftPackagingDecorator(
            K2703185BillComponent bill) {

        super(bill);
    }

    @Override
    public String getDescription() {
        return bill.getDescription() + " + Gift Packaging";
    }

    @Override
    public double getAmount() {
        return bill.getAmount() + GIFT_PACKAGING_FEE;
    }
}
