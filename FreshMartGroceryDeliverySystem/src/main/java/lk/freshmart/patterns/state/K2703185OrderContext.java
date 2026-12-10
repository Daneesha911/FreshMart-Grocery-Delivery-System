package lk.freshmart.patterns.state;

import lk.freshmart.model.K2703185Order;

public class K2703185OrderContext {

    private K2703185OrderState state;
    private K2703185Order order;

    // Create a new order context
    public K2703185OrderContext() {
        state = new K2703185PlacedState();
        order = null;
    }

    // Load an existing order status
    public K2703185OrderContext(String currentStatus) {

        order = null;

        switch (currentStatus) {

            case "Placed":
                state = new K2703185PlacedState();
                break;

            case "Confirmed":
                state = new K2703185ConfirmedState();
                break;

            case "Out for Delivery":
                state = new K2703185OutForDeliveryState();
                break;

            case "Delivered":
                state = new K2703185DeliveredState();
                break;

            case "Cancelled":
                state = new K2703185CancelledState();
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid order status: " + currentStatus);
        }
    }

    // Connect the context to an existing order
    public K2703185OrderContext(K2703185Order order) {

        this(order.getOrderStatus());
        this.order = order;
    }

    public void setState(K2703185OrderState state) {

        this.state = state;

        // Update the order object when its state changes
        if (order != null) {
            order.setOrderStatus(state.getStatus());
        }
    }

    public String getStatus() {
        return state.getStatus();
    }

    public void confirm() {
        state.confirm(this);
    }

    public void dispatch() {
        state.dispatch(this);
    }

    public void deliver() {
        state.deliver(this);
    }

    public void cancel() {
        state.cancel(this);
    }
}
