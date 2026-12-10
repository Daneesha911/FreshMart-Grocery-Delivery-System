package lk.freshmart.patterns.decorator;

public class K2703185TaxDecorator
        extends K2703185BillDecorator {

    private double tax;

    public K2703185TaxDecorator(
            K2703185BillComponent bill,
            double tax) {

        super(bill);
        this.tax = tax;
    }

    @Override
    public String getDescription() {
        return bill.getDescription() + " + Tax";
    }

    @Override
    public double getAmount() {
        return bill.getAmount() + tax;
    }
}