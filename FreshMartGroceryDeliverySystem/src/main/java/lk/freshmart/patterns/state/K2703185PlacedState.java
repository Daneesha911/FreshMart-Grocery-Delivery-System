package lk.freshmart.patterns.state;

public class K2703185PlacedState implements K2703185OrderState {

    @Override
    public void confirm(K2703185OrderContext context) {
        context.setState(new K2703185ConfirmedState());
    }

    @Override
    public void dispatch(K2703185OrderContext context) {
        throw new IllegalStateException(
                "An order must be confirmed before delivery.");
    }

    @Override
    public void deliver(K2703185OrderContext context) {
        throw new IllegalStateException(
                "An order must be dispatched before delivery.");
    }

    @Override
    public void cancel(K2703185OrderContext context) {
        context.setState(new K2703185CancelledState());
    }

    @Override
    public String getStatus() {
        return "Placed";
    }
}
