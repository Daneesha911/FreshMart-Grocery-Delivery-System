package lk.freshmart.patterns.strategy;

public class K2703185FruitsStrategy
        implements K2703185BillingStrategy {

    public double getMinimumOrderValue() {
        return 2500;
    }

    public double getDiscountRate() {
        return 0.05;
    }

    public double getTaxRate() {
        return 0.05;
    }

    public double getDeliveryFee() {
        return 350;
    }
}
