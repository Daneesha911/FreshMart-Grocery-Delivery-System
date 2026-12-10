package lk.freshmart.patterns.strategy;

public class K2703185DairyStrategy
        implements K2703185BillingStrategy {

    public double getMinimumOrderValue() {
        return 3000;
    }

    public double getDiscountRate() {
        return 0.08;
    }

    public double getTaxRate() {
        return 0.08;
    }

    public double getDeliveryFee() {
        return 400;
    }
}
