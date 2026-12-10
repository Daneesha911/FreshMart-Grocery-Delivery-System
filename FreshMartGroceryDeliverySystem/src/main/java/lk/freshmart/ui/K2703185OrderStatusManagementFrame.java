package lk.freshmart.ui;

import lk.freshmart.dao.K2703185OrderDAO;
import lk.freshmart.service.K2703185OrderStatusService;

import javax.swing.*;
import java.awt.*;

public class K2703185OrderStatusManagementFrame extends JFrame {

    private JTextField orderIdField;
    private JLabel statusLabel;
    private JComboBox<String> actionBox;

    private K2703185OrderDAO orderDAO;
    private K2703185OrderStatusService statusService;

    private String currentStatus;

    public K2703185OrderStatusManagementFrame() {

        orderDAO = new K2703185OrderDAO();
        statusService = new K2703185OrderStatusService();

        setTitle("Order Status Management");
        setSize(450, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Order ID
        panel.add(new JLabel("Order ID:"));

        orderIdField = new JTextField();
        panel.add(orderIdField);

        // Load status button
        JButton loadButton = new JButton("Load Status");
        panel.add(loadButton);

        statusLabel = new JLabel("Not loaded");
        panel.add(statusLabel);

        // Select action
        panel.add(new JLabel("Select Action:"));

        actionBox = new JComboBox<>(
                new String[]{"Confirm", "Dispatch", "Deliver", "Cancel"}
        );

        panel.add(actionBox);

        // Update button
        JButton updateButton = new JButton("Update Status");
        panel.add(updateButton);

        panel.add(new JLabel(""));

        add(panel);

        // Load current order status
        loadButton.addActionListener(e -> loadOrderStatus());

        // Change order status
        updateButton.addActionListener(e -> updateOrderStatus());
    }

    private void loadOrderStatus() {

        try {
            int orderId = Integer.parseInt(orderIdField.getText().trim());

            currentStatus = orderDAO.getOrderStatus(orderId);

            if (currentStatus == null) {
                statusLabel.setText("Order not found");
                return;
            }

            statusLabel.setText(currentStatus);

            JOptionPane.showMessageDialog(
                    this,
                    "Current status: " + currentStatus
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid Order ID."
            );
        }
    }

    private void updateOrderStatus() {

        try {
            int orderId = Integer.parseInt(orderIdField.getText().trim());

            if (currentStatus == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please load the order status first."
                );
                return;
            }

            String action = (String) actionBox.getSelectedItem();

            String newStatus = statusService.changeOrderStatus(
                    orderId,
                    currentStatus,
                    action
            );

            currentStatus = newStatus;
            statusLabel.setText(newStatus);

            JOptionPane.showMessageDialog(
                    this,
                    "Order status updated successfully!\nNew status: "
                            + newStatus
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid Order ID."
            );

        } catch (IllegalStateException | IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Status Update Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
