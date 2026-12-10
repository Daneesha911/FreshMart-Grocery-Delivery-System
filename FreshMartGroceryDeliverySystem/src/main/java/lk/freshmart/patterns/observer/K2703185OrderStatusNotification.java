package lk.freshmart.patterns.observer;

public class K2703185OrderStatusNotification
        implements K2703185OrderObserver {

    @Override
    public void update(int orderId, String newStatus) {

        System.out.println(
                "Notification: Order ID " + orderId
                        + " status changed to " + newStatus
        );
    }
}