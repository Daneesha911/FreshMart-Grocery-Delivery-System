package lk.freshmart.patterns.state;

public class K2703185DeliveredState implements K2703185OrderState {

    @Override
    public void confirm(K2703185OrderContext context) {
        throw new IllegalStateException("Order is already delivered.");
    }

    @Override
    public void dispatch(K2703185OrderContext context) {
        throw new IllegalStateException("Order is already delivered.");
    }

    @Override
    public void deliver(K2703185OrderContext context) {
        throw new IllegalStateException("Order is already delivered.");
    }

    @Override
    public void cancel(K2703185OrderContext context) {
        throw new IllegalStateException(
                "A delivered order cannot be cancelled.");
    }

    @Override
    public String getStatus() {
        return "Delivered";
    }
}
