package lk.freshmart.patterns.state;

public class K2703185ConfirmedState implements K2703185OrderState {

    @Override
    public void confirm(K2703185OrderContext context) {
        throw new IllegalStateException("Order is already confirmed.");
    }

    @Override
    public void dispatch(K2703185OrderContext context) {
        context.setState(new K2703185OutForDeliveryState());
    }

    @Override
    public void deliver(K2703185OrderContext context) {
        throw new IllegalStateException(
                "Order must be out for delivery first.");
    }

    @Override
    public void cancel(K2703185OrderContext context) {
        context.setState(new K2703185CancelledState());
    }

    @Override
    public String getStatus() {
        return "Confirmed";
    }
}
