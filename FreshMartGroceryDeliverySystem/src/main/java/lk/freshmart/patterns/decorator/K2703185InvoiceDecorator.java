package lk.freshmart.patterns.decorator;

public abstract class K2703185InvoiceDecorator
        implements K2703185Invoice {

    protected K2703185Invoice invoice;

    public K2703185InvoiceDecorator(K2703185Invoice invoice) {
        this.invoice = invoice;
    }

    @Override
    public String generateInvoice() {
        return invoice.generateInvoice();
    }
}