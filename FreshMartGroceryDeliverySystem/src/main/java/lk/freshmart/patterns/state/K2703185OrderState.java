package lk.freshmart.patterns.state;

public interface K2703185OrderState {

    void confirm(K2703185OrderContext context);

    void dispatch(K2703185OrderContext context);

    void deliver(K2703185OrderContext context);

    void cancel(K2703185OrderContext context);

    String getStatus();
}
