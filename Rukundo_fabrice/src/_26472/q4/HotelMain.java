package _26472.q4;

import java.time.LocalDate;
import java.util.Scanner;

public class HotelMain {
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

            System.out.print(id + " Enter Hotel Name: ");
            String hotelName = sc.nextLine();
            System.out.print(id + " Enter Address: ");
            String address = sc.nextLine();
            System.out.print(id + " Enter Hotel Phone (10 digits): ");
            String phone = sc.nextLine();
            System.out.print(id + " Enter Hotel Email: ");
            String email = sc.nextLine();

            System.out.print(id + " Enter Room Number: ");
            String roomNumber = sc.nextLine();
            System.out.print(id + " Enter Room Type: ");
            String roomType = sc.nextLine();
            System.out.print(id + " Enter Price Per Night: ");
            double pricePerNight = Double.parseDouble(sc.nextLine());

            System.out.print(id + " Enter Customer Name: ");
            String customerName = sc.nextLine();
            System.out.print(id + " Enter Customer Email: ");
            String customerEmail = sc.nextLine();
            System.out.print(id + " Enter Customer Contact (10 digits): ");
            String customerContact = sc.nextLine();

            System.out.print(id + " Enter Booking Date (YYYY-MM-DD): ");
            LocalDate bookingDate = LocalDate.parse(sc.nextLine());
            System.out.print(id + " Enter Check-In Date (YYYY-MM-DD): ");
            LocalDate checkInDate = LocalDate.parse(sc.nextLine());
            System.out.print(id + " Enter Check-Out Date (YYYY-MM-DD): ");
            LocalDate checkOutDate = LocalDate.parse(sc.nextLine());

            System.out.print(id + " Enter Service Name: ");
            String serviceName = sc.nextLine();
            System.out.print(id + " Enter Service Cost: ");
            double serviceCost = Double.parseDouble(sc.nextLine());

            System.out.print(id + " Enter Payment Method: ");
            String paymentMethod = sc.nextLine();
            System.out.print(id + " Enter Payment Date (YYYY-MM-DD): ");
            LocalDate paymentDate = LocalDate.parse(sc.nextLine());

            System.out.print(id + " Enter Room Charge: ");
            double roomCharge = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Service Charge: ");
            double serviceCharge = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Total Bill: ");
            double totalBill = Double.parseDouble(sc.nextLine());

            System.out.print(id + " Enter Feedback Rating (1-5): ");
            int rating = Integer.parseInt(sc.nextLine());
            System.out.print(id + " Enter Feedback Comments: ");
            String comments = sc.nextLine();

            ReservationRecord record = new ReservationRecord(
                    entityId, createdDate, updatedDate,
                    hotelName, address, phone, email,
                    roomNumber, roomType, pricePerNight,
                    customerName, customerEmail, customerContact,
                    bookingDate, checkInDate, checkOutDate,
                    serviceName, serviceCost,
                    paymentMethod, paymentDate,
                    roomCharge, serviceCharge, totalBill,
                    rating, comments
            );

            System.out.println(id + " --- Hotel Reservation System Record ---");
            System.out.println(id + " Hotel: " + record.getHotelName() + ", Address: " + record.getAddress());
            System.out.println(id + " Phone: " + record.getPhoneNumber() + ", Email: " + record.getEmail());
            System.out.println(id + " Room: " + record.getRoomNumber() + " (" + record.getRoomType() + "), Price/Night: " + record.getPricePerNight());
            System.out.println(id + " Customer: " + record.getCustomerName() + ", Email: " + record.getCustomerEmail() + ", Contact: " + record.getContactNumber());
            System.out.println(id + " Booking: " + record.getBookingDate() + ", Check-in: " + record.getCheckInDate() + ", Check-out: " + record.getCheckOutDate());
            System.out.println(id + " Service: " + record.getServiceName() + ", Cost: " + record.getServiceCost());
            System.out.println(id + " Payment: " + record.getPaymentMethod() + ", Date: " + record.getPaymentDate());
            System.out.println(id + " Charges: Room=" + record.getRoomCharge() + ", Service=" + record.getServiceCharge() + ", Total=" + record.getTotalBill());
            System.out.println(id + " Feedback: Rating=" + record.getRating() + ", Comments: " + record.getComments());
            System.out.printf(id + " Final Computed Bill: %.2f\n", record.generateBill());

        } catch (HotelReservationDataException e) {
            System.err.println(id + " Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println(id + " Unexpected Error: " + e.getMessage());
        }
        sc.close();
    }
}