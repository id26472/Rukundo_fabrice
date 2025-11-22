package _26472.q10;

import java.time.LocalDate;

public final class OrderRecord extends Invoice {
    public OrderRecord(int id, LocalDate createdDate, LocalDate updatedDate,
                       String storeName, String storeAddress, String storeEmail,
                       String categoryName, String categoryCode,
                       String productName, String productCode, double price,
                       String customerName, String contactNumber, String customerAddress,
                       LocalDate orderDate, String orderId,
                       String paymentMethod, String paymentStatus,
                       String shippingAddress, double shippingCost,
                       double totalAmount)
            throws ShoppingDataException {
        super(id, createdDate, updatedDate, storeName, storeAddress, storeEmail, categoryName, categoryCode,
                productName, productCode, price, customerName, contactNumber, customerAddress, orderDate, orderId,
                paymentMethod, paymentStatus, shippingAddress, shippingCost, totalAmount);
    }

    public double calculateTotalAmount() {
        return getPrice() + getShippingCost();
    }
}