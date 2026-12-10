package lk.freshmart.dao;

import lk.freshmart.database.K2703185DatabaseConnection;
import lk.freshmart.model.K2703185Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class K2703185CustomerDAO {

    // Register a new customer
    public boolean addCustomer(K2703185Customer customer) {

        String sql = "INSERT INTO customers " +
                "(nic, full_name, contact_number, delivery_address, email) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection =
                     K2703185DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, customer.getNic());
            statement.setString(2, customer.getFullName());
            statement.setString(3, customer.getContactNumber());
            statement.setString(4, customer.getDeliveryAddress());
            statement.setString(5, customer.getEmail());

            statement.executeUpdate();

            return true;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

    // Get all customers
    public List<K2703185Customer> getAllCustomers() {

        List<K2703185Customer> customers = new ArrayList<>();

        String sql = "SELECT * FROM customers";

        try (Connection connection =
                     K2703185DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql);

             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                K2703185Customer customer = new K2703185Customer(
                        result.getString("nic"),
                        result.getString("full_name"),
                        result.getString("contact_number"),
                        result.getString("delivery_address"),
                        result.getString("email")
                );

                customers.add(customer);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return customers;
    }

    // Search for a customer using NIC
    public K2703185Customer getCustomerByNic(String nic) {

        String sql = "SELECT * FROM customers WHERE nic = ?";

        try (Connection connection =
                     K2703185DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, nic);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    return new K2703185Customer(
                            result.getString("nic"),
                            result.getString("full_name"),
                            result.getString("contact_number"),
                            result.getString("delivery_address"),
                            result.getString("email")
                    );
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }

    // Update customer details
    public boolean updateCustomer(K2703185Customer customer) {

        String sql = "UPDATE customers SET " +
                "full_name = ?, contact_number = ?, " +
                "delivery_address = ?, email = ? " +
                "WHERE nic = ?";

        try (Connection connection =
                     K2703185DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, customer.getFullName());
            statement.setString(2, customer.getContactNumber());
            statement.setString(3, customer.getDeliveryAddress());
            statement.setString(4, customer.getEmail());
            statement.setString(5, customer.getNic());

            int rowsUpdated = statement.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }
}
