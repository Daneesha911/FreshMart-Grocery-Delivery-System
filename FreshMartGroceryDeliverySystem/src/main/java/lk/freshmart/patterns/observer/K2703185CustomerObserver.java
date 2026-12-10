package lk.freshmart.patterns.observer;

import javax.swing.JOptionPane;

public class K2703185CustomerObserver implements K2703185OrderObserver {

    private String customerName;

    public K2703185CustomerObserver(String customerName) {
        this.customerName = customerName;
    }

    @Override
    public void update(int orderId, String newStatus) {

        JOptionPane.showMessageDialog(
                null,
                "Hello " + customerName +
                        "\nYour order #" + orderId +
                        " status has changed to: " + newStatus,
                "Order Notification",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
