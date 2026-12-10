package lk.freshmart.patterns.strategy;

public class K2703185HouseholdStrategy
        implements K2703185BillingStrategy {

    public double getMinimumOrderValue() {
        return 4000;
    }

    public double getDiscountRate() {
        return 0.10;
    }

    public double getTaxRate() {
        return 0.10;
    }

    public double getDeliveryFee() {
        return 500;
    }
}
