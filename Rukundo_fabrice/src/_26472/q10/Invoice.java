package _26472.q10;

import java.time.LocalDate;

public class Invoice extends Shipping {
    private double totalAmount;

    public Invoice(int id, LocalDate createdDate, LocalDate updatedDate,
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
                paymentMethod, paymentStatus, shippingAddress, shippingCost);
        if (totalAmount <= 0) throw new ShoppingDataException("Total amount must be > 0");
        this.totalAmount = totalAmount;
    }

    public double getTotalAmount() { return totalAmount; }
}
