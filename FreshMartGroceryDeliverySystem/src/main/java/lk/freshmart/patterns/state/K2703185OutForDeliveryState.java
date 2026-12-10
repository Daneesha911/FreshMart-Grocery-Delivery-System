package lk.freshmart.patterns.state;

public class K2703185OutForDeliveryState implements K2703185OrderState {

    @Override
    public void confirm(K2703185OrderContext context) {
        throw new IllegalStateException("Order is already confirmed.");
    }

    @Override
    public void dispatch(K2703185OrderContext context) {
        throw new IllegalStateException(
                "Order is already out for delivery.");
    }

    @Override
    public void deliver(K2703185OrderContext context) {
        context.setState(new K2703185DeliveredState());
    }

    @Override
    public void cancel(K2703185OrderContext context) {
        throw new IllegalStateException(
                "An order cannot be cancelled after dispatch.");
    }

    @Override
    public String getStatus() {
        return "Out for Delivery";
    }
}
