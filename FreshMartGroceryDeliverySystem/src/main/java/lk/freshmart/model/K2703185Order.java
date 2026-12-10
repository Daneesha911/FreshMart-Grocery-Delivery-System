package lk.freshmart.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class K2703185Order {

    private int orderId;
    private String nic;
    private LocalDateTime orderDate;
    private LocalDate deliveryDate;
    private String deliveryTimeSlot;
    private String orderStatus;

    private List<K2703185OrderItem> orderItems;

    private double productTotal;
    private double discount;
    private double deliveryFee;
    private double tax;
    private double finalAmount;

    // Constructor
    public K2703185Order() {

        orderItems = new ArrayList<>();

        orderDate = LocalDateTime.now();
        orderStatus = "Placed";
    }

    // Add an item to the order
    public void addOrderItem(K2703185OrderItem item) {
        orderItems.add(item);
    }

    // Calculate product total
    public double calculateProductTotal() {

        productTotal = 0;

        for (K2703185OrderItem item : orderItems) {
            productTotal += item.getSubtotal();
        }

        return productTotal;
    }


    // Getters
    public int getOrderId() {
        return orderId;
    }

    public String getNic() {
        return nic;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }

    public String getDeliveryTimeSlot() {
        return deliveryTimeSlot;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public List<K2703185OrderItem> getOrderItems() {
        return orderItems;
    }

    public double getProductTotal() {
        return productTotal;
    }

    public double getDiscount() {
        return discount;
    }

    public double getDeliveryFee() {
        return deliveryFee;
    }

    public double getTax() {
        return tax;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    // Setters
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public void setNic(String nic) {
        this.nic = nic;
    }

    public void setDeliveryDate(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public void setDeliveryTimeSlot(String deliveryTimeSlot) {
        this.deliveryTimeSlot = deliveryTimeSlot;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public void setDeliveryFee(double deliveryFee) {
        this.deliveryFee = deliveryFee;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    public void setFinalAmount(double finalAmount) {
        this.finalAmount = finalAmount;
    }
}
