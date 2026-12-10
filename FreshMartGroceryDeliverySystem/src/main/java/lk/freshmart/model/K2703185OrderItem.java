package lk.freshmart.model;

public class K2703185OrderItem {

    private String productId;
    private String productName;
    private String category;
    private double unitPrice;
    private int quantity;
    private double subtotal;

    // Constructor
    public K2703185OrderItem(String productId, String productName,
                             String category, double unitPrice,
                             int quantity) {

        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.unitPrice = unitPrice;
        this.quantity = quantity;

        this.subtotal = unitPrice * quantity;
    }

    // Getters
    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSubtotal() {
        return subtotal;
    }
}
