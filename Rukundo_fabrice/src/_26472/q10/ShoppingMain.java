package _26472.q10;

import java.time.LocalDate;
import java.util.Scanner;

public class ShoppingMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String id = "26472";
        try {
            System.out.print(id + " Enter Entity ID: ");
            int entityId = Integer.parseInt(sc.nextLine());
            System.out.print(id + " Enter Created Date (YYYY-MM-DD): ");
            LocalDate createdDate = LocalDate.parse(sc.nextLine());
            System.out.print(id + " Enter Updated Date (YYYY-MM-DD): ");
            LocalDate updatedDate = LocalDate.parse(sc.nextLine());

            System.out.print(id + " Enter Store Name: ");
            String storeName = sc.nextLine();
            System.out.print(id + " Enter Store Address: ");
            String storeAddress = sc.nextLine();
            System.out.print(id + " Enter Store Email: ");
            String storeEmail = sc.nextLine();

            System.out.print(id + " Enter Category Name: ");
            String categoryName = sc.nextLine();
            System.out.print(id + " Enter Category Code (≥3 chars): ");
            String categoryCode = sc.nextLine();

            System.out.print(id + " Enter Product Name: ");
            String productName = sc.nextLine();
            System.out.print(id + " Enter Product Code: ");
            String productCode = sc.nextLine();
            System.out.print(id + " Enter Product Price: ");
            double price = Double.parseDouble(sc.nextLine());

            System.out.print(id + " Enter Customer Name: ");
            String customerName = sc.nextLine();
            System.out.print(id + " Enter Customer Contact: ");
            String customerContact = sc.nextLine();
            System.out.print(id + " Enter Customer Address: ");
            String customerAddress = sc.nextLine();

            System.out.print(id + " Enter Order Date (YYYY-MM-DD): ");
            LocalDate orderDate = LocalDate.parse(sc.nextLine());
            System.out.print(id + " Enter Order ID: ");
            String orderId = sc.nextLine();

            System.out.print(id + " Enter Payment Method: ");
            String paymentMethod = sc.nextLine();
            System.out.print(id + " Enter Payment Status: ");
            String paymentStatus = sc.nextLine();

            System.out.print(id + " Enter Shipping Address: ");
            String shippingAddress = sc.nextLine();
            System.out.print(id + " Enter Shipping Cost: ");
            double shippingCost = Double.parseDouble(sc.nextLine());

            System.out.print(id + " Enter Total Amount: ");
            double totalAmount = Double.parseDouble(sc.nextLine());

            OrderRecord record = new OrderRecord(
                    entityId, createdDate, updatedDate,
                    storeName, storeAddress, storeEmail,
                    categoryName, categoryCode,
                    productName, productCode, price,
                    customerName, customerContact, customerAddress,
                    orderDate, orderId,
                    paymentMethod, paymentStatus,
                    shippingAddress, shippingCost, totalAmount
            );

            System.out.println(id + " --- Online Shopping System Record ---");
            System.out.println(id + " Store: " + record.getStoreName() + ", Address: " + record.getAddress() + ", Email: " + record.getEmail());
            System.out.println(id + " Category: " + record.getCategoryName() + " (" + record.getCategoryCode() + ")");
            System.out.println(id + " Product: " + record.getProductName() + " (" + record.getProductCode() + "), Price: " + record.getPrice());
            System.out.println(id + " Customer: " + record.getCustomerName() + ", Contact: " + record.getContactNumber() + ", Address: " + record.getAddress());
            System.out.println(id + " Order: " + record.getOrderId() + " on " + record.getOrderDate());
            System.out.println(id + " Payment: " + record.getPaymentMethod() + ", Status: " + record.getPaymentStatus());
            System.out.println(id + " Shipping: " + record.getShippingAddress() + ", Cost: " + record.getShippingCost());
            System.out.println(id + " Invoice: Total Amount=" + record.getTotalAmount());
            System.out.printf(id + " Computed Total Amount: %.2f\n", record.calculateTotalAmount());

        } catch (ShoppingDataException e) {
            System.err.println(id + " Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println(id + " Unexpected Error: " + e.getMessage());
        }
        sc.close();
    }
}