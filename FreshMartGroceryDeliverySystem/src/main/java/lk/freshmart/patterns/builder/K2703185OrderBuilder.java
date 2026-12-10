package lk.freshmart.patterns.builder;

import lk.freshmart.model.K2703185Order;
import lk.freshmart.model.K2703185OrderItem;

import java.time.LocalDate;

public class K2703185OrderBuilder {

    private K2703185Order order;
    // Constructor
    public K2703185OrderBuilder() {
        order = new K2703185Order();
    }

    // Set customer NIC
    public K2703185OrderBuilder setNic(String nic) {
        order.setNic(nic);
        return this;
    }

    // Set delivery date
    public K2703185OrderBuilder setDeliveryDate(LocalDate deliveryDate) {
        order.setDeliveryDate(deliveryDate);
        return this;
    }

    // Set delivery time slot
    public K2703185OrderBuilder setDeliveryTimeSlot(String timeSlot) {
        order.setDeliveryTimeSlot(timeSlot);
        return this;
    }

    // Add a product to the order
    public K2703185OrderBuilder addOrderItem(K2703185OrderItem item) {
        order.addOrderItem(item);
        return this;
    }

    // Set discount
    public K2703185OrderBuilder setDiscount(double discount) {
        order.setDiscount(discount);
        return this;
    }

    // Set delivery fee
    public K2703185OrderBuilder setDeliveryFee(double deliveryFee) {
        order.setDeliveryFee(deliveryFee);
        return this;
    }
    // Set tax
    public K2703185OrderBuilder setTax(double tax) {
        order.setTax(tax);
        return this;
    }
    // Set final amount
    public K2703185OrderBuilder setFinalAmount(double finalAmount) {
        order.setFinalAmount(finalAmount);
        return this;
    }

    // Build the completed order
    public K2703185Order build() {
        if (order.getNic() == null || order.getNic().trim().isEmpty()) {
            throw new IllegalStateException("Customer NIC is required.");
        }
        if (order.getDeliveryDate() == null) {
            throw new IllegalStateException("Delivery date is required.");
        }
        if (!order.getDeliveryDate().isAfter(LocalDate.now())) {
            throw new IllegalStateException("Delivery date must be in the future.");
        }
        if (order.getDeliveryTimeSlot() == null
                || order.getDeliveryTimeSlot().trim().isEmpty()) {
            throw new IllegalStateException("Delivery time slot is required.");
        }
        if (order.getOrderItems().isEmpty()) {
            throw new IllegalStateException("An order must contain at least one product.");
        }

        order.calculateProductTotal();
        return order;
    }
}
