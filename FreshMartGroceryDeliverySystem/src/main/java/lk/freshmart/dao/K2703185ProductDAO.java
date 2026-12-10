package lk.freshmart.dao;

import lk.freshmart.database.K2703185DatabaseConnection;
import lk.freshmart.model.K2703185Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class K2703185ProductDAO {

    // Add a new product
    public boolean addProduct(K2703185Product product) {

        String sql = "INSERT INTO products " +
                "(product_id, product_name, category, unit_price, stock_quantity, stock_status) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection =
                     K2703185DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, product.getProductId());
            statement.setString(2, product.getProductName());
            statement.setString(3, product.getCategory());
            statement.setDouble(4, product.getUnitPrice());
            statement.setInt(5, product.getStockQuantity());
            statement.setString(6, product.getStockStatus());

            statement.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

    // Get all products
    public List<K2703185Product> getAllProducts() {

        List<K2703185Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products WHERE is_active = TRUE";

        try (Connection connection =
                     K2703185DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql);

             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                K2703185Product product = new K2703185Product(
                        result.getString("product_id"),
                        result.getString("product_name"),
                        result.getString("category"),
                        result.getDouble("unit_price"),
                        result.getInt("stock_quantity"),
                        result.getString("stock_status")
                );

                products.add(product);
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving products!");
            e.printStackTrace();
        }

        return products;
    }

    // Get products by category
    public List<K2703185Product> getProductsByCategory(String category) {

        List<K2703185Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products " +
                "WHERE category = ? AND is_active = TRUE";

        try (Connection connection =
                     K2703185DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, category);

            ResultSet result = statement.executeQuery();

            while (result.next()) {

                K2703185Product product = new K2703185Product(
                        result.getString("product_id"),
                        result.getString("product_name"),
                        result.getString("category"),
                        result.getDouble("unit_price"),
                        result.getInt("stock_quantity"),
                        result.getString("stock_status")
                );

                products.add(product);
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving products by category!");
            e.printStackTrace();
        }

        return products;
    }
    // Search products by product ID or product name
    public List<K2703185Product> searchProducts(String keyword) {

        List<K2703185Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products " +
                "WHERE is_active = TRUE " +
                "AND (product_id LIKE ? OR product_name LIKE ?)";

        try (Connection connection =
                     K2703185DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            String searchValue = "%" + keyword.trim() + "%";

            statement.setString(1, searchValue);
            statement.setString(2, searchValue);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    K2703185Product product = new K2703185Product(
                            result.getString("product_id"),
                            result.getString("product_name"),
                            result.getString("category"),
                            result.getDouble("unit_price"),
                            result.getInt("stock_quantity"),
                            result.getString("stock_status")
                    );

                    products.add(product);
                }
            }

        } catch (SQLException e) {

            System.out.println("Error searching products!");
            e.printStackTrace();
        }

        return products;
    }

    // Update an existing product
    public void updateProduct(K2703185Product product) {

        String sql = "UPDATE products SET product_name = ?, " +
                "category = ?, unit_price = ?, stock_quantity = ?, " +
                "stock_status = ? WHERE product_id = ?";

        try (Connection connection =
                     K2703185DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, product.getProductName());
            statement.setString(2, product.getCategory());
            statement.setDouble(3, product.getUnitPrice());
            statement.setInt(4, product.getStockQuantity());
            statement.setString(5, product.getStockStatus());
            statement.setString(6, product.getProductId());

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Product updated successfully!");
            } else {
                System.out.println("Product not found!");
            }

        } catch (SQLException e) {

            System.out.println("Error updating product!");
            e.printStackTrace();
        }
    }

    // Delete a product
    public boolean deleteProduct(String productId) {

        String sql = "UPDATE products SET is_active = FALSE WHERE product_id = ?";

        try (Connection connection = K2703185DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, productId);

            int rowsUpdated = statement.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
