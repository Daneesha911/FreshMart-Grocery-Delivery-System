package lk.freshmart.patterns.decorator;

public class K2703185BillingNoteDecorator
        extends K2703185InvoiceDecorator {

    private String billingNote;

    public K2703185BillingNoteDecorator(
            K2703185Invoice invoice,
            String billingNote) {

        super(invoice);
        this.billingNote = billingNote;
    }

    @Override
    public String generateInvoice() {

        return invoice.generateInvoice()
                + "\n\nBilling Note\n"
                + billingNote;
    }
}