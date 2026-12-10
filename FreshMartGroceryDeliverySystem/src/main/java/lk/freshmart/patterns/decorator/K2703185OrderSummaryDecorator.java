package lk.freshmart.patterns.decorator;

public class K2703185OrderSummaryDecorator
        extends K2703185InvoiceDecorator {

    private String orderSummary;

    public K2703185OrderSummaryDecorator(
            K2703185Invoice invoice,
            String orderSummary) {

        super(invoice);
        this.orderSummary = orderSummary;
    }

    @Override
    public String generateInvoice() {

        return invoice.generateInvoice()
                + "\n\nOrder Summary\n"
                + orderSummary;
    }
}