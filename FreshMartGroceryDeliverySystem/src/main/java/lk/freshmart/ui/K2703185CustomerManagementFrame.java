
package lk.freshmart.ui;

import lk.freshmart.dao.K2703185CustomerDAO;
import lk.freshmart.model.K2703185Customer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class K2703185CustomerManagementFrame extends JFrame {

    private JTextField nicField;
    private JTextField fullNameField;
    private JTextField contactNumberField;
    private JTextField deliveryAddressField;
    private JTextField emailField;

    private JTable customerTable;
    private DefaultTableModel tableModel;

    private K2703185CustomerDAO customerDAO;

    public K2703185CustomerManagementFrame() {

        customerDAO = new K2703185CustomerDAO();

        setTitle("FreshMart - Customer Management");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        // Title
        JLabel titleLabel = new JLabel(
                "Customer Management",
                JLabel.CENTER
        );
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

        // Customer input fields
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        nicField = new JTextField();
        fullNameField = new JTextField();
        contactNumberField = new JTextField();
        deliveryAddressField = new JTextField();
        emailField = new JTextField();

        formPanel.add(new JLabel("NIC:"));
        formPanel.add(nicField);

        formPanel.add(new JLabel("Full Name:"));
        formPanel.add(fullNameField);

        formPanel.add(new JLabel("Contact Number:"));
        formPanel.add(contactNumberField);

        formPanel.add(new JLabel("Delivery Address:"));
        formPanel.add(deliveryAddressField);

        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);

        // Buttons
        JButton addButton = new JButton("Register Customer");
        JButton updateButton = new JButton("Update Customer");
        JButton searchButton = new JButton("Search by NIC");
        JButton showAllButton = new JButton("Show All");
        JButton clearButton = new JButton("Clear");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(showAllButton);
        buttonPanel.add(clearButton);

        // Top section
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));

        topPanel.add(titleLabel, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Customer table
        String[] columns = {
                "NIC",
                "Full Name",
                "Contact Number",
                "Delivery Address",
                "Email"
        };

        tableModel = new DefaultTableModel(columns, 0);
        customerTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(customerTable);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);

        // Button actions
        addButton.addActionListener(e -> addCustomer());
        updateButton.addActionListener(e -> updateCustomer());
        searchButton.addActionListener(e -> searchCustomer());

        showAllButton.addActionListener(e -> {
            clearFields();
            loadCustomers();
        });

        clearButton.addActionListener(e -> clearFields());

        // Select a customer from the table
        customerTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int selectedRow = customerTable.getSelectedRow();

                if (selectedRow != -1) {

                    nicField.setText(
                            tableModel.getValueAt(selectedRow, 0).toString()
                    );

                    fullNameField.setText(
                            tableModel.getValueAt(selectedRow, 1).toString()
                    );

                    contactNumberField.setText(
                            tableModel.getValueAt(selectedRow, 2).toString()
                    );

                    deliveryAddressField.setText(
                            tableModel.getValueAt(selectedRow, 3).toString()
                    );

                    emailField.setText(
                            tableModel.getValueAt(selectedRow, 4).toString()
                    );
                }
            }
        });

        // Load customers
        loadCustomers();
    }

    // Register a new customer
    private void addCustomer() {

        if (!validateFields()) {
            return;
        }

        K2703185Customer customer = createCustomer();

        boolean added = customerDAO.addCustomer(customer);

        if (added) {

            JOptionPane.showMessageDialog(
                    this,
                    "Customer registered successfully!"
            );

            clearFields();
            loadCustomers();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Customer could not be registered. Check whether the NIC already exists."
            );
        }
    }

    // Update customer details
    private void updateCustomer() {

        if (!validateFields()) {
            return;
        }

        K2703185Customer customer = createCustomer();

        boolean updated = customerDAO.updateCustomer(customer);

        if (updated) {

            JOptionPane.showMessageDialog(
                    this,
                    "Customer updated successfully!"
            );

            clearFields();
            loadCustomers();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Customer not found. Please check the NIC."
            );
        }
    }

    // Search customer using NIC
    private void searchCustomer() {

        String nic = nicField.getText().trim();

        if (nic.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a NIC number."
            );
            return;
        }

        K2703185Customer customer =
                customerDAO.getCustomerByNic(nic);

        if (customer != null) {

            tableModel.setRowCount(0);

            Object[] row = {
                    customer.getNic(),
                    customer.getFullName(),
                    customer.getContactNumber(),
                    customer.getDeliveryAddress(),
                    customer.getEmail()
            };

            tableModel.addRow(row);

            fullNameField.setText(customer.getFullName());
            contactNumberField.setText(customer.getContactNumber());
            deliveryAddressField.setText(customer.getDeliveryAddress());
            emailField.setText(customer.getEmail());

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No customer found with this NIC."
            );
        }
    }

    // Create a customer object from input fields
    private K2703185Customer createCustomer() {

        return new K2703185Customer(
                nicField.getText().trim(),
                fullNameField.getText().trim(),
                contactNumberField.getText().trim(),
                deliveryAddressField.getText().trim(),
                emailField.getText().trim()
        );
    }

    // Validate input fields
    private boolean validateFields() {

        if (nicField.getText().trim().isEmpty()
                || fullNameField.getText().trim().isEmpty()
                || contactNumberField.getText().trim().isEmpty()
                || deliveryAddressField.getText().trim().isEmpty()
                || emailField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all customer details."
            );

            return false;
        }

        if (!emailField.getText().trim().matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid email address."
            );

            return false;
        }

        return true;
    }

    // Display all customers
    private void loadCustomers() {

        tableModel.setRowCount(0);

        List<K2703185Customer> customers =
                customerDAO.getAllCustomers();

        for (K2703185Customer customer : customers) {

            Object[] row = {
                    customer.getNic(),
                    customer.getFullName(),
                    customer.getContactNumber(),
                    customer.getDeliveryAddress(),
                    customer.getEmail()
            };

            tableModel.addRow(row);
        }
    }

    // Clear input fields
    private void clearFields() {

        nicField.setText("");
        fullNameField.setText("");
        contactNumberField.setText("");
        deliveryAddressField.setText("");
        emailField.setText("");

        customerTable.clearSelection();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            K2703185CustomerManagementFrame frame =
                    new K2703185CustomerManagementFrame();

            frame.setVisible(true);
        });
    }
}
