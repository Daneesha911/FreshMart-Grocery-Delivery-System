package lk.freshmart.service;

import lk.freshmart.model.K2703185Order;
import lk.freshmart.model.K2703185OrderItem;
import lk.freshmart.patterns.strategy.K2703185BillingStrategy;
import lk.freshmart.patterns.strategy.K2703185VegetablesStrategy;
import lk.freshmart.patterns.strategy.K2703185FruitsStrategy;
import lk.freshmart.patterns.strategy.K2703185DairyStrategy;
import lk.freshmart.patterns.strategy.K2703185HouseholdStrategy;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class K2703185BillingCalculator {

    private Map<String, K2703185BillingStrategy> strategies;

    public K2703185BillingCalculator() {

        strategies = new HashMap<>();

        strategies.put("Vegetables", new K2703185VegetablesStrategy());
        strategies.put("Fruits", new K2703185FruitsStrategy());
        strategies.put("Dairy", new K2703185DairyStrategy());
        strategies.put("Household Essentials", new K2703185HouseholdStrategy());
    }

    public void calculateBill(K2703185Order order) {

        double productTotal = order.calculateProductTotal();

        double highestMinimum = 0;
        double totalDiscount = 0;
        double totalTax = 0;
        double totalDeliveryFee = 0;

        Set<String> categories = new HashSet<>();

        // Get the different categories in the order
        for (K2703185OrderItem item : order.getOrderItems()) {
            categories.add(item.getCategory());
        }

        // Find the highest minimum order value
        for (String category : categories) {

            K2703185BillingStrategy strategy = strategies.get(category);

            if (strategy == null) {
                throw new IllegalArgumentException(
                        "Invalid product category: " + category);
            }

            if (strategy.getMinimumOrderValue() > highestMinimum) {
                highestMinimum = strategy.getMinimumOrderValue();
            }
        }

        // Check the minimum order value
        if (productTotal < highestMinimum) {
            throw new IllegalArgumentException(
                    "Minimum order value is LKR " + highestMinimum);
        }

        // Calculate delivery fee
        for (String category : categories) {

            K2703185BillingStrategy strategy = strategies.get(category);

            totalDeliveryFee += strategy.getDeliveryFee();
        }

        totalDeliveryFee = totalDeliveryFee / categories.size();

        // Calculate discount and tax for each category
        if (productTotal > 10000) {

            for (String category : categories) {

                K2703185BillingStrategy strategy = strategies.get(category);

                double categoryTotal = 0;

                for (K2703185OrderItem item : order.getOrderItems()) {

                    if (item.getCategory().equals(category)) {
                        categoryTotal += item.getSubtotal();
                    }
                }

                double categoryDiscount =
                        categoryTotal * strategy.getDiscountRate();

                totalDiscount += categoryDiscount;

                double discountedTotal = categoryTotal - categoryDiscount;

                totalTax += discountedTotal * strategy.getTaxRate();
            }

        } else {

            // No discount when order value is LKR 10,000 or less
            for (String category : categories) {

                K2703185BillingStrategy strategy = strategies.get(category);

                double categoryTotal = 0;

                for (K2703185OrderItem item : order.getOrderItems()) {

                    if (item.getCategory().equals(category)) {
                        categoryTotal += item.getSubtotal();
                    }
                }

                totalTax += categoryTotal * strategy.getTaxRate();
            }
        }

        // Calculate final payable amount
        double finalAmount =
                productTotal - totalDiscount + totalDeliveryFee + totalTax;

        // Save calculated values in the order
        order.setDiscount(totalDiscount);
        order.setDeliveryFee(totalDeliveryFee);
        order.setTax(totalTax);
        order.setFinalAmount(finalAmount);
    }
}