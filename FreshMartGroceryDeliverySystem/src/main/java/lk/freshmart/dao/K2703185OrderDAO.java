package lk.freshmart.dao;

import lk.freshmart.database.K2703185DatabaseConnection;
import lk.freshmart.model.K2703185Order;
import lk.freshmart.model.K2703185OrderItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

public class K2703185OrderDAO {

    // Save an order and its items
    public int saveOrder(K2703185Order order) {

        String orderSql = "INSERT INTO orders " +
                "(nic, delivery_date, delivery_time_slot, order_status, " +
                "product_total, discount, delivery_fee, tax, final_amount) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        String itemSql = "INSERT INTO order_items " +
                "(order_id, product_id, product_name_at_purchase, " +
                "category_at_purchase, unit_price_at_purchase, quantity) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        String stockSql = "UPDATE products SET " +
                "stock_status = CASE " +
                "WHEN stock_quantity - ? >= 10 THEN 'In Stock' " +
                "WHEN stock_quantity - ? > 0 THEN 'Low Stock' " +
                "ELSE 'Out of Stock' END, " +
                "stock_quantity = stock_quantity - ? " +
                "WHERE product_id = ? " +
                "AND is_active = TRUE " +
                "AND stock_status = 'In Stock' " +
                "AND stock_quantity >= ?";

        try (Connection connection =
                     K2703185DatabaseConnection.getConnection()) {

            // Start transaction
            connection.setAutoCommit(false);

            try {

                int orderId;

                // Insert main order
                try (PreparedStatement orderStatement =
                             connection.prepareStatement(
                                     orderSql,
                                     Statement.RETURN_GENERATED_KEYS
                             )) {

                    orderStatement.setString(1, order.getNic());
                    orderStatement.setDate(
                            2,
                            java.sql.Date.valueOf(order.getDeliveryDate())
                    );
                    orderStatement.setString(
                            3,
                            order.getDeliveryTimeSlot()
                    );
                    orderStatement.setString(
                            4,
                            order.getOrderStatus()
                    );
                    orderStatement.setDouble(
                            5,
                            order.getProductTotal()
                    );
                    orderStatement.setDouble(
                            6,
                            order.getDiscount()
                    );
                    orderStatement.setDouble(
                            7,
                            order.getDeliveryFee()
                    );
                    orderStatement.setDouble(
                            8,
                            order.getTax()
                    );
                    orderStatement.setDouble(
                            9,
                            order.getFinalAmount()
                    );

                    orderStatement.executeUpdate();

                    // Get the generated order ID
                    try (ResultSet keys =
                                 orderStatement.getGeneratedKeys()) {

                        if (!keys.next()) {
                            throw new SQLException(
                                    "Order ID could not be generated."
                            );
                        }

                        orderId = keys.getInt(1);
                    }
                }

                // Process every product in the order
                for (K2703185OrderItem item : order.getOrderItems()) {

                    // Reduce product stock
                    try (PreparedStatement stockStatement =
                                 connection.prepareStatement(stockSql)) {

                        stockStatement.setInt(1, item.getQuantity());
                        stockStatement.setInt(2, item.getQuantity());
                        stockStatement.setInt(3, item.getQuantity());
                        stockStatement.setString(4, item.getProductId());
                        stockStatement.setInt(5, item.getQuantity());

                        int stockUpdated =
                                stockStatement.executeUpdate();

                        if (stockUpdated == 0) {
                            throw new SQLException(
                                    "Insufficient stock or product unavailable: "
                                            + item.getProductName()
                            );
                        }
                    }

                    // Insert order item
                    try (PreparedStatement itemStatement =
                                 connection.prepareStatement(itemSql)) {

                        itemStatement.setInt(1, orderId);
                        itemStatement.setString(2, item.getProductId());
                        itemStatement.setString(3, item.getProductName());
                        itemStatement.setString(4, item.getCategory());
                        itemStatement.setDouble(5, item.getUnitPrice());
                        itemStatement.setInt(6, item.getQuantity());

                        itemStatement.executeUpdate();
                    }
                }

                // Save all changes
                connection.commit();

                return orderId;

            } catch (SQLException e) {

                // Undo all database changes
                connection.rollback();

                e.printStackTrace();

                return -1;
            }

        } catch (SQLException e) {

            e.printStackTrace();

            return -1;
        }
    }



