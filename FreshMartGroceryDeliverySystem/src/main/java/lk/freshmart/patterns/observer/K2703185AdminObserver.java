package lk.freshmart.patterns.observer;

import javax.swing.JOptionPane;

public class K2703185AdminObserver implements K2703185OrderObserver {

    @Override
    public void update(int orderId, String newStatus) {

        JOptionPane.showMessageDialog(
                null,
                "Order #" + orderId +
                        " status has changed to: " + newStatus,
                "Admin Order Notification",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
