package lk.freshmart.patterns.decorator;

public abstract class K2703185BillDecorator
        implements K2703185BillComponent {

    protected K2703185BillComponent bill;

    public K2703185BillDecorator(K2703185BillComponent bill) {
        this.bill = bill;
    }

    @Override
    public String getDescription() {
        return bill.getDescription();
    }

    @Override
    public double getAmount() {
        return bill.getAmount();
    }
}
