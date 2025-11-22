package _26472.q10;

import java.time.LocalDate;

public class Payment extends Order {
    private String paymentMethod;
    private String paymentStatus;

    public Payment(int id, LocalDate createdDate, LocalDate updatedDate,
                   String storeName, String storeAddress, String storeEmail,
                   String categoryName, String categoryCode,
                   String productName, String productCode, double price,
                   String customerName, String contactNumber, String customerAddress,
                   LocalDate orderDate, String orderId,
                   String paymentMethod, String paymentStatus)
            throws ShoppingDataException {
        super(id, createdDate, updatedDate, storeName, storeAddress, storeEmail, categoryName, categoryCode,
                productName, productCode, price, customerName, contactNumber, customerAddress, orderDate, orderId);
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) throw new ShoppingDataException("Payment method required");
        if (paymentStatus == null || paymentStatus.trim().isEmpty()) throw new ShoppingDataException("Payment status required");
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
    }

    public String getPaymentMethod() { return paymentMethod; }
    public String getPaymentStatus() { return paymentStatus; }
}