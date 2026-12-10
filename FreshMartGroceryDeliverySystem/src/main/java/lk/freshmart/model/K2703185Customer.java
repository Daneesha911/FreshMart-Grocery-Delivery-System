package lk.freshmart.model;

public class K2703185Customer {

    // Customer details
    private String nic;
    private String fullName;
    private String contactNumber;
    private String deliveryAddress;
    private String email;

    // Constructor
    public K2703185Customer(String nic, String fullName,
                            String contactNumber,
                            String deliveryAddress,
                            String email) {

        this.nic = nic;
        this.fullName = fullName;
        this.contactNumber = contactNumber;
        this.deliveryAddress = deliveryAddress;
        this.email = email;
    }

    // Getters
    public String getNic() {
        return nic;
    }

    public String getFullName() {
        return fullName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public String getEmail() {
        return email;
    }

    // Setters
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
