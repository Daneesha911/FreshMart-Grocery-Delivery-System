
package lk.freshmart.ui;

import javax.swing.*;
import java.awt.*;

public class K2703185FreshMartFrame extends JFrame {

    private JButton productButton;
    private JButton customerButton;
    private JButton orderButton;
    private JButton statusButton;
    private JButton historyButton;
    private JButton exitButton;

    public K2703185FreshMartFrame() {

        setTitle("FreshMart Grocery Delivery System");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(20, 20));

        // Main background panel
        JPanel mainPanel = new JPanel(new BorderLayout(20, 25));
        mainPanel.setBackground(new Color(245, 248, 245));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 45, 25, 45)
        );

        // Heading panel
        JPanel headingPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        headingPanel.setBackground(new Color(245, 248, 245));

        JLabel heading = new JLabel(
                "FRESHMART",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 32));
        heading.setForeground(new Color(35, 120, 65));

        JLabel subtitle = new JLabel(
                "Grocery Delivery Management System",
                SwingConstants.CENTER
        );

        subtitle.setFont(new Font("Arial", Font.PLAIN, 17));
        subtitle.setForeground(new Color(90, 90, 90));

        headingPanel.add(heading);
        headingPanel.add(subtitle);

        mainPanel.add(headingPanel, BorderLayout.NORTH);

        // Button panel
        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 20, 18));
        buttonPanel.setBackground(new Color(245, 248, 245));

        // Create buttons
        productButton = new JButton("Product Management");
        customerButton = new JButton("Customer Management");
        orderButton = new JButton("Order Management");
        statusButton = new JButton("Order Status Management");
        historyButton = new JButton("Order History");
        exitButton = new JButton("Exit");

        // Style buttons
        styleButton(productButton);
        styleButton(customerButton);
        styleButton(orderButton);
        styleButton(statusButton);
        styleButton(historyButton);

        // Different colour for Exit button
        exitButton.setFont(new Font("Arial", Font.BOLD, 16));
        exitButton.setForeground(Color.WHITE);
        exitButton.setBackground(new Color(190, 65, 65));
        exitButton.setFocusPainted(false);
        exitButton.setOpaque(true);
        exitButton.setBorderPainted(false);

        // Add buttons
        buttonPanel.add(productButton);
        buttonPanel.add(customerButton);
        buttonPanel.add(orderButton);
        buttonPanel.add(statusButton);
        buttonPanel.add(historyButton);
        buttonPanel.add(exitButton);

        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        // Footer
        JLabel footer = new JLabel(
                "FreshMart Grocery Delivery System",
                SwingConstants.CENTER
        );

        footer.setFont(new Font("Arial", Font.ITALIC, 12));
        footer.setForeground(Color.GRAY);

        mainPanel.add(footer, BorderLayout.SOUTH);

        add(mainPanel);

        // Button actions
        productButton.addActionListener(e -> openProductManagement());

        customerButton.addActionListener(e -> openCustomerManagement());

        orderButton.addActionListener(e -> openOrderManagement());

        statusButton.addActionListener(e -> openOrderStatusManagement());

        historyButton.addActionListener(e -> openOrderHistory());

        exitButton.addActionListener(e -> System.exit(0));
    }

    // Apply common button styling
    private void styleButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setForeground(new Color(35, 90, 55));
        button.setBackground(Color.WHITE);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(190, 210, 190), 1
                        ),
                        BorderFactory.createEmptyBorder(
                                12, 15, 12, 15
                        )
                )
        );
    }

    private void openProductManagement() {

        K2703185ProductManagementFrame frame =
                new K2703185ProductManagementFrame();

        frame.setVisible(true);
    }

    private void openCustomerManagement() {

        K2703185CustomerManagementFrame frame =
                new K2703185CustomerManagementFrame();

        frame.setVisible(true);
    }

    private void openOrderManagement() {

        K2703185OrderManagementFrame frame =
                new K2703185OrderManagementFrame();

        frame.setVisible(true);
    }

    private void openOrderStatusManagement() {

        K2703185OrderStatusManagementFrame frame =
                new K2703185OrderStatusManagementFrame();

        frame.setVisible(true);
    }

    private void openOrderHistory() {

        K2703185OrderHistoryFrame frame =
                new K2703185OrderHistoryFrame();

        frame.setVisible(true);
    }
}
