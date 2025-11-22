package _26472.q5;


import java.time.LocalDate;
import java.util.Scanner;

public class VehicleRentalMain {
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

            System.out.print(id + " Enter Company Name: ");
            String companyName = sc.nextLine();
            System.out.print(id + " Enter Company Address: ");
            String address = sc.nextLine();
            System.out.print(id + " Enter Company Phone (10 digits): ");
            String phone = sc.nextLine();

            System.out.print(id + " Enter Branch Name: ");
            String branchName = sc.nextLine();
            System.out.print(id + " Enter Location Code (≥3 chars): ");
            String locationCode = sc.nextLine();

            System.out.print(id + " Enter Vehicle Type: ");
            String vehicleType = sc.nextLine();
            System.out.print(id + " Enter Registration Number: ");
            String registrationNumber = sc.nextLine();
            System.out.print(id + " Enter Daily Rate: ");
            double dailyRate = Double.parseDouble(sc.nextLine());

            System.out.print(id + " Enter Customer Name: ");
            String customerName = sc.nextLine();
            System.out.print(id + " Enter License Number: ");
            String licenseNumber = sc.nextLine();
            System.out.print(id + " Enter Customer Contact (10 digits): ");
            String customerContact = sc.nextLine();

            System.out.print(id + " Enter Rental Date (YYYY-MM-DD): ");
            LocalDate rentalDate = LocalDate.parse(sc.nextLine());
            System.out.print(id + " Enter Return Date (YYYY-MM-DD): ");
            LocalDate returnDate = LocalDate.parse(sc.nextLine());
            System.out.print(id + " Enter Rental Days: ");
            int rentalDays = Integer.parseInt(sc.nextLine());

            System.out.print(id + " Enter Rental Charge: ");
            double rentalCharge = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Penalty Charge: ");
            double penaltyCharge = Double.parseDouble(sc.nextLine());

            System.out.print(id + " Enter Payment Mode: ");
            String paymentMode = sc.nextLine();
            System.out.print(id + " Enter Transaction ID: ");
            String transactionId = sc.nextLine();

            System.out.print(id + " Enter Total Charge: ");
            double totalCharge = Double.parseDouble(sc.nextLine());

            RentalRecord record = new RentalRecord(
                    entityId, createdDate, updatedDate,
                    companyName, address, phone,
                    branchName, locationCode,
                    vehicleType, registrationNumber, dailyRate,
                    customerName, licenseNumber, customerContact,
                    rentalDate, returnDate, rentalDays,
                    rentalCharge, penaltyCharge,
                    paymentMode, transactionId,
                    totalCharge
            );

            System.out.println(id + " --- Vehicle Rental System Record ---");
            System.out.println(id + " Company: " + record.getCompanyName() + ", Address: " + record.getAddress());
            System.out.println(id + " Branch: " + record.getBranchName() + " (" + record.getLocationCode() + ")");
            System.out.println(id + " Vehicle: " + record.getVehicleType() + ", Reg#: " + record.getRegistrationNumber() + ", Daily Rate: " + record.getDailyRate());
            System.out.println(id + " Customer: " + record.getCustomerName() + ", License#: " + record.getLicenseNumber() + ", Contact: " + record.getContactNumber());
            System.out.println(id + " Rental: Start=" + record.getRentalDate() + ", Return=" + record.getReturnDate() + ", Days=" + record.getRentalDays());
            System.out.println(id + " Charges: Rental=" + record.getRentalCharge() + ", Penalty=" + record.getPenaltyCharge());
            System.out.println(id + " Payment: Mode=" + record.getPaymentMode() + ", Transaction ID=" + record.getTransactionId());
            System.out.println(id + " Invoice: Total Charge=" + record.getTotalCharge());
            System.out.printf(id + " Computed Total Charge: %.2f\n", record.calculateTotalCharge());

        } catch (VehicleRentalDataException e) {
            System.err.println(id + " Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println(id + " Unexpected Error: " + e.getMessage());
        }
        sc.close();
    }
}