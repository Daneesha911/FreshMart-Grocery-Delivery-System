
package lk.freshmart.ui;

import lk.freshmart.dao.K2703185OrderDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class K2703185OrderHistoryFrame extends JFrame {

    private JTextField nicField;
    private JTable orderTable;
    private DefaultTableModel tableModel;

    private K2703185OrderDAO orderDAO;

    public K2703185OrderHistoryFrame() {

        orderDAO = new K2703185OrderDAO();

        setTitle("Customer Order History");
        setSize(900, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        searchPanel.add(new JLabel("Customer NIC:"));

        nicField = new JTextField(18);
        searchPanel.add(nicField);

        JButton searchButton = new JButton("View Order History");
        searchPanel.add(searchButton);

        mainPanel.add(searchPanel, BorderLayout.NORTH);

        // Table
        String[] columns = {
                "Order ID",
                "Order Date",
                "Delivery Date",
                "Time Slot",
                "Order Status",
                "Final Amount (LKR)"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        orderTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(orderTable);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);

        // Search button action
        searchButton.addActionListener(e -> loadOrderHistory());
    }

    private void loadOrderHistory() {

        String nic = nicField.getText().trim();

        if (nic.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter the customer NIC."
            );
            return;
        }

        tableModel.setRowCount(0);

        List<Object[]> orders =
                orderDAO.getOrderHistoryByNic(nic);

        if (orders.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "No order history found for this NIC."
            );

            return;
        }

        for (Object[] order : orders) {

            tableModel.addRow(new Object[]{
                    order[0],
                    order[1],
                    order[2],
                    order[3],
                    order[4],
                    String.format("%.2f", order[5])
            });
        }
    }
}
