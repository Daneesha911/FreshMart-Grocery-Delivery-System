package lk.freshmart.ui;

import lk.freshmart.dao.K2703185ProductDAO;
import lk.freshmart.model.K2703185Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class K2703185ProductManagementFrame extends JFrame {

    private JTextField productIdField;
    private JTextField productNameField;
    private JTextField unitPriceField;
    private JTextField stockQuantityField;

    private JComboBox<String> categoryBox;
    private JComboBox<String> stockStatusBox;
    private JComboBox<String> filterCategoryBox;

    private JTable productTable;
    private DefaultTableModel tableModel;

    private K2703185ProductDAO productDAO;

    public K2703185ProductManagementFrame() {

        productDAO = new K2703185ProductDAO();

        setTitle("FreshMart - Product Management");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        // Title
        JLabel titleLabel = new JLabel(
                "Product Management",
                JLabel.CENTER
        );
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

        // Product input fields
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));

        productIdField = new JTextField();
        productNameField = new JTextField();
        unitPriceField = new JTextField();
        stockQuantityField = new JTextField();

        categoryBox = new JComboBox<>(new String[]{
                "Vegetables",
                "Fruits",
                "Dairy",
                "Household Essentials"
        });

        stockStatusBox = new JComboBox<>(new String[]{
                "In Stock",
                "Low Stock",
                "Out of Stock"
        });

        stockStatusBox.setEnabled(false);

        stockQuantityField.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

                    public void insertUpdate(javax.swing.event.DocumentEvent e) {
                        updateStockStatusFromQuantity();
                    }

                    public void removeUpdate(javax.swing.event.DocumentEvent e) {
                        updateStockStatusFromQuantity();
                    }

                    public void changedUpdate(javax.swing.event.DocumentEvent e) {
                        updateStockStatusFromQuantity();
                    }
                }
        );

        formPanel.add(new JLabel("Product ID:"));
        formPanel.add(productIdField);

        formPanel.add(new JLabel("Product Name:"));
        formPanel.add(productNameField);

        formPanel.add(new JLabel("Category:"));
        formPanel.add(categoryBox);

        formPanel.add(new JLabel("Unit Price:"));
        formPanel.add(unitPriceField);

        formPanel.add(new JLabel("Stock Quantity:"));
        formPanel.add(stockQuantityField);

        formPanel.add(new JLabel("Stock Status:"));
        formPanel.add(stockStatusBox);

        // Buttons
        JButton addButton = new JButton("Add Product");
        JButton updateButton = new JButton("Update Product");
        JButton deleteButton = new JButton("Delete Product");
        JButton clearButton = new JButton("Clear");

        JPanel buttonPanel = new JPanel();

        // Category filter
        filterCategoryBox = new JComboBox<>(new String[]{
                "All Categories",
                "Vegetables",
                "Fruits",
                "Dairy",
                "Household Essentials"
        });

        JButton filterButton = new JButton("Filter by Category");
        JButton showAllButton = new JButton("Show All");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        filterButton.addActionListener(e -> filterProducts());

        showAllButton.addActionListener(e -> {
            filterCategoryBox.setSelectedIndex(0);
            loadProducts();
        });

        buttonPanel.add(filterCategoryBox);
        buttonPanel.add(filterButton);
        buttonPanel.add(showAllButton);

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        // Top section
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));

        topPanel.add(titleLabel, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Product table
        String[] columns = {
                "Product ID",
                "Product Name",
                "Category",
                "Unit Price",
                "Stock Quantity",
                "Stock Status"
        };

        tableModel = new DefaultTableModel(columns, 0);
        productTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(productTable);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);

        // Connect all buttons to their methods
        addButton.addActionListener(e -> addProduct());
        updateButton.addActionListener(e -> updateProduct());
        deleteButton.addActionListener(e -> deleteProduct());
        clearButton.addActionListener(e -> clearFields());

        // Select a product from the table
        productTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int selectedRow = productTable.getSelectedRow();

                if (selectedRow != -1) {

                    productIdField.setText(
                            tableModel.getValueAt(selectedRow, 0).toString()
                    );

                    productNameField.setText(
                            tableModel.getValueAt(selectedRow, 1).toString()
                    );

                    categoryBox.setSelectedItem(
                            tableModel.getValueAt(selectedRow, 2).toString()
                    );

                    unitPriceField.setText(
                            tableModel.getValueAt(selectedRow, 3).toString()
                    );

                    stockQuantityField.setText(
                            tableModel.getValueAt(selectedRow, 4).toString()
                    );

                    stockStatusBox.setSelectedItem(
                            tableModel.getValueAt(selectedRow, 5).toString()
                    );
                }
            }
        });

        // Load saved products
        loadProducts();
    }


    // Filter products by category
    private void filterProducts() {

        String selectedCategory =
                (String) filterCategoryBox.getSelectedItem();

        if (selectedCategory.equals("All Categories")) {

            loadProducts();

        } else {

            tableModel.setRowCount(0);

            List<K2703185Product> products =
                    productDAO.getProductsByCategory(selectedCategory);

            for (K2703185Product product : products) {

                Object[] row = {
                        product.getProductId(),
                        product.getProductName(),
                        product.getCategory(),
                        product.getUnitPrice(),
                        product.getStockQuantity(),
                        product.getStockStatus()
                };

                tableModel.addRow(row);
            }
        }

        clearFields();
    }

    // Automatically determine stock status
    private String getStockStatus(int stockQuantity) {

        if (stockQuantity >= 10) {
            return "In Stock";
        } else if (stockQuantity > 0) {
            return "Low Stock";
        } else {
            return "Out of Stock";
        }
    }


    // Update the displayed stock status when quantity changes
    private void updateStockStatusFromQuantity() {

        String quantityText = stockQuantityField.getText().trim();

        if (quantityText.isEmpty()) {
            return;
        }

        try {
            int quantity = Integer.parseInt(quantityText);

            if (quantity >= 0) {
                stockStatusBox.setSelectedItem(getStockStatus(quantity));
            }

        } catch (NumberFormatException e) {
            // Wait until a valid quantity is entered
        }
    }


    // Add a new product
    private void addProduct() {

        try {

            String productId = productIdField.getText().trim();
            String productName = productNameField.getText().trim();

            if (productId.isEmpty() || productName.isEmpty()
                    || unitPriceField.getText().trim().isEmpty()
                    || stockQuantityField.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill in all product details."
                );
                return;
            }

            double unitPrice = Double.parseDouble(
                    unitPriceField.getText().trim()
            );

            int stockQuantity = Integer.parseInt(
                    stockQuantityField.getText().trim()
            );

            if (unitPrice <= 0 || stockQuantity < 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Price must be greater than zero and stock cannot be negative."
                );
                return;
            }

            String category = (String) categoryBox.getSelectedItem();
            String stockStatus = getStockStatus(stockQuantity);

            K2703185Product product = new K2703185Product(
                    productId,
                    productName,
                    category,
                    unitPrice,
                    stockQuantity,
                    stockStatus
            );

            boolean added = productDAO.addProduct(product);

            if (added) {

                JOptionPane.showMessageDialog(
                        this,
                        "Product added successfully!"
                );

                clearFields();
                loadProducts();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Product could not be added. Check whether the Product ID already exists."
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid price and stock quantity."
            );
        }
    }

    // Update an existing product
    private void updateProduct() {

        try {

            String productId = productIdField.getText().trim();
            String productName = productNameField.getText().trim();
            String category = (String) categoryBox.getSelectedItem();

            if (productId.isEmpty() || productName.isEmpty()
                    || unitPriceField.getText().trim().isEmpty()
                    || stockQuantityField.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a product and fill in all details."
                );
                return;
            }

            double unitPrice = Double.parseDouble(
                    unitPriceField.getText().trim()
            );

            int stockQuantity = Integer.parseInt(
                    stockQuantityField.getText().trim()
            );

            if (unitPrice <= 0 || stockQuantity < 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Price must be greater than zero and stock cannot be negative."
                );
                return;
            }

            String stockStatus = getStockStatus(stockQuantity);

            K2703185Product product = new K2703185Product(
                    productId,
                    productName,
                    category,
                    unitPrice,
                    stockQuantity,
                    stockStatus
            );

            productDAO.updateProduct(product);

            JOptionPane.showMessageDialog(
                    this,
                    "Update request completed. Please check the product list."
            );

            clearFields();
            loadProducts();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid price and stock quantity."
            );
        }
    }

    // Delete a product
    private void deleteProduct() {

        String productId = productIdField.getText().trim();

        if (productId.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a product to delete."
            );
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this product?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            boolean deleted = productDAO.deleteProduct(productId);

            if (deleted) {

                JOptionPane.showMessageDialog(
                        this,
                        "Product removed successfully!"
                );

                clearFields();
                loadProducts();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Product could not be removed."
                );
            }
        }
    }

    // Display products from database
    private void loadProducts() {

        tableModel.setRowCount(0);

        List<K2703185Product> products = productDAO.getAllProducts();

        for (K2703185Product product : products) {

            Object[] row = {
                    product.getProductId(),
                    product.getProductName(),
                    product.getCategory(),
                    product.getUnitPrice(),
                    product.getStockQuantity(),
                    product.getStockStatus()
            };

            tableModel.addRow(row);
        }
    }

    // Clear input fields
    private void clearFields() {

        productIdField.setText("");
        productNameField.setText("");
        unitPriceField.setText("");
        stockQuantityField.setText("");

        categoryBox.setSelectedIndex(0);
        stockStatusBox.setSelectedIndex(0);

        productTable.clearSelection();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            K2703185ProductManagementFrame frame =
                    new K2703185ProductManagementFrame();

            frame.setVisible(true);
        });
    }
}
