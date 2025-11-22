package _26472.q10;

import java.time.LocalDate;

public class Shipping extends Payment {
    private String shippingAddress;
    private double shippingCost;

    public Shipping(int id, LocalDate createdDate, LocalDate updatedDate,
                    String storeName, String storeAddress, String storeEmail,
                    String categoryName, String categoryCode,
                    String productName, String productCode, double price,
                    String customerName, String contactNumber, String customerAddress,
                    LocalDate orderDate, String orderId,
                    String paymentMethod, String paymentStatus,
                    String shippingAddress, double shippingCost)
            throws ShoppingDataException {
        super(id, createdDate, updatedDate, storeName, storeAddress, storeEmail, categoryName, categoryCode,
                productName, productCode, price, customerName, contactNumber, customerAddress, orderDate, orderId,
                paymentMethod, paymentStatus);
        if (shippingAddress == null || shippingAddress.trim().isEmpty()) throw new ShoppingDataException("Shipping address required");
        if (shippingCost < 0) throw new ShoppingDataException("Shipping cost must be ≥ 0");
        this.shippingAddress = shippingAddress;
        this.shippingCost = shippingCost;
    }

    public String getShippingAddress() { return shippingAddress; }
    public double getShippingCost() { return shippingCost; }
}