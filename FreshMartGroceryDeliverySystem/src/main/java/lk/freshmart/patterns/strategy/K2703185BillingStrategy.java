package lk.freshmart.patterns.strategy;

public interface K2703185BillingStrategy {

    double getMinimumOrderValue();

    double getDiscountRate();

    double getTaxRate();

    double getDeliveryFee();
}
