package lk.freshmart.patterns.state;

public class K2703185CancelledState implements K2703185OrderState {

    @Override
    public void confirm(K2703185OrderContext context) {
        throw new IllegalStateException("Cancelled order cannot be confirmed.");
    }

    @Override
    public void dispatch(K2703185OrderContext context) {
        throw new IllegalStateException("Cancelled order cannot be dispatched.");
    }

    @Override
    public void deliver(K2703185OrderContext context) {
        throw new IllegalStateException("Cancelled order cannot be delivered.");
    }

    @Override
    public void cancel(K2703185OrderContext context) {
        throw new IllegalStateException("Order is already cancelled.");
    }

    @Override
    public String getStatus() {
        return "Cancelled";
    }
}