    public boolean updateOrderStatus(int orderId, String oldStatus,
                                     String newStatus) {

        String getStatusSql =
                "SELECT order_status FROM orders " +
                        "WHERE order_id = ? FOR UPDATE";

        String getItemsSql =
                "SELECT product_id, quantity FROM order_items " +
                        "WHERE order_id = ?";

        String restoreStockSql =
                "UPDATE products SET " +
                        "stock_quantity = stock_quantity + ?, " +
                        "stock_status = CASE " +
                        "WHEN stock_quantity + ? >= 10 THEN 'In Stock' " +
                        "WHEN stock_quantity + ? > 0 THEN 'Low Stock' " +
                        "ELSE 'Out of Stock' END " +
                        "WHERE product_id = ?";

        String updateStatusSql =
                "UPDATE orders SET order_status = ? " +
                        "WHERE order_id = ? AND order_status = ?";

        try (Connection connection =
                     K2703185DatabaseConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {

                // Check and lock the current order status
                String actualStatus;

                try (PreparedStatement statement =
                             connection.prepareStatement(getStatusSql)) {

                    statement.setInt(1, orderId);

                    try (ResultSet result = statement.executeQuery()) {

                        if (!result.next()) {
                            connection.rollback();
                            return false;
                        }

                        actualStatus = result.getString("order_status");
                    }
                }

                // Make sure the status has not changed unexpectedly
                if (!actualStatus.equals(oldStatus)) {
                    connection.rollback();
                    return false;
                }

                // Restore stock when an order is cancelled
                if ("Cancelled".equals(newStatus)) {

                    // Only Placed and Confirmed orders can be cancelled
                    if (!"Placed".equals(actualStatus)
                            && !"Confirmed".equals(actualStatus)) {

                        connection.rollback();
                        return false;
                    }

                    try (PreparedStatement itemStatement =
                                 connection.prepareStatement(getItemsSql)) {

                        itemStatement.setInt(1, orderId);

                        try (ResultSet items = itemStatement.executeQuery()) {

                            while (items.next()) {

                                String productId =
                                        items.getString("product_id");

                                int quantity =
                                        items.getInt("quantity");

                                try (PreparedStatement stockStatement =
                                             connection.prepareStatement(
                                                     restoreStockSql)) {

                                    stockStatement.setInt(1, quantity);
                                    stockStatement.setInt(2, quantity);
                                    stockStatement.setInt(3, quantity);
                                    stockStatement.setString(4, productId);

                                    int updated =
                                            stockStatement.executeUpdate();

                                    if (updated == 0) {
                                        throw new SQLException(
                                                "Could not restore product stock: "
                                                        + productId);
                                    }
                                }
                            }
                        }
                    }
                }

                // Update the order status
                try (PreparedStatement statement =
                             connection.prepareStatement(updateStatusSql)) {

                    statement.setString(1, newStatus);
                    statement.setInt(2, orderId);
                    statement.setString(3, oldStatus);

                    if (statement.executeUpdate() == 0) {
                        connection.rollback();
                        return false;
                    }
                }

                // Save all changes together
                connection.commit();

                return true;

            } catch (SQLException e) {

                connection.rollback();
                e.printStackTrace();

                return false;
            }

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

    public String getOrderStatus(int orderId) {

        String sql = "SELECT order_status FROM orders WHERE order_id = ?";

        try (Connection connection =
                     K2703185DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, orderId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return result.getString("order_status");
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }
    // Get the customer name belonging to an order
    public String getCustomerNameByOrderId(int orderId) {

        String sql = "SELECT c.full_name " +
                "FROM customers c " +
                "INNER JOIN orders o ON c.nic = o.nic " +
                "WHERE o.order_id = ?";

        try (Connection connection =
                     K2703185DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, orderId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return result.getString("full_name");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Get all orders belonging to a customer using NIC
    public List<Object[]> getOrderHistoryByNic(String nic) {

        List<Object[]> orderHistory = new ArrayList<>();

        String sql = "SELECT order_id, created_at, delivery_date, " +
                "delivery_time_slot, order_status, final_amount " +
                "FROM orders WHERE nic = ? " +
                "ORDER BY created_at DESC";

        try (Connection connection =
                     K2703185DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, nic);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    Object[] order = {
                            result.getInt("order_id"),
                            result.getTimestamp("created_at"),
                            result.getDate("delivery_date"),
                            result.getString("delivery_time_slot"),
                            result.getString("order_status"),
                            result.getDouble("final_amount")
                    };

                    orderHistory.add(order);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orderHistory;
    }
}
