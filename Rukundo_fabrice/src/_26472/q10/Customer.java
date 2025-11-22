package _26472.q10;

import java.time.LocalDate;

public class Customer extends Product {
    private String customerName;
    private String contactNumber;
    private String address;

    public Customer(int id, LocalDate createdDate, LocalDate updatedDate,
                    String storeName, String storeAddress, String storeEmail,
                    String categoryName, String categoryCode,
                    String productName, String productCode, double price,
                    String customerName, String contactNumber, String address)
            throws ShoppingDataException {
        super(id, createdDate, updatedDate, storeName, storeAddress, storeEmail, categoryName, categoryCode,
                productName, productCode, price);
        if (customerName == null || customerName.trim().isEmpty()) throw new ShoppingDataException("Customer name required");
        if (contactNumber == null || contactNumber.trim().isEmpty()) throw new ShoppingDataException("Contact number required");
        if (address == null || address.trim().isEmpty()) throw new ShoppingDataException("Customer address required");
        this.customerName = customerName;
        this.contactNumber = contactNumber;
        this.address = address;
    }

    public String getCustomerName() { return customerName; }
    public String getContactNumber() { return contactNumber; }
    public String getAddress() { return address; }
}
