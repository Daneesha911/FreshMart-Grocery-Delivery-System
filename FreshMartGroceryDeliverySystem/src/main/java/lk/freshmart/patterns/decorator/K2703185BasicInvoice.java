package lk.freshmart.patterns.decorator;

public class K2703185BasicInvoice implements K2703185Invoice {

    private String invoiceContent;

    public K2703185BasicInvoice(String invoiceContent) {
        this.invoiceContent = invoiceContent;
    }

    @Override
    public String generateInvoice() {
        return invoiceContent;
    }
}