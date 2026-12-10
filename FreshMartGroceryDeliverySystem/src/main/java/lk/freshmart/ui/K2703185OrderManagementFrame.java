package lk.freshmart.ui;

import lk.freshmart.dao.K2703185ProductDAO;
import lk.freshmart.dao.K2703185CustomerDAO;
import lk.freshmart.dao.K2703185OrderDAO;

import lk.freshmart.model.K2703185Product;
import lk.freshmart.model.K2703185Customer;
import lk.freshmart.model.K2703185Order;
import lk.freshmart.model.K2703185OrderItem;

import lk.freshmart.patterns.builder.K2703185OrderBuilder;
import lk.freshmart.service.K2703185BillingCalculator;

import lk.freshmart.patterns.decorator.K2703185Invoice;
import lk.freshmart.patterns.decorator.K2703185BasicInvoice;
import lk.freshmart.patterns.decorator.K2703185OrderSummaryDecorator;
import lk.freshmart.patterns.decorator.K2703185BillingNoteDecorator;

import lk.freshmart.patterns.decorator.K2703185BillComponent;
import lk.freshmart.patterns.decorator.K2703185BasicBill;
import lk.freshmart.patterns.decorator.K2703185DiscountDecorator;
import lk.freshmart.patterns.decorator.K2703185DeliveryFeeDecorator;
import lk.freshmart.patterns.decorator.K2703185TaxDecorator;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class K2703185OrderManagementFrame extends JFrame {

    private JComboBox<K2703185Customer> customerBox;
    private JComboBox<K2703185Product> productBox;
    private JTextField searchField;

    private JSpinner quantitySpinner;

    private JTextField deliveryDateField;

    private JComboBox<String> timeSlotBox;

    private JTable cartTable;
    private DefaultTableModel tableModel;

    private List<K2703185OrderItem> cartItems;

    private K2703185ProductDAO productDAO;
    private K2703185CustomerDAO customerDAO;
    private K2703185OrderDAO orderDAO;

    private K2703185BillingCalculator billingCalculator;

    public K2703185OrderManagementFrame() {

        productDAO = new K2703185ProductDAO();
        customerDAO = new K2703185CustomerDAO();
        orderDAO = new K2703185OrderDAO();

        billingCalculator = new K2703185BillingCalculator();

        cartItems = new ArrayList<>();

        setTitle("FreshMart - Order Management");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        createGUI();

        loadCustomers();
        loadProducts();
    }

    private void createGUI() {

        setLayout(new BorderLayout(10, 10));

        // Top panel for order details
        JPanel topPanel = new JPanel(new GridLayout(4, 4, 10, 10));

        topPanel.setBorder(
                BorderFactory.createTitledBorder("Order Details")
        );

        customerBox = new JComboBox<>();
        productBox = new JComboBox<>();
        searchField = new JTextField();

        quantitySpinner = new JSpinner(
                new SpinnerNumberModel(1, 1, 1000, 1)
        );

        deliveryDateField = new JTextField();

        timeSlotBox = new JComboBox<>(new String[]{
                "8:00 AM - 10:00 AM",
                "10:00 AM - 12:00 PM",
                "12:00 PM - 2:00 PM",
                "2:00 PM - 4:00 PM",
                "4:00 PM - 6:00 PM"
        });

        topPanel.add(new JLabel("Customer:"));
        topPanel.add(customerBox);

        topPanel.add(new JLabel("Delivery Date (YYYY-MM-DD):"));
        topPanel.add(deliveryDateField);

        topPanel.add(new JLabel("Product:"));
        topPanel.add(productBox);

        topPanel.add(new JLabel("Time Slot:"));
        topPanel.add(timeSlotBox);

        // Product search controls
        topPanel.add(new JLabel("Search Product:"));
        topPanel.add(searchField);

        JButton searchButton = new JButton("Search");
        topPanel.add(searchButton);

        topPanel.add(new JLabel(""));

        topPanel.add(new JLabel("Quantity:"));
        topPanel.add(quantitySpinner);

        JButton addButton = new JButton("Add to Cart");
        topPanel.add(addButton);

        add(topPanel, BorderLayout.NORTH);

        // Shopping cart table
        String[] columns = {
                "Product ID",
                "Product Name",
                "Category",
                "Unit Price",
                "Quantity",
                "Subtotal"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        cartTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(cartTable);

        scrollPane.setBorder(
                BorderFactory.createTitledBorder("Shopping Cart")
        );

        add(scrollPane, BorderLayout.CENTER);

        // Bottom panel
        JPanel bottomPanel = new JPanel();

        JButton removeButton = new JButton("Remove from Cart");
        JButton clearButton = new JButton("Clear Cart");
        JButton placeOrderButton = new JButton("Place Order");

        bottomPanel.add(removeButton);
        bottomPanel.add(clearButton);
        bottomPanel.add(placeOrderButton);

        add(bottomPanel, BorderLayout.SOUTH);

        // Button actions
        addButton.addActionListener(e -> addToCart());
        searchButton.addActionListener(e -> searchProducts());

        // Allow pressing Enter to search
        searchField.addActionListener(e -> searchProducts());

        removeButton.addActionListener(e -> removeFromCart());

        clearButton.addActionListener(e -> clearCart());

        placeOrderButton.addActionListener(e -> placeOrder());
    }

    // Load registered customers
    private void loadCustomers() {

        customerBox.removeAllItems();

        List<K2703185Customer> customers =
                customerDAO.getAllCustomers();

        for (K2703185Customer customer : customers) {
            customerBox.addItem(customer);
        }

        customerBox.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> list,
                    Object value,
                    int index,
                    boolean isSelected,
                    boolean cellHasFocus) {

                super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus
                );

                if (value instanceof K2703185Customer) {

                    K2703185Customer customer =
                            (K2703185Customer) value;

                    setText(
                            customer.getFullName() +
                                    " - " + customer.getNic()
                    );
                }

                return this;
            }
        });
    }

    // Load available products
    private void loadProducts() {

        productBox.removeAllItems();

        List<K2703185Product> products =
                productDAO.getAllProducts();

        for (K2703185Product product : products) {

            if ("In Stock".equals(product.getStockStatus())
                    && product.getStockQuantity() > 0) {

                productBox.addItem(product);
            }
        }

        productBox.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> list,
                    Object value,
                    int index,
                    boolean isSelected,
                    boolean cellHasFocus) {

                super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus
                );

                if (value instanceof K2703185Product) {

                    K2703185Product product =
                            (K2703185Product) value;

                    setText(
                            product.getProductId() +
                                    " - " + product.getProductName() +
                                    " - LKR " + product.getUnitPrice()
                    );
                }

                return this;
            }
        });
    }
    // Search products by ID or name
    private void searchProducts() {

        String keyword = searchField.getText().trim();

        // If search field is empty, show all available products
        if (keyword.isEmpty()) {
            loadProducts();
            return;
        }

        productBox.removeAllItems();

        List<K2703185Product> products =
                productDAO.searchProducts(keyword);

        int count = 0;

        for (K2703185Product product : products) {

            if ("In Stock".equals(product.getStockStatus())
                    && product.getStockQuantity() > 0) {

                productBox.addItem(product);
                count++;
            }
        }

        if (count == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "No available products found!",
                    "Search Results",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // Add selected product to shopping cart
    private void addToCart() {

        K2703185Product product =
                (K2703185Product) productBox.getSelectedItem();

        if (product == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a product."
            );

            return;
        }

        int quantity = (int) quantitySpinner.getValue();

        if (!"In Stock".equals(product.getStockStatus())
                || quantity > product.getStockQuantity()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Requested quantity is not available."
            );

            return;
        }

        // Prevent adding the same product twice
        for (K2703185OrderItem item : cartItems) {

            if (item.getProductId().equals(product.getProductId())) {

                JOptionPane.showMessageDialog(
                        this,
                        "This product is already in the cart. " +
                                "Remove it first if you want to change its quantity."
                );

                return;
            }
        }

        K2703185OrderItem item = new K2703185OrderItem(
                product.getProductId(),
                product.getProductName(),
                product.getCategory(),
                product.getUnitPrice(),
                quantity
        );

        cartItems.add(item);

        tableModel.addRow(new Object[]{
                item.getProductId(),
                item.getProductName(),
                item.getCategory(),
                item.getUnitPrice(),
                item.getQuantity(),
                item.getSubtotal()
        });

        quantitySpinner.setValue(1);
    }

    // Remove selected product from cart
    private void removeFromCart() {

        int selectedRow = cartTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a product from the cart."
            );

            return;
        }

        cartItems.remove(selectedRow);
        tableModel.removeRow(selectedRow);
    }

    // Clear shopping cart
    private void clearCart() {

        cartItems.clear();
        tableModel.setRowCount(0);
    }

    // Place the order
    private void placeOrder() {

        K2703185Customer customer =
                (K2703185Customer) customerBox.getSelectedItem();

        if (customer == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please register a customer first."
            );

            return;
        }

        if (cartItems.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please add at least one product to the cart."
            );

            return;
        }

        LocalDate deliveryDate;

        try {

            deliveryDate = LocalDate.parse(
                    deliveryDateField.getText().trim()
            );

            if (!deliveryDate.isAfter(LocalDate.now())) {

                JOptionPane.showMessageDialog(
                        this,
                        "Delivery date must be a future date."
                );

                return;
            }

        } catch (DateTimeParseException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter the date in YYYY-MM-DD format."
            );

            return;
        }

        String timeSlot =
                (String) timeSlotBox.getSelectedItem();

        try {

            // Build the order using Builder Pattern
            K2703185OrderBuilder builder =
                    new K2703185OrderBuilder();

            builder.setNic(customer.getNic());
            builder.setDeliveryDate(deliveryDate);
            builder.setDeliveryTimeSlot(timeSlot);

            for (K2703185OrderItem item : cartItems) {
                builder.addOrderItem(item);
            }

            K2703185Order order = builder.build();

            // Calculate the bill using Strategy Pattern
            billingCalculator.calculateBill(order);

            // Save order and update stock
            int orderId = orderDAO.saveOrder(order);

            if (orderId == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Order could not be placed. " +
                                "Please check the available stock and try again."
                );

                return;
            }

            // Create the basic bill using the product total
            K2703185BillComponent bill =
                    new K2703185BasicBill(order);

            // Apply discount using Decorator Pattern
            bill = new K2703185DiscountDecorator(
                    bill, order.getDiscount()
            );

            // Add delivery fee using Decorator Pattern
            bill = new K2703185DeliveryFeeDecorator(
                    bill, order.getDeliveryFee()
            );

            // Add tax using Decorator Pattern
            bill = new K2703185TaxDecorator(
                    bill, order.getTax()
            );

            // Display successful order and bill

            StringBuilder invoiceBuilder = new StringBuilder();

            // Customer details
            invoiceBuilder.append("FRESHMART GROCERY DELIVERY SYSTEM\n");
            invoiceBuilder.append("============== INVOICE ==============\n\n");

            invoiceBuilder.append("CUSTOMER DETAILS\n");
            invoiceBuilder.append("Customer Name: ")
                    .append(customer.getFullName()).append("\n");
            invoiceBuilder.append("NIC: ")
                    .append(customer.getNic()).append("\n");
            invoiceBuilder.append("Contact Number: ")
                    .append(customer.getContactNumber()).append("\n");
            invoiceBuilder.append("Delivery Address: ")
                    .append(customer.getDeliveryAddress()).append("\n");
            invoiceBuilder.append("Email: ")
                    .append(customer.getEmail()).append("\n\n");

            // Order details
            invoiceBuilder.append("ORDER DETAILS\n");
            invoiceBuilder.append("Order ID: ").append(orderId).append("\n");
            invoiceBuilder.append("Delivery Date: ").append(deliveryDate).append("\n");
            invoiceBuilder.append("Time Slot: ").append(timeSlot).append("\n\n");

            // Product details
            invoiceBuilder.append("PURCHASED PRODUCTS\n");
            invoiceBuilder.append("------------------------------------\n");

            for (K2703185OrderItem item : order.getOrderItems()) {

                invoiceBuilder.append("Product ID: ")
                        .append(item.getProductId()).append("\n");

                invoiceBuilder.append("Product Name: ")
                        .append(item.getProductName()).append("\n");

                invoiceBuilder.append("Category: ")
                        .append(item.getCategory()).append("\n");

                invoiceBuilder.append("Unit Price: LKR ")
                        .append(String.format("%.2f", item.getUnitPrice()))
                        .append("\n");

                invoiceBuilder.append("Quantity: ")
                        .append(item.getQuantity()).append("\n");

                invoiceBuilder.append("Subtotal: LKR ")
                        .append(String.format("%.2f", item.getSubtotal()))
                        .append("\n");

                invoiceBuilder.append("------------------------------------\n");
            }

            // Billing summary
            invoiceBuilder.append("\nBILLING SUMMARY\n");

            invoiceBuilder.append("Product Total: LKR ")
                    .append(String.format("%.2f", order.getProductTotal()))
                    .append("\n");

            invoiceBuilder.append("Discount: LKR ")
                    .append(String.format("%.2f", order.getDiscount()))
                    .append("\n");

            invoiceBuilder.append("Delivery Fee: LKR ")
                    .append(String.format("%.2f", order.getDeliveryFee()))
                    .append("\n");

            invoiceBuilder.append("Tax: LKR ")
                    .append(String.format("%.2f", order.getTax()))
                    .append("\n");

            invoiceBuilder.append("===============================\n");

            invoiceBuilder.append("FINAL AMOUNT: LKR ")
                    .append(String.format("%.2f", bill.getAmount()));

            String invoiceContent = invoiceBuilder.toString();

            // Create the basic invoice
            K2703185Invoice invoice =
                    new K2703185BasicInvoice(invoiceContent);

            // Add order summary using Decorator Pattern
            String orderSummary =
                    "Total Products: " + order.getOrderItems().size() +
                            "\nTotal Quantity: " +
                            order.getOrderItems().stream()
                                    .mapToInt(item -> item.getQuantity())
                                    .sum();

            invoice = new K2703185OrderSummaryDecorator(
                    invoice, orderSummary
            );

            // Add billing note using Decorator Pattern
            invoice = new K2703185BillingNoteDecorator(
                    invoice,
                    "Thank you for shopping with FreshMart!"
            );

            // Generate final decorated invoice
            String finalInvoice = invoice.generateInvoice();

            JOptionPane.showMessageDialog(
                    this,
                    finalInvoice,
                    "Order Invoice",
                    JOptionPane.INFORMATION_MESSAGE
            );


            // Clear cart and refresh available products
            clearCart();
            loadProducts();

            deliveryDateField.setText("");

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Order Validation",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }
}
