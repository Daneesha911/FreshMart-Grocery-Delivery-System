package lk.freshmart.service;

import lk.freshmart.dao.K2703185OrderDAO;
import lk.freshmart.patterns.state.K2703185OrderContext;
import lk.freshmart.patterns.observer.K2703185OrderSubject;
import lk.freshmart.patterns.observer.K2703185OrderStatusNotification;

import lk.freshmart.patterns.observer.K2703185CustomerObserver;

public class K2703185OrderStatusService {

    private K2703185OrderDAO orderDAO;
    private K2703185OrderSubject orderSubject;

    public K2703185OrderStatusService() {

        orderDAO = new K2703185OrderDAO();

        // Create the Observer Subject
        orderSubject = new K2703185OrderSubject();

        // Register the notification observer
        orderSubject.addObserver(
                new K2703185OrderStatusNotification()
        );
    }

    public String changeOrderStatus(int orderId,
                                    String currentStatus,
                                    String action) {

        // Create the State Pattern using the current status
        K2703185OrderContext orderContext =
                new K2703185OrderContext(currentStatus);

        // Perform the requested action
        switch (action) {
            case "Confirm":
                orderContext.confirm();
                break;

            case "Dispatch":
                orderContext.dispatch();
                break;

            case "Deliver":
                orderContext.deliver();
                break;

            case "Cancel":
                orderContext.cancel();
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid order action."
                );
        }

        // Get the new status after the action
        String newStatus = orderContext.getStatus();
        // Save the new status in MySQL
        boolean updated = orderDAO.updateOrderStatus(
                orderId,
                currentStatus,
                newStatus
        );
        if (!updated) {
            throw new IllegalStateException(
                    "Order status could not be updated. " +
                            "Please refresh the order details."
            );
        }
        // Get the customer's name for this order
        String customerName =
                orderDAO.getCustomerNameByOrderId(orderId);

        // Register the customer as an observer
        if (customerName != null) {

            K2703185CustomerObserver customerObserver =
                    new K2703185CustomerObserver(customerName);

            orderSubject.addObserver(customerObserver);

            // Notify all observers
            orderSubject.notifyObservers(orderId, newStatus);

            // Remove this customer observer after notification
            orderSubject.removeObserver(customerObserver);

        } else {

            // Notify the existing observers if customer is not found
            orderSubject.notifyObservers(orderId, newStatus);
        }

        return newStatus;
    }
}
