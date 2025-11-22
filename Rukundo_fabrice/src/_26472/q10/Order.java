package _26472.q10;

import java.time.LocalDate;

public class Order extends Customer {
    private LocalDate orderDate;
    private String orderId;

    public Order(int id, LocalDate createdDate, LocalDate updatedDate,
                 String storeName, String storeAddress, String storeEmail,
                 String categoryName, String categoryCode,
                 String productName, String productCode, double price,
                 String customerName, String contactNumber, String customerAddress,
                 LocalDate orderDate, String orderId)
            throws ShoppingDataException {
        super(id, createdDate, updatedDate, storeName, storeAddress, storeEmail, categoryName, categoryCode,
                productName, productCode, price, customerName, contactNumber, customerAddress);
        if (orderDate == null) throw new ShoppingDataException("Order date required");
        if (orderId == null || orderId.trim().isEmpty()) throw new ShoppingDataException("Order ID required");
        this.orderDate = orderDate;
        this.orderId = orderId;
    }

    public LocalDate getOrderDate() { return orderDate; }
    public String getOrderId() { return orderId; }
}
