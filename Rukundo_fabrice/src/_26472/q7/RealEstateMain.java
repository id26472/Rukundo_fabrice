package _26472.q7;

import java.time.LocalDate;
import java.util.Scanner;

public class RealEstateMain {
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

            System.out.print(id + " Enter Agency Name: ");
            String agencyName = sc.nextLine();
            System.out.print(id + " Enter Location: ");
            String location = sc.nextLine();
            System.out.print(id + " Enter Agency Phone (10 digits): ");
            String phone = sc.nextLine();

            System.out.print(id + " Enter Agent Name: ");
            String agentName = sc.nextLine();
            System.out.print(id + " Enter Agent Email: ");
            String agentEmail = sc.nextLine();
            System.out.print(id + " Enter Agent License Number: ");
            String licenseNumber = sc.nextLine();

            System.out.print(id + " Enter Property Code: ");
            String propertyCode = sc.nextLine();
            System.out.print(id + " Enter Property Type: ");
            String propertyType = sc.nextLine();
            System.out.print(id + " Enter Property Price: ");
            double price = Double.parseDouble(sc.nextLine());

            System.out.print(id + " Enter Seller Name: ");
            String sellerName = sc.nextLine();
            System.out.print(id + " Enter Seller Contact: ");
            String sellerContact = sc.nextLine();

            System.out.print(id + " Enter Buyer Name: ");
            String buyerName = sc.nextLine();
            System.out.print(id + " Enter Buyer Email: ");
            String buyerEmail = sc.nextLine();

            System.out.print(id + " Enter Agreement Date (YYYY-MM-DD): ");
            LocalDate agreementDate = LocalDate.parse(sc.nextLine());
            System.out.print(id + " Enter Agreement Terms: ");
            String terms = sc.nextLine();

            System.out.print(id + " Enter Payment Amount: ");
            double paymentAmount = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Payment Date (YYYY-MM-DD): ");
            LocalDate paymentDate = LocalDate.parse(sc.nextLine());

            System.out.print(id + " Enter Commission Rate: ");
            double commissionRate = Double.parseDouble(sc.nextLine());
            System.out.print(id + " Enter Commission Amount: ");
            double commissionAmount = Double.parseDouble(sc.nextLine());

            RealEstateRecord record = new RealEstateRecord(
                    entityId, createdDate, updatedDate,
                    agencyName, location, phone,
                    agentName, agentEmail, licenseNumber,
                    propertyCode, propertyType, price,
                    sellerName, sellerContact,
                    buyerName, buyerEmail,
                    agreementDate, terms,
                    paymentAmount, paymentDate,
                    commissionRate, commissionAmount
            );

            System.out.println(id + " --- Real Estate Management System Record ---");
            System.out.println(id + " Agency: " + record.getAgencyName() + ", Location: " + record.getLocation());
            System.out.println(id + " Agent: " + record.getAgentName() + ", Email: " + record.getEmail() + ", License: " + record.getLicenseNumber());
            System.out.println(id + " Property: " + record.getPropertyCode() + " (" + record.getPropertyType() + "), Price: " + record.getPrice());
            System.out.println(id + " Seller: " + record.getSellerName() + ", Contact: " + record.getContactNumber());
            System.out.println(id + " Buyer: " + record.getBuyerName() + ", Email: " + record.getEmail());
            System.out.println(id + " Agreement: " + record.getAgreementDate() + ", Terms: " + record.getTerms());
            System.out.println(id + " Payment: Amount=" + record.getPaymentAmount() + ", Date: " + record.getPaymentDate());
            System.out.println(id + " Commission Rate: " + record.getCommissionRate() + ", Commission Amount: " + record.getCommissionAmount());
            System.out.printf(id + " Computed Commission: %.2f\n", record.calculateCommission());

        } catch (RealEstateDataException e) {
            System.err.println(id + " Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println(id + " Unexpected Error: " + e.getMessage());
        }
        sc.close();
    }
}
