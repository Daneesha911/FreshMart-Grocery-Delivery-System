package lk.freshmart.patterns.strategy;

public class K2703185VegetablesStrategy
        implements K2703185BillingStrategy {

    public double getMinimumOrderValue() {
        return 2000;
    }

    public double getDiscountRate() {
        return 0.05;
    }

    public double getTaxRate() {
        return 0.05;
    }

    public double getDeliveryFee() {
        return 300;
    }
}
